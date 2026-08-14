INSERT INTO users (id, email, password, role) VALUES (3001, 'fixture-student1@example.com', 'pass', 'STUDENT');
INSERT INTO users (id, email, password, role) VALUES (3002, 'fixture-mentor1@example.com', 'pass', 'MENTOR');
INSERT INTO users (id, email, password, role) VALUES (3003, 'fixture-deletable@example.com', 'pass', 'STUDENT');
INSERT INTO users (id, email, password, role) VALUES (3004, 'fixture-graph-student@example.com', 'pass', 'STUDENT');
INSERT INTO courses (id, name, difficulty, description) VALUES (3001, 'Graph Fixture Course', 'EASY', 'desc');
INSERT INTO subscriptions (id, user_id, course_id, start_date, is_finished) VALUES (3001, 3004, 3001, CURRENT_DATE, FALSE);
