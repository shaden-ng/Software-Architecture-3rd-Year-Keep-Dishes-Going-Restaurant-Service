package be.kdg.sa.restaurantservice.domain;

import java.util.Collection;
import java.util.Optional;

public interface OwnerRepository {
    Owner AddOwner(Owner owner);

    Collection<Owner> GetAllOwners();

    Owner GetOwner(OwnerId id);
}

