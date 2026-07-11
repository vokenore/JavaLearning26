CREATE TABLE SUBSCRIPTIONS(
    user_id int REFERENCES users(user_id),
    course_id int REFERENCES courses(course_id),
    current_lesson int REFERENCES lessons(lesson_id),
    startdate date,
    PRIMARY KEY (user_id, course_id)
)