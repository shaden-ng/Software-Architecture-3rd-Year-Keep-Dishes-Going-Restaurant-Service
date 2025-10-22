package be.kdg.sa.restaurantservice.domain.order;

import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
public record OrderedDishDto(
        String dishId,
        int quantity
) {
    @Override
    public String toString() {
        return "OrderedDishDto{" +
                "dishId='" + dishId + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
