INSERT INTO courses (id, name, difficulty, description) VALUES (2001, 'Fixture Course B', 'MEDIUM', 'desc');
INSERT INTO lessons (id, course_id, name, chapter, content) VALUES (2001, 2001, 'Fixture Lesson 1', 1, 'content 1');
INSERT INTO lessons (id, course_id, name, chapter, content) VALUES (2002, 2001, 'Fixture Lesson 2', 2, 'content 2');
INSERT INTO courses (id, name, difficulty, description) VALUES (2002, 'Fixture Course C', 'HARD', 'desc');
INSERT INTO lessons (id, course_id, name, chapter, content) VALUES (2003, 2002, 'Fixture Lesson With Tasks', 1, 'content');
INSERT INTO tasks (id, lesson_id, content, right_answer) VALUES (2001, 2003, 'Task 1', 'Answer 1');
INSERT INTO tasks (id, lesson_id, content, right_answer) VALUES (2002, 2003, 'Task 2', 'Answer 2');
