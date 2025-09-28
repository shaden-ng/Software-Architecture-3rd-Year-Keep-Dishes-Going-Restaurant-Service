package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import be.kdg.sa.restaurantservice.domain.owner.OwnerRepository;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OwnerService {
    private final OwnerRepository dbOwners;
    private final RestaurantRepository restaurantRepository;


    public OwnerService(@Qualifier("dbOwnerRepository") final OwnerRepository dbOwners, RestaurantRepository restaurantRepository) {
        this.dbOwners = dbOwners;
        this.restaurantRepository = restaurantRepository;
    }

    public Owner create(String name, String email) {
        OwnerId ownerId = new OwnerId(UUID.randomUUID());
        Owner owner = new Owner(ownerId, name, email);
        dbOwners.save(owner);
        return owner;
    }

}
