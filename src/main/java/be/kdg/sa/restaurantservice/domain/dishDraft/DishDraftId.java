package be.kdg.sa.restaurantservice.domain.dishDraft;

import org.jmolecules.ddd.annotation.ValueObject;
import org.springframework.util.Assert;

import java.util.UUID;

@ValueObject
public record DishDraftId(UUID id) {
    public DishDraftId {
        Assert.notNull(id, "value must not be null");
    }
}
