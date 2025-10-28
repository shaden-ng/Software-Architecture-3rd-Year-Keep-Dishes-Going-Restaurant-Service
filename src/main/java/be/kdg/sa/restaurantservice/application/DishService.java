package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.NotFoundException;
import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.domain.dishDraft.*;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.priceCategory.PriceCriteriaContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class DishService {
    private final DishRepository dishRepository;

    private final DishDraftRepository dishDraftRepository;
    private final RestaurantService restaurantService;
    private final PriceCriteriaContext priceCriteriaContext;

    public DishService(DishRepository dishRepository,
                       DishDraftRepository dishDraftRepository,
                       RestaurantService restaurantService,
                       PriceCriteriaContext priceCriteriaContext) {
        this.dishRepository = dishRepository;
        this.dishDraftRepository = dishDraftRepository;
        this.restaurantService = restaurantService;
        this.priceCriteriaContext = priceCriteriaContext;
    }

    public DishDraft addDishDraft(UUID restaurantId,
                                  String name,
                                  String description,
                                  BigDecimal price,
                                  Integer preparationTime,
                                  Category category,
                                  List<Tag> tags) {
        RestaurantId rId = new RestaurantId(restaurantId);
        DishDraftId id = new DishDraftId(UUID.randomUUID());

        DishDraft draft = new DishDraft(
                id,
                rId,
                name,
                description,
                price,
                preparationTime,
                category,
                tags,
                LocalDateTime.now(),
                LocalDateTime.now(),
                null,
                null
        );

        return dishDraftRepository.addDishDraft(draft);
    }

    public List<Dish> getDishesByRestaurant(RestaurantId restaurantId) {
        return dishRepository.getDishesByRestaurantId(restaurantId);
    }

    public DishDraft scheduleDraftPublish(DishDraftId id, LocalDateTime publishTime) {
        DishDraft draft = dishDraftRepository.getDishDraft(id)
                .orElseThrow(() -> new NotFoundException("Draft not found with id: " + id));

        DishDraft updated = draft.withScheduledPublishTime(publishTime);
        return dishDraftRepository.addDishDraft(updated);
    }

    public Dish publishDraft(DishDraftId draftId) {
        DishDraft draft = dishDraftRepository.getDishDraft(draftId)
                .orElseThrow(() -> new NotFoundException("Draft not found with id: " + draftId));

        Dish dish;
        if (draft.hasOriginalDish()) {
            dish = dishRepository.getDishById(draft.getOriginalDishId())
                    .orElseThrow(() -> new NotFoundException("Original dish not found"));
            dish.updateFromDraft(draft);
            dishRepository.saveDish(dish);
        } else {
            DishId id = new DishId(UUID.randomUUID());
            dish = new Dish(
                    id,
                    draft.getRestaurantId(),
                    draft.getName(),
                    draft.getDescription(),
                    draft.getPrice(),
                    draft.getPreparationTime(),
                    draft.getCategory(),
                    draft.getTags(),
                    DishAvailability.AVAILABLE,
                    LocalDateTime.now()
            );
            dishRepository.addDish(dish);
        }

        draft.markUpdated();
        dishDraftRepository.addDishDraft(draft);
        updatePriceCategory(dish.getRestaurantId());
        return dish;
    }


    public List<DishDraft> getScheduledDraftsBefore(LocalDateTime time) {
        return dishDraftRepository.findAllScheduledBefore(time);
    }

    public void updatePriceCategory(final RestaurantId restaurantId) {
        Restaurant restaurant = restaurantService.getRestaurant(restaurantId);
        List<Dish> dishes = dishRepository.getDishesByRestaurantId(restaurantId);
        String category = priceCriteriaContext.calculatePriceCategory(dishes);
        restaurant.updatePriceCategory(category);
        restaurantService.save(restaurant);
    }

    public Dish updateAvailability(DishId dishId, DishAvailability dishAvailability) {
        Dish dish = dishRepository.getDishById(dishId)
                .orElseThrow(() -> new NotFoundException("Dish Not Found with id:" + dishId));
        dish.updateDishAvailability(dishAvailability);
        return dishRepository.saveDish(dish);
    }

    public List<Dish> getDishesByRestaurantId(final RestaurantId restaurantId) {
        return dishRepository.getDishesByRestaurantId(restaurantId);
    }

    public Dish getDishByRestaurantIdAndName(RestaurantId restaurantId, String dishName) {
        return dishRepository.getDishByRestaurantIdAndName(restaurantId, dishName).orElseThrow(() -> new NotFoundException("Dish not found with Name: " + dishName));
    }
}
