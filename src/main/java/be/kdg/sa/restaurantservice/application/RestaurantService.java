package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.*;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.UUID;

@Service
public class RestaurantService {
    private final RestaurantRepository restaurantRepository;
    private final OwnerRepository ownerRepository;


    public RestaurantService(RestaurantRepository restaurantRepository, OwnerRepository ownerRepository) {
        this.restaurantRepository = restaurantRepository;
        this.ownerRepository = ownerRepository;
    }

    public Restaurant AddRestaurant(OwnerId ownerId, String name, String street, String number, String postcode, String city, String country, String contactEmail, Map<String, String> openingHours, String logo, RestaurantType type) {
        RestaurantId id = new RestaurantId(UUID.randomUUID());
//        OwnerId ownerId = new OwnerId(UUID.randomUUID());
        Owner owner = new Owner(ownerId,"todo owner test" ,  contactEmail);
        //TODO typeof restaurant
        Restaurant restaurant = new Restaurant(id, name, street, number, postcode, city, country, contactEmail, openingHours, logo, false, owner, type);
        restaurantRepository.AddRestaurant(restaurant);
        return restaurant;
    }


    public Restaurant assignRestaurantToOwner(OwnerId ownerId, RestaurantId restaurantId) {
        Owner owner = ownerRepository.GetOwner(ownerId);
        if (owner == null) {
            throw new IllegalArgumentException("Owner with id " + ownerId + " not found");
        }

        if (owner.getRestaurant() != null) {
            throw new IllegalStateException("Owner already has a restaurant assigned");
        }

        Restaurant restaurant = restaurantRepository.GetRestaurant(restaurantId);
        if (restaurant == null) {
            throw new IllegalArgumentException("Restaurant with id " + restaurantId + " not found");
        }

        owner.assignRestaurant(restaurant);

        ownerRepository.AddOwner(owner);
        return restaurant;
    }

    public Collection<Restaurant> GetAllRestaurants() {
        return restaurantRepository.GetAllRestaurants();
    }

    public Restaurant GetRestaurant(RestaurantId id) {
        return restaurantRepository.GetRestaurant(id);
    }
}
