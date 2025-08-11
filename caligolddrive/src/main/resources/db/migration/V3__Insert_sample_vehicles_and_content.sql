-- V3__Insert_sample_vehicles_and_content.sql
-- CALI GOLD DRIVE - Sample Vehicles and Additional Content

-- Insert sample vehicles
INSERT INTO vehicles (name, brand, model, year, type, price_per_day, price_per_hour, passenger_capacity, luggage_capacity, description, image_url, is_available, is_featured) VALUES 

-- Featured Luxury Vehicles
('Mercedes-Benz S-Class', 'Mercedes-Benz', 'S-Class', 2023, 'LUXURY', 250.00, 35.00, 4, '3 large suitcases', 'The ultimate luxury sedan featuring premium leather seats, advanced climate control, and state-of-the-art entertainment system. Perfect for executive travel and special occasions.', '/assets/vehicles/vehicle-fallback.jpg', TRUE, TRUE),

('Tesla Model X', 'Tesla', 'Model X', 2023, 'ELECTRIC', 220.00, 32.00, 7, '5 large suitcases', 'Premium electric SUV with distinctive falcon wing doors, autopilot capability, and zero emissions. Spacious interior perfect for families and group travel.', '/assets/vehicles/vehicle-fallback.jpg', TRUE, TRUE),

('Cadillac Escalade', 'Cadillac', 'Escalade', 2022, 'SUV', 200.00, 30.00, 8, '6 large suitcases', 'Iconic luxury SUV with commanding presence, spacious interior, and premium amenities. Ideal for large groups, airport transfers, and special events.', '/assets/vehicles/vehicle-fallback.jpg', TRUE, TRUE),

-- Additional Premium Vehicles
('BMW 7 Series', 'BMW', '7 Series', 2023, 'LUXURY', 230.00, 33.00, 4, '3 large suitcases', 'German engineering excellence with sophisticated design, advanced technology, and exceptional comfort. The perfect choice for discerning business travelers.', '/assets/vehicles/vehicle-fallback.jpg', TRUE, FALSE),

('Lexus LS', 'Lexus', 'LS', 2023, 'LUXURY', 210.00, 30.00, 4, '3 large suitcases', 'Japanese luxury at its finest with renowned reliability, whisper-quiet cabin, and meticulous attention to detail. Ideal for comfortable long-distance travel.', '/assets/vehicles/vehicle-fallback.jpg', TRUE, FALSE),

('Audi A8', 'Audi', 'A8', 2023, 'LUXURY', 215.00, 31.00, 4, '3 large suitcases', 'Cutting-edge technology meets luxury in this sophisticated sedan. Features advanced driver assistance and premium interior appointments.', '/assets/vehicles/vehicle-fallback.jpg', TRUE, FALSE),

('Tesla Model S', 'Tesla', 'Model S', 2023, 'ELECTRIC', 190.00, 28.00, 5, '4 large suitcases', 'High-performance electric sedan with incredible acceleration, advanced autopilot, and industry-leading range. The future of luxury transportation.', '/assets/vehicles/vehicle-fallback.jpg', TRUE, FALSE),

('Lincoln Navigator', 'Lincoln', 'Navigator', 2022, 'SUV', 185.00, 28.00, 8, '6 large suitcases', 'American luxury SUV with spacious three-row seating, premium materials, and smooth ride quality. Perfect for family trips and group transportation.', '/assets/vehicles/vehicle-fallback.jpg', TRUE, FALSE),

('Chevrolet Suburban', 'Chevrolet', 'Suburban', 2022, 'SUV', 165.00, 25.00, 9, '7 large suitcases', 'The ultimate in spacious transportation with three rows of seating and massive cargo capacity. Ideal for large groups and extended trips.', '/assets/vehicles/vehicle-fallback.jpg', TRUE, FALSE);

-- Insert vehicle features
INSERT INTO vehicle_features (vehicle_id, feature) VALUES 
-- Mercedes S-Class features
(1, 'Massaging seats'),
(1, 'Premium sound system'),
(1, 'Climate-controlled seats'),
(1, 'Ambient lighting'),
(1, 'Wireless phone charging'),

-- Tesla Model X features
(2, 'Falcon wing doors'),
(2, 'Autopilot capability'),
(2, 'Over-the-air updates'),
(2, '17-inch touchscreen'),
(2, 'Bioweapon defense mode'),

-- Cadillac Escalade features
(3, 'Three-row seating'),
(3, 'Premium leather interior'),
(3, 'Surround sound system'),
(3, 'Power running boards'),
(3, 'Hands-free liftgate');

-- Insert sample reviews
INSERT INTO reviews (customer_name, customer_location, customer_avatar_url, rating, comment, service_type, is_featured, is_approved, display_order) VALUES 
('Sarah M.', 'San Diego, CA', '/assets/avatars/customer-marcus-t.jpg', 5, 'Absolutely incredible service! The Mercedes S-Class was spotless and the driver was incredibly professional. My cats were welcomed with open arms - no extra charges as promised!', 'Airport Transfer', TRUE, TRUE, 1),

('Marcus T.', 'Los Angeles, CA', '/assets/avatars/customer-marcus-t.jpg', 5, 'Outstanding experience from start to finish. Picked me up from LAX right on time despite my flight being delayed. The Tesla Model X was amazing!', 'Airport Pickup', TRUE, TRUE, 2),

('Christine L.', 'Orange County, CA', '/assets/avatars/customer-christine-l.jpg', 5, 'I requested a female driver for my business meeting and they accommodated perfectly. The driver was punctual, professional, and respectful.', 'Business Meeting', TRUE, TRUE, 3); 