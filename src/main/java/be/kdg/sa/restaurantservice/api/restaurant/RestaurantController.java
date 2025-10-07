package be.kdg.sa.restaurantservice.api.restaurant;

import be.kdg.sa.restaurantservice.api.DishDraftDto;
import be.kdg.sa.restaurantservice.api.DishDto;
import be.kdg.sa.restaurantservice.application.RestaurantService;
import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;
import be.kdg.sa.restaurantservice.infrastructure.dish.jpa.JpaDishEntity;
import be.kdg.sa.restaurantservice.infrastructure.dishDraft.jpa.JpaDishDraftEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {
    private final RestaurantService restaurantService;

    public RestaurantController(final RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @PostMapping()
    public ResponseEntity<RestaurantDto> addRestaurant(@RequestBody AddRestaurantDto dto) {
        final List<Dish> dishes = dto.dishes() != null ? dto.dishes().stream()
                .map(DishDto::toDomain)
                .toList() : new ArrayList<>();

        final List<DishDraft> drafts = dto.drafts() != null ? dto.drafts().stream()
                .map(DishDraftDto::toDomain)
                .toList() : new ArrayList<>();

        final Restaurant restaurant = restaurantService.addRestaurant(
                dto.ownerId(),
                dto.name(),
                dto.street(),
                dto.number(),
                dto.postcode(),
                dto.city(),
                dto.country(),
                dto.contactEmail(),
                dto.openingHours(),
                dto.logo(),
                dto.type(),
                dishes,
                drafts
        );

        return ResponseEntity.ok(RestaurantDto.fromDomain(restaurant));
    }


    public record AddRestaurantDto(
            UUID ownerId,
            String name,
            String street,
            String number,
            String postcode,
            String city,
            String country,
            String contactEmail,
            Map<String, String> openingHours,
            String logo,
            RestaurantType type,
            List<DishDto> dishes,
            List<DishDraftDto> drafts
    ) {}


    @GetMapping()
    public Collection<RestaurantDto> getAllRestaurantsWithOpeningHours() {
        return restaurantService.getAllRestaurantsWithOpeningHours()
                .stream()
                .map(RestaurantDto::fromDomain)
                .toList();
    }

    @GetMapping("/{id}")
    public Optional<Restaurant> getRestaurant(@PathVariable UUID id) {
        RestaurantId restaurantId = new RestaurantId(id);
        return restaurantService.getRestaurant(restaurantId);
    }

    @PatchMapping("/{id}")
    public RestaurantDto  updateOpenStatusNow(@PathVariable UUID id, @RequestBody UpdateStatusDto updateStatusDto) {
        RestaurantId restaurantId = new RestaurantId(id);
//        Optional<Restaurant> restaurant = restaurantService.GetRestaurant(restaurantId);
        Restaurant restaurant = restaurantService.updateOpenStatusNow(restaurantId, updateStatusDto.status());
        return RestaurantDto.fromDomain(restaurant);
    }
}
