package be.kdg.sa.restaurantservice.domain.tag;

import org.jmolecules.ddd.annotation.ValueObject;
import org.springframework.util.Assert;

import java.util.UUID;

@ValueObject
public record TagId(UUID id) {
    public TagId {
        Assert.notNull(id, "value must not be null");
    }
}
