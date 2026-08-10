--liquibase formatted sql

--changeset yulian:001_create_users_table
CREATE TABLE users (
    user_id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

--changeset yulian:002_create_userprofiles_table
CREATE TABLE userprofiles (
    user_id BIGINT PRIMARY KEY REFERENCES users(user_id) ON DELETE CASCADE,
    avatarurl VARCHAR(255),
    phonenumber VARCHAR(50),
    firstname VARCHAR(100),
    lastname VARCHAR(100)
);

--changeset yulian:003_create_courses_table
CREATE TABLE courses (
    course_id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    difficulty VARCHAR(50),
    description VARCHAR
);

--changeset yulian:004_create_lessons_table
CREATE TABLE lessons (
    lesson_id BIGSERIAL PRIMARY KEY,
    course_id BIGINT NOT NULL REFERENCES courses(course_id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    chapter INT,
    content VARCHAR
);

--changeset yulian:005_create_subscriptions_table
CREATE TABLE subscriptions (
    user_id BIGINT NOT NULL REFERENCES users(user_id) ON DELETE CASCADE,
    course_id BIGINT NOT NULL REFERENCES courses(course_id) ON DELETE CASCADE,
    current_lesson BIGINT REFERENCES lessons(lesson_id) ON DELETE SET NULL,
    startdate DATE,
    isfinished BOOLEAN DEFAULT FALSE,
    mentor_id BIGINT REFERENCES users(user_id) ON DELETE SET NULL,
    PRIMARY KEY (user_id, course_id)
);

--changeset yulian:006_create_tasks_table
CREATE TABLE tasks (
    task_id BIGSERIAL PRIMARY KEY,
    lesson_id BIGINT NOT NULL REFERENCES lessons(lesson_id) ON DELETE CASCADE,
    content VARCHAR,
    rightanswer VARCHAR(255)
);

--changeset yulian:007_create_homeworks_table
CREATE TABLE homeworks (
    lesson_id BIGINT PRIMARY KEY REFERENCES lessons(lesson_id) ON DELETE CASCADE,
    content VARCHAR,
    answer VARCHAR(255)
);

--changeset yulian:008_create_indexes_for_foreign_keys
CREATE INDEX idx_userprofiles_user_id ON userprofiles(user_id);
CREATE INDEX idx_lessons_course_id ON lessons(course_id);
CREATE INDEX idx_subscriptions_user_id ON subscriptions(user_id);
CREATE INDEX idx_subscriptions_course_id ON subscriptions(course_id);
CREATE INDEX idx_subscriptions_current_lesson ON subscriptions(current_lesson);
CREATE INDEX idx_subscriptions_mentor_id ON subscriptions(mentor_id);
CREATE INDEX idx_tasks_lesson_id ON tasks(lesson_id);
