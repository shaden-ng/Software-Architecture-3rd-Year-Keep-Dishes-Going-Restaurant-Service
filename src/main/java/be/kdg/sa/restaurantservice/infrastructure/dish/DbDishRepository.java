package be.kdg.sa.restaurantservice.infrastructure.dish;

import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dish.DishId;
import be.kdg.sa.restaurantservice.domain.dish.DishRepository;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.infrastructure.dish.jpa.JpaDishEntity;
import be.kdg.sa.restaurantservice.infrastructure.dish.jpa.JpaDishRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DbDishRepository implements DishRepository {
    private final JpaDishRepository jpaDishRepository;

    public DbDishRepository(JpaDishRepository jpadishRepository) {
        this.jpaDishRepository = jpadishRepository;
    }

    @Override
    public Dish AddDish(Dish dish) {

        JpaDishEntity jpadishEntity = JpaDishEntity.fromDomain(dish);

        this.jpaDishRepository.save(jpadishEntity);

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
    public Optional<Dish> getDishByRestaurantIdAndName(RestaurantId restaurantId, String dishName) {
        return jpaDishRepository.findByRestaurantIdAndName(restaurantId.id(), dishName);
    }
}



