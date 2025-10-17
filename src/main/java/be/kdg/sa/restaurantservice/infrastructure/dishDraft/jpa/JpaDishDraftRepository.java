package be.kdg.sa.restaurantservice.infrastructure.dishDraft.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface JpaDishDraftRepository extends JpaRepository<JpaDishDraftEntity, UUID> {
    List<JpaDishDraftEntity> findByScheduledPublishTimeBefore(LocalDateTime time);
}
