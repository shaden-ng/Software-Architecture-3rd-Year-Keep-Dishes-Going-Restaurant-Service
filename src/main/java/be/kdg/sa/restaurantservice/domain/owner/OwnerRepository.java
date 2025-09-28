package be.kdg.sa.restaurantservice.domain.owner;

import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface OwnerRepository {
    void save(Owner owner);

    Collection<Owner> getAllOwners();

    Owner getOwner(OwnerId id);
}
