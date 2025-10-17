package be.kdg.sa.restaurantservice;

import be.kdg.sa.restaurantservice.application.DishService;
import be.kdg.sa.restaurantservice.application.OwnerService;
import be.kdg.sa.restaurantservice.application.RestaurantService;
import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.restaurant.OpeningHour;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class RestaurantAndDishIntegrationTest {

    @Autowired
    private RestaurantService restaurantService;

    @Autowired
    private OwnerService ownerService;

    @Autowired
    private DishService dishService;

    private UUID ownerId;
    private UUID restaurantId;

    @BeforeEach
    void setUp() {
        String uniqueEmail = "john.koe@example.com";
        ownerId = ownerService.create("John Koe", uniqueEmail).getId().id();

        Restaurant restaurant = restaurantService.addRestaurant(
                ownerId,
                "Testaurant",
                "Main Street",
                "1",
                "1000",
                "Test City",
                "Belgium",
                "contact@test.com",
                List.of(new OpeningHour(DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(17, 0))),
                "logo.png",
                RestaurantType.FAST_FOOD
        );

        restaurantId = restaurant.getId().id();
    }

    //Restaurant Tests

    @Test
    void testRestaurantCreation() {
        Restaurant fetched = restaurantService.getRestaurant(new RestaurantId(restaurantId));

        assertNotNull(fetched);
        assertEquals("Testaurant", fetched.getName());
        assertEquals(ownerId, fetched.getOwner().getId().id());
    }

    //Dish Tests

    @Test
    void testScheduledDraftPublishing() {
        DishDraft draft1 = dishService.addDishDraft(
                restaurantId,
                "Spaghetti Bolognese",
                "Classic Italian pasta",
                BigDecimal.valueOf(12.5),
                15,
                Category.MAINDISH,
                Tag.CLASSIC
        );

        DishDraft draft2 = dishService.addDishDraft(
                restaurantId,
                "Caesar Salad",
                "Fresh salad with chicken",
                BigDecimal.valueOf(9.5),
                10,
                Category.APPETIZER,
                Tag.CLASSIC
        );

        assertNotNull(draft1.getId());
        assertNotNull(draft2.getId());

        LocalDateTime scheduledTime = LocalDateTime.now().minusSeconds(1);
        DishDraft scheduled1 = dishService.scheduleDraftPublish(draft1.getId(), scheduledTime);
        DishDraft scheduled2 = dishService.scheduleDraftPublish(draft2.getId(), scheduledTime);

        assertNotNull(scheduled1.getScheduledPublishTime());
        assertNotNull(scheduled2.getScheduledPublishTime());

        dishService.publishScheduledDrafts();

        Dish publishedDish1 = dishService.publishDraft(draft1.getId());
        Dish publishedDish2 = dishService.publishDraft(draft2.getId());

        assertEquals("Spaghetti Bolognese", publishedDish1.getName());
        assertEquals("Caesar Salad", publishedDish2.getName());
    }

    @Test
    void testDishLimitExceeded() {
        for (int i = 0; i < 10; i++) {
            DishDraft draft = dishService.addDishDraft(
                    restaurantId,
                    "Dish " + i,
                    "Description " + i,
                    BigDecimal.valueOf(10 + i),
                    10,
                    Category.MAINDISH,
                    Tag.CLASSIC
            );
            dishService.publishDraft(draft.getId());
        }

        List<Dish> dishes = dishService.getDishesByRestaurant(new RestaurantId(restaurantId));
        assertEquals(10, dishes.size(), "Restaurant should have 10 dishes");

        DishDraft extraDraft = dishService.addDishDraft(
                restaurantId,
                "Extra Dish",
                "Extra description",
                BigDecimal.valueOf(20),
                15,
                Category.MAINDISH,
                Tag.CLASSIC
        );

        assertThrows(IllegalStateException.class, () -> dishService.publishDraft(extraDraft.getId()));
    }
}
