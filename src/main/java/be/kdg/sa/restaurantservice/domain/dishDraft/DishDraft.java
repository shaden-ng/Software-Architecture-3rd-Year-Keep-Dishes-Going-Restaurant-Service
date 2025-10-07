package be.kdg.sa.restaurantservice.domain.dishDraft;

import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import jakarta.persistence.*;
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
    private RestaurantId restaurantId;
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

//    public DishDraft(DishDraftId id, String name, String description, double price, Integer preparationTime, Category category, Tag tag, LocalDateTime madeTime, LocalDateTime lastUpdated) {
//        this.id = id;
//        this.name = name;
//        this.description = description;
//        this.price = price;
//        this.preparationTime = preparationTime;
//        this.category = category;
//        this.tag = tag;
//        this.madeTime = madeTime;
//        this.lastUpdated = lastUpdated;
//    }
}
