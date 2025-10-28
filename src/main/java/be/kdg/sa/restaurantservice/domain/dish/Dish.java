package be.kdg.sa.restaurantservice.domain.dish;

import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@AllArgsConstructor
public class Dish {
    @Id
    private DishId id;
    private RestaurantId restaurantId;
    private String name;
    private String description;
    private BigDecimal price;
    private int preparationTime;
    private Category category;
    private List<Tag> tags = new ArrayList<>();
    private DishAvailability availability;
    private LocalDateTime publishedTime;

    public void updateFromDraft(DishDraft draft) {
        this.name = draft.getName();
        this.description = draft.getDescription();
        this.price = draft.getPrice();
        this.preparationTime = draft.getPreparationTime();
        this.category = draft.getCategory();
        this.tags.addAll(draft.getTags());
        this.publishedTime = LocalDateTime.now();
    }

    public void updateDishAvailability(DishAvailability availability){
        this.availability = availability;
    }
}
