-- HemoCell Database Initialization Script
-- This script runs when the MySQL container starts for the first time

-- Create the database if it doesn't exist
CREATE DATABASE IF NOT EXISTS hemocell_db;
USE hemocell_db;

-- Set character set and collation
ALTER DATABASE hemocell_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Create a test table to verify database connectivity
CREATE TABLE IF NOT EXISTS database_initialized (
    id INT AUTO_INCREMENT PRIMARY KEY,
    initialized_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(50) DEFAULT 'OK'
);

-- Insert a record to mark successful initialization
INSERT INTO database_initialized (status) VALUES ('Database initialized successfully');

-- Grant privileges to the hemocell_user
GRANT ALL PRIVILEGES ON hemocell_db.* TO 'hemocell_user'@'%';
FLUSH PRIVILEGES;

-- Show that initialization is complete
SELECT 'HemoCell database initialized successfully!' as message;
