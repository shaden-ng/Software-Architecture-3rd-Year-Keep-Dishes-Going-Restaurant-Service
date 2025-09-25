package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.*;
import org.springframework.stereotype.Service;

@Service
public class OwnerService {
    private final OwnerRepository ownerRepository;
    private final RestaurantRepository restaurantRepository;


    public OwnerService(OwnerRepository ownerRepository, RestaurantRepository restaurantRepository) {
        this.ownerRepository = ownerRepository;
        this.restaurantRepository = restaurantRepository;
    }



}
