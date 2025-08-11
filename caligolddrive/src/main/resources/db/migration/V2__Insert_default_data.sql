-- V2__Insert_default_data.sql
-- CALI GOLD DRIVE - Default Data and Roles

-- Insert default roles
INSERT INTO roles (name) VALUES 
('ROLE_USER'),
('ROLE_ADMIN');

-- Insert default admin user (password: admin123 - BCrypt encoded)
-- You should change this password immediately after first login
INSERT INTO users (email, password, first_name, last_name, phone_number) VALUES 
('admin@caligolddrive.com', '$2a$12$uG0fE86VIjO9iOLlLh3LZutk.Hd8IopnvsdbUjlwPv7RlK1S9iMH.', 'Admin', 'User', '657-462-4945');

-- Assign admin role to admin user
INSERT INTO user_roles (user_id, role_id) VALUES 
(1, 2);

-- Insert default services
INSERT INTO services (title, short_description, description, icon_emoji, base_price, is_active, is_featured, display_order) VALUES 
('Airport Transfers', 'Reliable airport pickup and drop-off', 'Professional airport transfer services with flight tracking and no extra charges for delays. We serve LAX, SAN, SNA, ONT, LGB and all major Southern California airports.', '✈️', 75.00, TRUE, TRUE, 1),
('Business Transportation', 'Professional corporate travel', 'Discrete and professional transportation for business meetings, corporate events, and executive travel. Perfect for making the right impression.', '💼', 60.00, TRUE, TRUE, 2),
('Special Events', 'Luxury rides for special occasions', 'Arrive in style for weddings, parties, concerts, sporting events, or any special occasion. Make your memorable moments even more special.', '🎉', 80.00, TRUE, TRUE, 3),
('Pet-Friendly Rides', 'Travel with your furry friends', 'We love pets! Bring your dogs, cats, or other pets along at no extra charge. All we ask is that pets are leashed or crated for safety.', '🐾', 55.00, TRUE, TRUE, 4),
('Medical Appointments', 'Safe transport to healthcare', 'Reliable and comfortable transportation to medical appointments, hospitals, and healthcare facilities. We understand the importance of punctuality for medical visits.', '🏥', 50.00, TRUE, FALSE, 5),
('Shopping & Errands', 'Personal transportation assistance', 'Let us drive you to shopping centers, grocery stores, or help you run errands around town. Perfect for when you need an extra hand.', '🛍️', 45.00, TRUE, FALSE, 6);

-- Insert service features
INSERT INTO service_features (service_id, feature) VALUES 
-- Airport Transfer Features
(1, 'Flight tracking and delay monitoring'),
(1, 'Meet and greet service'),
(1, 'Luggage assistance'),
(1, 'No extra charges for flight delays'),
(1, 'Real-time pickup updates'),

-- Business Transportation Features  
(2, 'Professional chauffeurs'),
(2, 'Executive vehicles'),
(2, 'Discrete and confidential service'),
(2, 'WiFi available in select vehicles'),
(2, 'Flexible scheduling'),

-- Special Events Features
(3, 'Red carpet service'),
(3, 'Decorations available upon request'),
(3, 'Multiple pickup/dropoff locations'),
(3, 'Extended waiting time included'),
(3, 'Photo opportunities'),

-- Pet-Friendly Features
(4, 'No additional pet fees'),
(4, 'Pet-safe vehicle preparation'),
(4, 'Water bowls available'),
(4, 'Treats for good pets'),
(4, 'Pet waste cleanup supplies'),

-- Medical Appointment Features
(5, 'Gentle and careful driving'),
(5, 'Assistance getting in/out of vehicle'),
(5, 'Flexible return scheduling'),
(5, 'Understanding of medical needs'),
(5, 'Insurance documentation available'),

-- Shopping & Errands Features
(6, 'Multiple stop capability'),
(6, 'Shopping assistance available'),
(6, 'Package carrying help'),
(6, 'Flexible timing'),
(6, 'Grocery bag securing');

-- Insert frequently asked questions
INSERT INTO faqs (question, answer, icon_emoji, category, is_active, display_order) VALUES 
('What areas do you serve?', 'We serve all of Southern California including Los Angeles County, Orange County, San Diego County, and Riverside County. This includes cities like Los Angeles, Anaheim, San Diego, Riverside, Long Beach, Santa Ana, Irvine, and many more.', '🗺️', 'Service Area', TRUE, 1),
('Are pets really allowed at no extra charge?', 'Absolutely! We are 100% pet-friendly and never charge extra fees for pets. We understand that pets are family. We just ask that pets are leashed or in carriers for their safety and the safety of other passengers.', '🐾', 'Pet Policy', TRUE, 2),
('How do I book a ride?', 'You can book in several ways: Call us at (657) 462-4945, message us on WhatsApp, use our website booking form, or follow us on Instagram @caligolddrive for updates and booking info.', '📱', 'Booking', TRUE, 3),
('Do you provide car seats for children?', 'For safety reasons, we ask that you provide your own car seat that you know is properly fitted for your child. We want to ensure your child''s safety with equipment you trust and know how to use.', '👶', 'Safety', TRUE, 4),
('What if my flight is delayed?', 'No worries! We track all flights automatically and adjust pickup times accordingly. There are no extra charges for delays beyond your control. Just keep us updated if you have any additional information.', '✈️', 'Airport Service', TRUE, 5),
('How do I pay for my ride?', 'We accept multiple payment methods including Zelle, Apple Pay, Venmo, cash, and credit/debit cards (upon request). Full payment is required to confirm your booking.', '💳', 'Payment', TRUE, 6),
('Can I request a female driver?', 'Yes! We respect your comfort and safety preferences. You can request either a male or female driver based on availability. We want you to feel completely comfortable during your ride.', '👩‍💼', 'Driver Preference', TRUE, 7),
('What''s your cancellation policy?', 'Cancellations made 24+ hours in advance are free. Cancellations within 24 hours may incur partial charges. No-shows may result in full fare charges. We understand plans change and try to be fair.', '❌', 'Cancellation', TRUE, 8),
('Are your vehicles clean and safe?', 'Absolutely! All our vehicles are professionally cleaned and sanitized before each ride. Our drivers are vetted and trained. Some vehicles may have cameras installed for passenger and driver safety.', '🛡️', 'Safety', TRUE, 9),
('Do you offer round-trip service?', 'Yes! We offer round-trip service. Just let us know when booking if you need a return trip, and we''ll arrange the pickup time for your return journey.', '🔄', 'Service Options', TRUE, 10);

-- Insert sample page content
INSERT INTO page_contents (page_name, page_title, meta_description, is_published) VALUES 
('home', 'CALI GOLD DRIVE - Premium Ride Service', 'Your ride, your way, always gold. Premium transportation across Southern California with pet-friendly service and no hidden fees.', TRUE),
('about', 'About CALI GOLD DRIVE', 'Learn about our premium ride service, our commitment to excellence, and why customers choose CALI GOLD DRIVE for their transportation needs.', TRUE),
('services', 'Our Services - CALI GOLD DRIVE', 'Discover our range of premium transportation services including airport transfers, business travel, special events, and pet-friendly rides.', TRUE),
('contact', 'Contact CALI GOLD DRIVE', 'Get in touch with CALI GOLD DRIVE for booking, questions, or more information about our premium ride services.', TRUE);

-- Insert page content sections
INSERT INTO page_content_sections (page_content_id, section_key, section_value) VALUES 
-- Home page content
(1, 'hero_title', 'Your Ride. Your Way. Always Gold.'),
(1, 'hero_subtitle', 'Premium transportation across Southern California'),
(1, 'hero_description', 'Airport transfers, events, errands, and more. Pet-friendly with no extra fees.'),

-- About page content  
(2, 'mission_statement', 'CALI GOLD DRIVE is dedicated to providing exceptional, private transportation services throughout Southern California with a focus on customer comfort, safety, and satisfaction.'),
(2, 'our_values', 'We believe in gold-standard service, transparent pricing, and treating every customer like family.'),

-- Services page content
(3, 'services_intro', 'We offer a comprehensive range of transportation services designed to meet your every need across Southern California.'),
(3, 'service_guarantee', 'Every ride comes with our gold-standard guarantee: professional drivers, clean vehicles, and exceptional service.'),

-- Contact page content
(4, 'contact_intro', 'Ready to experience gold-level service? Contact us 24/7 for bookings, questions, or more information.'),
(4, 'response_time', 'We typically respond to all inquiries within 30 minutes during business hours.'); 