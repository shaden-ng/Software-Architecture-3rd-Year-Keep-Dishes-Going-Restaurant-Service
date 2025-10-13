package be.kdg.sa.restaurantservice.domain.restaurant.priceCategory;

import be.kdg.sa.restaurantservice.domain.dish.Dish;

import java.util.Collection;

public interface IPriceCriteriaStrategy {
    String calculatePriceCategory(Collection<Dish> dishes);
}
