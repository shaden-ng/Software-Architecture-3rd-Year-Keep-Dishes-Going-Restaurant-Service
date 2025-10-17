package be.kdg.sa.restaurantservice;

import be.kdg.sa.restaurantservice.application.DishService;
import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dish.DishRepository;
import be.kdg.sa.restaurantservice.domain.dish.Tag;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class DishServiceIntegrationScheduleTest {

    @Autowired
    private DishService dishService;


    @Test
    void testScheduledDraftPublishing() {
        UUID restaurantId = UUID.fromString("68ddf4c3-c972-45c9-8977-6ebb7e3b8164");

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

        Dish publishedDish = dishService.publishDraft(draft1.getId());
        Dish publishedDish2 = dishService.publishDraft(draft2.getId());
        assertEquals("Spaghetti Bolognese", publishedDish.getName());
        assertEquals("Caesar Salad", publishedDish2.getName());
    }
}
