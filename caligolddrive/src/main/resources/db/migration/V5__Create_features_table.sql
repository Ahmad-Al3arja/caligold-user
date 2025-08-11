-- Create features table
CREATE TABLE features (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description VARCHAR(500) NOT NULL,
    icon VARCHAR(50) NOT NULL,
    image_url VARCHAR(500),
    display_order INT DEFAULT 0,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Insert default features for "Why Choose CALI GOLD DRIVE"
INSERT INTO features (title, description, icon, image_url, display_order, is_active) VALUES
('100% Pet-Friendly', 'No Extra Charges', '🐾', '/images/pet-friendly.jpg', 1, TRUE),
('Driver Choice', 'Male & Female Drivers', '👥', '/images/driver-choice.jpg', 2, TRUE),
('Flexible Payment', 'Multiple Options', '💳', '/images/payment.jpg', 3, TRUE),
('Flight Tracking', 'No Delay Fees', '✈️', '/images/flight-tracking.jpg', 4, TRUE),
('Safety First', 'Vetted Drivers', '🛡️', '/images/safety.jpg', 5, TRUE),
('Premium Fleet', 'Luxury Vehicles', '🚗', '/images/premium-fleet.jpg', 6, TRUE); 