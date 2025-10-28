package be.kdg.sa.restaurantservice.domain.menu;

import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MenuRepository {
    Menu save(Menu menu);

    Optional<Menu> findById(MenuId menuId);

    List<Menu> findByRestaurantIdAndActiveTrue(RestaurantId restaurantId);
}
