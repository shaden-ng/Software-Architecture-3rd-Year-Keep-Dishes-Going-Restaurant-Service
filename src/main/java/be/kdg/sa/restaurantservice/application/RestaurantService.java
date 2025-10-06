package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.DefaultPriceCriteriaStrategy;
import be.kdg.sa.restaurantservice.domain.NotFoundException;
import be.kdg.sa.restaurantservice.domain.PriceCriteriaContext;
import be.kdg.sa.restaurantservice.domain.dish.Dish;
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
//    private final DishService dishService;
    private final RestaurantRepository dbRestaurantRepository;
    private final PriceCategoryService priceCategoryService;

    public RestaurantService(OwnerService dbOwners/*, DishService dishService*/, RestaurantRepository dbRestaurantRepository, PriceCategoryService priceCategoryService) {
        this.dbOwners = dbOwners;
        this.dbRestaurantRepository = dbRestaurantRepository;
//        this.dishService = dishService;
        this.priceCategoryService = priceCategoryService;
    }

    public Restaurant addRestaurant(UUID ownerId, String name, String street, String number, String postcode, String city, String country, String contactEmail, Map<String, String> openingHours, String logo, RestaurantType type) {
        RestaurantId id = new RestaurantId(UUID.randomUUID());
        final OwnerId ownerid = new OwnerId(ownerId);
        final Owner owner = dbOwners.getOwner(ownerid);

        Restaurant restaurant = new Restaurant(id, name, street, number, postcode, city, country, contactEmail, openingHours, logo, true, false, owner, type, "unknown");
        dbRestaurantRepository.addRestaurant(restaurant);

        //delay assigning a "€" and save again
        PriceCriteriaContext priceCriteriaContext = new PriceCriteriaContext(new DefaultPriceCriteriaStrategy());
        restaurant = priceCategoryService.updatePriceCategory(restaurant.getId(), priceCriteriaContext);
//        restaurant = updatePriceCategory(restaurant.getId(), priceCriteriaContext);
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

//    public Restaurant updatePriceCategory(final RestaurantId restaurantId, PriceCriteriaContext priceCriteriaContext) {
//        Restaurant restaurant = dbRestaurantRepository.getRestaurant(restaurantId)
//                .orElseThrow(() -> new NotFoundException("Restaurant Not Found with id: " + restaurantId));
//
//        List<Dish> dishes = dishService.getDishesByRestaurantId(restaurantId);
//
//        double averagePrice = dishes.stream()
//                .mapToDouble(Dish::getPrice)
//                .average()
//                .orElse(0.0);
//
//        restaurant.calculatePriceCategory(priceCriteriaContext, averagePrice);
//        dbRestaurantRepository.save(restaurant);
//        return restaurant;
//    }
}