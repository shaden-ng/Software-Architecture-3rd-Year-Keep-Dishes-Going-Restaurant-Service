package be.kdg.sa.restaurantservice.api;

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
//    public DishDraft toDomain() {
//        return new DishDraft(
//                new DishDraftId(UUID.randomUUID()),
//                new RestaurantId()
//                name,
//                description,
//                price,
//                preparationTime,
//                category,
//                tag,
//                LocalDateTime.now(),
//                LocalDateTime.now()
//        );
//    }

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
