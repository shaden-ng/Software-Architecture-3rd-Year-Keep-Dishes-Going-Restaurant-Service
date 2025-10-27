package be.kdg.sa.restaurantservice.infrastructure.dishDraft;

import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftRepository;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import be.kdg.sa.restaurantservice.infrastructure.dishDraft.jpa.JpaDishDraftEntity;
import be.kdg.sa.restaurantservice.infrastructure.dishDraft.jpa.JpaDishDraftRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class DbDishDraftRepository implements DishDraftRepository {

        private final JpaDishDraftRepository jpaDishDraftRepository;

        public DbDishDraftRepository(JpaDishDraftRepository jpaDishDraftRepository) {
            this.jpaDishDraftRepository = jpaDishDraftRepository;
        }

    @Override
    public Optional<DishDraft> getDishDraft(DishDraftId dishDraftId) {
        return this.jpaDishDraftRepository.findById(dishDraftId.id())
                .map(JpaDishDraftEntity::toDomain);
    }

        @Override
        public DishDraft addDishDraft(DishDraft dishDraft) {

            JpaDishDraftEntity jpaDishDraftEntity = JpaDishDraftEntity.fromDomain(dishDraft);

            this.jpaDishDraftRepository.save(jpaDishDraftEntity);

            return dishDraft;
        }

    @Override
    public List<DishDraft> findAllScheduledBefore(LocalDateTime time) {
        return jpaDishDraftRepository.findByScheduledPublishTimeBefore(time)
                .stream()
                .map(JpaDishDraftEntity::toDomain)
                .toList();
    }
}


