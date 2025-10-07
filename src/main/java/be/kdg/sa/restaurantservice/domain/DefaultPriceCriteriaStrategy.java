package be.kdg.sa.restaurantservice.domain;

import org.springframework.stereotype.Component;

@Component
public class DefaultPriceCriteriaStrategy implements IPriceCriteriaStrategy {
    @Override
    public String calculatePriceCategory(double averageMenuPrice) {
        if (averageMenuPrice < 10) {
            return "€ (goedkoop)";
        } else if (averageMenuPrice <= 30) {
            return "€€ (normaal)";
        } else if (averageMenuPrice <= 60) {
            return "€€€ (duur)";
        } else {
            return "€€€€ (premium)";
        }
    }
}
