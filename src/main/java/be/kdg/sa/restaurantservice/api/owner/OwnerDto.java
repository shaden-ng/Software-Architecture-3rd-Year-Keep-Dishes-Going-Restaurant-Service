package be.kdg.sa.restaurantservice.api.owner;

import be.kdg.sa.restaurantservice.domain.owner.Owner;
import org.jmolecules.ddd.annotation.ValueObject;

import java.util.UUID;

@ValueObject
public record OwnerDto(UUID id, String name, String email) {
    public static OwnerDto fromDomain(Owner owner) {
        return new OwnerDto(owner.getId().id(), owner.getName(), owner.getEmail());
    }
}
