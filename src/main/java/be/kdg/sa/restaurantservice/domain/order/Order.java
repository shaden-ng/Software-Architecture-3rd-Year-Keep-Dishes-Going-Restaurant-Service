package be.kdg.sa.restaurantservice.domain.order;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record Order(
        UUID restaurantId,
        String currency,
        BigDecimal amount,
        List<OrderedDish> orderedDishes
) {

    //TODO delete this
    @Override
    public String toString() {
        return "Order{" +
                "restaurantId=" + restaurantId +
                ", currency='" + currency + '\'' +
                ", amount=" + amount +
                ", items=" + orderedDishes +
                '}';
    }
}
