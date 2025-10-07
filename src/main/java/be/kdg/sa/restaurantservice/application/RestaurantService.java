package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.NotFoundException;
import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantRepository;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional
public class RestaurantService {
    private final OwnerService dbOwners;
    private final RestaurantRepository dbRestaurantRepository;


    public RestaurantService(OwnerService dbOwners, RestaurantRepository dbRestaurantRepository) {
        this.dbOwners = dbOwners;
        this.dbRestaurantRepository = dbRestaurantRepository;
    }

    public Restaurant addRestaurant(UUID ownerId, String name, String street, String number, String postcode, String city, String country, String contactEmail, Map<String, String> openingHours, String logo, RestaurantType type, List<Dish> dishes, List<DishDraft> drafts) {
        RestaurantId id = new RestaurantId(UUID.randomUUID());
        final OwnerId ownerid = new OwnerId(ownerId);
        final Owner owner = dbOwners.getOwner(ownerid);

        Restaurant restaurant = new Restaurant(
                id,
                name,
                street,
                number,
                postcode,
                city,
                country,
                contactEmail,
                openingHours,
                logo,
                true,
                false,
                owner,
                dishes != null ? dishes : new ArrayList<>(),
                drafts != null ? drafts : new ArrayList<>(),
                type

        );
        dbRestaurantRepository.addRestaurant(restaurant);
        return restaurant;
    }



    public Collection<Restaurant> getAllRestaurantsWithOpeningHours() {
        return dbRestaurantRepository.getAllRestaurantsWithOpeningHours();
    }

    public Optional<Restaurant> getRestaurant(final RestaurantId id) {
        return dbRestaurantRepository.getRestaurant(id);
    }

    public Restaurant updateOpenStatusNow(final RestaurantId restaurantId, boolean status) {
        Restaurant oldRestaurant = dbRestaurantRepository.getRestaurant(restaurantId)
                .orElseThrow(() -> new NotFoundException("Restaurant Not Found with id:" + restaurantId));
        oldRestaurant.setStatus(status);
        return dbRestaurantRepository.save(oldRestaurant);
    }
}
