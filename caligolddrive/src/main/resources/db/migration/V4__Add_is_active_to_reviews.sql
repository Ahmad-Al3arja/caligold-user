-- Add is_active column to reviews table
ALTER TABLE reviews ADD COLUMN is_active BOOLEAN DEFAULT TRUE;

-- Update existing reviews to be active
UPDATE reviews SET is_active = TRUE WHERE is_active IS NULL; 