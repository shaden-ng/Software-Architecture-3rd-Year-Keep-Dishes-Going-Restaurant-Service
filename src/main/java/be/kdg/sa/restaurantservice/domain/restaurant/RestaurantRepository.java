package be.kdg.sa.restaurantservice.domain.restaurant;


import java.util.Collection;

public interface RestaurantRepository {
    Restaurant AddRestaurant(Restaurant restaurant);

    Collection<Restaurant> GetAllRestaurants();

    Restaurant GetRestaurant(RestaurantId id);
}
