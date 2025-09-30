package be.kdg.sa.restaurantservice.infrastructure.restaurant;

import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantRepository;
import be.kdg.sa.restaurantservice.infrastructure.restaurant.jpa.JpaRestaurantEntity;
import be.kdg.sa.restaurantservice.infrastructure.restaurant.jpa.JpaRestaurantRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Optional;

@Repository
public class DbRestaurantRepository implements RestaurantRepository {

    private final JpaRestaurantRepository jpaRestaurantRepository;

    public DbRestaurantRepository(JpaRestaurantRepository jpaRestaurantRepository) {
        this.jpaRestaurantRepository = jpaRestaurantRepository;
    }

    @Override
    public Restaurant addRestaurant(Restaurant restaurant) {

        //Domain object Restaurant -> convert to database representation
        JpaRestaurantEntity jpaRestaurantEntity = JpaRestaurantEntity.fromDomain(restaurant);

        //save to database
        this.jpaRestaurantRepository.save(jpaRestaurantEntity);

        //return restaurant
        return restaurant;
    }

    @Override
    public Collection<Restaurant> getAllRestaurantsWithOpeningHours() {
        return jpaRestaurantRepository.findAll()
                .stream()
                .map(JpaRestaurantEntity::toDomain)
                .toList();
    }

    @Override
    public Optional<Restaurant> getRestaurant(RestaurantId restaurantId) {
        return this.jpaRestaurantRepository.findById(restaurantId.id())
                .map(JpaRestaurantEntity::toDomain);
    }

    @Override
    @Modifying
    @Transactional
    public Restaurant updateOpenStatusNow(RestaurantId restaurantId, boolean isOpenStatus){
        JpaRestaurantEntity restaurant = jpaRestaurantRepository.getReferenceById(restaurantId.id());
        restaurant.setOpen(isOpenStatus);
        restaurant = jpaRestaurantRepository.save(restaurant);
        return restaurant.toDomain();
    }
}
