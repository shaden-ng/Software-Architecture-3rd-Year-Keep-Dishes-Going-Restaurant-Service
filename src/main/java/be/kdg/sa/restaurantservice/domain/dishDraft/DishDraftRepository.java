package be.kdg.sa.restaurantservice.domain.dishDraft;

import org.jmolecules.ddd.annotation.Repository;

import java.util.Optional;

@Repository
public interface DishDraftRepository {
    Optional<DishDraft> GetDishDraft(DishDraftId id);

    DishDraft AddDishDraft(DishDraft dishDraft);
}
