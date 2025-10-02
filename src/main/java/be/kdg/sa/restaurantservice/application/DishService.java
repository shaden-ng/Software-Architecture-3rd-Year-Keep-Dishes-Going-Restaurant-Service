package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.NotFoundException;
import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.domain.dish.DishDraftRepository;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class DishService {
    private final DishRepository dishRepository;
    private final DishDraftRepository dishDraftRepository;

    public DishService(DishRepository dishRepository, DishDraftRepository dishDraftRepository) {
        this.dishRepository = dishRepository;
        this.dishDraftRepository = dishDraftRepository;
    }

    public DishDraft addDishDraft(String name, String description, double price,
                                  Integer preparationTime,
                                  Category category, Tag tag) {
        DishDraftId id = new DishDraftId(UUID.randomUUID());
        DishDraft draft = new DishDraft(id, name, description, price, preparationTime, category, tag, LocalDateTime.now(), LocalDateTime.now());
        return dishDraftRepository.AddDishDraft(draft);
    }


    public Dish publishDraft(DishDraftId draftId) {
        DishDraft draft = dishDraftRepository.GetDishDraft(draftId)
                .orElseThrow(() -> new NotFoundException("Draft Not Found with id: " + draftId));
        DishId id = new DishId(UUID.randomUUID());
        Dish dish = new Dish(id, draft.getName(), draft.getDescription(), draft.getPrice(), draft.getPreparationTime(), draft.getCategory(), draft.getTag(), DishAvailability.AVAILABLE, LocalDateTime.now());

        // update draft
        draft.setLastUpdated(LocalDateTime.now());
        dishDraftRepository.AddDishDraft(draft);

        return dishRepository.AddDish(dish);
    }
}
