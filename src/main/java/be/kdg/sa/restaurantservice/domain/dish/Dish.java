package be.kdg.sa.restaurantservice.domain.dish;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.jmolecules.ddd.annotation.Entity;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Dish {

    @Id
    private DishId id;

    private String name;

    private String description;

    private double price;

    private Integer preparationTime;

    @Enumerated(EnumType.STRING)
    private Category category;
    @Enumerated(EnumType.STRING)
    private Tag tag;

    private Boolean availability = true;

    private LocalDateTime publishedTime;

    public Dish() {
    }

    public Dish(DishId id, String name, String description, double price, Integer preparationTime, Category category, Tag tag, Boolean availability, LocalDateTime publishedTime) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.preparationTime = preparationTime;
        this.category = category;
        this.tag = tag;
        this.availability = availability;
        this.publishedTime = publishedTime;
    }
}
