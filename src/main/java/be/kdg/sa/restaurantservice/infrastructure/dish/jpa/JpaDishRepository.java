package be.kdg.sa.restaurantservice.infrastructure.dish.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaDishRepository extends JpaRepository<JpaDishEntity, UUID> {
}
