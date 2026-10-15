--liquibase formatted sql

--changeset yulian:009_seed_users context:seed
INSERT INTO users (email, password, role)
SELECT CASE WHEN g <= 2 THEN 'admin' || lpad(g::text, 2, '0')
            WHEN g <= 8 THEN 'mentor' || lpad((g - 2)::text, 2, '0')
            ELSE 'student' || lpad((g - 8)::text, 2, '0') END || '@seed.example.com',
       '$2a$10$M2.aIPwo6I8/A2depUGbuO9r.YWXHsCdyJlJ6Mg14o6vWvie0JB3K',
       CASE WHEN g <= 2 THEN 'ADMIN' WHEN g <= 8 THEN 'MENTOR' ELSE 'STUDENT' END
FROM generate_series(1, 30) AS g;

--changeset yulian:010_seed_user_profiles context:seed
INSERT INTO user_profiles (user_id, avatar_url, phone_number, first_name, last_name)
SELECT u.id,
       'https://example.com/avatars/' || u.rn || '.png',
       '+7900' || lpad((1000000 + u.rn)::text, 7, '0'),
       (ARRAY['Alex', 'Maria', 'Ivan', 'Olga', 'Dmitry', 'Anna', 'Sergey', 'Elena', 'Nikita', 'Tatiana', 'Pavel', 'Irina', 'Andrey', 'Natalia', 'Mikhail', 'Svetlana', 'Artem', 'Ekaterina', 'Roman', 'Julia', 'Denis', 'Victoria', 'Kirill', 'Daria', 'Maxim', 'Polina', 'Egor', 'Alina', 'Timur', 'Sofia'])[u.rn],
       (ARRAY['Ivanov', 'Petrova', 'Sidorov', 'Smirnova', 'Kuznetsov', 'Popova', 'Volkov', 'Sokolova', 'Lebedev', 'Kozlova', 'Novikov', 'Morozova', 'Fedorov', 'Orlova', 'Belov', 'Zaitseva', 'Gusev', 'Pavlova', 'Kiselev', 'Medvedeva', 'Tarasov', 'Nikitina', 'Frolov', 'Titova', 'Kalinin', 'Vlasova', 'Zhukov', 'Lukina', 'Bogdanov', 'Romanova'])[u.rn]
FROM (SELECT id, row_number() OVER (ORDER BY id) AS rn
      FROM users WHERE email LIKE '%@seed.example.com') AS u;

--changeset yulian:011_seed_courses context:seed
INSERT INTO courses (name, difficulty, description)
SELECT (ARRAY['Java Core', 'OOP Principles', 'Collections Framework', 'Generics', 'Streams and Lambdas', 'Multithreading', 'Concurrency Utilities', 'JVM and Garbage Collection', 'Exceptions Handling', 'Java I/O and NIO', 'SQL Fundamentals', 'PostgreSQL Practice', 'JDBC', 'Hibernate ORM', 'JPA Mapping', 'Transactions', 'Liquibase Migrations', 'Spring Core', 'Spring MVC', 'Spring Data Access', 'Spring Security', 'JWT Authentication', 'REST API Design', 'Testing with JUnit', 'Mockito Basics', 'Testcontainers', 'Git Workflow', 'Maven Build', 'Docker Basics', 'Apache Kafka'])[g],
       (ARRAY['EASY', 'MEDIUM', 'HARD'])[(g - 1) % 3 + 1],
       'Seed: ' || (ARRAY['Java Core', 'OOP Principles', 'Collections Framework', 'Generics', 'Streams and Lambdas', 'Multithreading', 'Concurrency Utilities', 'JVM and Garbage Collection', 'Exceptions Handling', 'Java I/O and NIO', 'SQL Fundamentals', 'PostgreSQL Practice', 'JDBC', 'Hibernate ORM', 'JPA Mapping', 'Transactions', 'Liquibase Migrations', 'Spring Core', 'Spring MVC', 'Spring Data Access', 'Spring Security', 'JWT Authentication', 'REST API Design', 'Testing with JUnit', 'Mockito Basics', 'Testcontainers', 'Git Workflow', 'Maven Build', 'Docker Basics', 'Apache Kafka'])[g] || ' course'
FROM generate_series(1, 30) AS g;

--changeset yulian:012_seed_lessons context:seed
INSERT INTO lessons (course_id, name, chapter, content)
SELECT c.id,
       'Lesson ' || ((g - 1) % 3 + 1) || ': ' || c.name,
       (g - 1) % 3 + 1,
       'Content of lesson ' || ((g - 1) % 3 + 1) || ' from course "' || c.name || '"'
FROM generate_series(1, 30) AS g
JOIN (SELECT id, name, row_number() OVER (ORDER BY id) AS rn
      FROM courses WHERE description LIKE 'Seed: %') AS c
  ON c.rn = (g - 1) / 3 + 1;

--changeset yulian:013_seed_tasks context:seed
INSERT INTO tasks (lesson_id, content, right_answer)
SELECT l.id, 'Question for "' || l.name || '"', 'Answer ' || l.rn
FROM (SELECT l.id, l.name, row_number() OVER (ORDER BY l.id) AS rn
      FROM lessons l JOIN courses c ON c.id = l.course_id
      WHERE c.description LIKE 'Seed: %') AS l;

--changeset yulian:014_seed_homeworks context:seed
INSERT INTO homeworks (lesson_id, content, answer)
SELECT l.id, 'Homework for "' || l.name || '"', 'Homework answer ' || l.rn
FROM (SELECT l.id, l.name, row_number() OVER (ORDER BY l.id) AS rn
      FROM lessons l JOIN courses c ON c.id = l.course_id
      WHERE c.description LIKE 'Seed: %') AS l;

--changeset yulian:015_seed_subscriptions context:seed
WITH mentors AS (
    SELECT id, row_number() OVER (ORDER BY id) AS rn
    FROM users WHERE role = 'MENTOR' AND email LIKE '%@seed.example.com'
)
INSERT INTO subscriptions (user_id, course_id, current_lesson, start_date, is_finished, mentor_id)
SELECT s.id,
       c.id,
       CASE WHEN (s.rn + k.n) % 5 = 0 THEN NULL
            ELSE (SELECT l.id FROM lessons l WHERE l.course_id = c.id AND l.chapter = (s.rn + k.n) % 3 + 1) END,
       DATE '2026-01-01' + ((s.rn * 7 + k.n * 13) % 250)::int,
       ((s.rn + k.n) % 4 = 0 AND (s.rn + k.n) % 5 <> 0),
       CASE WHEN (s.rn + k.n) % 7 = 0 THEN NULL
            ELSE (SELECT m.id FROM mentors m WHERE m.rn = (s.rn + k.n) % 6 + 1) END
FROM (SELECT id, row_number() OVER (ORDER BY id) AS rn
      FROM users WHERE role = 'STUDENT' AND email LIKE '%@seed.example.com') AS s
CROSS JOIN generate_series(0, 4) AS k(n)
JOIN (SELECT id, rn FROM (SELECT id, row_number() OVER (ORDER BY id) AS rn
                          FROM courses WHERE description LIKE 'Seed: %') AS x
      WHERE rn <= 10) AS c
  ON c.rn = (s.rn + k.n * 2 - 1) % 10 + 1;
