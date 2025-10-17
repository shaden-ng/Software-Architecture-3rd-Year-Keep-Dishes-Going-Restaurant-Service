package be.kdg.sa.restaurantservice;

import be.kdg.sa.restaurantservice.application.DishService;
import be.kdg.sa.restaurantservice.application.OwnerService;
import be.kdg.sa.restaurantservice.application.RestaurantService;
import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraftId;
import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import be.kdg.sa.restaurantservice.domain.restaurant.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RestaurantServiceCountUnpublishedDishesTest {

    private RestaurantRepository restaurantRepository;
    private OwnerService ownerService;
    private RestaurantService restaurantService;

    @BeforeEach
    void setUp() {
        restaurantRepository = mock(RestaurantRepository.class);
        ownerService = mock(OwnerService.class);
        restaurantService = new RestaurantService(ownerService, restaurantRepository);
    }

    @Test
    void testGetDraftsMinusDishesCount() {
        // Arrange
        RestaurantId restaurantId = new RestaurantId(UUID.randomUUID());
        Owner owner = new Owner(
                new OwnerId(UUID.randomUUID()),
                "John Doe",
                "john.doe@example.com"
        );

        List<DishDraft> drafts = Arrays.asList(
                new DishDraft(
                        new DishDraftId(UUID.randomUUID()),
                        restaurantId,
                        "Draft 1",
                        "Draft description 1",
                        new BigDecimal("9.99"),
                        Integer.valueOf(15),
                        Category.MAINDISH,
                        Tag.VEGAN,
                        LocalDateTime.now().minusDays(1),
                        LocalDateTime.now(),
                        null,
                        null
                ),
                new DishDraft(
                        new DishDraftId(UUID.randomUUID()),
                        restaurantId,
                        "Draft 2",
                        "Draft description 2",
                        new BigDecimal("12.99"),
                        Integer.valueOf(20),
                        Category.MAINDISH,
                        Tag.SPICY,
                        LocalDateTime.now().minusDays(2),
                        LocalDateTime.now(),
                        null,
                        null
                ),
                new DishDraft(
                        new DishDraftId(UUID.randomUUID()),
                        restaurantId,
                        "Draft 3",
                        "Draft description 3",
                        new BigDecimal("7.99"),
                        Integer.valueOf(10),
                        Category.DESSERT,
                        Tag.CLASSIC,
                        LocalDateTime.now().minusHours(5),
                        LocalDateTime.now(),
                        null,
                        null
                )
        );

        List<Dish> dishes = Arrays.asList(
                new Dish(
                        new DishId(UUID.randomUUID()),
                        restaurantId,
                        "Dish 1",
                        "Dish description 1",
                        new BigDecimal("14.99"),
                        25,
                        Category.MAINDISH,
                        Tag.SPICY,
                        DishAvailability.AVAILABLE,
                        LocalDateTime.now().minusDays(1)
                ),
                new Dish(
                        new DishId(UUID.randomUUID()),
                        restaurantId,
                        "Dish 2",
                        "Dish description 2",
                        new BigDecimal("11.99"),
                        18,
                        Category.APPETIZER,
                        Tag.VEGAN,
                        DishAvailability.AVAILABLE,
                        LocalDateTime.now().minusDays(2)
                )
        );

        Restaurant restaurant = new Restaurant(
                restaurantId,
                "Test Restaurant",
                "Main Street",
                "123",
                "1234",
                "Test City",
                "Test Country",
                "contact@test.com",
                new ArrayList<>(List.of(
                        new OpeningHour(DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(17, 0))
                )),
                "logo.png",
                true,
                false,
                owner,
                RestaurantType.FAST_FOOD
        );

        restaurant.getDrafts().addAll(drafts);
        restaurant.getDishes().addAll(dishes);

        when(restaurantRepository.getRestaurant(restaurantId)).thenReturn(Optional.of(restaurant));

        // Act
        int unpublishedCount = restaurantService.getUnpublishedCount(restaurantId);

        // Assert
        assertEquals(1, unpublishedCount, "Drafts minus dishes should equal 1");
        verify(restaurantRepository, times(1)).getRestaurant(restaurantId);
    }

    @Test
    void testGetDraftsMinusDishesCount_emptyLists() {
        // Arrange
        RestaurantId restaurantId = new RestaurantId(UUID.randomUUID());
        Owner owner = new Owner(new OwnerId(UUID.randomUUID()), "John Doe", "johndoe@mail.com");

        Restaurant restaurant = new Restaurant(
                restaurantId,
                "Empty Restaurant",
                "Empty Street",
                "0",
                "0000",
                "Nowhere",
                "Nowhere Land",
                "empty@test.com",
                new ArrayList<>(List.of(
                        new OpeningHour(DayOfWeek.MONDAY, LocalTime.of(1, 0), LocalTime.of(17, 0))
                )),
                "logo.png",
                true,
                false,
                owner,
                RestaurantType.FAST_FOOD
        );

        when(restaurantRepository.getRestaurant(restaurantId)).thenReturn(Optional.of(restaurant));

        // Act
        int unpublishedCount = restaurantService.getUnpublishedCount(restaurantId);

        // Assert
        assertEquals(0, unpublishedCount, "Drafts min dishes should equal 0 for empty lists");
    }

    @Test
    void testPublishingDraftUpdatesExistingDish() {
        // Arrange
        RestaurantId restaurantId = new RestaurantId(UUID.randomUUID());
        Owner owner = new Owner(new OwnerId(UUID.randomUUID()), "John Doe", "johndoe@mail.com");

        DishId existingDishId = new DishId(UUID.randomUUID());
        Dish existingDish = new Dish(
                existingDishId,
                restaurantId,
                "Old Dish",
                "Old Description",
                new BigDecimal("10.00"),
                12,
                Category.MAINDISH,
                Tag.CLASSIC,
                DishAvailability.AVAILABLE,
                LocalDateTime.now()
        );

        Restaurant restaurant = new Restaurant(
                restaurantId,
                "Test Restaurant",
                "Main Street",
                "123",
                "1234",
                "Test City",
                "Test Country",
                "contact@test.com",
                new ArrayList<>(List.of(
                        new OpeningHour(DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(17, 0))
                )),
                "logo.png",
                true,
                false,
                owner,
                RestaurantType.FAST_FOOD
        );

        restaurant.getDishes().add(existingDish);

        DishDraft draft = new DishDraft(
                new DishDraftId(UUID.randomUUID()),
                restaurantId,
                "Updated Dish",
                "New Description",
                new BigDecimal("12.50"),
                Integer.valueOf(15),
                Category.MAINDISH,
                Tag.SPICY,
                LocalDateTime.now(),
                LocalDateTime.now(),
                existingDishId,
                null
        );


        restaurant.getDrafts().add(draft);

        when(restaurantRepository.getRestaurant(restaurantId)).thenReturn(Optional.of(restaurant));

        // Act
        int unpublishedCountBefore = restaurantService.getUnpublishedCount(restaurantId);

        existingDish.updateFromDraft(draft);
        draft.markUpdated();

        int unpublishedCountAfter = restaurantService.getUnpublishedCount(restaurantId);

        // Assert
        assertEquals(0, unpublishedCountAfter, "After publishing, drafts minus dishes should be 0");
        assertEquals("Updated Dish", existingDish.getName());
        assertEquals("New Description", existingDish.getDescription());
        assertEquals(new BigDecimal("12.50"), existingDish.getPrice());
    }
}
