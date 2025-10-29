package be.kdg.sa.restaurantservice.infrastructure.menu.jpa;

import be.kdg.sa.restaurantservice.domain.dish.DishId;
import be.kdg.sa.restaurantservice.domain.menu.Menu;
import be.kdg.sa.restaurantservice.domain.menu.MenuId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "menus")
public class JpaMenuEntity {

    @Id
    private UUID id;

    private UUID restaurantId;
    private String name;

    @ElementCollection
    @CollectionTable(name = "menu_dishes", joinColumns = @JoinColumn(name = "menu_id"))
    @Column(name = "dish_id")
    private List<UUID> dishIds = new ArrayList<>();

    private LocalDateTime createdAt;
    private LocalDateTime lastUpdated;
    private boolean active;

    protected JpaMenuEntity() {}

    public JpaMenuEntity(UUID id, UUID restaurantId, String name, List<UUID> dishIds,
                         LocalDateTime createdAt, LocalDateTime lastUpdated, boolean active) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.name = name;
        this.dishIds = new ArrayList<>(dishIds);
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
        this.lastUpdated = lastUpdated != null ? lastUpdated : LocalDateTime.now();
        this.active = active;
    }

    public List<UUID> getDishIds() {
        return dishIds;
    }

    public static JpaMenuEntity fromDomain(Menu menu) {
        List<UUID> dishUUIDs = new ArrayList<>(
                menu.getDishes().stream().map(DishId::id).toList()
        );
        return new JpaMenuEntity(
                menu.getId().id(),
                menu.getRestaurantId().id(),
                menu.getName(),
                dishUUIDs,
                null,
                null,
                menu.isActive()
        );
    }


    public Menu toDomain() {
        List<DishId> dishes = new ArrayList<>(
                dishIds.stream().map(DishId::new).toList()
        );
        return new Menu(
                new MenuId(id),
                new RestaurantId(restaurantId),
                name,
                dishes,
                createdAt,
                lastUpdated,
                active
        );
    }
}

