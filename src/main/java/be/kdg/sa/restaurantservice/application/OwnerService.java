package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OwnerService {
    private final OwnerRepository inMemoryOwners;
    private final OwnerRepository dbOwners;
    private final RestaurantRepository restaurantRepository;


    public OwnerService(@Qualifier("inMemoryOwnerRepository") final OwnerRepository inMemoryOwners,@Qualifier("dbOwnerRepository") final OwnerRepository dbOwners, RestaurantRepository restaurantRepository) {
        this.inMemoryOwners = inMemoryOwners;
        this.dbOwners = dbOwners;
        this.restaurantRepository = restaurantRepository;
    }

    public Owner create(String name, String email) {
        OwnerId ownerId = new OwnerId(UUID.randomUUID());
        Owner owner = new Owner(ownerId, name, email);
        inMemoryOwners.save(owner);
        dbOwners.save(owner);
        return owner;
    }

}
