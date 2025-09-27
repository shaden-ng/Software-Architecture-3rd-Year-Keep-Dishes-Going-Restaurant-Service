package be.kdg.sa.restaurantservice.domain.restaurant;


import org.jmolecules.ddd.annotation.Repository;

import java.util.Collection;
import java.util.Optional;

@Repository
public interface RestaurantRepository {
    Restaurant AddRestaurant(Restaurant restaurant);

    Collection<Restaurant> GetAllRestaurantsWithOpeningHours();

    Optional<Restaurant> GetRestaurant(RestaurantId id);
}
