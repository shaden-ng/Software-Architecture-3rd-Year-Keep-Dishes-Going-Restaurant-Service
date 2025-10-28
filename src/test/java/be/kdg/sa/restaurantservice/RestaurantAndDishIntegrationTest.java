package be.kdg.sa.restaurantservice;

import be.kdg.sa.restaurantservice.application.DishService;
import be.kdg.sa.restaurantservice.application.OwnerService;
import be.kdg.sa.restaurantservice.application.RestaurantService;
import be.kdg.sa.restaurantservice.domain.AlreadyExistsException;
import be.kdg.sa.restaurantservice.domain.NotFoundException;
import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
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
        ownerId = ownerService.create("John Koe", "john.koe@example.com").getId().id();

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

    // OwnerService Tests

    @Test
    void testOwnerCreationAndGetAllOwners() {
        Owner newOwner = ownerService.create("Jane Doe", "jane.doe@example.com");
        assertNotNull(newOwner);
        assertTrue(ownerService.getAllOwners().stream().anyMatch(o -> o.getId().equals(newOwner.getId())));
    }

    @Test
    void testOwnerGetOwnerNotFound() {
        OwnerId randomId = new OwnerId(UUID.randomUUID());
        NotFoundException exception = assertThrows(NotFoundException.class, () ->
                ownerService.getOwner(randomId)
        );
        assertTrue(exception.getMessage().contains("Owner Not Found"));
    }

    @Test
    void testOwnerDuplicateEmail() {
        ownerService.create("Alice", "alice@example.com");
        assertThrows(AlreadyExistsException.class, () ->
                ownerService.create("Alice2", "alice@example.com"));
    }

    // RestaurantService Tests

    @Test
    void testGetAllRestaurantsWithOpeningHours() {
        assertFalse(restaurantService.getAllRestaurantsWithOpeningHours().isEmpty());
    }

    @Test
    void testUpdateOpenStatusNow() {
        Restaurant restaurant = restaurantService.getRestaurant(new RestaurantId(restaurantId));
        assertTrue(restaurant.isStatus());

        restaurantService.updateOpenStatusNow(new RestaurantId(restaurantId)); //TODO refactored, should check if correct

        Restaurant updated = restaurantService.getRestaurant(new RestaurantId(restaurantId));
        assertFalse(updated.isStatus());
    }

    @Test
    void testAddRestaurantAlreadyExists() {
        assertThrows(AlreadyExistsException.class, () ->
                restaurantService.addRestaurant(
                        ownerId,
                        "Another",
                        "Street",
                        "2",
                        "2000",
                        "City",
                        "Belgium",
                        "test@test.com",
                        List.of(),
                        "logo2.png",
                        RestaurantType.FAST_FOOD
                ));
    }

    // DishService Tests

    @Test
    void testScheduledDraftPublishing() {
        DishDraft draft1 = dishService.addDishDraft(
                restaurantId,
                "Spaghetti",
                "Classic pasta",
                BigDecimal.valueOf(12.5),
                15,
                Category.MAINDISH,
                Tag.CLASSIC
        );
        LocalDateTime scheduledTime = LocalDateTime.now().minusSeconds(1);
        dishService.scheduleDraftPublish(draft1.getId(), scheduledTime);
        dishService.publishScheduledDrafts();
        Dish published = dishService.publishDraft(draft1.getId());
        assertEquals("Spaghetti", published.getName());
    }

    @Test
    void testDishLimitExceeded() {
        for (int i = 0; i < 10; i++) {
            DishDraft draft = dishService.addDishDraft(
                    restaurantId,
                    "Dish " + i,
                    "Desc " + i,
                    BigDecimal.valueOf(10 + i),
                    10,
                    Category.MAINDISH,
                    Tag.CLASSIC
            );
            dishService.publishDraft(draft.getId());
        }

        DishDraft extraDraft = dishService.addDishDraft(
                restaurantId,
                "Extra Dish",
                "Extra desc",
                BigDecimal.valueOf(20),
                15,
                Category.MAINDISH,
                Tag.CLASSIC
        );
        assertThrows(IllegalStateException.class, () -> dishService.publishDraft(extraDraft.getId()));
    }
}
