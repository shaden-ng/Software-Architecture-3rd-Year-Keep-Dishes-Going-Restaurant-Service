package be.kdg.sa.restaurantservice.infrastructure.dishDraft.jpa;

import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import be.kdg.sa.restaurantservice.infrastructure.restaurant.jpa.JpaRestaurantEntity;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "dishesDraft")
public class JpaDishDraftEntity {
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
    private LocalDateTime madeTime = LocalDateTime.now();
    private LocalDateTime lastUpdated;
    protected JpaDishDraftEntity() {}

    @ManyToOne(optional = false)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private JpaRestaurantEntity restaurant;

    public JpaDishDraftEntity(UUID id, String name, String description, double price, int preparationTime, Category category, Tag tag, LocalDateTime madeTime, LocalDateTime lastUpdated,  JpaRestaurantEntity restaurant) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.preparationTime = preparationTime;
        this.category = category;
        this.tag = tag;
        this.madeTime = madeTime;
        this.lastUpdated = lastUpdated;
        this.restaurant = restaurant;
    }

    public static JpaDishDraftEntity fromDomain(DishDraft dishDraft) {
        return new JpaDishDraftEntity(dishDraft.getId().id(), dishDraft.getName(), dishDraft.getDescription(), dishDraft.getPrice(), dishDraft.getPreparationTime(), dishDraft.getCategory(), dishDraft.getTag(), dishDraft.getLastUpdated(), dishDraft.getMadeTime(), JpaRestaurantEntity.fromDomain(dishDraft.getRestaurant()));
    }
    public DishDraft toDomain() {
        return new DishDraft(new DishDraftId(id), name, description, price, preparationTime, category, tag, madeTime, lastUpdated, restaurant.toDomain());
    }
}