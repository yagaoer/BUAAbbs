-- 用户表 (users)
CREATE TABLE `users` (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `email` varchar(100) NOT NULL,
  `password` varchar(255) NOT NULL,
  `created_at` datetime DEFAULT NULL,
  `last_login` datetime DEFAULT NULL,
  `profile` varchar(255) DEFAULT NULL,
  `avatar` varchar(255)  DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`),
  UNIQUE KEY `email` (`email`)
)

-- 帖子表 (posts)
CREATE TABLE `posts` (
    `post_id` int NOT NULL AUTO_INCREMENT,
    `user_id` int NOT NULL,
    `post_area` int NOT NULL,
    `post_type` varchar(10) NOT NULL,
    `post_title` varchar(255) NOT NULL,
    `created_at` datetime DEFAULT NULL,
    PRIMARY KEY (`post_id`),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- 用户-标签表 (usertags)
CREATE TABLE `usertags` (
    `id` int NOT NULL AUTO_INCREMENT,
    `user_id` int NOT NULL,
    `tag` varchar(255) NOT NULL,
    PRIMARY KEY (`id`),
    UNIQUE(user_id, tag), -- 用户不能重复关注标签
    FOREIGN KEY (user_id) REFERENCES posts(id),
);

-- 帖子-标签表 (posttags)
CREATE TABLE `posttags` (
    `id` int NOT NULL AUTO_INCREMENT,
    `post_id` int NOT NULL,
    `tag` varchar(255) NOT NULL,
    PRIMARY KEY (`id`),
    UNIQUE(post_id, tag), -- 帖子不能重复使用相同标签
    FOREIGN KEY (post_id) REFERENCES posts(post_id),
);

-- 评论表 (comments)
CREATE TABLE `comments` (
    `comment_id` int NOT NULL AUTO_INCREMENT,
    `post_id` int NOT NULL,
    `user_id` int NOT NULL,
    `content` TEXT NOT NULL,
    `created_at` datetime DEFAULT NULL,
    PRIMARY KEY (`comment_id`),
    FOREIGN KEY (post_id) REFERENCES posts(post_id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);


-- 帖子-内容表 (postcontents)
CREATE TABLE `postcontents` (
    `id` int NOT NULL AUTO_INCREMENT,
    `post_id` int NOT NULL,
    `type` varchar(10) NOT NULL,
    `data` TEXT NOT NULL,
    PRIMARY KEY (`id`),
    FOREIGN KEY (post_id) REFERENCES posts(post_id),
);

-- 创建点赞表 (likes)
CREATE TABLE likes (
    `id` int NOT NULL AUTO_INCREMENT,
    `post_id` int NOT NULL,
    `user_id` int NOT NULL,
    `create_time` datetime DEFAULT NULL,
    PRIMARY KEY (`id`),
    UNIQUE(post_id, user_id), -- 防止用户对同一帖子多次点赞
    FOREIGN KEY (post_id) REFERENCES posts(post_id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- 创建收藏表 (bookmarks)
CREATE TABLE bookmarks (
    `id` int NOT NULL AUTO_INCREMENT,
    `post_id` int NOT NULL,
    `user_id` int NOT NULL,
    `create_time` datetime DEFAULT NULL,
    PRIMARY KEY (`id`),
    UNIQUE(post_id, user_id), -- 防止用户对同一帖子多次点赞
    FOREIGN KEY (post_id) REFERENCES posts(post_id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- 创建消息表 (chats)
CREATE TABLE chats (
    `chat_id` int NOT NULL AUTO_INCREMENT,
    `from_id` int NOT NULL,
    `to_id` int NOT NULL,
    `message` varchar(255) NOT NULL,
    `created_at` datetime DEFAULT NULL,
    PRIMARY KEY (`chat_id`),
    UNIQUE(from_id, to_id), -- 防止重复添加好友
    FOREIGN KEY (from_id) REFERENCES users(id),
    FOREIGN KEY (to_id) REFERENCES users(id)
);

-- 创建举报表 (reports)
CREATE TABLE reports (
    `report_id` int NOT NULL AUTO_INCREMENT,
    `report_type` varchar(10) NOT NULL,
    `target_id` int NOT NULL,
    `user_id` int NOT NULL,
    `reason` int NOT NULL,
    `message` VARCHAR(255) NOT NULL,
    `created_at` datetime DEFAULT NULL,
    PRIMARY KEY (`report_id`),
    FOREIGN KEY (user_id) REFERENCES users(id)
);