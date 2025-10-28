package be.kdg.sa.restaurantservice.infrastructure.menu;

import be.kdg.sa.restaurantservice.domain.menu.Menu;
import be.kdg.sa.restaurantservice.domain.menu.MenuId;
import be.kdg.sa.restaurantservice.domain.menu.MenuRepository;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.infrastructure.menu.jpa.JpaMenuEntity;
import be.kdg.sa.restaurantservice.infrastructure.menu.jpa.JpaMenuRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DbMenuRepository implements MenuRepository {

    private final JpaMenuRepository jpaMenuRepository;

    public DbMenuRepository(JpaMenuRepository jpaMenuRepository) {
        this.jpaMenuRepository = jpaMenuRepository;
    }

    @Override
    public Menu save(Menu menu) {
        JpaMenuEntity entity = JpaMenuEntity.fromDomain(menu);
        return jpaMenuRepository.save(entity).toDomain();
    }

    @Override
    public Optional<Menu> findById(MenuId menuId) {
        return jpaMenuRepository.findById(menuId.id())
                .map(JpaMenuEntity::toDomain);
    }

    @Override
    public List<Menu> findByRestaurantIdAndActiveTrue(RestaurantId restaurantId) {
        return jpaMenuRepository.findByRestaurantIdAndActiveTrue(restaurantId.id())
                .stream().map(JpaMenuEntity::toDomain).toList();
    }
}

