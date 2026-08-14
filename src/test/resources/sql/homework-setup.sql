INSERT INTO courses (id, name, difficulty, description) VALUES (6001, 'Homework Fixture Course', 'EASY', 'desc');
INSERT INTO lessons (id, course_id, name, chapter, content) VALUES (6001, 6001, 'Homework Fixture Lesson', 1, 'content');
INSERT INTO lessons (id, course_id, name, chapter, content) VALUES (6002, 6001, 'Homework Fixture Lesson 2', 2, 'content');
INSERT INTO homeworks (id, lesson_id, content, answer) VALUES (6001, 6001, 'Existing homework', 'Existing answer');
