-- Add token and token_expiration columns to users table

ALTER TABLE users 
ADD COLUMN token VARCHAR(500),
ADD COLUMN token_expiration TIMESTAMP;

-- Create index on token_expiration for cleanup queries
CREATE INDEX idx_users_token_expiration ON users(token_expiration);
