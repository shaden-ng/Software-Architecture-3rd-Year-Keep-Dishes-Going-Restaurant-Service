package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.api.dish.DishDto;
import be.kdg.sa.restaurantservice.api.menu.MenuDto;
import be.kdg.sa.restaurantservice.domain.NotFoundException;
import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dish.DishRepository;
import be.kdg.sa.restaurantservice.domain.tag.Tag;
import be.kdg.sa.restaurantservice.domain.menu.Menu;
import be.kdg.sa.restaurantservice.domain.menu.MenuId;
import be.kdg.sa.restaurantservice.domain.menu.MenuRepository;
import be.kdg.sa.restaurantservice.domain.dish.DishId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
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

    public List<MenuDto> getMenusByRestaurant(UUID id) {
        RestaurantId restaurantId = new RestaurantId(id);
        List<Menu> menus = menuRepository.findByRestaurantId(restaurantId);
        List<MenuDto> result = new ArrayList<>();
        for (Menu menu : menus) {
            List<Dish> dishes = dishRepository.findAllByIds(menu.getDishes()).orElseThrow(() -> new NotFoundException("Dishsw not found with ids: " + menu.getDishes()));

            List<DishDto> dishDtos = dishes.stream()
                    .map(dish -> new DishDto(
                            dish.getName(),
                            dish.getDescription(),
                            dish.getPrice(),
                            dish.getPreparationTime(),
                            dish.getCategory().name(),
                            dish.getTags().stream().map(Tag::getName).toList(),
                            dish.getAvailability().name(),
                            dish.getPublishedTime()
                    )).toList();

            result.add(new MenuDto(
                    menu.getName(),
                    dishDtos
            ));
        }
        return result;
    }

}
