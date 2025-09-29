package be.kdg.sa.restaurantservice.infrastructure.dishDraft.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaDishDraftRepository extends JpaRepository<JpaDishDraftEntity, UUID> {
}
