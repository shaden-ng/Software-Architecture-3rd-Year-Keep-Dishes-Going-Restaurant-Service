package be.kdg.sa.restaurantservice.infrastructure.dishDraft;

import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftRepository;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import be.kdg.sa.restaurantservice.infrastructure.dishDraft.jpa.JpaDishDraftEntity;
import be.kdg.sa.restaurantservice.infrastructure.dishDraft.jpa.JpaDishDraftRepository;
import be.kdg.sa.restaurantservice.infrastructure.tag.jpa.JpaTagEntity;
import be.kdg.sa.restaurantservice.infrastructure.tag.jpa.JpaTagRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public class DbDishDraftRepository implements DishDraftRepository {

    private final JpaDishDraftRepository jpaDishDraftRepository;

    public DbDishDraftRepository(JpaDishDraftRepository jpaDishDraftRepository) {
        this.jpaDishDraftRepository = jpaDishDraftRepository;
    }

    @Override
    public Optional<DishDraft> getDishDraft(DishDraftId dishDraftId) {
        return jpaDishDraftRepository.findById(dishDraftId.id())
                .map(JpaDishDraftEntity::toDomain);
    }

    @Override
    public DishDraft addDishDraft(DishDraft dishDraft) {
        JpaDishDraftEntity entity = JpaDishDraftEntity.fromDomain(dishDraft);
        jpaDishDraftRepository.save(entity);
        return dishDraft;
    }

    @Override
    public List<DishDraft> findAllScheduledBefore(LocalDateTime time) {
        return jpaDishDraftRepository.findByScheduledPublishTimeBefore(time).stream()
                .map(JpaDishDraftEntity::toDomain)
                .toList();
    }

}
