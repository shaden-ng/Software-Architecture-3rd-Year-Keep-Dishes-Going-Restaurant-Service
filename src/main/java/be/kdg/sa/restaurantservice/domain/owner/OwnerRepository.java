package be.kdg.sa.restaurantservice.domain.owner;

import java.util.Collection;

public interface OwnerRepository {
    void save(Owner owner);

    Collection<Owner> getAllOwners();

    Owner getOwner(OwnerId id);
}
