package be.kdg.sa.restaurantservice.domain.restaurant.priceCategory;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DefaultPriceCriteriaStrategy implements IPriceCriteriaStrategy {
    @Override
    public String calculatePriceCategory(BigDecimal averageMenuPrice) {
        if (averageMenuPrice.compareTo(BigDecimal.valueOf(10)) < 0) {
            return "€ (goedkoop)";
        } else if (averageMenuPrice.compareTo(BigDecimal.valueOf(30)) <= 0) {
            return "€€ (normaal)";
        } else if (averageMenuPrice.compareTo(BigDecimal.valueOf(60)) <= 0) {
            return "€€€ (duur)";
        } else {
            return "€€€€ (premium)";
        }
    }
}
