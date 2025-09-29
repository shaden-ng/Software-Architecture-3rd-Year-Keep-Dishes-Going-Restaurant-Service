package be.kdg.sa.restaurantservice.infrastructure.dish.jpa;

import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dish.DishId;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "dishes")
public class JpaDishEntity {
    @Id
    private UUID id;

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

    protected JpaDishEntity() {}

    public JpaDishEntity(UUID id, String name, String description, double price, Integer preparationTime, Category category, Tag tag, Boolean availability, LocalDateTime publishedTime) {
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

    public static JpaDishEntity fromDomain(Dish dish) {
        return new JpaDishEntity(dish.getId().id(), dish.getName(), dish.getDescription(), dish.getPrice(), dish.getPreparationTime(), dish.getCategory(), dish.getTag(), dish.getAvailability(),dish.getPublishedTime());
    }
    public Dish toDomain() {
        return new Dish(new DishId(id), name, description, price, preparationTime, category, tag, availability, publishedTime);
    }


}