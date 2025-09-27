INSERT INTO restaurants (id, owner_id, name, street, number, postcode, city, country, contact_email, logo, status, type)
VALUES ('68ddf4c3-c972-45c9-8977-6ebb7e3b8164', '00000000-0000-0000-0000-000000000000', 'Pasta Palace', 'Main Street',
        '42', '12345', 'Springfield', 'USA', 'info@pastapalace.com', 'logo.png', TRUE, 'CAFE');

INSERT INTO restaurants (id, owner_id, name, street, number, postcode, city, country, contact_email, logo, status, type)
VALUES ('11111111-1111-1111-1111-111111111111', '00000000-0000-0000-0000-000000000000', 'Pasta Palace', 'Main Street',
        '42', '12345', 'Springfield', 'USA', 'info@pastapalace.com', 'logo1.png', TRUE, 'FINE_DINING'),
       ('22222222-2222-2222-2222-222222222222', '00000000-0000-0000-0000-000000000000', 'Burger Barn', 'Broadway', '10',
        '67890', 'Shelbyville', 'USA', 'contact@burgerbarn.com', 'logo2.png', TRUE, 'FASTFOOD'),
       ('33333333-3333-3333-3333-333333333333', '00000000-0000-0000-0000-000000000000', 'Sushi Central', 'Ocean Ave',
        '99', '54321', 'Capital City', 'USA', 'hello@sushicentral.com', 'logo3.png', FALSE, 'FINE_DINING'),
       ('44444444-4444-4444-4444-444444444444', '00000000-0000-0000-0000-000000000000', 'Taco Town', 'Market Street',
        '77', '24680', 'Ogdenville', 'USA', 'info@tacotown.com', 'logo4.png', TRUE, 'SANDWICH_SHOP'),
       ('55555555-5555-5555-5555-555555555555', '00000000-0000-0000-0000-000000000000', 'Pizza Planet', 'Galaxy Blvd',
        '5', '13579', 'North Haverbrook', 'USA', 'order@pizzaplanet.com', 'logo5.png', TRUE, 'CAFE');

INSERT INTO restaurant_opening_hours (restaurant_id, day, hours)
VALUES ('68ddf4c3-c972-45c9-8977-6ebb7e3b8164', 'monday', '9:00-17:00'),
       ('68ddf4c3-c972-45c9-8977-6ebb7e3b8164', 'tuesday', '9:00-17:00');

INSERT INTO restaurant_opening_hours (restaurant_id, day, hours)
VALUES
-- Pasta Palace
('11111111-1111-1111-1111-111111111111', 'monday', '09:00-17:00'),
('11111111-1111-1111-1111-111111111111', 'tuesday', '09:00-17:00'),
('11111111-1111-1111-1111-111111111111', 'friday', '10:00-20:00'),

-- Burger Barn
('22222222-2222-2222-2222-222222222222', 'monday', '11:00-22:00'),
('22222222-2222-2222-2222-222222222222', 'wednesday', '11:00-22:00'),
('22222222-2222-2222-2222-222222222222', 'saturday', '12:00-23:00'),

-- Sushi Central
('33333333-3333-3333-3333-333333333333', 'tuesday', '17:00-23:00'),
('33333333-3333-3333-3333-333333333333', 'thursday', '17:00-23:00'),
('33333333-3333-3333-3333-333333333333', 'sunday', '12:00-21:00'),

-- Taco Town
('44444444-4444-4444-4444-444444444444', 'monday', '10:00-21:00'),
('44444444-4444-4444-4444-444444444444', 'tuesday', '10:00-21:00'),
('44444444-4444-4444-4444-444444444444', 'friday', '10:00-23:00'),
('44444444-4444-4444-4444-444444444444', 'saturday', '12:00-23:59'),

-- Pizza Planet
('55555555-5555-5555-5555-555555555555', 'monday', '11:00-23:00'),
('55555555-5555-5555-5555-555555555555', 'wednesday', '11:00-23:00'),
('55555555-5555-5555-5555-555555555555', 'friday', '11:00-01:00'),
('55555555-5555-5555-5555-555555555555', 'sunday', '12:00-22:00');