package be.kdg.sa.restaurantservice.infrastructure.dish;

import be.kdg.sa.restaurantservice.domain.NotFoundException;
import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dish.DishId;
import be.kdg.sa.restaurantservice.domain.dish.DishRepository;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.infrastructure.dish.jpa.JpaDishEntity;
import be.kdg.sa.restaurantservice.infrastructure.dish.jpa.JpaDishRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DbDishRepository implements DishRepository {
    private final JpaDishRepository jpaDishRepository;

    public DbDishRepository(JpaDishRepository jpadishRepository) {
        this.jpaDishRepository = jpadishRepository;
    }

    @Override
    public Dish AddDish(Dish dish) {

        //Domain object Restaurant -> convert to database representation
        JpaDishEntity jpadishEntity = JpaDishEntity.fromDomain(dish);

        //save to database
        this.jpaDishRepository.save(jpadishEntity);

        //return restaurant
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
    public Dish getDishById(DishId dishId) {
        return jpaDishRepository.findById(dishId.id())
                .map(JpaDishEntity::toDomain)
                .orElseThrow(() -> new NotFoundException("Dish not found with id: " + dishId));
    }

    @Override
    public Dish saveDish(Dish dish) {
        return jpaDishRepository.save(JpaDishEntity.fromDomain(dish)).toDomain();
    }
}



