package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantRepository;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RestaurantService {
    private final RestaurantRepository DbRestaurantRepository;

    public RestaurantService(@Qualifier("dbRestaurantRepository") final RestaurantRepository DbRestaurantRepository) {
        this.DbRestaurantRepository = DbRestaurantRepository;
    }

    public Restaurant AddRestaurant(OwnerId ownerId, String name, String street, String number, String postcode, String city, String country, String contactEmail, Map<String, String> openingHours, String logo, RestaurantType type) {
        RestaurantId id = new RestaurantId(UUID.randomUUID());
//        Owner owner = new Owner(ownerId, "todo owner test", contactEmail);
        Restaurant restaurant = new Restaurant(id, ownerId, name, street, number, postcode, city, country, contactEmail, openingHours, logo, false, type);
        DbRestaurantRepository.AddRestaurant(restaurant);
        return restaurant;
    }


    public Collection<Restaurant> GetAllRestaurantsWithOpeningHours() {
        return DbRestaurantRepository.GetAllRestaurantsWithOpeningHours();
    }

    public Optional<Restaurant> GetRestaurant(final RestaurantId id) {
        return DbRestaurantRepository.GetRestaurant(id);
    }
}
