package be.kdg.sa.restaurantservice.infrastructure.dishDraft.jpa;

import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import be.kdg.sa.restaurantservice.domain.dish.DishId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.infrastructure.dish.jpa.JpaTagEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "dishesDraft")
public class JpaDishDraftEntity {

    @Id
    private UUID id;

    private UUID restaurantId;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer preparationTime;

    @Enumerated(EnumType.STRING)
    private Category category;

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinTable(
            name = "dish_draft_tags",
            joinColumns = @JoinColumn(name = "dish_draft_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private List<JpaTagEntity> tags = new ArrayList<>();

    private LocalDateTime madeTime = LocalDateTime.now();
    private LocalDateTime lastUpdated;

    private UUID originalDishId;
    private LocalDateTime scheduledPublishTime;

    protected JpaDishDraftEntity() {}

    public JpaDishDraftEntity(UUID id,
                              UUID restaurantId,
                              String name,
                              String description,
                              BigDecimal price,
                              Integer preparationTime,
                              Category category,
                              List<JpaTagEntity> tags,
                              LocalDateTime madeTime,
                              LocalDateTime lastUpdated,
                              UUID originalDishId,
                              LocalDateTime scheduledPublishTime) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.preparationTime = preparationTime;
        this.category = category;
        this.tags = tags;
        this.madeTime = madeTime;
        this.lastUpdated = lastUpdated;
        this.originalDishId = originalDishId;
        this.scheduledPublishTime = scheduledPublishTime;
    }

    public static JpaDishDraftEntity fromDomain(DishDraft dishDraft) {
        return new JpaDishDraftEntity(
                dishDraft.getId().id(),
                dishDraft.getRestaurantId().id(),
                dishDraft.getName(),
                dishDraft.getDescription(),
                dishDraft.getPrice(),
                dishDraft.getPreparationTime(),
                dishDraft.getCategory(),
                dishDraft.getTags().stream()
                        .map(JpaTagEntity::fromDomain)
                        .toList(),
                dishDraft.getMadeTime(),
                dishDraft.getLastUpdated(),
                dishDraft.getOriginalDishId() != null ? dishDraft.getOriginalDishId().id() : null,
                dishDraft.getScheduledPublishTime()
        );
    }

    public DishDraft toDomain() {
        return new DishDraft(
                new DishDraftId(id),
                new RestaurantId(restaurantId),
                name,
                description,
                price,
                preparationTime,
                category,
                tags.stream()
                        .map(JpaTagEntity::toDomain)
                        .toList(),
                madeTime,
                lastUpdated,
                originalDishId != null ? new DishId(originalDishId) : null,
                scheduledPublishTime
        );
    }
}
