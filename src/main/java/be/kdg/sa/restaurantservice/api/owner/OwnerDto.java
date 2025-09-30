package be.kdg.sa.restaurantservice.api.owner;

import be.kdg.sa.restaurantservice.domain.owner.Owner;

import java.util.UUID;

public record OwnerDto(UUID id, String name, String email) {
    public static OwnerDto fromDomain(Owner owner) {
        return new OwnerDto(owner.getId().id(), owner.getName(), owner.getEmail());
    }
}
