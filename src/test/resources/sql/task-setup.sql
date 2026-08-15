INSERT INTO courses (id, name, difficulty, description) VALUES (5001, 'Task Fixture Course', 'EASY', 'desc');
INSERT INTO lessons (id, course_id, name, chapter, content) VALUES (5001, 5001, 'Task Fixture Lesson', 1, 'content');
INSERT INTO tasks (id, lesson_id, content, right_answer) VALUES (5001, 5001, 'Existing task', 'Existing answer');
