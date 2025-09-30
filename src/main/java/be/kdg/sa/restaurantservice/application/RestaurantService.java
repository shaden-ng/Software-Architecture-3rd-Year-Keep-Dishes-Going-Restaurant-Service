package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerRepository;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantRepository;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RestaurantService {
    private final OwnerRepository dbOwners;
    private final RestaurantRepository dbRestaurantRepository;


    public RestaurantService(@Qualifier("dbOwnerRepository") OwnerRepository dbOwners, RestaurantRepository dbRestaurantRepository) {
        this.dbOwners = dbOwners;
        this.dbRestaurantRepository = dbRestaurantRepository;
    }

    public Restaurant addRestaurant(Owner owner, String name, String street, String number, String postcode, String city, String country, String contactEmail, Map<String, String> openingHours, String logo, RestaurantType type) {
        RestaurantId id = new RestaurantId(UUID.randomUUID());
        Restaurant restaurant = new Restaurant(id, name, street, number, postcode, city, country, contactEmail, openingHours, logo, true, false, owner, type);
        dbRestaurantRepository.addRestaurant(restaurant);
        return restaurant;
    }


    public Collection<Restaurant> getAllRestaurantsWithOpeningHours() {
        return dbRestaurantRepository.getAllRestaurantsWithOpeningHours();
    }

    public Optional<Restaurant> getRestaurant(final RestaurantId id) {
        return dbRestaurantRepository.getRestaurant(id);
    }

    public Restaurant updateOpenStatusNow(final RestaurantId restaurantId, boolean isOpenStatus) {
       return dbRestaurantRepository.updateOpenStatusNow(restaurantId, isOpenStatus);
    }
}
