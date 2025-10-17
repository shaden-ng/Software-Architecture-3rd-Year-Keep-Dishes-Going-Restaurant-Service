package be.kdg.sa.restaurantservice;

import be.kdg.sa.restaurantservice.application.DishService;
import be.kdg.sa.restaurantservice.application.RestaurantService;
import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.domain.dishDraft.*;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.priceCategory.PriceCriteriaContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class DishServiceUnitTest {

    private DishRepository dishRepository;
    private DishDraftRepository dishDraftRepository;
    private RestaurantService restaurantService;
    private PriceCriteriaContext priceCriteriaContext;

    private DishService dishService;

    private RestaurantId restaurantId;

    @BeforeEach
    void setUp() {
        dishRepository = mock(DishRepository.class);
        dishDraftRepository = mock(DishDraftRepository.class);
        restaurantService = mock(RestaurantService.class);
        priceCriteriaContext = mock(PriceCriteriaContext.class);

        when(priceCriteriaContext.calculatePriceCategory(anyList())).thenReturn("MEDIUM");

        dishService = new DishService(dishRepository, dishDraftRepository, restaurantService, priceCriteriaContext);

        restaurantId = new RestaurantId(UUID.randomUUID());
        Restaurant restaurant = new Restaurant(
                restaurantId,
                "Testaurant",
                "Street",
                "1",
                "1000",
                "City",
                "Country",
                "contact@test.com",
                Collections.emptyList(),
                "logo.png",
                true,
                false,
                null,
                null
        );
        when(restaurantService.getRestaurant(restaurantId)).thenReturn(restaurant);
    }

    @Test
    void givenDraft_thenPublishingCreatesNewDish() {
        // Arrange
        DishDraftId draftId = new DishDraftId(UUID.randomUUID());
        DishDraft draft = new DishDraft(
                draftId,
                restaurantId,
                "Pasta Carbonara",
                "Creamy pasta with bacon",
                new BigDecimal("12.50"),
                Integer.valueOf(15),
                Category.MAINDISH,
                Tag.SPICY,
                LocalDateTime.now(),
                LocalDateTime.now(),
                null,
                LocalDateTime.now().plusMinutes(5)
        );
        when(dishDraftRepository.GetDishDraft(draftId)).thenReturn(Optional.of(draft));

        // Act
        Dish published = dishService.publishDraft(draftId);

        // Assert
        assertThat(published.getName()).isEqualTo("Pasta Carbonara");
        assertThat(published.getAvailability()).isEqualTo(DishAvailability.AVAILABLE);
        verify(dishDraftRepository, times(1)).AddDishDraft(draft);
        verify(dishRepository, times(1)).AddDish(published);
    }

    @Test
    void givenDraftForExistingDish_thenPublishingUpdatesDish() {
        // Arrange
        DishId existingDishId = new DishId(UUID.randomUUID());
        Dish existingDish = new Dish(
                existingDishId,
                restaurantId,
                "Pasta Carbonara",
                "Old description",
                new BigDecimal("10.00"),
                Integer.valueOf(12),
                Category.MAINDISH,
                Tag.CLASSIC,
                DishAvailability.AVAILABLE,
                LocalDateTime.now()
        );
        when(dishRepository.getDishById(existingDishId)).thenReturn(Optional.of(existingDish));

        DishDraftId draftId = new DishDraftId(UUID.randomUUID());
        DishDraft draft = new DishDraft(
                draftId,
                restaurantId,
                "Pasta Carbonara",
                "Creamy pasta with bacon",
                new BigDecimal("12.50"),
                Integer.valueOf(15),
                Category.MAINDISH,
                Tag.SPICY,
                LocalDateTime.now(),
                LocalDateTime.now(),
                existingDishId,
                LocalDateTime.now().plusMinutes(5)
        );
        when(dishDraftRepository.GetDishDraft(draftId)).thenReturn(Optional.of(draft));

        // Act
        Dish updatedDish = dishService.publishDraft(draftId);

        // Assert
        assertThat(updatedDish.getId()).isEqualTo(existingDishId);
        assertThat(updatedDish.getDescription()).isEqualTo("Creamy pasta with bacon");
        assertThat(updatedDish.getPrice()).isEqualByComparingTo(new BigDecimal("12.50"));
        assertThat(updatedDish.getTag()).isEqualTo(Tag.SPICY);

        verify(dishDraftRepository, times(1)).AddDishDraft(draft);
        verify(dishRepository, times(1)).saveDish(existingDish);
    }

    @Test
    void givenDish_thenUpdateAvailability() {
        // Arrange
        DishId dishId = new DishId(UUID.randomUUID());
        Dish dish = new Dish(
                dishId,
                restaurantId,
                "Burger",
                "Juicy beef burger",
                new BigDecimal("8.99"),
                Integer.valueOf(10),
                Category.MAINDISH,
                Tag.CLASSIC,
                DishAvailability.AVAILABLE,
                LocalDateTime.now()
        );
        when(dishRepository.getDishById(dishId)).thenReturn(Optional.of(dish));
        when(dishRepository.saveDish(dish)).thenReturn(dish);

        // Act
        Dish updated = dishService.updateAvailability(dishId, DishAvailability.OUT_OF_STOCK);

        // Assert
        assertThat(updated.getAvailability()).isEqualTo(DishAvailability.OUT_OF_STOCK);
        verify(dishRepository, times(1)).saveDish(dish);
    }

    @Test
    void givenDraft_thenSchedulePublishing() {
        // Arrange
        DishDraftId draftId = new DishDraftId(UUID.randomUUID());
        DishDraft draft = new DishDraft(
                draftId,
                restaurantId,
                "Caesar Salad",
                "Fresh salad with chicken",
                new BigDecimal("9.50"),
                Integer.valueOf(10),
                Category.APPETIZER,
                Tag.CLASSIC,
                LocalDateTime.now(),
                LocalDateTime.now(),
                null,
                null
        );
        when(dishDraftRepository.GetDishDraft(draftId)).thenReturn(Optional.of(draft));
        when(dishDraftRepository.AddDishDraft(any())).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        LocalDateTime scheduledTime = LocalDateTime.now().plusMinutes(5);
        DishDraft scheduledDraft = dishService.scheduleDraftPublish(draftId, scheduledTime);

        // Assert
        assertThat(scheduledDraft.getScheduledPublishTime()).isEqualTo(scheduledTime);
        verify(dishDraftRepository, times(1)).AddDishDraft(any());
    }
}
