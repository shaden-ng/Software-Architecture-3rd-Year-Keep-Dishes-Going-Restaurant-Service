package be.kdg.sa.restaurantservice.domain.restaurant.priceCategory;

import java.math.BigDecimal;

public interface IPriceCriteriaStrategy {
    String calculatePriceCategory(BigDecimal averageMenuPrice);
}
