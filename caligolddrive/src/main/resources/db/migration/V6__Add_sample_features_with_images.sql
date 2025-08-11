-- Add sample features with image paths for admin management
INSERT INTO features (title, description, icon, image_url, display_order, is_active, created_at, updated_at) VALUES
('100% Pet-Friendly', 'Bring your furry friends along at no additional cost. We understand they''re part of the family.', '🐾', '/images/pet-friendly.jpg', 1, true, NOW(), NOW()),
('Driver Choice', 'Request your preferred driver for comfort and safety. Your peace of mind matters to us.', '👥', '/images/driver-choice.jpg', 2, true, NOW(), NOW()),
('Flexible Payment', 'Zelle, Apple Pay, Venmo, Cash, or Card. Choose what''s convenient for you.', '💳', '/images/payment.jpg', 3, true, NOW(), NOW()),
('Flight Tracking', 'We track your flights and adjust pickup times automatically. No extra charges for delays.', '✈️', '/images/flight-tracking.jpg', 4, true, NOW(), NOW()),
('Safety First', 'All drivers are professionally vetted, respectful, and trained for your safety.', '🛡️', '/images/safety.jpg', 5, true, NOW(), NOW()),
('Premium Fleet', 'SUVs, Sedans, and Vans - all maintained to the highest standards of cleanliness and comfort.', '🚗', '/images/premium-fleet.jpg', 6, true, NOW(), NOW()); 