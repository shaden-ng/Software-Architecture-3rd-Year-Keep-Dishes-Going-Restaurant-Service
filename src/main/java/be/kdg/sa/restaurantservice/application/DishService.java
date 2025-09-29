package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.domain.dish.DishDraftRepository;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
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
        DishDraft draft = new DishDraft();
        draft.setId(id);
        draft.setName(name);
        draft.setDescription(description);
        draft.setPrice(price);
        draft.setPreparationTime(preparationTime);
        draft.setCategory(category);
        draft.setTag(tag);
        draft.setStatus("CONCEPT");
        draft.setMadeTime(LocalDateTime.now());

        return dishDraftRepository.AddDishDraft(draft);
    }


    public Dish publishDraft(DishDraftId draftId) {
        DishDraft draft = dishDraftRepository.GetDishDraft(draftId)
                .orElseThrow(() -> new IllegalArgumentException("Draft not found with id " + draftId));
        DishId id = new DishId(UUID.randomUUID());
        Dish dish = new Dish();
        dish.setId(id);
        dish.setName(draft.getName());
        dish.setDescription(draft.getDescription());
        dish.setPrice(draft.getPrice());
        dish.setPreparationTime(draft.getPreparationTime());
        dish.setCategory(draft.getCategory());
        dish.setTag(draft.getTag());
        dish.setAvailability(true);
        dish.setPublishedTime(LocalDateTime.now());

        // update draft
        draft.setStatus("GEPUBLICERD");
        draft.setLastUpdated(LocalDateTime.now());
        dishDraftRepository.AddDishDraft(draft);

        return dishRepository.AddDish(dish);
    }
}
