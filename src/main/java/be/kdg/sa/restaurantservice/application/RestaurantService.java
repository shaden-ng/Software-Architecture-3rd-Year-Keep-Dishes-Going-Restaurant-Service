package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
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

//    public RestaurantService(@Qualifier("dbRestaurantRepository") final RestaurantRepository dbRestaurantRepository) {
//        this.DbRestaurantRepository = dbRestaurantRepository;
//    }

    public RestaurantService(@Qualifier("dbOwnerRepository") OwnerRepository dbOwners, RestaurantRepository dbRestaurantRepository) {
        this.dbOwners = dbOwners;
        this.dbRestaurantRepository = dbRestaurantRepository;
    }

    public Restaurant AddRestaurant(/*OwnerId ownerId,*/Owner owner, String name, String street, String number, String postcode, String city, String country, String contactEmail, Map<String, String> openingHours, String logo, RestaurantType type) {
        RestaurantId id = new RestaurantId(UUID.randomUUID());
//        Owner owner = dbOwners.getOwner(ownerId);
        Restaurant restaurant = new Restaurant(id, /*ownerId,*/ name, street, number, postcode, city, country, contactEmail, openingHours, logo, true, false, owner, type/*, owner*/);
        dbRestaurantRepository.AddRestaurant(restaurant);
        return restaurant;
    }


    public Collection<Restaurant> GetAllRestaurantsWithOpeningHours() {
        return dbRestaurantRepository.GetAllRestaurantsWithOpeningHours();
    }

    public Optional<Restaurant> GetRestaurant(final RestaurantId id) {
        return dbRestaurantRepository.GetRestaurant(id);
    }


    /*public Restaurant assignRestaurantToOwner(OwnerId ownerId, RestaurantId restaurantId) {
        Owner owner = ownerRepository.getOwner(ownerId);
        if (owner == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner with id " + ownerId.value() + " not found");
        }

        if (owner.getRestaurant() != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Owner already has a restaurant assigned");
        }

        Restaurant restaurant = restaurantRepository.getRestaurant(restaurantId);
        if (restaurant == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurant with id " + restaurantId.value() + " not found");
        }

        owner.assignRestaurant(restaurant);

        ownerRepository.save(owner);
        return restaurant;
    }*/
}
