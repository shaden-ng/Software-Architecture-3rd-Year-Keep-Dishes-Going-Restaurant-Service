/*
 Owners
*/
INSERT INTO owners (id, name, email)
VALUES
    ('550e8400-e29b-41d4-a716-446655440001', 'Shaden Ng', 'shaden@gmail.com'),
    ('550e8400-e29b-41d4-a716-446655440002', 'John Doe', 'john.doe@example.com'),
    ('550e8400-e29b-41d4-a716-446655440003', 'Alice Pasta', 'alice@pastapalace.com'),
    ('550e8400-e29b-41d4-a716-446655440004', 'Bob Burger', 'bob@burgerbarn.com'),
    ('550e8400-e29b-41d4-a716-446655440005', 'Charlie Sushi', 'charlie@sushicentral.com'),
    ('550e8400-e29b-41d4-a716-446655440006', 'Diana Taco', 'diana@tacotown.com'),
    ('550e8400-e29b-41d4-a716-446655440007', 'Ethan Pizza', 'ethan@pizzaplanet.com');

/*
 Tags
*/
INSERT INTO tags (id, name)
VALUES
    (1, 'CLASSIC'),
    (2, 'SPICY'),
    (3, 'VEGETARIAN'),
    (4, 'VEGAN');

/*
 Restaurants
*/
INSERT INTO restaurants (id, name, street, number, postcode, city, country, contact_email, logo, status, approved, owner_id, type, price_category)
VALUES
    ('550e8400-e29b-41d4-a716-446655441001', 'Jollibee', 'Balibago', '129', '09094', 'Angeles City', 'Philippines', 'shaden@gmail.com', 'logo.png', TRUE, TRUE, '550e8400-e29b-41d4-a716-446655440001', 'FAST_FOOD', 'Unknown'),
    ('550e8400-e29b-41d4-a716-446655441002', 'Pasta Palace', 'Main Street', '42', '12345', 'Springfield', 'USA', 'info@pastapalace.com', 'logo.png', TRUE, FALSE, '550e8400-e29b-41d4-a716-446655440002', 'CAFE', 'Unknown'),
    ('550e8400-e29b-41d4-a716-446655441003', 'Burger Barn', 'Burger Lane', '7', '23456', 'Shelbyville', 'USA', 'info@burgerbarn.com', 'burger.png', TRUE, TRUE, '550e8400-e29b-41d4-a716-446655440004', 'FAST_FOOD', 'Unknown'),
    ('550e8400-e29b-41d4-a716-446655441004', 'Sushi Central', 'Ocean Avenue', '88', '34567', 'Capital City', 'USA', 'info@sushicentral.com', 'sushi.png', TRUE, TRUE, '550e8400-e29b-41d4-a716-446655440005', 'FINE_DINING', 'Unknown'),
    ('550e8400-e29b-41d4-a716-446655441005', 'Taco Town', 'Fiesta Street', '99', '45678', 'Ogdenville', 'USA', 'info@tacotown.com', 'taco.png', TRUE, FALSE, '550e8400-e29b-41d4-a716-446655440006', 'CAFE', 'Unknown'),
    ('550e8400-e29b-41d4-a716-446655441006', 'Pizza Planet', 'Galaxy Road', '101', '56789', 'North Haverbrook', 'USA', 'info@pizzaplanet.com', 'pizza.png', TRUE, TRUE, '550e8400-e29b-41d4-a716-446655440007', 'SANDWICH_SHOP', 'Unknown');

/*
 Restaurant Opening Hours
*/
INSERT INTO restaurant_opening_hours (restaurant_id, day, open, close)
VALUES
    ('550e8400-e29b-41d4-a716-446655441001', 'MONDAY', '09:00', '17:00'),
    ('550e8400-e29b-41d4-a716-446655441001', 'TUESDAY', '09:00', '17:00'),
    ('550e8400-e29b-41d4-a716-446655441002', 'MONDAY', '09:00', '17:00'),
    ('550e8400-e29b-41d4-a716-446655441002', 'TUESDAY', '09:00', '17:00'),
    ('550e8400-e29b-41d4-a716-446655441002', 'FRIDAY', '10:00', '20:00'),
    ('550e8400-e29b-41d4-a716-446655441003', 'MONDAY', '11:00', '22:00'),
    ('550e8400-e29b-41d4-a716-446655441003', 'WEDNESDAY', '11:00', '22:00'),
    ('550e8400-e29b-41d4-a716-446655441003', 'SATURDAY', '12:00', '23:00'),
    ('550e8400-e29b-41d4-a716-446655441004', 'TUESDAY', '17:00', '23:00'),
    ('550e8400-e29b-41d4-a716-446655441004', 'THURSDAY', '17:00', '23:00'),
    ('550e8400-e29b-41d4-a716-446655441004', 'SUNDAY', '12:00', '21:00'),
    ('550e8400-e29b-41d4-a716-446655441005', 'MONDAY', '10:00', '21:00'),
    ('550e8400-e29b-41d4-a716-446655441005', 'TUESDAY', '10:00', '21:00'),
    ('550e8400-e29b-41d4-a716-446655441005', 'FRIDAY', '10:00', '23:00'),
    ('550e8400-e29b-41d4-a716-446655441005', 'SATURDAY', '12:00', '23:59'),
    ('550e8400-e29b-41d4-a716-446655441006', 'MONDAY', '11:00', '23:00'),
    ('550e8400-e29b-41d4-a716-446655441006', 'WEDNESDAY', '11:00', '23:00'),
    ('550e8400-e29b-41d4-a716-446655441006', 'FRIDAY', '11:00', '01:00'),
    ('550e8400-e29b-41d4-a716-446655441006', 'SUNDAY', '12:00', '22:00');

/*
 Dishes Draft
*/
INSERT INTO dishes_draft (id, name, description, price, preparation_time, category, made_time, last_updated, restaurant_id)
VALUES
    ('550e8400-e29b-41d4-a716-446655442001', 'Grilled Salmon', 'Fresh salmon fillet with lemon butter sauce', 18.75, 20, 'MAINDISH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, '550e8400-e29b-41d4-a716-446655441004'),
    ('550e8400-e29b-41d4-a716-446655442002', 'Pasta Carbonara', 'White version of spaghetti bolognese', 12.50, 15, 'MAINDISH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, '550e8400-e29b-41d4-a716-446655441004');

/*
 Dishes
*/
INSERT INTO dishes (id, name, description, price, preparation_time, category, published_time, availability, restaurant_id)
VALUES
    ('550e8400-e29b-41d4-a716-446655443001', 'Chicken Adobo', 'Traditional Filipino dish made with soy sauce and vinegar', 20.75, 40, 'MAINDISH', CURRENT_TIMESTAMP, 'AVAILABLE', '550e8400-e29b-41d4-a716-446655441003'),
    ('550e8400-e29b-41d4-a716-446655443002', 'Bbq Ribs', 'Pork ribs covered in unique bbq sauce', 30.99, 35, 'MAINDISH', CURRENT_TIMESTAMP, 'NOT_AVAILABLE', '550e8400-e29b-41d4-a716-446655441006');

/*
 Dish Draft Tags
*/
INSERT INTO dish_draft_tags (dish_draft_id, tag_id)
VALUES
    ('550e8400-e29b-41d4-a716-446655442001', 1),
    ('550e8400-e29b-41d4-a716-446655442002', 1);

/*
 Dish Tags
*/
INSERT INTO dish_tags (dish_id, tag_id)
VALUES
    ('550e8400-e29b-41d4-a716-446655443001', 1),
    ('550e8400-e29b-41d4-a716-446655443002', 4);

/*
 Menus
*/
INSERT INTO menus (id, restaurant_id, name, active)
VALUES
    ('550e8400-e29b-41d4-a716-446655444001', '550e8400-e29b-41d4-a716-446655441003', 'Burger Barn Menu', TRUE),
    ('550e8400-e29b-41d4-a716-446655444002', '550e8400-e29b-41d4-a716-446655441004', 'Sushi Central Menu', TRUE),
    ('550e8400-e29b-41d4-a716-446655444003', '550e8400-e29b-41d4-a716-446655441006', 'Pizza Planet Menu', TRUE);

/*
 Menu Dishes
*/
INSERT INTO menu_dishes (menu_id, dish_id)
VALUES
    ('550e8400-e29b-41d4-a716-446655444001', '550e8400-e29b-41d4-a716-446655443001'),
    ('550e8400-e29b-41d4-a716-446655444002', '550e8400-e29b-41d4-a716-446655442001'),
    ('550e8400-e29b-41d4-a716-446655444003', '550e8400-e29b-41d4-a716-446655443002');
