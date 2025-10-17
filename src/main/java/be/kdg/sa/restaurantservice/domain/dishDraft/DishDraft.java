package be.kdg.sa.restaurantservice.domain.dishDraft;

import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.DishId;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.jmolecules.ddd.annotation.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@AllArgsConstructor
public class DishDraft {
    @Id
    private DishDraftId id;
    private RestaurantId restaurantId;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer preparationTime;
    private Category category;
    private Tag tag;
    private LocalDateTime madeTime;
    @Setter
    private LocalDateTime lastUpdated;
    private DishId originalDishId;
    private LocalDateTime scheduledPublishTime;
    public void markUpdated() {
        this.lastUpdated = LocalDateTime.now();
    }
    public DishDraft withScheduledPublishTime(LocalDateTime publishTime) {
        return new DishDraft(
                this.id,
                this.restaurantId,
                this.name,
                this.description,
                this.price,
                this.preparationTime,
                this.category,
                this.tag,
                this.madeTime,
                LocalDateTime.now(),
                this.originalDishId,
                publishTime
        );
}
}
