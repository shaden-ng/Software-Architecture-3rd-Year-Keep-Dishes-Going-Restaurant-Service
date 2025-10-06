package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.NotFoundException;
import be.kdg.sa.restaurantservice.domain.PriceCriteriaContext;
import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PriceCategoryService {
    //TODO ask if allowed
    private final DishService dishService;
    private final RestaurantRepository restaurantRepository;

    public PriceCategoryService(DishService dishService, RestaurantRepository restaurantRepository) {
        this.dishService = dishService;
        this.restaurantRepository = restaurantRepository;
    }

    public Restaurant updatePriceCategory(RestaurantId restaurantId, PriceCriteriaContext context) {
        Restaurant restaurant = restaurantRepository.getRestaurant(restaurantId)
                .orElseThrow(() -> new NotFoundException("Restaurant not found with id: " + restaurantId));

        List<Dish> dishes = dishService.getDishesByRestaurantId(restaurantId);
        double averagePrice = dishes.stream()
                .mapToDouble(Dish::getPrice)
                .average()
                .orElse(0.0);

        restaurant.calculatePriceCategory(context, averagePrice);
        restaurantRepository.save(restaurant);

        return restaurant;
    }
}
