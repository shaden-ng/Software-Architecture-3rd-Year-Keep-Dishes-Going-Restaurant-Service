package be.kdg.sa.restaurantservice.domain.restaurant;

import org.jmolecules.ddd.annotation.Repository;

import java.util.Collection;
import java.util.Optional;

@Repository
public interface RestaurantRepository {
    Restaurant addRestaurant(Restaurant restaurant);

    Collection<Restaurant> getAllRestaurantsWithOpeningHours();

    Optional<Restaurant> getRestaurant(RestaurantId id);

    Restaurant updateOpenStatusNow(RestaurantId restaurantId, boolean isOpenStatus);
}
