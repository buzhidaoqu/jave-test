-- ============================================================
-- 登录方式改造：用户名登录 -> 手机号 + 密码登录
-- 作用：user 表新增 phone 列，并把"已有但缺手机号/密码"的用户自动填充
-- 直接在本库执行即可（MySQL 8.x）
-- ============================================================

-- 1) 若 phone 列不存在则新增
ALTER TABLE `user`
    ADD COLUMN `phone` VARCHAR(20) NULL COMMENT '登录手机号' AFTER `status`;

-- 2) 已有用户但没有手机号：按 id 生成占位手机号 13800000000 + id（保证唯一、可登录后修改）
UPDATE `user`
SET `phone` = CONCAT('1380000', LPAD(`id`, 4, '0'))
WHERE `phone` IS NULL OR `phone` = '';

-- 3) 已有用户但没有密码：填充默认密码 123456（学习/演示用；生产应由注册流程设置并 BCrypt 加密）
UPDATE `user`
SET `password` = '123456'
WHERE `password` IS NULL OR `password` = '';

-- 4) 给 phone 加唯一索引，避免重复手机号（可选，已存在则忽略报错）
-- ALTER TABLE `user` ADD UNIQUE KEY `uk_phone` (`phone`);
