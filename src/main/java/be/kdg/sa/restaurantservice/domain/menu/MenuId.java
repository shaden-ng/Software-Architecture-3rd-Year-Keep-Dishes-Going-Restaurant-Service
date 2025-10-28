package be.kdg.sa.restaurantservice.domain.menu;

import org.jmolecules.ddd.annotation.ValueObject;
import org.springframework.util.Assert;

import java.util.UUID;


@ValueObject
public record MenuId(UUID id) {
    public MenuId {
        Assert.notNull(id, "MenuId must not be null");
    }
}

