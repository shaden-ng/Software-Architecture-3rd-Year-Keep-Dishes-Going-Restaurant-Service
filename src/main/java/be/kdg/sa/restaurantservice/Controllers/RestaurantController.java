package be.kdg.sa.restaurantservice.Controllers;

import be.kdg.sa.restaurantservice.Services.RestaurantService;
import be.kdg.sa.restaurantservice.domain.Restaurant;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    private final RestaurantService service;

    public RestaurantController(RestaurantService service) {
        this.service = service;
    }

    @PostMapping("/assign/{ownerId}")
    public Restaurant assign(@PathVariable Long ownerId, @RequestBody Restaurant restaurant) {
        return service.assignRestaurantToOwner(ownerId, restaurant);
    }
}

