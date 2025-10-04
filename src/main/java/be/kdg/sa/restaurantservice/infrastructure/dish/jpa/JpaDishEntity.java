package be.kdg.sa.restaurantservice.infrastructure.dish.jpa;

import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.infrastructure.restaurant.jpa.JpaRestaurantEntity;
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

    @Enumerated(value = EnumType.STRING)
    private DishAvailability availability;

    private LocalDateTime publishedTime;
    @ManyToOne(optional = false)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private JpaRestaurantEntity restaurant;


    protected JpaDishEntity() {}

    public JpaDishEntity(UUID id, String name, String description, double price, Integer preparationTime,
                         Category category, Tag tag, DishAvailability availability, LocalDateTime publishedTime, JpaRestaurantEntity restaurant) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.preparationTime = preparationTime;
        this.category = category;
        this.tag = tag;
        this.availability = availability;
        this.publishedTime = publishedTime;
        this.restaurant= restaurant;
    }


    public static JpaDishEntity fromDomain(Dish dish) {
        return new JpaDishEntity(
                dish.getId().id(),
                dish.getName(),
                dish.getDescription(),
                dish.getPrice(),
                dish.getPreparationTime(),
                dish.getCategory(),
                dish.getTag(),
                dish.getAvailability(),
                dish.getPublishedTime(),
                JpaRestaurantEntity.fromDomain(dish.getRestaurant())
        );
    }


    public Dish toDomain() {
        return new Dish(
                new DishId(id),
                name,
                description,
                price,
                preparationTime,
                category,
                tag,
                availability,
                publishedTime,
                restaurant.toDomain()
        );
    }

}
