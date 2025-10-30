package be.kdg.sa.restaurantservice.api.dish;

import be.kdg.sa.restaurantservice.application.DishService;
import be.kdg.sa.restaurantservice.application.TagService;
import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import be.kdg.sa.restaurantservice.domain.menu.MenuId;
import be.kdg.sa.restaurantservice.domain.tag.Tag;
import be.kdg.sa.restaurantservice.domain.tag.TagId;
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
    private final TagService tagService;

    public DishController(DishService dishService, TagService tagService) {
        this.dishService = dishService;
        this.tagService = tagService;
    }

    @PostMapping("/drafts/{menuId}")
    public ResponseEntity<DishDraftDto> createDraft(
            @PathVariable UUID menuId,
            @RequestBody AddDishDraftDto dto
    ) {
        List<Tag> tags = dto.tags().stream().map(t -> tagService.getTag(t.name())).toList();

        DishDraft draft = dishService.addDishDraft(
                menuId,
                dto.name(),
                dto.description(),
                dto.price(),
                dto.preparationTime(),
                dto.category(),
                tags
        );

        return ResponseEntity.ok(DishDraftDto.fromDomain(draft));
    }

    public record AddDishDraftDto(
            String name,
            String description,
            BigDecimal price,
            Integer preparationTime,
            Category category,
            List<TagDto> tags
    ) {}


    @PostMapping("/drafts/{draftId}/publish")
    public ResponseEntity<Dish> publishDraft(
            @PathVariable UUID draftId
    ) {
        Dish publishedDish = dishService.publishDraft(
                new DishDraftId(draftId)
        );
        return ResponseEntity.ok(publishedDish);
    }



    @PatchMapping("/{dishId}")
    public ResponseEntity<DishDto> updateAvailability(
            @PathVariable UUID dishId,
            @RequestBody UpdateAvailabilityDto dto
    ) {
        Dish updated = dishService.updateAvailability(
                new DishId(dishId),
                dto.availability()
        );
        return ResponseEntity.ok(DishDto.fromDomain(updated));
    }

    public record UpdateAvailabilityDto(DishAvailability availability) {}


    @PatchMapping("/drafts/{draftId}/schedule")
    public ResponseEntity<Void> scheduleDraft(
            @PathVariable UUID draftId,
            @RequestBody ScheduleDto dto
    ) {
        dishService.scheduleDraftPublish(
                new DishDraftId(draftId),
                dto.publishTime()
        );
        return ResponseEntity.ok().build();
    }

    public record ScheduleDto(LocalDateTime publishTime) {}


    @GetMapping("/menu/{menuId}")
    public ResponseEntity<List<DishDto>> getDishesByMenu(@PathVariable UUID menuId) {
        List<DishDto> dishes = dishService.getDishesByMenu(new MenuId(menuId))
                .stream()
                .map(DishDto::fromDomain)
                .toList();

        return ResponseEntity.ok(dishes);
    }


    @GetMapping("/menu/{menuId}/dish/{dishName}")
    public ResponseEntity<DishDto> getDishByMenuAndName(
            @PathVariable UUID menuId,
            @PathVariable String dishName
    ) {
        List<Dish> dishes = dishService.getDishesByMenu(new MenuId(menuId));
        Dish dish = dishes.stream()
                .filter(d -> d.getName().equalsIgnoreCase(dishName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Dish not found with name: " + dishName));

        return ResponseEntity.ok(DishDto.fromDomain(dish));
    }


}
