package be.kdg.sa.restaurantservice.infrastructure.dishDraft.jpa;

import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import be.kdg.sa.restaurantservice.infrastructure.owner.jpa.JpaOwnerEntity;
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

    private Boolean availability = true;

    private LocalDateTime publishedTime;
    private String status = "concept";

    private LocalDateTime madeTime = LocalDateTime.now();

    private LocalDateTime lastUpdated;

    protected JpaDishDraftEntity() {}

    public JpaDishDraftEntity(UUID id, String name, String description, double price, Integer preparationTime, Category category, Tag tag, Boolean availability, LocalDateTime publishedTime, String status, LocalDateTime madeTime, LocalDateTime lastUpdated) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.preparationTime = preparationTime;
        this.category = category;
        this.tag = tag;
        this.availability = availability;
        this.publishedTime = publishedTime;
        this.status = status;
        this.madeTime = madeTime;
        this.lastUpdated = lastUpdated;
    }

    public static JpaDishDraftEntity fromDomain(DishDraft dishDraft) {
        return new JpaDishDraftEntity(dishDraft.getId().id(), dishDraft.getName(), dishDraft.getDescription(), dishDraft.getPrice(), dishDraft.getPreparationTime(), dishDraft.getCategory(), dishDraft.getTag(), dishDraft.getAvailability(),dishDraft.getPublishedTime(), dishDraft.getStatus(), dishDraft.getLastUpdated(), dishDraft.getMadeTime());
    }
    public DishDraft toDomain() {
        return new DishDraft(new DishDraftId(id), name, description, price, preparationTime, category, tag, availability, publishedTime, status,madeTime, lastUpdated);
    }
}