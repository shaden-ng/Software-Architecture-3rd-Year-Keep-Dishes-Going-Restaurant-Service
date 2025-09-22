package be.kdg.sa.restaurantservice.Repositories;

import be.kdg.sa.restaurantservice.domain.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {}
