package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import be.kdg.sa.restaurantservice.domain.owner.OwnerRepository;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantRepository;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.UUID;

@Service
public class RestaurantService {
    private final OwnerRepository dbOwners;
    private final RestaurantRepository restaurantRepository;


    public RestaurantService(OwnerRepository dbOwners,RestaurantRepository restaurantRepository) {
        this.dbOwners = dbOwners;
        this.restaurantRepository = restaurantRepository;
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


    public Collection<Restaurant> GetAllRestaurants() {
        return restaurantRepository.GetAllRestaurants();
    }

    public Restaurant GetRestaurant(RestaurantId id) {
        return restaurantRepository.GetRestaurant(id);
    }
}
