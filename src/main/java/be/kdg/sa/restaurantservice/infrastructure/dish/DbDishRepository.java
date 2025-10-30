package be.kdg.sa.restaurantservice.infrastructure.dish;

import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.infrastructure.dish.jpa.JpaDishEntity;
import be.kdg.sa.restaurantservice.infrastructure.dish.jpa.JpaDishRepository;
import be.kdg.sa.restaurantservice.infrastructure.menu.jpa.JpaMenuEntity;
import be.kdg.sa.restaurantservice.infrastructure.menu.jpa.JpaMenuRepository;
import be.kdg.sa.restaurantservice.infrastructure.tag.DbTagRepository;
import be.kdg.sa.restaurantservice.infrastructure.tag.jpa.JpaTagEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class DbDishRepository implements DishRepository {
    private final JpaDishRepository jpaDishRepository;
//    private final DbTagRepository dbTagRepository;
    private final JpaMenuRepository jpaMenuRepository;

    public DbDishRepository(JpaDishRepository jpaDishRepository, DbTagRepository dbTagRepository, JpaMenuRepository jpaMenuRepository) {
        this.jpaDishRepository = jpaDishRepository;
//        this.dbTagRepository = dbTagRepository;
        this.jpaMenuRepository = jpaMenuRepository;
    }

    @Override
    public Dish addDish(Dish dish) {
//        List<JpaTagEntity> resolvedTags = dish.getTags().stream()
//                .map(dbTagRepository::resolveTag)
//                .distinct()
//                .toList();

        JpaDishEntity entity = JpaDishEntity.fromDomain(dish);
//        entity.setTags(resolvedTags);

        jpaDishRepository.save(entity);

        return dish;
    }

    @Override
    public Optional<Dish> getDishById(DishId dishId) {
        return jpaDishRepository.findById(dishId.id())
                .map(JpaDishEntity::toDomain);
    }


    @Override
    public Dish saveDish(Dish dish) {
//        List<JpaTagEntity> resolvedTags = dish.getTags().stream()
//                .map(dbTagRepository::resolveTag)
//                .distinct()
//                .toList();

        JpaDishEntity entity = JpaDishEntity.fromDomain(dish);
//        entity.setTags(resolvedTags);

        return jpaDishRepository.save(entity).toDomain();
    }

    @Override
    public List<Dish> getDishesByMenuId(UUID menuId) {
        return jpaMenuRepository.findById(menuId)
                .map(JpaMenuEntity::getDishIds)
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
    public Optional<List<Dish>> findAllByIds(List<DishId> dishIds) {
        List<UUID> ids = dishIds.stream().map(DishId::id).toList();
        List<JpaDishEntity> entities = jpaDishRepository.findAllById(ids);

        List<Dish> dishes = entities.stream()
                .map(JpaDishEntity::toDomain)
                .toList();

        return Optional.of(dishes);
    }


}
