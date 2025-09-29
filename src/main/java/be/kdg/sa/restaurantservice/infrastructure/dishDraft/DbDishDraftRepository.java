package be.kdg.sa.restaurantservice.infrastructure.dishDraft;

import be.kdg.sa.restaurantservice.domain.dish.DishDraftRepository;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.infrastructure.dishDraft.jpa.JpaDishDraftEntity;
import be.kdg.sa.restaurantservice.infrastructure.dishDraft.jpa.JpaDishDraftRepository;
import be.kdg.sa.restaurantservice.infrastructure.restaurant.jpa.JpaRestaurantEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class DbDishDraftRepository implements DishDraftRepository {

        private final JpaDishDraftRepository jpaDishDraftRepository;

        public DbDishDraftRepository(JpaDishDraftRepository jpaDishDraftRepository) {
            this.jpaDishDraftRepository = jpaDishDraftRepository;
        }

    @Override
    public Optional<DishDraft> GetDishDraft(DishDraftId dishDraftId) {
        return this.jpaDishDraftRepository.findById(dishDraftId.id())
                .map(JpaDishDraftEntity::toDomain);
    }

        @Override
        public DishDraft AddDishDraft(DishDraft dishDraft) {

            //Domain object Restaurant -> convert to database representation
            JpaDishDraftEntity jpaDishDraftEntity = JpaDishDraftEntity.fromDomain(dishDraft);

            //save to database
            this.jpaDishDraftRepository.save(jpaDishDraftEntity);

            //return restaurant
            return dishDraft;
        }
}


