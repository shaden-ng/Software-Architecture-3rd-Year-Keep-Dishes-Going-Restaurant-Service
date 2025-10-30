package be.kdg.sa.restaurantservice.api.dish;

import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.tag.Tag;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;

import java.math.BigDecimal;
import java.util.List;

public record DishDraftDto(
        String name,
        String description,
        BigDecimal price,
        Integer preparationTime,
        Category category,
        List<TagDto> tags
) {

    public static DishDraftDto fromDomain(DishDraft dishDraft) {
        return new DishDraftDto(
                dishDraft.getName(),
                dishDraft.getDescription(),
                dishDraft.getPrice(),
                dishDraft.getPreparationTime(),
                dishDraft.getCategory(),
                dishDraft.getTags().stream().map(TagDto::fromDomain).toList()
        );
    }
}
