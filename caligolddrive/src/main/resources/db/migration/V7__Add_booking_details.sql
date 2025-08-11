-- V7__Add_booking_details.sql
-- CALI GOLD DRIVE - Add detailed booking information fields

-- Add new columns to bookings table for detailed pickup/dropoff information
ALTER TABLE bookings 
ADD COLUMN pickup_details TEXT COMMENT 'Building #, Room #, Floor, Special Instructions',
ADD COLUMN dropoff_details TEXT COMMENT 'Building #, Room #, Floor, Special Instructions',
ADD COLUMN payment_intent_id VARCHAR(255) COMMENT 'Stripe Payment Intent ID',
ADD COLUMN service_type VARCHAR(100) COMMENT 'Service type (Airport Pickup, Business, etc.)',
ADD COLUMN duration_hours INT COMMENT 'Booking duration in hours';

-- Add indexes for better performance
CREATE INDEX idx_bookings_payment_intent ON bookings(payment_intent_id);
CREATE INDEX idx_bookings_service_type ON bookings(service_type);
CREATE INDEX idx_bookings_payment_status ON bookings(payment_status);

-- Update existing bookings to have default values
UPDATE bookings SET 
    pickup_details = CONCAT('Default pickup location: ', pickup_location),
    dropoff_details = CONCAT('Default dropoff location: ', dropoff_location),
    service_type = 'Standard Service',
    duration_hours = 1
WHERE pickup_details IS NULL OR dropoff_details IS NULL OR service_type IS NULL OR duration_hours IS NULL; 