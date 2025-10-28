package be.kdg.sa.restaurantservice.domain.menu;

import be.kdg.sa.restaurantservice.domain.dish.DishId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.Entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@AllArgsConstructor
public class Menu {
    private MenuId id;
    private RestaurantId restaurantId;
    private String name;
    private List<DishId> dishes = new ArrayList<>();
    private LocalDateTime createdAt;
    private LocalDateTime lastUpdated;
    private boolean active;

    protected Menu() {}


    public MenuId getId() {
        return id;
    }

    public RestaurantId getRestaurantId() {
        return restaurantId;
    }

    public void addDish(DishId dishId) {
        dishes.add(dishId);
        this.lastUpdated = LocalDateTime.now();
    }

    public void removeDish(DishId dishId) {
        dishes.remove(dishId);
        this.lastUpdated = LocalDateTime.now();
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
        this.lastUpdated = LocalDateTime.now();
    }

    public List<DishId> getDishes() {
        return dishes;
    }
}
