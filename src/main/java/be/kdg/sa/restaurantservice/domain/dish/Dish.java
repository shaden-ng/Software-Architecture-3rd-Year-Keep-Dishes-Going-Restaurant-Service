package be.kdg.sa.restaurantservice.domain.dish;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.Entity;

import java.time.LocalDateTime;

@Entity
@Getter
@AllArgsConstructor
public class Dish {
    @Id
    private DishId id;
    private String name;
    private String description;
    private double price;
    private int preparationTime;
    @Enumerated(EnumType.STRING)
    private Category category;
    @Enumerated(EnumType.STRING)
    private Tag tag;
    private DishAvailability availability;
    private LocalDateTime publishedTime;
}
