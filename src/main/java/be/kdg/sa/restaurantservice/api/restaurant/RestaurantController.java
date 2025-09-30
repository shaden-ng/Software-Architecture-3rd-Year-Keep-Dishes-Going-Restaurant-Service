package be.kdg.sa.restaurantservice.api.restaurant;

import be.kdg.sa.restaurantservice.application.OwnerService;
import be.kdg.sa.restaurantservice.application.RestaurantService;
import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {
    private final OwnerService ownerService;
    private final RestaurantService restaurantService;

    public RestaurantController(final OwnerService ownerService, final RestaurantService restaurantService) {
        this.ownerService = ownerService;
        this.restaurantService = restaurantService;
    }

    @PostMapping()
    public ResponseEntity<RestaurantDto> addRestaurant(@RequestBody AddRestaurantDto dto) {
        final OwnerId ownerid = new OwnerId(dto.ownerId);
        final Owner owner = ownerService.getOwner(ownerid);
        final Restaurant restaurant = restaurantService.addRestaurant(owner, dto.name, dto.street, dto.number, dto.postcode, dto.city, dto.country, dto.contactEmail, dto.openingHours, dto.logo, dto.type);

        final RestaurantDto restaurantDto = RestaurantDto.fromDomain(restaurant);
        return ResponseEntity.ok(restaurantDto);
    }

    public record AddRestaurantDto(UUID ownerId, String name, String street, String number, String postcode,
                                   String city,
                                   String country, String contactEmail, Map<String, String> openingHours, String logo,
                                   RestaurantType type) {

    }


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
    public RestaurantDto  updateOpenStatusNow(@PathVariable UUID id, @RequestBody UpdateOpenStatusDto updateOpenStatusDto) {
        RestaurantId restaurantId = new RestaurantId(id);
//        Optional<Restaurant> restaurant = restaurantService.GetRestaurant(restaurantId);
        Restaurant restaurant = restaurantService.updateOpenStatusNow(restaurantId, updateOpenStatusDto.isOpen());
        return RestaurantDto.fromDomain(restaurant);
    }
}
