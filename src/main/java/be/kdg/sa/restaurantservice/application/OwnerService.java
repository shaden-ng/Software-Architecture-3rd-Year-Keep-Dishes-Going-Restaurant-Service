package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OwnerService {
    private final OwnerRepository dbOwners;


    public OwnerService(final OwnerRepository dbOwners) {
        this.dbOwners = dbOwners;
    }

    public Owner create(String name, String email) {
        OwnerId ownerId = new OwnerId(UUID.randomUUID());
        Owner owner = new Owner(ownerId, name, email);
        dbOwners.save(owner);
        return owner;
    }

}
