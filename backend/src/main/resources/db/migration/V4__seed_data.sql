-- 1. Create Organization
INSERT INTO organizations (name, stripe_account_id, created_at, updated_at)
VALUES 
('Acme Corp', 'acct_123456789', NOW(), NOW()),
('Globex Inc', 'acct_987654321', NOW(), NOW());

-- 2. Create Users
-- Password is 'password' (BCrypt hash)
INSERT INTO users (organization_id, email, password_hash, first_name, last_name, role, created_at, updated_at)
VALUES 
(1, 'admin@acme.com', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'John', 'Doe', 'ADMIN', NOW(), NOW()),
(1, 'user@acme.com', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'Jane', 'Smith', 'USER', NOW(), NOW()),
(2, 'admin@globex.com', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'Bob', 'Ross', 'ADMIN', NOW(), NOW());

-- 3. Create Products (Mocking Stripe IDs)
INSERT INTO products (organization_id, stripe_product_id, stripe_price_id, name, amount, currency, interval_unit, created_at)
VALUES 
(1, 'prod_basic', 'price_basic_monthly', 'Basic Plan', 29.00, 'USD', 'MONTHLY', NOW()),
(1, 'prod_pro', 'price_pro_monthly', 'Pro Plan', 99.00, 'USD', 'MONTHLY', NOW());

-- 4. Create Clients
INSERT INTO clients (organization_id, name, email, vat_number, address, notes, created_at, updated_at)
VALUES 
(1, 'Wayne Enterprises', 'bruce@wayne.com', 'US123456789', 'Gotham City', 'Key Account', NOW(), NOW()),
(1, 'Stark Industries', 'tony@stark.com', 'US987654321', 'Malibu, CA', 'Tech Giant', NOW(), NOW()),
(1, 'Cyberdyne Systems', 'miles@cyberdyne.com', 'US555555555', 'Sunnyvale, CA', 'Risky', NOW(), NOW()),
(2, 'Oscorp', 'norman@oscorp.com', 'US777777777', 'New York, NY', null, NOW(), NOW());

-- 5. Create Subscriptions
INSERT INTO subscriptions (organization_id, client_id, stripe_subscription_id, status, current_period_end, created_at, updated_at)
VALUES 
(1, 1, 'sub_123456', 'ACTIVE', DATE_ADD(NOW(), INTERVAL 1 MONTH), NOW(), NOW()),
(1, 2, 'sub_654321', 'PAST_DUE', DATE_SUB(NOW(), INTERVAL 2 DAY), NOW(), NOW());

-- 6. Create Invoices
INSERT INTO invoices (organization_id, client_id, stripe_invoice_id, amount, currency, status, pdf_url, issue_date)
VALUES 
(1, 1, 'in_123456', 29.00, 'USD', 'PAID', 'https://example.com/invoice1.pdf', DATE_SUB(NOW(), INTERVAL 1 MONTH)),
(1, 1, 'in_123457', 29.00, 'USD', 'PAID', 'https://example.com/invoice2.pdf', NOW()),
(1, 2, 'in_654321', 99.00, 'USD', 'OPEN', null, NOW());
