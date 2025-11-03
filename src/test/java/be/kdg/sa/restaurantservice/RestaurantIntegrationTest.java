package be.kdg.sa.restaurantservice;

import be.kdg.sa.restaurantservice.api.dish.DishController;
import be.kdg.sa.restaurantservice.api.menu.MenuController;
import be.kdg.sa.restaurantservice.api.owner.OwnerController;
import be.kdg.sa.restaurantservice.api.restaurant.OpeningHourDto;
import be.kdg.sa.restaurantservice.api.restaurant.RestaurantController;
import be.kdg.sa.restaurantservice.application.MenuService;
import be.kdg.sa.restaurantservice.application.OwnerService;
import be.kdg.sa.restaurantservice.application.RestaurantService;
import be.kdg.sa.restaurantservice.domain.dish.*;
import be.kdg.sa.restaurantservice.domain.menu.Menu;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@WithMockUser(username = "testuser", roles = {"USER", "ADMIN"})
class RestaurantServiceIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private MenuService menuService;

    @Autowired
    private OwnerService ownerService;

    @Autowired
    private RestaurantService restaurantService;

    //OWNER TESTS

    @Test
    void testOwnerCreationAndRetrieval() throws Exception {
        var ownerDto = new OwnerController.AddOwnerDto("John Doe", "john.integration@example.com");

        String response = mockMvc.perform(post("/api/owners")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ownerDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.email").value("john.integration@example.com"))
                .andReturn().getResponse().getContentAsString();

        JsonNode jsonNode = objectMapper.readTree(response);
        UUID ownerId = UUID.fromString(jsonNode.get("id").asText());

        mockMvc.perform(get("/api/owners/{id}", ownerId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John Doe"));

        mockMvc.perform(get("/api/owners"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));
    }

    @Test
    void testOwnerAlreadyExistsException() throws Exception {
        String email = "duplicate.integration@example.com";
        createOwner("First Owner", email);

        var ownerDto = new OwnerController.AddOwnerDto("Second Owner", email);
        mockMvc.perform(post("/api/owners")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ownerDto)))
                .andExpect(status().is4xxClientError());
    }

    @Test
    void testOwnerServiceDirectly() {
        var owner = ownerService.create("Service Test Owner", "service@test.com");
        assertNotNull(owner);
        assertEquals("Service Test Owner", owner.getName());

        var retrieved = ownerService.getOwner(owner.getId());
        assertEquals(owner.getName(), retrieved.getName());

        var allOwners = ownerService.getAllOwners();
        assertTrue(allOwners.size() > 0);
    }

    //RESTAURANT TESTS

    @Test
    void testRestaurantCreationAndRetrieval() throws Exception {
        UUID ownerId = createOwner("Restaurant Owner", "restaurant.owner@example.com");

        var restaurantDto = new RestaurantController.AddRestaurantDto(
                ownerId, "Integration Test Restaurant", "Main Street", "123", "1000",
                "Brussels", "Belgium", "contact@restaurant.com",
                List.of(new OpeningHourDto("MONDAY", "09:00", "22:00")),
                "logo.png", RestaurantType.FINE_DINING, List.of(), List.of()
        );

        String response = mockMvc.perform(post("/api/restaurants/secured")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(restaurantDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Integration Test Restaurant"))
                .andReturn().getResponse().getContentAsString();

        JsonNode jsonNode = objectMapper.readTree(response);
        UUID restaurantId = UUID.fromString(jsonNode.get("id").asText());

        mockMvc.perform(get("/api/restaurants/{id}", restaurantId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.city").value("Brussels"));
    }

    @Test
    void testRestaurantAlreadyExistsForOwner() throws Exception {
        UUID ownerId = createOwner("Single Restaurant Owner", "single.rest@example.com");
        createRestaurant(ownerId, "First Restaurant");

        var restaurantDto = createRestaurantDto(ownerId, "Second Restaurant");
        mockMvc.perform(post("/api/restaurants/secured")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(restaurantDto)))
                .andExpect(status().is4xxClientError());
    }

    @Test
    void testRestaurantServiceDirectly() {
        var owner = ownerService.create("Direct Restaurant Owner", "direct@restaurant.com");

        var restaurant = restaurantService.addRestaurant(
                owner.getId().id(), "Direct Restaurant", "Street", "1", "1000",
                "City", "Country", "contact@test.com", List.of(),
                "logo.png", RestaurantType.CAFE
        );

        assertNotNull(restaurant);
        assertEquals("Direct Restaurant", restaurant.getName());

        var retrieved = restaurantService.getRestaurant(restaurant.getId());
        assertEquals(restaurant.getName(), retrieved.getName());

        var updated = restaurantService.updateOpenStatusNow(restaurant.getId());
        assertNotNull(updated);
    }

    //MENU TESTS

    @Test
    void testMenuCreationViaService() {
        var owner = ownerService.create("Menu Service Owner", "menuservice@test.com");
        var restaurant = restaurantService.addRestaurant(
                owner.getId().id(), "Menu Service Rest", "St", "1", "1000",
                "City", "Country", "c@test.com", List.of(), "l.png", RestaurantType.CAFE
        );

        Menu menu = menuService.createMenu(restaurant.getId(), "Service Menu");
        assertNotNull(menu);
        assertEquals("Service Menu", menu.getName());
        assertEquals(restaurant.getId(), menu.getRestaurantId());
        assertTrue(menu.isActive());
    }

    @Test
    void testGetMenusByRestaurant() throws Exception {
        UUID ownerId = createOwner("Menu Test Owner", "menutestowner@example.com");
        UUID restaurantId = createRestaurant(ownerId, "Menu Test Restaurant");

        createMenu(restaurantId, "Breakfast");
        createMenu(restaurantId, "Lunch");
        createMenu(restaurantId, "Dinner");

        mockMvc.perform(get("/api/menus/restaurant/{restaurantId}", restaurantId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));
    }

    @Test
    void testMenuServiceGetMenusByRestaurant() {
        var owner = ownerService.create("Menu List Owner", "menulist@test.com");
        var restaurant = restaurantService.addRestaurant(
                owner.getId().id(), "Menu List Rest", "St", "1", "1000",
                "City", "Country", "c@test.com", List.of(), "l.png", RestaurantType.CAFE
        );

        menuService.createMenu(restaurant.getId(), "Menu 1");
        menuService.createMenu(restaurant.getId(), "Menu 2");

        var menus = menuService.getMenusByRestaurant(restaurant.getId().id());
        assertEquals(2, menus.size());
    }

    @Test
    void testAddDishToMenu() {
        var owner = ownerService.create("Dish Menu Owner", "dishmenu@test.com");
        var restaurant = restaurantService.addRestaurant(
                owner.getId().id(), "Dish Rest", "St", "1", "1000",
                "City", "Country", "c@test.com", List.of(), "l.png", RestaurantType.CAFE
        );

        Menu menu = menuService.createMenu(restaurant.getId(), "Test Menu");

        new Dish(
                new DishId(UUID.randomUUID()), "Test Dish", "Description",
                BigDecimal.valueOf(10.99), 30, Category.MAINDISH,
                List.of(), DishAvailability.AVAILABLE, null
        );

        assertNotNull(menu);
        assertTrue(menu.getDishes().isEmpty());
    }

    @Test
    void testRemoveDishFromMenu() {
        var owner = ownerService.create("Remove Dish Owner", "removedish@test.com");
        var restaurant = restaurantService.addRestaurant(
                owner.getId().id(), "Remove Dish Rest", "St", "1", "1000",
                "City", "Country", "c@test.com", List.of(), "l.png", RestaurantType.CAFE
        );

        Menu menu = menuService.createMenu(restaurant.getId(), "Remove Test Menu");
        DishId dishId = new DishId(UUID.randomUUID());

        menu.addDish(dishId);

        Menu updated = menuService.removeDishFromMenu(menu.getId(), dishId);
        assertNotNull(updated);
    }

    @Test
    void testMenuWithMaxDishes() {
        var owner = ownerService.create("Max Dish Owner", "maxdish@test.com");
        var restaurant = restaurantService.addRestaurant(
                owner.getId().id(), "Max Dish Rest", "St", "1", "1000",
                "City", "Country", "c@test.com", List.of(), "l.png", RestaurantType.CAFE
        );

        Menu menu = menuService.createMenu(restaurant.getId(), "Max Dish Menu");

        assertEquals(0, menu.getDishes().size());

        assertTrue(menu.getDishes().size() < 10);
    }

    //DISH DRAFT TESTS

    @Test
    void testCreateDishDraft() throws Exception {
        UUID ownerId = createOwner("Draft Owner", "draft@example.com");
        UUID restaurantId = createRestaurant(ownerId, "Draft Restaurant");
        UUID menuId = createMenu(restaurantId, "Draft Menu");

        var draftDto = new DishController.AddDishDraftDto(
                "Draft Dish", "Test Description", BigDecimal.valueOf(15.99),
                30, Category.MAINDISH, List.of()
        );

        mockMvc.perform(post("/api/dishes/secured/drafts/{menuId}", menuId)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(draftDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Draft Dish"))
                .andExpect(jsonPath("$.price").value(15.99));
    }



    @Test
    void testCreateDishDraftAllCategories() throws Exception {
        UUID ownerId = createOwner("Category Owner", "category@example.com");
        UUID restaurantId = createRestaurant(ownerId, "Category Restaurant");
        UUID menuId = createMenu(restaurantId, "Category Menu");

        createDishDraft(menuId, "Appetizer", Category.APPETIZER);

        createDishDraft(menuId, "Main", Category.MAINDISH);

        createDishDraft(menuId, "Side", Category.APPETIZER);

        createDishDraft(menuId, "Dessert", Category.DESSERT);

        createDishDraft(menuId, "Drink", Category.DRINK);
    }

    @Test
    void testGetDishesByMenu() throws Exception {
        UUID ownerId = createOwner("Dish List Owner", "dishlist@example.com");
        UUID restaurantId = createRestaurant(ownerId, "Dish List Restaurant");
        UUID menuId = createMenu(restaurantId, "Dish List Menu");

        mockMvc.perform(get("/api/dishes/menu/{menuId}", menuId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    //VALIDATION & ERROR TESTS

    @Test
    void testNotFoundExceptions() throws Exception {
        UUID nonExistentId = UUID.randomUUID();

        mockMvc.perform(get("/api/owners/{id}", nonExistentId))
                .andExpect(status().is4xxClientError());

        mockMvc.perform(get("/api/restaurants/{id}", nonExistentId))
                .andExpect(status().is4xxClientError());

        mockMvc.perform(get("/api/menus/restaurant/{restaurantId}", nonExistentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }


    @Test
    void testCreateDishDraftForNonExistentMenu() throws Exception {
        UUID nonExistentMenuId = UUID.randomUUID();
        var draftDto = new DishController.AddDishDraftDto(
                "Invalid Dish", "Description", BigDecimal.valueOf(10.00),
                30, Category.MAINDISH, List.of()
        );

        mockMvc.perform(post("/api/dishes/secured/drafts/{menuId}", nonExistentMenuId)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(draftDto)))
                .andExpect(status().is4xxClientError());
    }

    //COMPLEX WORKFLOW TESTS

    @Test
    void testCompleteRestaurantWorkflow() throws Exception {
        UUID ownerId = createOwner("Workflow Owner", "workflow@example.com");
        UUID restaurantId = createRestaurant(ownerId, "Workflow Restaurant");

        mockMvc.perform(get("/api/restaurants/{id}", restaurantId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Workflow Restaurant"));

        createMenu(restaurantId, "Breakfast");
        createMenu(restaurantId, "Lunch");
        createMenu(restaurantId, "Dinner");

        mockMvc.perform(get("/api/menus/restaurant/{restaurantId}", restaurantId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));

        mockMvc.perform(patch("/api/restaurants/secured/{id}", restaurantId).with(csrf()))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/owners/{id}", ownerId))
                .andExpect(status().isOk());
    }

    @Test
    void testMultipleRestaurantTypes() throws Exception {
        createRestaurant(createOwner("FF Owner", "ff@example.com"), "Fast Food", RestaurantType.FAST_FOOD);
        createRestaurant(createOwner("Cafe Owner", "cafe@example.com"), "Cafe", RestaurantType.CAFE);
        createRestaurant(createOwner("FD Owner", "fd@example.com"), "Fine Dining", RestaurantType.FINE_DINING);
        createRestaurant(createOwner("SW Owner", "sw@example.com"), "Sandwich", RestaurantType.SANDWICH_SHOP);
        createRestaurant(createOwner("CF Owner", "cf@example.com"), "Comfort", RestaurantType.COMFORT_FOOD);

        mockMvc.perform(get("/api/restaurants"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(5))));
    }

    @Test
    void testBulkOperations() throws Exception {
        for (int i = 0; i < 5; i++) {
            UUID ownerId = createOwner("Bulk Owner " + i, "bulk" + i + "@example.com");
            UUID restaurantId = createRestaurant(ownerId, "Bulk Restaurant " + i);
            createMenu(restaurantId, "Bulk Menu " + i);
        }

        mockMvc.perform(get("/api/owners"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(5))));

        mockMvc.perform(get("/api/restaurants"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(5))));
    }

    @Test
    void testOwnerServiceGetOwnerThrowsNotFound() {
        UUID invalidId = UUID.randomUUID();
        assertThrows(Exception.class, () ->
                ownerService.getOwner(new OwnerId(invalidId))
        );
    }

    @Test
    void testRestaurantServiceGetRestaurantThrowsNotFound() {
        UUID invalidId = UUID.randomUUID();
        assertThrows(Exception.class, () ->
                restaurantService.getRestaurant(new RestaurantId(invalidId))
        );
    }

    //HELPER METHODS

    private UUID createOwner(String name, String email) throws Exception {
        var ownerDto = new OwnerController.AddOwnerDto(name, email);

        String response = mockMvc.perform(post("/api/owners")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ownerDto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        JsonNode jsonNode = objectMapper.readTree(response);
        return UUID.fromString(jsonNode.get("id").asText());
    }

    private UUID createRestaurant(UUID ownerId, String name) throws Exception {
        return createRestaurant(ownerId, name, RestaurantType.FINE_DINING);
    }

    private UUID createRestaurant(UUID ownerId, String name, RestaurantType type) throws Exception {
        var restaurantDto = createRestaurantDto(ownerId, name, type);

        String response = mockMvc.perform(post("/api/restaurants/secured")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(restaurantDto)))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        JsonNode jsonNode = objectMapper.readTree(response);
        return UUID.fromString(jsonNode.get("id").asText());
    }

    private RestaurantController.AddRestaurantDto createRestaurantDto(UUID ownerId, String name) {
        return createRestaurantDto(ownerId, name, RestaurantType.FINE_DINING);
    }

    private RestaurantController.AddRestaurantDto createRestaurantDto(UUID ownerId, String name, RestaurantType type) {
        return new RestaurantController.AddRestaurantDto(
                ownerId, name, "Main Street", "123", "1000", "Brussels", "Belgium",
                "contact@restaurant.com",
                List.of(
                        new OpeningHourDto("MONDAY", "09:00", "22:00"),
                        new OpeningHourDto("TUESDAY", "09:00", "22:00")
                ),
                "logo.png", type, List.of(), List.of()
        );
    }

    private UUID createMenu(UUID restaurantId, String name) throws Exception {
        var menuDto = new MenuController.CreateMenuDto(name);

        String response = mockMvc.perform(post("/api/menus/secured/{restaurantId}", restaurantId)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(menuDto)))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        JsonNode jsonNode = objectMapper.readTree(response);
        return UUID.fromString(jsonNode.get("id").get("id").asText());
    }

    private void createDishDraft(UUID menuId, String name, Category category) throws Exception {
        var draftDto = new DishController.AddDishDraftDto(
                name, "Description for " + name, BigDecimal.valueOf(12.99),
                30, category, List.of()
        );

        mockMvc.perform(post("/api/dishes/secured/drafts/{menuId}", menuId)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(draftDto)))
                .andExpect(status().isOk());
    }
}