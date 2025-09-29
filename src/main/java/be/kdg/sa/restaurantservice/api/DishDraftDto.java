package be.kdg.sa.restaurantservice.api;

import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;

import java.time.LocalDateTime;

public class DishDraftDto {
    public DishDraftId id;
    public String name;
    public String description;
    public double price;
    public Integer preparationTime;
    public Category category;
    public Tag tag;
    public String status;
    public LocalDateTime madeTime;
    public LocalDateTime lastUpdated;

    public static DishDraftDto fromDomain(be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft draft) {
        DishDraftDto dto = new DishDraftDto();
        dto.id = draft.getId();
        dto.name = draft.getName();
        dto.description = draft.getDescription();
        dto.price = draft.getPrice();
        dto.preparationTime = draft.getPreparationTime();
        dto.category = draft.getCategory();
        dto.tag = draft.getTag();
        dto.status = draft.getStatus();
        dto.madeTime = draft.getMadeTime();
        dto.lastUpdated = draft.getLastUpdated();
        return dto;
    }
}
