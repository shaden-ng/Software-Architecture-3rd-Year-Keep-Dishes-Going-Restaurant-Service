package be.kdg.sa.restaurantservice.infrastructure;

import be.kdg.sa.restaurantservice.domain.*;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryOwnerRepository implements OwnerRepository {
    private final Map<OwnerId, Owner> owners = new HashMap<>();

    @Override
    public Owner AddOwner(Owner owner) {
        owners.put(owner.getId(), owner);
        return owner;
    }

    @Override
    public Collection<Owner> GetAllOwners() {
        return owners.values();
    }

    @Override
    public Owner GetOwner(OwnerId id) {
        return owners.get(id);
    }

}
