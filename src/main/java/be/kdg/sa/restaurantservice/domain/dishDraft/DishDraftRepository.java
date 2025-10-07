package be.kdg.sa.restaurantservice.domain.dishDraft;

import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import org.jmolecules.ddd.annotation.Repository;

import java.util.Optional;

@Repository
public interface DishDraftRepository {
    Optional<DishDraft> GetDishDraft(DishDraftId id);

    DishDraft AddDishDraft(DishDraft dishDraft);
}
