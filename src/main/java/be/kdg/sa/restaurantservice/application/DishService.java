package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.NotFoundException;
import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.domain.dish.DishDraftRepository;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class DishService {
    private final DishRepository dishRepository;
    private final DishDraftRepository dishDraftRepository;
    private final RestaurantService restaurantService;

    public DishService(DishRepository dishRepository, DishDraftRepository dishDraftRepository, RestaurantService restaurantService) {
        this.dishRepository = dishRepository;
        this.dishDraftRepository = dishDraftRepository;
        this.restaurantService = restaurantService;
    }

    public DishDraft addDishDraft(UUID restaurantId, String name, String description, double price,
                                  Integer preparationTime, Category category, Tag tag) {
        DishDraftId id = new DishDraftId(UUID.randomUUID());

        Restaurant restaurant = restaurantService.getRestaurant(new RestaurantId(restaurantId))
                .orElseThrow(() -> new NotFoundException("Restaurant not found with id: " + restaurantId));

        DishDraft draft = new DishDraft(id, name, description, price, preparationTime, category, tag,
                LocalDateTime.now(), LocalDateTime.now(), restaurant);

        return dishDraftRepository.AddDishDraft(draft);
    }


    public Dish publishDraft(DishDraftId draftId) {
        DishDraft draft = dishDraftRepository.GetDishDraft(draftId)
                .orElseThrow(() -> new NotFoundException("Draft Not Found with id: " + draftId));

        DishId id = new DishId(UUID.randomUUID());

        Dish dish = new Dish(id, draft.getName(), draft.getDescription(), draft.getPrice(),
                draft.getPreparationTime(), draft.getCategory(), draft.getTag(),
                DishAvailability.AVAILABLE, LocalDateTime.now(), draft.getRestaurant());

        draft.setLastUpdated(LocalDateTime.now());
        dishDraftRepository.AddDishDraft(draft);

        return dishRepository.AddDish(dish);
    }

    public List<Dish> getDishesByRestaurantId(RestaurantId restaurantId){
        return dishRepository.getDishesByRestaurantId(restaurantId);
    }
}
