INSERT INTO users (id, email, password, role) VALUES (7001, 'sub-student@example.com', 'pass', 'STUDENT');
INSERT INTO users (id, email, password, role) VALUES (7002, 'sub-mentor@example.com', 'pass', 'MENTOR');
INSERT INTO courses (id, name, difficulty, description) VALUES (7001, 'Subscription Fixture Course', 'EASY', 'desc');
INSERT INTO courses (id, name, difficulty, description) VALUES (7002, 'Subscription Fixture Course 2', 'MEDIUM', 'desc');
INSERT INTO subscriptions (id, user_id, course_id, start_date, is_finished, mentor_id) VALUES (7001, 7001, 7001, CURRENT_DATE, FALSE, 7002);
INSERT INTO users (id, email, password, role) VALUES (7003, 'sub-other-mentor@example.com', 'pass', 'MENTOR');
INSERT INTO lessons (id, course_id, name, chapter, content) VALUES (7001, 7001, 'Subscription Fixture Lesson 1', 1, 'content');
INSERT INTO lessons (id, course_id, name, chapter, content) VALUES (7002, 7002, 'Subscription Fixture Lesson 2', 1, 'content');
