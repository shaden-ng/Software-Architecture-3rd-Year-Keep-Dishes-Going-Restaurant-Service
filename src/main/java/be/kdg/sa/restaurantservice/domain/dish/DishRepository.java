package be.kdg.sa.restaurantservice.domain.dish;

import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;

import java.util.List;
import java.util.Optional;

public interface DishRepository {
    Dish AddDish(Dish dish);

    List<Dish> getDishesByRestaurantId(RestaurantId restaurantId);

    Optional<Dish> getDishById(DishId dishId);

    Dish saveDish(Dish dish);

    Optional<Dish> getDishByRestaurantIdAndName(RestaurantId restaurantId, String dishName);
}
