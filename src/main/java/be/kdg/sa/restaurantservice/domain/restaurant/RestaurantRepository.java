package be.kdg.sa.restaurantservice.domain.restaurant;

import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import org.jmolecules.ddd.annotation.Repository;

import java.util.Collection;
import java.util.Optional;

@Repository
public interface RestaurantRepository {
    Restaurant addRestaurant(Restaurant restaurant);
    Collection<Restaurant> getAllRestaurantsWithOpeningHours();
    Optional<Restaurant> getRestaurant(RestaurantId id);
    Restaurant save(Restaurant restaurant);
    boolean existsByOwnerId(OwnerId ownerId);
}
