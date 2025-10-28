package be.kdg.sa.restaurantservice.domain.dish;

import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DishRepository {
    Dish addDish(Dish dish);

    List<Dish> getDishesByRestaurantId(RestaurantId restaurantId);

    Optional<Dish> getDishById(DishId dishId);

    Dish saveDish(Dish dish);

    List<Dish> getDishesByMenuId(UUID menuId);

    Optional<Dish> getDishByRestaurantIdAndName(RestaurantId restaurantId, String dishName);
}
