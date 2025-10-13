package be.kdg.sa.restaurantservice.infrastructure.owner.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaOwnerRepository extends JpaRepository<JpaOwnerEntity, UUID> {
    boolean existsByEmailIgnoreCase(String email);
}
