package be.kdg.sa.restaurantservice.domain.dish;

import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DishRepository {
    Dish addDish(Dish dish);


    Optional<Dish> getDishById(DishId dishId);

    Dish saveDish(Dish dish);

    List<Dish> getDishesByMenuId(UUID menuId);

    Optional<List<Dish>> findAllByIds(List<DishId> dishes);
}
