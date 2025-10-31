package be.kdg.sa.restaurantservice.api.menu;


import be.kdg.sa.restaurantservice.application.MenuService;
import be.kdg.sa.restaurantservice.domain.menu.Menu;
import be.kdg.sa.restaurantservice.domain.menu.MenuId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.dish.DishId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/menus")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @PostMapping("/secured/{restaurantId}")
    public ResponseEntity<Menu> createMenu(@PathVariable UUID restaurantId,
                                           @RequestBody CreateMenuDto dto) {
        Menu menu = menuService.createMenu(new RestaurantId(restaurantId), dto.name());
        return ResponseEntity.ok(menu);
    }

    @PostMapping("/secured/{menuId}/addDish/{dishId}")
    public ResponseEntity<Menu> addDishToMenu(@PathVariable UUID menuId,
                                              @PathVariable UUID dishId) {
        Menu menu = menuService.addDishToMenu(new MenuId(menuId), new DishId(dishId));
        return ResponseEntity.ok(menu);
    }

    @PostMapping("/secured/{menuId}/removeDish/{dishId}")
    public ResponseEntity<Menu> removeDishFromMenu(@PathVariable UUID menuId,
                                                   @PathVariable UUID dishId) {
        Menu menu = menuService.removeDishFromMenu(new MenuId(menuId), new DishId(dishId));
        return ResponseEntity.ok(menu);
    }

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<MenuDto>> getMenus(@PathVariable UUID restaurantId) {
        return ResponseEntity.ok(menuService.getMenusByRestaurant(restaurantId));
    }

    public record CreateMenuDto(String name) {}
}

