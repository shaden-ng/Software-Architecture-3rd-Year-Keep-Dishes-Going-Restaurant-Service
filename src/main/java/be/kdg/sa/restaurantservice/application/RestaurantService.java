package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantRepository;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;
import be.kdg.sa.restaurantservice.domain.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
public class RestaurantService {
    private final OwnerRepository dbOwners;
    private final RestaurantRepository DbRestaurantRepository;

    public RestaurantService(@Qualifier("dbRestaurantRepository") final DbRestaurantRepository DbRestaurantRepository) {
        this.DbRestaurantRepository = DbRestaurantRepository;
    }
    public RestaurantService(@Qualifier("dbOwnerRepository") final OwnerRepository dbOwners, DbRestaurantRepository dbRestaurantRepository) {
        this.dbOwners = dbOwners;
        this.DbRestaurantRepository = dbRestaurantRepository;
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
    /*public Restaurant assignRestaurantToOwner(OwnerId ownerId, RestaurantId restaurantId) {
        Owner owner = ownerRepository.getOwner(ownerId);
        if (owner == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner with id " + ownerId.value() + " not found");
        }

        if (owner.getRestaurant() != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Owner already has a restaurant assigned");
        }

    public Optional<Restaurant> GetRestaurant(final RestaurantId id) {
        return DbRestaurantRepository.GetRestaurant(id);
        Restaurant restaurant = restaurantRepository.getRestaurant(restaurantId);
        if (restaurant == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurant with id " + restaurantId.value() + " not found");
        }

        owner.assignRestaurant(restaurant);

        ownerRepository.save(owner);
        return restaurant;
    }*/
}
