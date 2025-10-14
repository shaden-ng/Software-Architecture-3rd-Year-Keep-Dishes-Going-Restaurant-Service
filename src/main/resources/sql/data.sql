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
