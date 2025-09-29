package be.kdg.sa.restaurantservice.domain.dish;

import org.jmolecules.ddd.annotation.ValueObject;
import org.springframework.util.Assert;

import java.util.UUID;

@ValueObject
public record DishId(UUID id) {
    public DishId {
        Assert.notNull(id, "value must not be null");
    }
}
