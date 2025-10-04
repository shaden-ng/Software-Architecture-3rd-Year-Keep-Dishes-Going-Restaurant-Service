package be.kdg.sa.restaurantservice.domain.dish;

import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.jmolecules.ddd.annotation.Entity;

import java.time.LocalDateTime;
import java.util.UUID;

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

    @ManyToOne(optional = false)
    @Setter
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

    public UUID getRestaurantId() {
        return restaurant.getId().id();
    }
}
