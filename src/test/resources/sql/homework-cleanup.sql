DELETE FROM homeworks WHERE id = 6001;
DELETE FROM homeworks WHERE lesson_id IN (6001, 6002);
DELETE FROM lessons WHERE id IN (6001, 6002);
DELETE FROM courses WHERE id = 6001;
