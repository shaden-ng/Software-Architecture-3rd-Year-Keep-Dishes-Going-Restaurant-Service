/*
 Owners
*/
INSERT INTO owners (id, name, email)
VALUES
    ('74ddf4c3-0000-1111-2222-333333333333', 'Shaden Ng', 'shaden@gmail.com'),
    ('00000000-0000-0000-0000-000000000000', 'John Doe', 'john.doe@example.com'),
    ('11111111-1111-1111-1111-111111111111', 'Alice Pasta', 'alice@pastapalace.com'),
    ('22222222-2222-2222-2222-222222222222', 'Bob Burger', 'bob@burgerbarn.com'),
    ('33333333-3333-3333-3333-333333333333', 'Charlie Sushi', 'charlie@sushicentral.com'),
    ('44444444-4444-4444-4444-444444444444', 'Diana Taco', 'diana@tacotown.com'),
    ('55555555-5555-5555-5555-555555555555', 'Ethan Pizza', 'ethan@pizzaplanet.com');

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
    ('68ddf4c3-c972-45c9-8977-6ebb7e3b8164', 'Jollibee', 'Balibago', '129', '09094', 'Angeles City', 'Philippines', 'shaden@gmail.com', 'logo.png', TRUE, TRUE, '74ddf4c3-0000-1111-2222-333333333333', 'FAST_FOOD', 'Unknown'),
    ('a1111111-0000-0000-0000-000000000001', 'Pasta Palace', 'Main Street', '42', '12345', 'Springfield', 'USA', 'info@pastapalace.com', 'logo.png', TRUE, FALSE, '00000000-0000-0000-0000-000000000000', 'CAFE', 'Unknown'),
    ('a1111111-0000-0000-0000-000000000002', 'Burger Barn', 'Burger Lane', '7', '23456', 'Shelbyville', 'USA', 'info@burgerbarn.com', 'burger.png', TRUE, TRUE, '22222222-2222-2222-2222-222222222222', 'FAST_FOOD', 'Unknown'),
    ('a1111111-0000-0000-0000-000000000003', 'Sushi Central', 'Ocean Avenue', '88', '34567', 'Capital City', 'USA', 'info@sushicentral.com', 'sushi.png', TRUE, TRUE, '33333333-3333-3333-3333-333333333333', 'FINE_DINING', 'Unknown'),
    ('a1111111-0000-0000-0000-000000000004', 'Taco Town', 'Fiesta Street', '99', '45678', 'Ogdenville', 'USA', 'info@tacotown.com', 'taco.png', TRUE, FALSE, '44444444-4444-4444-4444-444444444444', 'CAFE', 'Unknown'),
    ('a1111111-0000-0000-0000-000000000005', 'Pizza Planet', 'Galaxy Road', '101', '56789', 'North Haverbrook', 'USA', 'info@pizzaplanet.com', 'pizza.png', TRUE, TRUE, '55555555-5555-5555-5555-555555555555', 'SANDWICH_SHOP', 'Unknown');

/*
 Restaurant Opening Hours
*/

INSERT INTO restaurant_opening_hours (restaurant_id, day, open, close)
VALUES
-- Jollibee
('68ddf4c3-c972-45c9-8977-6ebb7e3b8164', 'MONDAY', '09:00', '17:00'),
('68ddf4c3-c972-45c9-8977-6ebb7e3b8164', 'TUESDAY', '09:00', '17:00'),

-- Pasta Palace
('a1111111-0000-0000-0000-000000000001', 'MONDAY', '09:00', '17:00'),
('a1111111-0000-0000-0000-000000000001', 'TUESDAY', '09:00', '17:00'),
('a1111111-0000-0000-0000-000000000001', 'FRIDAY', '10:00', '20:00'),

-- Burger Barn
('a1111111-0000-0000-0000-000000000002', 'MONDAY', '11:00', '22:00'),
('a1111111-0000-0000-0000-000000000002', 'WEDNESDAY', '11:00', '22:00'),
('a1111111-0000-0000-0000-000000000002', 'SATURDAY', '12:00', '23:00'),

-- Sushi Central
('a1111111-0000-0000-0000-000000000003', 'TUESDAY', '17:00', '23:00'),
('a1111111-0000-0000-0000-000000000003', 'THURSDAY', '17:00', '23:00'),
('a1111111-0000-0000-0000-000000000003', 'SUNDAY', '12:00', '21:00'),

-- Taco Town
('a1111111-0000-0000-0000-000000000004', 'MONDAY', '10:00', '21:00'),
('a1111111-0000-0000-0000-000000000004', 'TUESDAY', '10:00', '21:00'),
('a1111111-0000-0000-0000-000000000004', 'FRIDAY', '10:00', '23:00'),
('a1111111-0000-0000-0000-000000000004', 'SATURDAY', '12:00', '23:59'),

-- Pizza Planet
('a1111111-0000-0000-0000-000000000005', 'MONDAY', '11:00', '23:00'),
('a1111111-0000-0000-0000-000000000005', 'WEDNESDAY', '11:00', '23:00'),
('a1111111-0000-0000-0000-000000000005', 'FRIDAY', '11:00', '01:00'),
('a1111111-0000-0000-0000-000000000005', 'SUNDAY', '12:00', '22:00');

/*
 Dishes Draft
*/
INSERT INTO dishes_draft (id, name, description, price, preparation_time, category, made_time, last_updated, restaurant_id)
VALUES
    ('dd111111-0000-0000-0000-000000000001', 'Grilled Salmon', 'Fresh salmon fillet with lemon butter sauce', 18.75, 20, 'MAINDISH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000003'),
    ('dd222222-0000-0000-0000-000000000002', 'Pasta Carbonara', 'White version of spaghetti bolognese', 12.50, 15, 'MAINDISH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000003'),
    ('dd333333-0000-0000-0000-000000000003', 'Caesar Salad', 'Crisp romaine lettuce, croutons, and Caesar dressing', 8.50, 10, 'APPETIZER', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, '68ddf4c3-c972-45c9-8977-6ebb7e3b8164'),
    ('dd444444-0000-0000-0000-000000000004', 'Tomato Basil Soup', 'Creamy tomato soup garnished with fresh basil', 6.75, 12, 'APPETIZER', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000002'),
    ('dd555555-0000-0000-0000-000000000005', 'Beef Tenderloin', 'Grilled premium beef tenderloin with peppercorn sauce', 24.90, 25, 'MAINDISH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000002'),
    ('dd666666-0000-0000-0000-000000000006', 'Chicken Teriyaki', 'Glazed chicken thigh served with steamed rice and vegetables', 14.25, 18, 'MAINDISH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000002'),
    ('dd777777-0000-0000-0000-000000000007', 'Mushroom Risotto', 'Creamy arborio rice with porcini mushrooms and parmesan', 13.80, 22, 'MAINDISH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000003'),
    ('dd888888-0000-0000-0000-000000000008', 'Chocolate Lava Cake', 'Warm chocolate cake with molten center and vanilla ice cream', 7.90, 12, 'DESSERT', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000001'),
    ('dd999999-0000-0000-0000-000000000009', 'Tiramisu', 'Classic Italian dessert with coffee-soaked ladyfingers and mascarpone', 8.25, 10, 'DESSERT', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000001'),
    ('ddaaaaaa-0000-0000-0000-000000000010', 'Iced Matcha Latte', 'Smooth blend of matcha and milk served over ice', 5.50, 5, 'DRINK', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000001'),
    ('ddbbbbbb-0000-0000-0000-000000000011', 'Fresh Lemonade', 'Homemade lemonade with mint leaves', 4.75, 3, 'DRINK', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000004'),
    ('ddcccccc-0000-0000-0000-000000000012', 'Greek Yogurt Parfait', 'Layered yogurt, granola, and fresh berries', 6.25, 7, 'DESSERT', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000005');

/*
 Dishes
*/
INSERT INTO dishes (id, name, description, price, preparation_time, category, published_time, availability, restaurant_id)
VALUES
    ('D1111111-0000-0000-0000-000000000001', 'Chicken Adobo', 'Traditional Filipino dish made with soy sauce and vinegar', 20.75, 40, 'MAINDISH', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000002'),
    ('D2222222-0000-0000-0000-000000000002', 'Bbq Ribs', 'Pork ribs covered in unique bbq sauce', 30.99, 35, 'MAINDISH', CURRENT_TIMESTAMP, 'NOT_AVAILABLE', 'a1111111-0000-0000-0000-000000000005'),
    ('D3333333-0000-0000-0000-000000000003', 'Grilled Salmon', 'Fresh salmon fillet with lemon butter sauce', 18.75, 20, 'MAINDISH', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000003'),
    ('D4444444-0000-0000-0000-000000000004', 'Pasta Carbonara', 'White version of spaghetti bolognese', 12.50, 15, 'MAINDISH', CURRENT_TIMESTAMP, 'NOT_AVAILABLE', 'a1111111-0000-0000-0000-000000000003'),
    ('D5555555-0000-0000-0000-000000000005', 'Caesar Salad', 'Crisp romaine lettuce, croutons, and Caesar dressing', 8.50, 10, 'APPETIZER', CURRENT_TIMESTAMP, 'NOT_AVAILABLE', '68ddf4c3-c972-45c9-8977-6ebb7e3b8164'),
    ('D6666666-0000-0000-0000-000000000006', 'Tomato Basil Soup', 'Creamy tomato soup garnished with fresh basil', 6.75, 12, 'APPETIZER', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000002'),
    ('D7777777-0000-0000-0000-000000000007', 'Beef Tenderloin', 'Grilled premium beef tenderloin with peppercorn sauce', 24.90, 25, 'MAINDISH', CURRENT_TIMESTAMP, 'OUT_OF_STOCK', 'a1111111-0000-0000-0000-000000000002'),
    ('D8888888-0000-0000-0000-000000000008', 'Chicken Teriyaki', 'Glazed chicken thigh served with steamed rice and vegetables', 14.25, 18, 'MAINDISH', CURRENT_TIMESTAMP, 'NOT_AVAILABLE', 'a1111111-0000-0000-0000-000000000002'),
    ('D9999999-0000-0000-0000-000000000009', 'Mushroom Risotto', 'Creamy arborio rice with porcini mushrooms and parmesan', 13.80, 22, 'MAINDISH', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000003'),
    ('D1010101-0000-0000-0000-000000000010', 'Chocolate Lava Cake', 'Warm chocolate cake with molten center and vanilla ice cream', 7.90, 12, 'DESSERT', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000001'),
    ('D1111112-0000-0000-0000-000000000011', 'Tiramisu', 'Classic Italian dessert with coffee-soaked ladyfingers and mascarpone', 8.25, 10, 'DESSERT', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000001'),
    ('D1212121-0000-0000-0000-000000000012', 'Iced Matcha Latte', 'Smooth blend of matcha and milk served over ice', 5.50, 5, 'DRINK', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000001'),
    ('D1313131-0000-0000-0000-000000000013', 'Fresh Lemonade', 'Homemade lemonade with mint leaves', 4.75, 3, 'DRINK', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000004'),
    ('D1414141-0000-0000-0000-000000000014', 'Greek Yogurt Parfait', 'Layered yogurt, granola, and fresh berries', 6.25, 7, 'DESSERT', CURRENT_TIMESTAMP, 'OUT_OF_STOCK', 'a1111111-0000-0000-0000-000000000005');
/*
 Dish Draft Tags
*/
INSERT INTO dish_draft_tags (dish_draft_id, tag_id)
VALUES
    ('dd111111-0000-0000-0000-000000000001', 1),
    ('dd222222-0000-0000-0000-000000000002', 1),
    ('dd333333-0000-0000-0000-000000000003', 2),
    ('dd444444-0000-0000-0000-000000000004', 3),
    ('dd555555-0000-0000-0000-000000000005', 1),
    ('dd666666-0000-0000-0000-000000000006', 2),
    ('dd777777-0000-0000-0000-000000000007', 3),
    ('dd888888-0000-0000-0000-000000000008', 1),
    ('dd999999-0000-0000-0000-000000000009', 4),
    ('ddaaaaaa-0000-0000-0000-000000000010', 2),
    ('ddbbbbbb-0000-0000-0000-000000000011', 3),
    ('ddcccccc-0000-0000-0000-000000000012', 4);

/*
 Dish Tags
*/
INSERT INTO dish_tags (dish_id, tag_id)
VALUES
    ('D1111111-0000-0000-0000-000000000001', 1),
    ('D2222222-0000-0000-0000-000000000002', 4),
    ('D3333333-0000-0000-0000-000000000003', 4),
    ('D4444444-0000-0000-0000-000000000004', 3),
    ('D5555555-0000-0000-0000-000000000005', 2),
    ('D6666666-0000-0000-0000-000000000006', 3),
    ('D7777777-0000-0000-0000-000000000007', 1),
    ('D8888888-0000-0000-0000-000000000008', 2),
    ('D9999999-0000-0000-0000-000000000009', 3),
    ('D1010101-0000-0000-0000-000000000010', 1),
    ('D1111112-0000-0000-0000-000000000011', 4),
    ('D1212121-0000-0000-0000-000000000012', 2),
    ('D1313131-0000-0000-0000-000000000013', 3),
    ('D1414141-0000-0000-0000-000000000014', 4);

/*
 Menus
*/
INSERT INTO menus (id, restaurant_id, name, active)
VALUES
    ('550e8400-e29b-41d4-a716-446655445001', 'a1111111-0000-0000-0000-000000000002', 'Burger Barn Menu', TRUE),
    ('550e8400-e29b-41d4-a716-446655445002', 'a1111111-0000-0000-0000-000000000003', 'Sushi Central Menu', TRUE),
    ('550e8400-e29b-41d4-a716-446655445003', 'a1111111-0000-0000-0000-000000000005', 'Pizza Planet Menu', TRUE),
    ('550e8400-e29b-41d4-a716-446655445004', '68ddf4c3-c972-45c9-8977-6ebb7e3b8164', 'Jollibee Menu', TRUE),
    ('550e8400-e29b-41d4-a716-446655445005', 'a1111111-0000-0000-0000-000000000001', 'Pasta Palace Menu', TRUE),
    ('550e8400-e29b-41d4-a716-446655445006', 'a1111111-0000-0000-0000-000000000004', 'Taco Town Menu', TRUE);

/*
 Menu Dishes
*/
INSERT INTO menu_dishes (menu_id, dish_id)
VALUES
    ('550e8400-e29b-41d4-a716-446655445001', 'D1111111-0000-0000-0000-000000000001'),
    ('550e8400-e29b-41d4-a716-446655445002', 'dd111111-0000-0000-0000-000000000001'),
    ('550e8400-e29b-41d4-a716-446655445003', 'D2222222-0000-0000-0000-000000000002'),
    ('550e8400-e29b-41d4-a716-446655445004', 'D5555555-0000-0000-0000-000000000005'),
    ('550e8400-e29b-41d4-a716-446655445004', 'D6666666-0000-0000-0000-000000000006'),
    ('550e8400-e29b-41d4-a716-446655445005', 'dd222222-0000-0000-0000-000000000002'),
    ('550e8400-e29b-41d4-a716-446655445005', 'dd444444-0000-0000-0000-000000000004'),
    ('550e8400-e29b-41d4-a716-446655445006', 'ddbbbbbb-0000-0000-0000-000000000011'),
    ('550e8400-e29b-41d4-a716-446655445006', 'ddcccccc-0000-0000-0000-000000000012');

