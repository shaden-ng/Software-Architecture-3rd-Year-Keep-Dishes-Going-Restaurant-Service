package be.kdg.sa.restaurantservice.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class HomeController {

    @GetMapping("/")
    public String home() {
        return "🍽️ Welcome to the Restaurant Service!";
    }
}
