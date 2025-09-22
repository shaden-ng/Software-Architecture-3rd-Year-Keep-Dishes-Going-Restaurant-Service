package be.kdg.sa.restaurantservice.Services;

import be.kdg.sa.restaurantservice.Repositories.OwnerRepository;
import be.kdg.sa.restaurantservice.Repositories.RestaurantRepository;
import be.kdg.sa.restaurantservice.domain.Owner;
import be.kdg.sa.restaurantservice.domain.Restaurant;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RestaurantService {

    private final OwnerRepository ownerRepo;
    private final RestaurantRepository restaurantRepo;

    public RestaurantService(OwnerRepository ownerRepo, RestaurantRepository restaurantRepo) {
        this.ownerRepo = ownerRepo;
        this.restaurantRepo = restaurantRepo;
    }

    public Restaurant assignRestaurantToOwner(Long ownerId, Restaurant restaurant) {
        Owner owner = ownerRepo.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Owner not found"));

        if (owner.getRestaurant() != null) {
            throw new IllegalStateException("Owner already has a restaurant!");
        }

        owner.setRestaurant(restaurant);
        return restaurantRepo.save(restaurant);
    }
}
