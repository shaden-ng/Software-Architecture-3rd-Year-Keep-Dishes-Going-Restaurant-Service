package be.kdg.sa.restaurantservice.api.dish;

import be.kdg.sa.restaurantservice.domain.dish.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record DishDto(
//        UUID restaurantId,
        String name,
        String description,
        BigDecimal price,
        int preparationTime,
        String category,
        String tag,
        String availability,
        LocalDateTime publishedTime
) {
    public static DishDto fromDomain(final Dish dish) {
        return new DishDto(
//                dish.getRestaurantId().id(),
                dish.getName(),
                dish.getDescription(),
                dish.getPrice(),
                dish.getPreparationTime(),
                dish.getCategory().name(),
                dish.getTag().name(),
                dish.getAvailability().name(),
                dish.getPublishedTime()
        );
    }
}
