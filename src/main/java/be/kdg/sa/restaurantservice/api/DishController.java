package be.kdg.sa.restaurantservice.api;

import be.kdg.sa.restaurantservice.application.DishService;
import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dishes")
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @PostMapping("/drafts")
    public ResponseEntity<DishDraftDto> createDraft(@RequestBody AddDishDraftDto dto) {
        DishDraft draft = dishService.addDishDraft(
                dto.name,
                dto.description,
                dto.price,
                dto.preparationTime,
                dto.category,
                dto.tag
        );

        return ResponseEntity.ok(DishDraftDto.fromDomain(draft));
    }


    @PostMapping("/drafts/{id}/publish")
    public ResponseEntity<Dish> publishDraft(@PathVariable DishDraftId id) {
        Dish publishedDish = dishService.publishDraft(id);
        return ResponseEntity.ok(publishedDish);
    }
}
