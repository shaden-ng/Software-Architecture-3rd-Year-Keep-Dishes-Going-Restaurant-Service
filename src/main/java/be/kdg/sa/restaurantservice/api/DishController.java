package be.kdg.sa.restaurantservice.api;

import be.kdg.sa.restaurantservice.application.DishService;
import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/dishes")
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @PostMapping("/drafts/{restaurantId}")
    public ResponseEntity<DishDraftDto> createDraft(@PathVariable UUID restaurantId, @RequestBody AddDishDraftDto dto) {
        DishDraft draft = dishService.addDishDraft(
                restaurantId,
                dto.name(),
                dto.description(),
                dto.price(),
                dto.preparationTime(),
                dto.category(),
                dto.tag()
        );

        return ResponseEntity.ok(DishDraftDto.fromDomain(draft));
    }

    public record AddDishDraftDto(
            UUID restaurantId,
            String name,
            String description,
            double price,
            Integer preparationTime,
            Category category,
            Tag tag
    ) {}
    @PostMapping("/drafts/{id}/publish")
    public ResponseEntity<Dish> publishDraft(@PathVariable UUID id) {
        final DishDraftId dishDraftId = new DishDraftId(id);
        Dish publishedDish = dishService.publishDraft(dishDraftId);
        return ResponseEntity.ok(publishedDish);
    }
}
