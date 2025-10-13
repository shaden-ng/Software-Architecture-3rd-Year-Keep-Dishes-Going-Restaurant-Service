package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.NotFoundException;
import be.kdg.sa.restaurantservice.domain.restaurant.priceCategory.PriceCriteriaContext;
import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftRepository;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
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

    public DishService(DishRepository dishRepository, DishDraftRepository dishDraftRepository, RestaurantService restaurantService, PriceCriteriaContext priceCriteriaContext) {
        this.dishRepository = dishRepository;
        this.dishDraftRepository = dishDraftRepository;
        this.restaurantService = restaurantService;
        this.priceCriteriaContext = priceCriteriaContext;
    }

    public DishDraft addDishDraft(UUID restaurantId, String name, String description, BigDecimal price,
                                  Integer preparationTime, Category category, Tag tag) {
        RestaurantId rId = new RestaurantId(restaurantId);
        DishDraftId id = new DishDraftId(UUID.randomUUID());

        DishDraft draft = new DishDraft(id, rId, name, description, price, preparationTime, category, tag,
                LocalDateTime.now(), LocalDateTime.now());

        return dishDraftRepository.AddDishDraft(draft);
    }


    public Dish publishDraft(DishDraftId draftId) {
        DishDraft draft = dishDraftRepository.GetDishDraft(draftId)
                .orElseThrow(() -> new NotFoundException("Draft Not Found with id: " + draftId));

        Restaurant restaurant = restaurantService.getRestaurant(draft.getRestaurantId());
        List<Dish> currentDishes = restaurant.getDishes();

        if (currentDishes != null && currentDishes.size() >= 10) {
            throw new IllegalStateException("Cannot publish more than 10 dishes for this restaurant.");
        }

        DishId id = new DishId(UUID.randomUUID());
        Dish dish = new Dish(
                id,
                draft.getRestaurantId(),
                draft.getName(),
                draft.getDescription(),
                draft.getPrice(),
                draft.getPreparationTime(),
                draft.getCategory(),
                draft.getTag(),
                DishAvailability.AVAILABLE,
                LocalDateTime.now()
        );

        draft.setLastUpdated(LocalDateTime.now());
        dishDraftRepository.AddDishDraft(draft);
        dishRepository.AddDish(dish);

        updatePriceCategory(dish.getRestaurantId());
        return dish;
    }


    public Restaurant updatePriceCategory(final RestaurantId restaurantId) {
        Restaurant restaurant = restaurantService.getRestaurant(restaurantId);
        List<Dish> dishes = dishRepository.getDishesByRestaurantId(restaurantId);

//        double averagePrice = dishes.stream()
//                .mapToDouble(d -> d.getPrice().doubleValue())
//                .average()
//                .orElse(0.0d);

        BigDecimal total = BigDecimal.ZERO;
        for (Dish dish : dishes) {
            total = total.add(dish.getPrice());
        }

        BigDecimal averagePrice = dishes.isEmpty()
                ? BigDecimal.ZERO
                : total.divide(BigDecimal.valueOf(dishes.size()), 2, BigDecimal.ROUND_HALF_UP);

        String category = priceCriteriaContext.calculatePriceCategory(averagePrice);
        restaurant.setPriceCategory(category);
        return restaurantService.save(restaurant);
    }

    public Dish updateAvailability(DishId dishId, DishAvailability dishAvailability) {
        Dish dish = dishRepository.getDishById(dishId);
        dish.setAvailability(dishAvailability);
        return dishRepository.saveDish(dish);
    }
}
