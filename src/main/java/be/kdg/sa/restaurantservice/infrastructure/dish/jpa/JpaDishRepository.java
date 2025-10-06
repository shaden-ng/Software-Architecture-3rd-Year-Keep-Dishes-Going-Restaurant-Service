package be.kdg.sa.restaurantservice.infrastructure.dish.jpa;

import be.kdg.sa.restaurantservice.domain.dish.Dish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface JpaDishRepository extends JpaRepository<JpaDishEntity, UUID> {
    List<Dish> getAllByRestaurant_Id(UUID restaurantId);
}
