package be.kdg.sa.restaurantservice.domain.dish;

import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.jmolecules.ddd.annotation.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@AllArgsConstructor
public class Dish {
    @Id
    private DishId id;
    private RestaurantId restaurantId;
    private String name;
    private String description;
    private BigDecimal price;
    private int preparationTime;
    @Enumerated(EnumType.STRING)
    private Category category;
    @Enumerated(EnumType.STRING)
    private Tag tag;
    @Setter
    private DishAvailability availability;
    private LocalDateTime publishedTime;
}
