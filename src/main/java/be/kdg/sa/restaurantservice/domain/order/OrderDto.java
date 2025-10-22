package be.kdg.sa.restaurantservice.domain.order;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public record OrderDto(
        UUID restaurantId, //UUID restaurantId;
        String currency,
        BigDecimal amount,
        List<OrderedDishDto> items
) {

    //TODO delete this
    @Override
    public String toString() {
        return "Order{" +
                "restaurantId=" + restaurantId +
                ", currency='" + currency + '\'' +
                ", amount=" + amount +
                ", items=" + items +
                '}';
    }
}
