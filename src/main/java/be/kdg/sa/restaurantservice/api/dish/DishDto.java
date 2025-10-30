package be.kdg.sa.restaurantservice.api.dish;

import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.domain.tag.Tag;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public record DishDto(
        // UUID restaurantId,
        String name,
        String description,
        BigDecimal price,
        int preparationTime,
        String category,
        List<String> tags,
        String availability,
        LocalDateTime publishedTime
) {
    public static DishDto fromDomain(final Dish dish) {
        return new DishDto(
                // dish.getRestaurantId().id(),
                dish.getName(),
                dish.getDescription(),
                dish.getPrice(),
                dish.getPreparationTime(),
                dish.getCategory().name(),
                dish.getTags().stream()
                        .map(Tag::getName)
                        .collect(Collectors.toList()),
                dish.getAvailability().name(),
                dish.getPublishedTime()
        );
    }
}
