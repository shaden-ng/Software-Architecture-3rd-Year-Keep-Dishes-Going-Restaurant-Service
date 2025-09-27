package be.kdg.sa.restaurantservice.infrastructure.Owner;

import be.kdg.sa.restaurantservice.domain.*;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryOwnerRepository implements OwnerRepository {
    private final Map<OwnerId, Owner> owners = new HashMap<>();

    @Override
    public void save(Owner owner) {
        owners.put(owner.getId(), owner);
    }

    @Override
    public Collection<Owner> getAllOwners() {
        return owners.values();
    }

    @Override
    public Owner getOwner(OwnerId id) {
        return owners.get(id);
    }
}
