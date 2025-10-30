package be.kdg.sa.restaurantservice.domain.dish;

import be.kdg.sa.restaurantservice.domain.tag.Tag;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@AllArgsConstructor
public class Dish {
    @Id
    private DishId id;
    private String name;
    private String description;
    private BigDecimal price;
    private int preparationTime;
    private Category category;
    private List<Tag> tags;
    private DishAvailability availability;
    private LocalDateTime publishedTime;

    public void updateDishAvailability(DishAvailability availability){
        this.availability = availability;
    }

    public void addTag(Tag tag) {
        if (!tags.contains(tag)) {
            tags.add(tag);
        }
    }

    public void removeTag(Tag tag) {
        tags.remove(tag);
    }
}
