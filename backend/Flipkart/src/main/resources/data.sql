-- Only insert if not already present (safe for restarts)
INSERT IGNORE INTO users (username, email, password, role, full_name, oauth_user)
VALUES
  ('admin', 'admin@example.com',
   '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
   'ROLE_ADMIN', 'Admin User', false),
  ('user', 'user@example.com',
   '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
   'ROLE_USER', 'Regular User', false);
-- Password above is BCrypt hash of "password"

INSERT IGNORE INTO products (name, description, price, image_url, category, stock) VALUES
  ('iPhone 15 Pro', 'Latest Apple smartphone with titanium design', 129999.00, 'https://via.placeholder.com/300', 'Electronics', 50),
  ('Samsung 65" OLED TV', '4K OLED Smart TV with 120Hz refresh rate', 89999.00, 'https://via.placeholder.com/300', 'Electronics', 20),
  ('Nike Air Max 270', 'Premium running shoes with air cushioning', 8999.00, 'https://via.placeholder.com/300', 'Footwear', 100),
  ('Levi''s 501 Jeans', 'Classic straight fit denim jeans', 3499.00, 'https://via.placeholder.com/300', 'Clothing', 200),
  ('Sony WH-1000XM5', 'Industry leading noise cancelling headphones', 24999.00, 'https://via.placeholder.com/300', 'Electronics', 75),
  ('Instant Pot Duo', '7-in-1 Electric Pressure Cooker', 6999.00, 'https://via.placeholder.com/300', 'Kitchen', 60);
