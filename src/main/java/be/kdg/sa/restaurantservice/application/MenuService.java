package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.NotFoundException;
import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dish.DishRepository;
import be.kdg.sa.restaurantservice.domain.menu.Menu;
import be.kdg.sa.restaurantservice.domain.menu.MenuId;
import be.kdg.sa.restaurantservice.domain.menu.MenuRepository;
import be.kdg.sa.restaurantservice.domain.dish.DishId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.infrastructure.menu.jpa.JpaMenuEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class MenuService {
    private final MenuRepository menuRepository;
    private final DishRepository dishRepository;


    public MenuService(MenuRepository menuRepository, DishRepository dishRepository) {
        this.menuRepository = menuRepository;
        this.dishRepository = dishRepository;
    }

    public Menu createMenu(RestaurantId restaurantId, String name) {
        Menu menu = new Menu(
                new MenuId(UUID.randomUUID()),
                restaurantId,
                name,
                List.of(),
                null,
                null,
                true
        );
        return menuRepository.save(menu);
    }

    public Menu removeDishFromMenu(MenuId menuId, DishId dishId) {
        Menu menu = menuRepository.findById(menuId)
                .orElseThrow(() -> new IllegalArgumentException("Menu not found: " + menuId));
        menu.removeDish(dishId);
        return menuRepository.save(menu);
    }

    public Menu addDishToMenu(MenuId menuId, DishId dishId) {
        Menu menu = menuRepository.findById(menuId)
                .orElseThrow(() -> new NotFoundException("Menu not found: " + menuId));

        if (menu.getDishes().size() >= 10) {
            throw new IllegalStateException("Cannot add more than 10 dishes to a menu.");
        }

        dishRepository.getDishById(dishId)
                .orElseThrow(() -> new NotFoundException("Dish not found: " + dishId));

        menu.addDish(dishId);
        return menuRepository.save(menu);
    }

    public List<Menu> getActiveMenusForRestaurant(RestaurantId restaurantId) {
        return menuRepository.findByRestaurantIdAndActiveTrue(restaurantId);
    }

}
