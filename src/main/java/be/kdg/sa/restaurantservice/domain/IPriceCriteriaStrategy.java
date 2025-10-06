package be.kdg.sa.restaurantservice.domain;

public interface IPriceCriteriaStrategy {
    String calculatePriceCategory(double averageMenuPrice);
}
