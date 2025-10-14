package be.kdg.sa.restaurantservice.api.restaurant;

import be.kdg.sa.restaurantservice.api.dish.DishDraftDto;
import be.kdg.sa.restaurantservice.api.dish.DishDto;
import be.kdg.sa.restaurantservice.application.RestaurantService;
import be.kdg.sa.restaurantservice.domain.restaurant.OpeningHour;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Collection;
import java.util.List;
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
        List<OpeningHour> openingHours = dto.openingHours().stream()
                .map(h -> new OpeningHour(
                        DayOfWeek.valueOf(h.day().toUpperCase()),
                        LocalTime.parse(h.open()),
                        LocalTime.parse(h.close())
                ))
                .toList();

        final Restaurant restaurant = restaurantService.addRestaurant(
                dto.ownerId(),
                dto.name(),
                dto.street(),
                dto.number(),
                dto.postcode(),
                dto.city(),
                dto.country(),
                dto.contactEmail(),
                openingHours,
                dto.logo(),
                dto.type()
        );

        return ResponseEntity.ok(RestaurantDto.fromDomain(restaurant));
    }

    // Updated DTO to handle List of opening hours
    public record AddRestaurantDto(
            UUID ownerId,
            String name,
            String street,
            String number,
            String postcode,
            String city,
            String country,
            String contactEmail,
            List<RestaurantDto.OpeningHourDto> openingHours,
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
    public ResponseEntity<RestaurantDto> getRestaurant(@PathVariable UUID id) {
        return ResponseEntity.ok(
                RestaurantDto.fromDomain(
                        restaurantService.getRestaurant(new RestaurantId(id))
                )
        );
    }

    @PatchMapping("/{id}")
    public RestaurantDto updateOpenStatusNow(@PathVariable UUID id, @RequestBody UpdateStatusDto updateStatusDto) {
        RestaurantId restaurantId = new RestaurantId(id);
        Restaurant restaurant = restaurantService.updateOpenStatusNow(restaurantId, updateStatusDto.status());
        return RestaurantDto.fromDomain(restaurant);
    }
}
