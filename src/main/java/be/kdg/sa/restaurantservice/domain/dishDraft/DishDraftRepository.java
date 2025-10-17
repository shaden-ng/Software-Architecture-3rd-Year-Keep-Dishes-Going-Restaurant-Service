package be.kdg.sa.restaurantservice.domain.dishDraft;

import org.jmolecules.ddd.annotation.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface DishDraftRepository {
    Optional<DishDraft> GetDishDraft(DishDraftId id);

    DishDraft AddDishDraft(DishDraft dishDraft);
    List<DishDraft> findAllScheduledBefore(LocalDateTime dateTime);
}
