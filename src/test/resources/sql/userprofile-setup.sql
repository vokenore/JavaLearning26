INSERT INTO users (id, email, password, role) VALUES (4001, 'profile-owner1@example.com', 'pass', 'STUDENT');
INSERT INTO users (id, email, password, role) VALUES (4002, 'profile-owner2@example.com', 'pass', 'STUDENT');
INSERT INTO user_profiles (id, user_id, avatar_url, phone_number, first_name, last_name) VALUES (4001, 4002, 'avatar.png', '111', 'Existing', 'Profile');
