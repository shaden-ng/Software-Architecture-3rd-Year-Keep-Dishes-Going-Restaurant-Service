package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import be.kdg.sa.restaurantservice.domain.owner.OwnerRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.UUID;

@Service
public class OwnerService {
    private final OwnerRepository dbOwners;

    public OwnerService(@Qualifier("dbOwnerRepository") final OwnerRepository dbOwners) {
        this.dbOwners = dbOwners;
    }

    public Owner create(String name, String email) {
        OwnerId ownerId = new OwnerId(UUID.randomUUID());
        Owner owner = new Owner(ownerId, name, email);
        dbOwners.save(owner);
        return owner;
    }

    public Collection<Owner> getAllOwners() {
        return dbOwners.getAllOwners();
    }

    public Owner getOwner(OwnerId ownerId) {
        return dbOwners.getOwner(ownerId);
    }
}
