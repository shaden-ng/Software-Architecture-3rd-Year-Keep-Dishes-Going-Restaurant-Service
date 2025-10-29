package be.kdg.sa.restaurantservice;

import be.kdg.sa.restaurantservice.application.DishService;
import be.kdg.sa.restaurantservice.application.MenuService;
import be.kdg.sa.restaurantservice.application.OwnerService;
import be.kdg.sa.restaurantservice.application.RestaurantService;
import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.menu.Menu;
import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.restaurant.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/*@SpringBootTest
@Transactional
class RestaurantIntegrationTest {

    @Autowired
    private OwnerService ownerService;

    @Autowired
    private RestaurantService restaurantService;

    @Autowired
    private DishService dishService;

    @Autowired
    private MenuService menuService;

    private UUID ownerId;
    private UUID restaurantId;
    private Tag halalTag;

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

        halalTag = new Tag(1L,"HALAL");
    }

    @Test
    void ownerCreationAndDuplicateCheck() {
        Owner owner = ownerService.create("Jane Koe", "jane.koe@example.com");
        assertNotNull(owner);

        assertThrows(Exception.class, () -> ownerService.create("Jane2", "jane.koe@example.com"));
    }

    @Test
    void restaurantGetAndUpdateOpenStatus() {
        Restaurant restaurant = restaurantService.getRestaurant(new RestaurantId(restaurantId));
        assertTrue(restaurant.isStatus());

        Restaurant updated = restaurantService.updateOpenStatusNow(new RestaurantId(restaurantId), false);
        assertFalse(updated.isStatus());
    }

    @Test
    void dishDraftCreationAndPublishing() {
        DishDraft draft = dishService.addDishDraft(
                restaurantId,
                "Pizza",
                "Cheese Pizza",
                BigDecimal.valueOf(10.0),
                15,
                Category.MAINDISH,
                List.of(halalTag)
        );

        dishService.scheduleDraftPublish(draft.getId(), LocalDateTime.now().minusSeconds(1));
        dishService.publishDraft(draft.getId());

        List<Dish> dishes = dishService.getDishesByRestaurant(new RestaurantId(restaurantId));
        assertTrue(dishes.stream().anyMatch(d -> d.getName().equals("Pizza")));
    }

    @Test
    void dishLimitExceeded() {
        for (int i = 0; i < 10; i++) {
            DishDraft draft = dishService.addDishDraft(
                    restaurantId,
                    "Dish " + i,
                    "Desc " + i,
                    BigDecimal.valueOf(10 + i),
                    10,
                    Category.MAINDISH,
                    List.of(halalTag)
            );
            dishService.publishDraft(draft.getId());
        }

        DishDraft extraDraft = dishService.addDishDraft(
                restaurantId,
                "Extra Dish",
                "Extra Desc",
                BigDecimal.valueOf(20),
                10,
                Category.MAINDISH,
                List.of(halalTag)
        );

        assertThrows(IllegalStateException.class, () -> dishService.publishDraft(extraDraft.getId()));
    }

    @Test
    void menuCreationAndDishOperations() {
        Menu menu = menuService.createMenu(new RestaurantId(restaurantId), "Lunch Menu");
        assertNotNull(menu);

        DishDraft draft = dishService.addDishDraft(
                restaurantId,
                "Burger",
                "Cheese Burger",
                BigDecimal.valueOf(12),
                15,
                Category.MAINDISH,
                List.of(halalTag)
        );
        Dish dish = dishService.publishDraft(draft.getId());

        menu = menuService.addDishToMenu(menu.getId(), dish.getId());
        assertEquals(1, menu.getDishes().size());

        menu = menuService.removeDishFromMenu(menu.getId(), dish.getId());
        assertEquals(0, menu.getDishes().size());
    }

    @Test
    void menuDishLimitExceeded() {
        Menu menu = menuService.createMenu(new RestaurantId(restaurantId), "Dinner Menu");

        for (int i = 0; i < 10; i++) {
            DishDraft draft = dishService.addDishDraft(
                    restaurantId,
                    "Dish " + i,
                    "Desc " + i,
                    BigDecimal.valueOf(10 + i),
                    10,
                    Category.MAINDISH,
                    List.of(halalTag)
            );
            Dish dish = dishService.publishDraft(draft.getId());
            menuService.addDishToMenu(menu.getId(), dish.getId());
        }

        DishDraft extraDraft = dishService.addDishDraft(
                restaurantId,
                "Extra Dish",
                "Extra Desc",
                BigDecimal.valueOf(20),
                10,
                Category.MAINDISH,
                List.of(halalTag)
        );
        Dish extraDish = dishService.publishDraft(extraDraft.getId());

        assertThrows(IllegalStateException.class,
                () -> menuService.addDishToMenu(menu.getId(), extraDish.getId()));
    }
}*/
