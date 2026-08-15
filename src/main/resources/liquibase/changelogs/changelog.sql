--liquibase formatted sql

--changeset yulian:001_create_users_table
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

--changeset yulian:002_create_userprofiles_table
CREATE TABLE user_profiles (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE REFERENCES users(id) ON DELETE CASCADE,
    avatar_url VARCHAR(255),
    phone_number VARCHAR(50),
    first_name VARCHAR(100),
    last_name VARCHAR(100)
);

--changeset yulian:003_create_courses_table
CREATE TABLE courses (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    difficulty VARCHAR(50),
    description VARCHAR
);

--changeset yulian:004_create_lessons_table
CREATE TABLE lessons (
    id BIGSERIAL PRIMARY KEY,
    course_id BIGINT NOT NULL REFERENCES courses(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    chapter INT,
    content VARCHAR
);

--changeset yulian:005_create_subscriptions_table
CREATE TABLE subscriptions (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    course_id BIGINT NOT NULL REFERENCES courses(id) ON DELETE CASCADE,
    current_lesson BIGINT REFERENCES lessons(id) ON DELETE SET NULL,
    start_date DATE,
    is_finished BOOLEAN DEFAULT FALSE,
    mentor_id BIGINT REFERENCES users(id) ON DELETE SET NULL,
    UNIQUE (user_id, course_id)
);

--changeset yulian:006_create_tasks_table
CREATE TABLE tasks (
    id BIGSERIAL PRIMARY KEY,
    lesson_id BIGINT NOT NULL REFERENCES lessons(id) ON DELETE CASCADE,
    content VARCHAR,
    right_answer VARCHAR(255)
);

--changeset yulian:007_create_homeworks_table
CREATE TABLE homeworks (
    id BIGSERIAL PRIMARY KEY,
    lesson_id BIGINT NOT NULL UNIQUE REFERENCES lessons(id) ON DELETE CASCADE,
    content VARCHAR,
    answer VARCHAR(255)
);

--changeset yulian:008_create_indexes_for_foreign_keys
CREATE INDEX idx_user_profiles_user_id ON user_profiles(user_id);
CREATE INDEX idx_lessons_course_id ON lessons(course_id);
CREATE INDEX idx_subscriptions_user_id ON subscriptions(user_id);
CREATE INDEX idx_subscriptions_course_id ON subscriptions(course_id);
CREATE INDEX idx_subscriptions_current_lesson ON subscriptions(current_lesson);
CREATE INDEX idx_subscriptions_mentor_id ON subscriptions(mentor_id);
CREATE INDEX idx_tasks_lesson_id ON tasks(lesson_id);
