package be.kdg.sa.restaurantservice.domain.dishDraft;

import org.jmolecules.ddd.annotation.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface DishDraftRepository {
    Optional<DishDraft> getDishDraft(DishDraftId id);

    DishDraft addDishDraft(DishDraft dishDraft);
    List<DishDraft> findAllScheduledBefore(LocalDateTime dateTime);
}
