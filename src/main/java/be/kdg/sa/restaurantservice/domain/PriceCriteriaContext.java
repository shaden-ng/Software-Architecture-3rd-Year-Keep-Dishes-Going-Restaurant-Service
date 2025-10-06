package be.kdg.sa.restaurantservice.domain;

public class PriceCriteriaContext {
    private final DefaultPriceCriteriaStrategy strategy;

    public PriceCriteriaContext(DefaultPriceCriteriaStrategy strategy) {
        this.strategy = strategy;
    }

    public String calculatePriceCategory(double averageMenuPrice) {
        return strategy.calculatePriceCategory(averageMenuPrice);
    }
}
