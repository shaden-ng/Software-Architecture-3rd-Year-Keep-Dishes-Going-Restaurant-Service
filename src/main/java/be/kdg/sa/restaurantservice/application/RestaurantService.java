package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.AlreadyExistsException;
import be.kdg.sa.restaurantservice.domain.NotFoundException;
import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import be.kdg.sa.restaurantservice.domain.restaurant.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalTime;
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

    public int getUnpublishedCount(RestaurantId restaurantId) {
        Restaurant restaurant = getRestaurant(restaurantId);

        int draftsCount = restaurant.getDrafts() != null ? restaurant.getDrafts().size() : 0;
        int dishesCount = restaurant.getDishes() != null ? restaurant.getDishes().size() : 0;

        return draftsCount - dishesCount;
    }

    public Restaurant addRestaurant(
            UUID id,
            String name,
            String street,
            String number,
            String postcode,
            String city,
            String country,
            String contactEmail,
            List<OpeningHour> openingHours,
            String logo,
            RestaurantType type
    ){
        final OwnerId ownerId = new OwnerId(id);

        if (dbRestaurantRepository.existsByOwnerId(ownerId)) {
            throw new AlreadyExistsException("Owner with id: " + id + " already owns a restaurant");
        }

        RestaurantId restaurantId = new RestaurantId(UUID.randomUUID());
        final Owner owner = dbOwners.getOwner(ownerId);

        Restaurant restaurant = new Restaurant(
                restaurantId,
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
                type
        );

        dbRestaurantRepository.addRestaurant(restaurant);
        return restaurant;
    }


    public Collection<Restaurant> getAllRestaurantsWithOpeningHours() {
        return dbRestaurantRepository.getAllRestaurantsWithOpeningHours();
    }

    public Restaurant getRestaurant(final RestaurantId id) {
        return dbRestaurantRepository.getRestaurant(id).orElseThrow(() -> new NotFoundException("Restaurant Not Found with id:" + id));
    }

    public Restaurant updateOpenStatusNow(final RestaurantId restaurantId, boolean status) {
        Restaurant oldRestaurant = getRestaurant(restaurantId);
        oldRestaurant.setStatus(status);
        return dbRestaurantRepository.save(oldRestaurant);
    }

    public Restaurant save(Restaurant restaurant) {
        return dbRestaurantRepository.save(restaurant);
    }
}
