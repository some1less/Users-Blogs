-- Insert Roles
INSERT INTO role(name) VALUES ('Role 1');
INSERT INTO role(name) VALUES ('Role 2');
INSERT INTO role(name) VALUES ('Role 3');
INSERT INTO role(name) VALUES ('Role 4');
INSERT INTO role(name) VALUES ('Role 5');
INSERT INTO role(name) VALUES ('Role 6');
INSERT INTO role(name) VALUES ('Role 7');
INSERT INTO role(name) VALUES ('Role 8');
INSERT INTO role(name) VALUES ('Role 9');
INSERT INTO role(name) VALUES ('Role 10');
INSERT INTO role(name) VALUES ('Role 11');
INSERT INTO role(name) VALUES ('Role 12');
INSERT INTO role(name) VALUES ('Role 13');
INSERT INTO role(name) VALUES ('Role 14');
INSERT INTO role(name) VALUES ('Role 15');
INSERT INTO role(name) VALUES ('Role 16');
INSERT INTO role(name) VALUES ('Role 17');
INSERT INTO role(name) VALUES ('Role 18');
INSERT INTO role(name) VALUES ('Role 19');
INSERT INTO role(name) VALUES ('Role 20');

-- Insert Users (table name: _user)
INSERT INTO _user(email, managed_Blog_id) VALUES ('user1@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user2@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user3@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user4@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user5@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user6@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user7@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user8@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user9@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user10@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user11@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user12@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user13@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user14@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user15@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user16@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user17@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user18@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user19@example.com', NULL);
INSERT INTO _user(email, managed_Blog_id) VALUES ('user20@example.com', NULL);

-- Insert Blogs
INSERT INTO blog(name) VALUES ('Blog 1');
INSERT INTO blog(name) VALUES ('Blog 2');
INSERT INTO blog(name) VALUES ('Blog 3');
INSERT INTO blog(name) VALUES ('Blog 4');
INSERT INTO blog(name) VALUES ('Blog 5');
INSERT INTO blog(name) VALUES ('Blog 6');
INSERT INTO blog(name) VALUES ('Blog 7');
INSERT INTO blog(name) VALUES ('Blog 8');
INSERT INTO blog(name) VALUES ('Blog 9');
INSERT INTO blog(name) VALUES ('Blog 10');
INSERT INTO blog(name) VALUES ('Blog 11');
INSERT INTO blog(name) VALUES ('Blog 12');
INSERT INTO blog(name) VALUES ('Blog 13');
INSERT INTO blog(name) VALUES ('Blog 14');
INSERT INTO blog(name) VALUES ('Blog 15');
INSERT INTO blog(name) VALUES ('Blog 16');
INSERT INTO blog(name) VALUES ('Blog 17');
INSERT INTO blog(name) VALUES ('Blog 18');
INSERT INTO blog(name) VALUES ('Blog 19');
INSERT INTO blog(name) VALUES ('Blog 20');

UPDATE _user SET managed_Blog_id = 1 WHERE id = 1;
UPDATE _user SET managed_Blog_id = 2 WHERE id = 2;
UPDATE _user SET managed_Blog_id = 3 WHERE id = 3;
UPDATE _user SET managed_Blog_id = 4 WHERE id = 4;
UPDATE _user SET managed_Blog_id = 5 WHERE id = 5;
UPDATE _user SET managed_Blog_id = 6 WHERE id = 6;
UPDATE _user SET managed_Blog_id = 7 WHERE id = 7;
UPDATE _user SET managed_Blog_id = 8 WHERE id = 8;
UPDATE _user SET managed_Blog_id = 9 WHERE id = 9;
UPDATE _user SET managed_Blog_id = 10 WHERE id = 10;
UPDATE _user SET managed_Blog_id = 11 WHERE id = 11;
UPDATE _user SET managed_Blog_id = 12 WHERE id = 12;
UPDATE _user SET managed_Blog_id = 13 WHERE id = 13;
UPDATE _user SET managed_Blog_id = 14 WHERE id = 14;
UPDATE _user SET managed_Blog_id = 15 WHERE id = 15;
UPDATE _user SET managed_Blog_id = 16 WHERE id = 16;
UPDATE _user SET managed_Blog_id = 17 WHERE id = 17;
UPDATE _user SET managed_Blog_id = 18 WHERE id = 18;
UPDATE _user SET managed_Blog_id = 19 WHERE id = 19;
UPDATE _user SET managed_Blog_id = 20 WHERE id = 20;

-- Insert Articles
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 1', 1, 1);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 2', 2, 2);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 3', 3, 3);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 4', 4, 4);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 5', 5, 5);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 6', 6, 6);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 7', 7, 7);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 8', 8, 8);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 9', 9, 9);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 10', 10, 10);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 11', 11, 11);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 12', 12, 12);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 13', 13, 13);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 14', 14, 14);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 15', 15, 15);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 16', 16, 16);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 17', 17, 17);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 18', 18, 18);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 19', 19, 19);
INSERT INTO article(title, author_id, blog_id) VALUES ('Article 20', 20, 20);


INSERT INTO role_users(roles_id, users_id) VALUES (1, 1);
INSERT INTO role_users(roles_id, users_id) VALUES (2, 1);

INSERT INTO role_users(roles_id, users_id) VALUES (2, 2);
INSERT INTO role_users(roles_id, users_id) VALUES (3, 2);

INSERT INTO role_users(roles_id, users_id) VALUES (3, 3);
INSERT INTO role_users(roles_id, users_id) VALUES (4, 3);

INSERT INTO role_users(roles_id, users_id) VALUES (4, 4);
INSERT INTO role_users(roles_id, users_id) VALUES (5, 4);

INSERT INTO role_users(roles_id, users_id) VALUES (5, 5);
INSERT INTO role_users(roles_id, users_id) VALUES (6, 5);

INSERT INTO role_users(roles_id, users_id) VALUES (6, 6);
INSERT INTO role_users(roles_id, users_id) VALUES (7, 6);

INSERT INTO role_users(roles_id, users_id) VALUES (7, 7);
INSERT INTO role_users(roles_id, users_id) VALUES (8, 7);

INSERT INTO role_users(roles_id, users_id) VALUES (8, 8);
INSERT INTO role_users(roles_id, users_id) VALUES (9, 8);

INSERT INTO role_users(roles_id, users_id) VALUES (9, 9);
INSERT INTO role_users(roles_id, users_id) VALUES (10, 9);

INSERT INTO role_users(roles_id, users_id) VALUES (10, 10);
INSERT INTO role_users(roles_id, users_id) VALUES (11, 10);

INSERT INTO role_users(roles_id, users_id) VALUES (11, 11);
INSERT INTO role_users(roles_id, users_id) VALUES (12, 11);

INSERT INTO role_users(roles_id, users_id) VALUES (12, 12);
INSERT INTO role_users(roles_id, users_id) VALUES (13, 12);

INSERT INTO role_users(roles_id, users_id) VALUES (13, 13);
INSERT INTO role_users(roles_id, users_id) VALUES (14, 13);

INSERT INTO role_users(roles_id, users_id) VALUES (14, 14);
INSERT INTO role_users(roles_id, users_id) VALUES (15, 14);

INSERT INTO role_users(roles_id, users_id) VALUES (15, 15);
INSERT INTO role_users(roles_id, users_id) VALUES (16, 15);

INSERT INTO role_users(roles_id, users_id) VALUES (16, 16);
INSERT INTO role_users(roles_id, users_id) VALUES (17, 16);

INSERT INTO role_users(roles_id, users_id) VALUES (17, 17);
INSERT INTO role_users(roles_id, users_id) VALUES (18, 17);

INSERT INTO role_users(roles_id, users_id) VALUES (18, 18);
INSERT INTO role_users(roles_id, users_id) VALUES (19, 18);

INSERT INTO role_users(roles_id, users_id) VALUES (19, 19);
INSERT INTO role_users(roles_id, users_id) VALUES (20, 19);

INSERT INTO role_users(roles_id, users_id) VALUES (20, 20);
INSERT INTO role_users(roles_id, users_id) VALUES (1, 20);