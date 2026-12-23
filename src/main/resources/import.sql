INSERT INTO users (user_id, user_name, user_passwd, user_email, approved)
SELECT nextval('seq_user'), 'admin', '$2a$10$YwKsiruEENp6iyE1LEWvQezAc3mlNeWhYH2Pw/0aTYL4Yrq5bPjsG', 'admin@gmail.com', TRUE
WHERE NOT EXISTS (SELECT 1 FROM users WHERE user_email = 'admin@gmail.com');
INSERT INTO roles (user_id, user_role) SELECT u.user_id, 'ADMIN' FROM users u WHERE u.user_email = 'admin@gmail.com' AND NOT EXISTS (SELECT 1 FROM roles r WHERE r.user_id=u.user_id AND r.user_role='ADMIN');
INSERT INTO roles (user_id, user_role) SELECT u.user_id, 'USER' FROM users u WHERE u.user_email = 'admin@gmail.com' AND NOT EXISTS (SELECT 1 FROM roles r WHERE r.user_id=u.user_id AND r.user_role='USER');
