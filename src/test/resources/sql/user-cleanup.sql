DELETE FROM subscriptions WHERE id = 3001;
DELETE FROM courses WHERE id = 3001;
DELETE FROM users WHERE id IN (3001, 3002, 3003, 3004);
DELETE FROM users WHERE email = 'test@example.com';
