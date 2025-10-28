package be.kdg.sa.restaurantservice.infrastructure.dish;

import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dish.DishId;
import be.kdg.sa.restaurantservice.domain.dish.DishRepository;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.infrastructure.dish.jpa.JpaDishEntity;
import be.kdg.sa.restaurantservice.infrastructure.dish.jpa.JpaDishRepository;
import be.kdg.sa.restaurantservice.infrastructure.menu.jpa.JpaMenuRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class DbDishRepository implements DishRepository {
    private final JpaDishRepository jpaDishRepository;
    private final JpaMenuRepository jpaMenuRepository;

    public DbDishRepository(JpaDishRepository jpaDishRepository,
                            JpaMenuRepository jpaMenuRepository) {
        this.jpaDishRepository = jpaDishRepository;
        this.jpaMenuRepository = jpaMenuRepository;
    }

    @Override
    public Dish addDish(Dish dish) {
        JpaDishEntity jpaDishEntity = JpaDishEntity.fromDomain(dish);
        this.jpaDishRepository.save(jpaDishEntity);
        return dish;
    }

    @Override
    public List<Dish> getDishesByRestaurantId(RestaurantId restaurantId) {
        return jpaDishRepository.getAllByRestaurantId(restaurantId.id())
                .stream()
                .map(JpaDishEntity::toDomain)
                .toList();
    }

    @Override
    public Optional<Dish> getDishById(DishId dishId) {
        return jpaDishRepository.findById(dishId.id())
                .map(JpaDishEntity::toDomain);
    }

    @Override
    public Dish saveDish(Dish dish) {
        return jpaDishRepository.save(JpaDishEntity.fromDomain(dish)).toDomain();
    }

    @Override
    public List<Dish> getDishesByMenuId(UUID menuId) {
        return jpaMenuRepository.findById(menuId)
                .map(menu -> menu.getDishIds()) // returns List<UUID>
                .map(dishIds -> dishIds.stream()
                        .map(dishId -> jpaDishRepository.findById(dishId)
                                .map(JpaDishEntity::toDomain)
                                .orElseThrow(() -> new IllegalStateException(
                                        "Dish not found for id: " + dishId))
                        )
                        .toList()
                )
                .orElseThrow(() -> new IllegalStateException("Menu not found with id: " + menuId));
    }

    @Override
    public Optional<Dish> getDishByRestaurantIdAndName(RestaurantId restaurantId, String dishName) {
        return jpaDishRepository.findByRestaurantIdAndName(restaurantId.id(), dishName);
    }
}




