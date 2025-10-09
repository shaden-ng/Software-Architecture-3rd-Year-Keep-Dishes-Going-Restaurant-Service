package be.kdg.sa.restaurantservice.api.dish;

import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;

import java.math.BigDecimal;

public record DishDraftDto(
        String name,
        String description,
        BigDecimal price,
        Integer preparationTime,
        Category category,
        Tag tag
) {

    public static DishDraftDto fromDomain(DishDraft dishDraft) {
        return new DishDraftDto(
                dishDraft.getName(),
                dishDraft.getDescription(),
                dishDraft.getPrice(),
                dishDraft.getPreparationTime(),
                dishDraft.getCategory(),
                dishDraft.getTag()
        );
    }
}
