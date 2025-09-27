package be.kdg.sa.restaurantservice.infrastructure.Restaurant;

import be.kdg.sa.restaurantservice.domain.Restaurant;
import be.kdg.sa.restaurantservice.domain.RestaurantId;
import be.kdg.sa.restaurantservice.domain.RestaurantRepository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@org.springframework.stereotype.Repository
public class InMemoryRestaurantRepository implements RestaurantRepository {
    private final Map<RestaurantId, Restaurant> restaurants = new HashMap<>();

    @Override
    public Restaurant AddRestaurant(final Restaurant restaurant) {
        restaurants.put(restaurant.getId(), restaurant);
        return restaurant;
    }

    @Override
    public Collection<Restaurant> GetAllRestaurants() {
        return restaurants.values();
    }

    @Override
    public Restaurant GetRestaurant(RestaurantId id) {
        return restaurants.get(id);
    }
}
