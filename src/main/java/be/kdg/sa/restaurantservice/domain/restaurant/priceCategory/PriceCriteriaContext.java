package be.kdg.sa.restaurantservice.domain.restaurant.priceCategory;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class PriceCriteriaContext {
    private final DefaultPriceCriteriaStrategy strategy;

    public PriceCriteriaContext(DefaultPriceCriteriaStrategy strategy) {
        this.strategy = strategy;
    }

    public String calculatePriceCategory(BigDecimal averageMenuPrice) {
        return strategy.calculatePriceCategory(averageMenuPrice);
    }
}
