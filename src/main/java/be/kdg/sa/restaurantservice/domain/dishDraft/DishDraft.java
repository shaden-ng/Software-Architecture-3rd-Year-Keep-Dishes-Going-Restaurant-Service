package be.kdg.sa.restaurantservice.domain.dishDraft;

import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.DishAvailability;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.jmolecules.ddd.annotation.Entity;

import java.time.LocalDateTime;

@Entity
@Getter
@AllArgsConstructor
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
    private LocalDateTime madeTime;
    @Setter
    private LocalDateTime lastUpdated;

    public DishDraft(DishDraftId id, String name, String description, double price, Integer preparationTime, Category category, Tag tag, DishAvailability availability, LocalDateTime madeTime, LocalDateTime lastUpdated) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.preparationTime = preparationTime;
        this.category = category;
        this.tag = tag;
        this.madeTime = madeTime;
        this.lastUpdated = lastUpdated;
    }
}
