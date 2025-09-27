package be.kdg.sa.restaurantservice.domain;

import java.util.Collection;
import java.util.Optional;

public interface OwnerRepository {
    void save(Owner owner);

    Collection<Owner> getAllOwners();

    Owner getOwner(OwnerId id);
}
