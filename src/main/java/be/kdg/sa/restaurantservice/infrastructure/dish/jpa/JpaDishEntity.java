package be.kdg.sa.restaurantservice.infrastructure.dish.jpa;

import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.infrastructure.tag.jpa.JpaTagEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "dishes")
public class  JpaDishEntity {
    @Id
    private UUID id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer preparationTime;

    @Enumerated(EnumType.STRING)
    private Category category;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "dish_tags",
            joinColumns = @JoinColumn(name = "dish_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private List<JpaTagEntity> tags = new ArrayList<>();


    @Enumerated(EnumType.STRING)
    private DishAvailability availability;

    private LocalDateTime publishedTime;

    protected JpaDishEntity() {}

    public JpaDishEntity(UUID id, String name, String description, BigDecimal price,
                         Integer preparationTime, Category category, List<JpaTagEntity> tags,
                         DishAvailability availability, LocalDateTime publishedTime) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.preparationTime = preparationTime;
        this.category = category;
        this.tags = tags;
        this.availability = availability;
        this.publishedTime = publishedTime;
    }

    public static JpaDishEntity fromDomain(Dish dish) {
        return new JpaDishEntity(
                dish.getId().id(),
                dish.getName(),
                dish.getDescription(),
                dish.getPrice(),
                dish.getPreparationTime(),
                dish.getCategory(),
                dish.getTags().stream().map(JpaTagEntity::fromDomain).toList(),
                dish.getAvailability(),
                dish.getPublishedTime()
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
                tags.stream().map(JpaTagEntity::toDomain).toList(),
                availability,
                publishedTime
        );
    }

    public void setTags(List<JpaTagEntity> tags) {
        this.tags = tags;
    }
}
