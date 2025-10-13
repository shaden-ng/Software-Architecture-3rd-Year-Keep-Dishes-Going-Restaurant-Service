package be.kdg.sa.restaurantservice.domain.restaurant.priceCategory;

import be.kdg.sa.restaurantservice.domain.dish.Dish;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class PriceCriteriaContext {
    private final DefaultPriceCriteriaStrategy strategy;

    public PriceCriteriaContext(DefaultPriceCriteriaStrategy strategy) {
        this.strategy = strategy;
    }

    public String calculatePriceCategory(List<Dish> dishes) {
        return strategy.calculatePriceCategory(dishes);
    }
}
