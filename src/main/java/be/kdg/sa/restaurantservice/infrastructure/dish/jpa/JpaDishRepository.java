package be.kdg.sa.restaurantservice.infrastructure.dish.jpa;

import be.kdg.sa.restaurantservice.domain.dish.Dish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface JpaDishRepository extends JpaRepository<JpaDishEntity, UUID> {
    List<JpaDishEntity> getAllByRestaurantId(UUID restaurantId);

    Dish getByRestaurantIdAndName(UUID restaurantId, String name);

    Optional<Dish> findByRestaurantIdAndName(UUID restaurantId, String name);
}
