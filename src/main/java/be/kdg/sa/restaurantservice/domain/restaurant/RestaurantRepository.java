package be.kdg.sa.restaurantservice.domain.restaurant;

import org.jmolecules.ddd.annotation.Repository;

import java.util.Collection;

@Repository
public interface RestaurantRepository {
    Restaurant addRestaurant(Restaurant restaurant);

    Collection<Restaurant> getAllRestaurantsWithOpeningHours();

    Restaurant getRestaurant(RestaurantId id);

    Restaurant save(Restaurant restaurant);
}
