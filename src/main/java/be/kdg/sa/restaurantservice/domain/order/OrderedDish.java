package be.kdg.sa.restaurantservice.domain.order;

import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
public record OrderedDish(
        String dishName,
        int quantity
) {
    @Override
    public String toString() { // TODO DELETE
        return "OrderedDishDto{" +
                "dishId='" + dishName + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
