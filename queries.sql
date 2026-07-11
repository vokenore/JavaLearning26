SELECT * FROM userprofiles 
JOIN users ON userprofiles.user_id = users.user_id;

SELECT * FROM lessons 
JOIN courses ON lessons.course_id = courses.course_id;

SELECT * FROM subscriptions 
JOIN users ON subscriptions.user_id = users.user_id
JOIN courses ON subscriptions.course_id = courses.course_id;