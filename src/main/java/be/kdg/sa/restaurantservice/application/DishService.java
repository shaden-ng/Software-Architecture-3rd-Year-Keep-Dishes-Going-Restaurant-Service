package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.NotFoundException;
import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.domain.dishDraft.*;
import be.kdg.sa.restaurantservice.domain.menu.Menu;
import be.kdg.sa.restaurantservice.domain.menu.MenuId;
import be.kdg.sa.restaurantservice.domain.menu.MenuRepository;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.priceCategory.PriceCriteriaContext;
import be.kdg.sa.restaurantservice.domain.tag.Tag;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class DishService {
    private final DishRepository dishRepository;
    private final DishDraftRepository dishDraftRepository;
    private final MenuRepository menuRepository;
    private final RestaurantService restaurantService;
    private final PriceCriteriaContext priceCriteriaContext;

    public DishService(DishRepository dishRepository,
                       DishDraftRepository dishDraftRepository,
                       MenuRepository menuRepository,
                       RestaurantService restaurantService,
                       PriceCriteriaContext priceCriteriaContext) {
        this.dishRepository = dishRepository;
        this.dishDraftRepository = dishDraftRepository;
        this.menuRepository = menuRepository;
        this.restaurantService = restaurantService;
        this.priceCriteriaContext = priceCriteriaContext;
    }

    public DishDraft addDishDraft(UUID menuId,
                                  String name,
                                  String description,
                                  BigDecimal price,
                                  Integer preparationTime,
                                  Category category,
                                  List<Tag> tags) {
        Menu menu = menuRepository.findById(new MenuId(menuId))
                .orElseThrow(() -> new NotFoundException("Menu not found with id: " + menuId));

        DishDraftId id = new DishDraftId(UUID.randomUUID());

        DishDraft draft = new DishDraft(
                id,
                new MenuId(menuId),
                name,
                description,
                price,
                preparationTime,
                category,
                tags,
                LocalDateTime.now(),
                LocalDateTime.now(),
                null
        );

        return dishDraftRepository.addDishDraft(draft);
    }

    public DishDraft scheduleDraftPublish(DishDraftId draftId, LocalDateTime publishTime) {
        DishDraft draft = dishDraftRepository.getDishDraft(draftId)
                .orElseThrow(() -> new NotFoundException("Draft not found with id: " + draftId));

        DishDraft updated = draft.withScheduledPublishTime(publishTime);
        return dishDraftRepository.addDishDraft(updated);
    }

    public Dish publishDraft(DishDraftId draftId) {
        DishDraft draft = dishDraftRepository.getDishDraft(draftId)
                .orElseThrow(() -> new NotFoundException("Draft not found with id: " + draftId));

        Menu menu = menuRepository.findById(draft.getMenuId())
                .orElseThrow(() -> new NotFoundException("Menu not found with id: " + draft.getMenuId()));

        Dish dish = new Dish(
                new DishId(UUID.randomUUID()),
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
        menu.addDish(dish.getId());
        menuRepository.save(menu);

        draft.markUpdated();
        dishDraftRepository.addDishDraft(draft);

        updatePriceCategory(menu.getRestaurantId());
        return dish;
    }

    public List<Dish> getDishesByMenu(MenuId menuId) {
        Menu menu = menuRepository.findById(menuId)
                .orElseThrow(() -> new NotFoundException("Menu not found with id: " + menuId));

        List<Dish> dishes = new ArrayList<>();
        for (DishId dishId : menu.getDishes()) {
            dishRepository.getDishById(dishId).ifPresent(dishes::add);
        }
        return dishes;
    }

    public List<DishDraft> getScheduledDraftsBefore(LocalDateTime time) {
        return dishDraftRepository.findAllScheduledBefore(time);
    }

    public void updatePriceCategory(final RestaurantId restaurantId) {
        List<Menu> menus = menuRepository.findByRestaurantId(restaurantId);

        List<Dish> allDishes = new ArrayList<>();
        for (Menu menu : menus) {
            for (DishId dishId : menu.getDishes()) {
                dishRepository.getDishById(dishId).ifPresent(allDishes::add);
            }
        }

        String category = priceCriteriaContext.calculatePriceCategory(allDishes);

        Restaurant restaurant = restaurantService.getRestaurant(restaurantId);
        restaurant.updatePriceCategory(category);
        restaurantService.save(restaurant);
    }

    public Dish updateAvailability(DishId dishId, DishAvailability dishAvailability) {
        Dish dish = dishRepository.getDishById(dishId)
                .orElseThrow(() -> new NotFoundException("Dish not found with id: " + dishId));

        dish.updateDishAvailability(dishAvailability);
        return dishRepository.saveDish(dish);
    }
}
