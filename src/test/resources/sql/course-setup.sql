INSERT INTO courses (id, name, difficulty, description) VALUES (1001, 'Existing Course', 'EASY', 'Pre-seeded for update test');
INSERT INTO courses (id, name, difficulty, description) VALUES (1002, 'Deletable Course', 'HARD', 'Pre-seeded for delete test');
INSERT INTO courses (id, name, difficulty, description) VALUES (1003, 'Easy Fixture Course', 'EASY', 'd1');
INSERT INTO courses (id, name, difficulty, description) VALUES (1004, 'Hard Fixture Course', 'HARD', 'd2');
INSERT INTO courses (id, name, difficulty, description) VALUES (1005, 'Course With Lessons', 'MEDIUM', 'desc');
INSERT INTO lessons (id, course_id, name, chapter, content) VALUES (1001, 1005, 'Fixture Lesson 1', 1, 'content 1');
INSERT INTO lessons (id, course_id, name, chapter, content) VALUES (1002, 1005, 'Fixture Lesson 2', 2, 'content 2');
