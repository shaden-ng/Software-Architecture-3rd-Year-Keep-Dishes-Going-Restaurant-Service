package be.kdg.sa.restaurantservice.api;

import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;

import java.time.LocalDateTime;
import java.util.UUID;

public class DishDraftDto {
    public DishDraftId id;
    public String name;
    public String description;
    public double price;
    public Integer preparationTime;
    public Category category;
    public Tag tag;
    public LocalDateTime madeTime;
    public LocalDateTime lastUpdated;
    public UUID restaurantId;

    public static DishDraftDto fromDomain(be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft draft) {
        DishDraftDto dto = new DishDraftDto();
        dto.id = draft.getId();
        dto.name = draft.getName();
        dto.description = draft.getDescription();
        dto.price = draft.getPrice();
        dto.preparationTime = draft.getPreparationTime();
        dto.category = draft.getCategory();
        dto.tag = draft.getTag();
        dto.madeTime = draft.getMadeTime();
        dto.lastUpdated = draft.getLastUpdated();

        if (draft.getRestaurant() != null) {
            dto.restaurantId = draft.getRestaurant().getId().id();
        }

        return dto;
    }
}
