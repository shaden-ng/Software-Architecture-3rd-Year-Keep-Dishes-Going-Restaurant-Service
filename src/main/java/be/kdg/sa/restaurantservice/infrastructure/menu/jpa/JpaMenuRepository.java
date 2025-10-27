package be.kdg.sa.restaurantservice.infrastructure.menu.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface JpaMenuRepository extends JpaRepository<JpaMenuEntity, UUID> {
    List<JpaMenuEntity> findByRestaurantIdAndActiveTrue(UUID restaurantId);
}

