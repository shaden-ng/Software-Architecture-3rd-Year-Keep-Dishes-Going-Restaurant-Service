package be.kdg.sa.restaurantservice.api.dish;

import be.kdg.sa.restaurantservice.application.DishService;
import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/dishes")
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @PostMapping("/drafts/{restaurantId}")
    public ResponseEntity<DishDraftDto> createDraft(@PathVariable UUID restaurantId,
                                                    @RequestBody AddDishDraftDto dto) {
        DishDraft draft = dishService.addDishDraft(
                restaurantId,
                dto.name(),
                dto.description(),
                dto.price(),
                dto.preparationTime(),
                dto.category(),
                dto.tags()
        );

        return ResponseEntity.ok(DishDraftDto.fromDomain(draft));
    }

    public record AddDishDraftDto(
            UUID restaurantId,
            String name,
            String description,
            BigDecimal price,
            Integer preparationTime,
            Category category,
            List<Tag> tags
    ) {}
    @PostMapping("/drafts/{id}/publish")
    public ResponseEntity<Dish> publishDraft(@PathVariable UUID id) {
        final DishDraftId dishDraftId = new DishDraftId(id);
        Dish publishedDish = dishService.publishDraft(dishDraftId);
        return ResponseEntity.ok(publishedDish);
    }

    @PatchMapping("/{id}")
    public DishDto updateOpenStatusNow(@PathVariable UUID id, @RequestBody UpdateAvailabilityDto dto) {
        final DishId dishId = new DishId(id);
        Dish dish = dishService.updateAvailability(dishId, dto.availability());
        return DishDto.fromDomain(dish);
    }

    @PatchMapping("/drafts/{id}/schedule")
    public ResponseEntity<Void> scheduleDraft(@PathVariable UUID id, @RequestBody ScheduleDto dto) {
        dishService.scheduleDraftPublish(new DishDraftId(id), dto.publishTime());
        return ResponseEntity.ok().build();
    }

    public record ScheduleDto(LocalDateTime publishTime) {}


    @GetMapping("/restaurant/{id}")
    public ResponseEntity<List<DishDto>> getDishesByRestaurantId(@PathVariable UUID id){
        final RestaurantId restaurantId = new RestaurantId(id);
        List<DishDto> dishes = dishService.getDishesByRestaurantId(restaurantId)
                .stream().map(DishDto::fromDomain)
                .toList();

        return ResponseEntity.ok(dishes);
    }

    @GetMapping("/restaurant/{id}/dish/{dishName}")
    public ResponseEntity<DishDto> getDishByRestaurantIdAndName(@PathVariable UUID id, @PathVariable String dishName){
        final RestaurantId restaurantId = new RestaurantId(id);
        DishDto dish = DishDto.fromDomain(dishService.getDishByRestaurantIdAndName(restaurantId, dishName));
        return ResponseEntity.ok(dish);
    }
}
