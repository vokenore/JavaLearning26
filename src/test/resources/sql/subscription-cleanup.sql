DELETE FROM subscriptions WHERE id = 7001;
DELETE FROM subscriptions WHERE user_id = 7001;
DELETE FROM courses WHERE id IN (7001, 7002);
DELETE FROM users WHERE id IN (7001, 7002);
