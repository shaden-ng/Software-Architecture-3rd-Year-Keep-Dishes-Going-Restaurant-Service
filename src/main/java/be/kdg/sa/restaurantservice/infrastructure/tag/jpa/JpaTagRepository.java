package be.kdg.sa.restaurantservice.infrastructure.tag.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface JpaTagRepository extends JpaRepository<JpaTagEntity, UUID> {
    Optional<JpaTagEntity> findByName(String name);
}

