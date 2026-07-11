CREATE TABLE userprofiles (
    user_id int PRIMARY KEY REFERENCES users(user_id),
    avatarurl varchar,
    phonenumber varchar(20) unique,
    email varchar(100) unique
)