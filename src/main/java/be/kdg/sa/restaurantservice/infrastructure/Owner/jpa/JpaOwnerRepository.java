package be.kdg.sa.restaurantservice.infrastructure.Owner.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaOwnerRepository extends JpaRepository<JpaOwnerEntity, UUID> {
}
