package be.kdg.sa.restaurantservice.domain.dishDraft;

import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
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
public class DishDraft {

    @Id
    private DishDraftId id;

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


    public DishDraft() {
    }

    public DishDraft(DishDraftId id, String name, String description, double price, Integer preparationTime, Category category, Tag tag, Boolean availability, LocalDateTime publishedTime, String status, LocalDateTime madeTime, LocalDateTime lastUpdated) {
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
}
