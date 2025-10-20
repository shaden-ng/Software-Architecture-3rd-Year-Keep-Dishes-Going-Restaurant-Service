/*
 Owners
 */

INSERT INTO owners (id, name, email)
VALUES ('74ddf4c3-0000-1111-2222-333333333333', 'Shaden Ng', 'shaden@gmail.com');
INSERT INTO owners (id, name, email)
VALUES ('00000000-0000-0000-0000-000000000000', 'John Doe', 'john.doe@example.com');
INSERT INTO owners (id, name, email)
VALUES ('11111111-1111-1111-1111-111111111111', 'Alice Pasta', 'alice@pastapalace.com');
INSERT INTO owners (id, name, email)
VALUES ('22222222-2222-2222-2222-222222222222', 'Bob Burger', 'bob@burgerbarn.com');
INSERT INTO owners (id, name, email)
VALUES ('33333333-3333-3333-3333-333333333333', 'Charlie Sushi', 'charlie@sushicentral.com');
INSERT INTO owners (id, name, email)
VALUES ('44444444-4444-4444-4444-444444444444', 'Diana Taco', 'diana@tacotown.com');
INSERT INTO owners (id, name, email)
VALUES ('55555555-5555-5555-5555-555555555555', 'Ethan Pizza', 'ethan@pizzaplanet.com');


/*
 Restaurants
 */
INSERT INTO restaurants (id, name, street, number, postcode, city, country, contact_email, logo, status, approved,
                         owner_id, type, price_category)
VALUES ('68ddf4c3-c972-45c9-8977-6ebb7e3b8164', 'Jollibee', 'Balibago', '129', '09094', 'Angeles City', 'Philippines',
        'shaden@gmail.com', 'logo.png', TRUE, TRUE, '74ddf4c3-0000-1111-2222-333333333333', 'FAST_FOOD', 'Unknown');


INSERT INTO restaurants (id, name, street, number, postcode, city, country, contact_email, logo, status, approved,
                         owner_id, type, price_category)
VALUES ('a1111111-0000-0000-0000-000000000001', 'Pasta Palace', 'Main Street', '42', '12345', 'Springfield',
        'USA', 'info@pastapalace.com', 'logo.png', TRUE, FALSE, '00000000-0000-0000-0000-000000000000', 'CAFE',
        'Unknown');


INSERT INTO restaurants (id, name, street, number, postcode, city, country, contact_email, logo, status, approved,
                         owner_id, type, price_category)
VALUES ('a1111111-0000-0000-0000-000000000002', 'Burger Barn', 'Burger Lane', '7', '23456', 'Shelbyville', 'USA',
        'info@burgerbarn.com', 'burger.png', TRUE, TRUE, '22222222-2222-2222-2222-222222222222', 'FAST_FOOD',
        'Unknown');
INSERT INTO restaurants (id, name, street, number, postcode, city, country, contact_email, logo, status, approved,
                         owner_id, type, price_category)
VALUES ('a1111111-0000-0000-0000-000000000003', 'Sushi Central', 'Ocean Avenue', '88', '34567', 'Capital City', 'USA',
        'info@sushicentral.com', 'sushi.png', TRUE, TRUE, '33333333-3333-3333-3333-333333333333', 'FINE_DINING',
        'Unknown');
INSERT INTO restaurants (id, name, street, number, postcode, city, country, contact_email, logo, status, approved,
                         owner_id, type, price_category)
VALUES ('a1111111-0000-0000-0000-000000000004', 'Taco Town', 'Fiesta Street', '99', '45678', 'Ogdenville', 'USA',
        'info@tacotown.com', 'taco.png', TRUE, FALSE, '44444444-4444-4444-4444-444444444444', 'CAFE', 'Unknown');
INSERT INTO restaurants (id, name, street, number, postcode, city, country, contact_email, logo, status, approved,
                         owner_id, type, price_category)
VALUES ('a1111111-0000-0000-0000-000000000005', 'Pizza Planet', 'Galaxy Road', '101', '56789', 'North Haverbrook',
        'USA', 'info@pizzaplanet.com', 'pizza.png', TRUE, TRUE, '55555555-5555-5555-5555-555555555555',
        'SANDWICH_SHOP', 'Unknown');

INSERT INTO restaurant_opening_hours (restaurant_id, day, open, close)
VALUES
-- Generic restaurant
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
Draft Dishes
 */
INSERT INTO dishes_draft
(id, name, description, price, preparation_time, category, tag, made_time, last_updated, restaurant_id)
VALUES ('dd111111-0000-0000-0000-000000000001', 'Grilled Salmon', 'Fresh salmon fillet with lemon butter sauce', 18.75,
        20, 'MAINDISH', 'CLASSIC', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000003'),
       ('dd222222-0000-0000-0000-000000000002', 'Pasta Carbonara', 'White version of spaghetti bolognese', 12.50, 15,
        'MAINDISH', 'CLASSIC',
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000003');

INSERT INTO dishes_draft
(id, name, description, price, preparation_time, category, tag, made_time, last_updated, restaurant_id)
VALUES
-- New dishes
('dd333333-0000-0000-0000-000000000003', 'Caesar Salad', 'Crisp romaine lettuce, croutons, and Caesar dressing', 8.50, 10, 'APPETIZER', 'SPICY', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, '68ddf4c3-c972-45c9-8977-6ebb7e3b8164'),
('dd444444-0000-0000-0000-000000000004', 'Tomato Basil Soup', 'Creamy tomato soup garnished with fresh basil', 6.75, 12, 'APPETIZER', 'VEGETARIAN', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000002'),
('dd555555-0000-0000-0000-000000000005', 'Beef Tenderloin', 'Grilled premium beef tenderloin with peppercorn sauce', 24.90, 25, 'MAINDISH', 'CLASSIC', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000002'),
('dd666666-0000-0000-0000-000000000006', 'Chicken Teriyaki', 'Glazed chicken thigh served with steamed rice and vegetables', 14.25, 18, 'MAINDISH', 'SPICY', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000002'),
('dd777777-0000-0000-0000-000000000007', 'Mushroom Risotto', 'Creamy arborio rice with porcini mushrooms and parmesan', 13.80, 22, 'MAINDISH', 'VEGETARIAN', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000003'),
('dd888888-0000-0000-0000-000000000008', 'Chocolate Lava Cake', 'Warm chocolate cake with molten center and vanilla ice cream', 7.90, 12, 'DESSERT', 'CLASSIC', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000001'),
('dd999999-0000-0000-0000-000000000009', 'Tiramisu', 'Classic Italian dessert with coffee-soaked ladyfingers and mascarpone', 8.25, 10, 'DESSERT', 'VEGAN', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000001'),
('ddaaaaaa-0000-0000-0000-000000000010', 'Iced Matcha Latte', 'Smooth blend of matcha and milk served over ice', 5.50, 5, 'DRINK', 'SPICY', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000001'),
('ddbbbbbb-0000-0000-0000-000000000011', 'Fresh Lemonade', 'Homemade lemonade with mint leaves', 4.75, 3, 'DRINK', 'VEGETARIAN', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000004'),
('ddcccccc-0000-0000-0000-000000000012', 'Greek Yogurt Parfait', 'Layered yogurt, granola, and fresh berries', 6.25, 7, 'DESSERT', 'VEGAN', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'a1111111-0000-0000-0000-000000000005');

/*
Dishes
 */
INSERT INTO dishes
(id, name, description, price, preparation_time, category, tag, published_time, availability, restaurant_id)
VALUES ('D1111111-0000-0000-0000-000000000001', ' Chicken Adobo ',
        'Traditional Filipino dish made with soy sauce and vinegar', 20.75,
        40, 'MAINDISH', 'CLASSIC', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000002'),
       ('D2222222-0000-0000-0000-000000000002', 'Bbq Ribs', 'Pork ribs covered in unique bbq sauce', 30.99, 35,
        'MAINDISH', 'VEGAN',
        CURRENT_TIMESTAMP, 'NOT_AVAILABLE', 'a1111111-0000-0000-0000-000000000005');

INSERT INTO dishes
(id, name, description, price, preparation_time, category, tag, published_time, availability, restaurant_id)
VALUES
    ('D3333333-0000-0000-0000-000000000003', 'Grilled Salmon', 'Fresh salmon fillet with lemon butter sauce', 18.75, 20, 'MAINDISH', 'VEGAN', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000003'),
    ('D4444444-0000-0000-0000-000000000004', 'Pasta Carbonara', 'White version of spaghetti bolognese', 12.50, 15, 'MAINDISH', 'VEGETARIAN', CURRENT_TIMESTAMP, 'NOT_AVAILABLE', 'a1111111-0000-0000-0000-000000000003'),
    ('D5555555-0000-0000-0000-000000000005', 'Caesar Salad', 'Crisp romaine lettuce, croutons, and Caesar dressing', 8.50, 10, 'APPETIZER', 'SPICY', CURRENT_TIMESTAMP, 'NOT_AVAILABLE', '68ddf4c3-c972-45c9-8977-6ebb7e3b8164'),
    ('D6666666-0000-0000-0000-000000000006', 'Tomato Basil Soup', 'Creamy tomato soup garnished with fresh basil', 6.75, 12, 'APPETIZER', 'VEGETARIAN', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000002'),
    ('D7777777-0000-0000-0000-000000000007', 'Beef Tenderloin', 'Grilled premium beef tenderloin with peppercorn sauce', 24.90, 25, 'MAINDISH', 'CLASSIC', CURRENT_TIMESTAMP, 'OUT_OF_STOCK', 'a1111111-0000-0000-0000-000000000002'),
    ('D8888888-0000-0000-0000-000000000008', 'Chicken Teriyaki', 'Glazed chicken thigh served with steamed rice and vegetables', 14.25, 18, 'MAINDISH', 'SPICY', CURRENT_TIMESTAMP, 'NOT_AVAILABLE', 'a1111111-0000-0000-0000-000000000002'),
    ('D9999999-0000-0000-0000-000000000009', 'Mushroom Risotto', 'Creamy arborio rice with porcini mushrooms and parmesan', 13.80, 22, 'MAINDISH', 'VEGETARIAN', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000003'),
    ('D1010101-0000-0000-0000-000000000010', 'Chocolate Lava Cake', 'Warm chocolate cake with molten center and vanilla ice cream', 7.90, 12, 'DESSERT', 'CLASSIC', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000001'),
    ('D1111112-0000-0000-0000-000000000011', 'Tiramisu', 'Classic Italian dessert with coffee-soaked ladyfingers and mascarpone', 8.25, 10, 'DESSERT', 'VEGAN', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000001'),
    ('D1212121-0000-0000-0000-000000000012', 'Iced Matcha Latte', 'Smooth blend of matcha and milk served over ice', 5.50, 5, 'DRINK', 'SPICY', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000001'),
    ('D1313131-0000-0000-0000-000000000013', 'Fresh Lemonade', 'Homemade lemonade with mint leaves', 4.75, 3, 'DRINK', 'VEGETARIAN', CURRENT_TIMESTAMP, 'AVAILABLE', 'a1111111-0000-0000-0000-000000000004'),
    ('D1414141-0000-0000-0000-000000000014', 'Greek Yogurt Parfait', 'Layered yogurt, granola, and fresh berries', 6.25, 7, 'DESSERT', 'VEGAN', CURRENT_TIMESTAMP, 'OUT_OF_STOCK', 'a1111111-0000-0000-0000-000000000005');