package be.kdg.sa.restaurantservice.domain.dish;

import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;

import java.util.List;

public interface DishRepository {
    Dish AddDish(Dish dish);

    List<Dish> getDishesByRestaurantId(RestaurantId restaurantId);
}
