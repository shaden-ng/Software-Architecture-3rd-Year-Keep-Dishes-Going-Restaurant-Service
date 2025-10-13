package be.kdg.sa.restaurantservice.domain.restaurant.priceCategory;

import be.kdg.sa.restaurantservice.domain.dish.Dish;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collection;
import java.util.List;

@Component
public class DefaultPriceCriteriaStrategy implements IPriceCriteriaStrategy {
    @Override
    public String calculatePriceCategory(Collection<Dish> dishes) {
//        double averagePrice = dishes.stream()
//                .mapToDouble(d -> d.getPrice().doubleValue())
//                .average()
//                .orElse(0.0d);

        BigDecimal total = BigDecimal.ZERO;
        for (Dish dish : dishes) {
            total = total.add(dish.getPrice());
        }

        BigDecimal averagePrice = dishes.isEmpty()
                ? BigDecimal.ZERO
                : total.divide(BigDecimal.valueOf(dishes.size()), 2, RoundingMode.HALF_UP);

        if (averagePrice.compareTo(BigDecimal.valueOf(10)) < 0) {
            return "€ (goedkoop)";
        } else if (averagePrice.compareTo(BigDecimal.valueOf(30)) <= 0) {
            return "€€ (normaal)";
        } else if (averagePrice.compareTo(BigDecimal.valueOf(60)) <= 0) {
            return "€€€ (duur)";
        } else {
            return "€€€€ (premium)";
        }
    }
}
