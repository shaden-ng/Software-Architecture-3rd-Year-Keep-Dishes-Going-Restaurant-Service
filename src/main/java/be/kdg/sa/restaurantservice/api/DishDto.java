package be.kdg.sa.restaurantservice.api;

import be.kdg.sa.restaurantservice.domain.dish.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record DishDto(
        UUID id,
        String name,
        String description,
        BigDecimal price,
        int preparationTime,
        Category category,
        Tag tag,
        DishAvailability availability,
        LocalDateTime publishedTime
) {
    public static DishDto fromDomain(Dish dish) {
        return new DishDto(
                dish.getId().id(),
                dish.getName(),
                dish.getDescription(),
                dish.getPrice(),
                dish.getPreparationTime(),
                dish.getCategory(),
                dish.getTag(),
                dish.getAvailability(),
                dish.getPublishedTime()
        );
    }

//    public Dish toDomain() {
//        return new Dish(
//                new DishId(id != null ? id : UUID.randomUUID()),
//                name,
//                description,
//                price,
//                preparationTime,
//                category,
//                tag,
//                availability != null ? availability : DishAvailability.AVAILABLE,
//                publishedTime != null ? publishedTime : LocalDateTime.now()
//        );
//    }
}
