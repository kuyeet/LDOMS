/*
 Navicat Premium Data Transfer

 Source Server         : root
 Source Server Type    : MySQL
 Source Server Version : 80400
 Source Host           : localhost:3306
 Source Schema         : ldoms

 Target Server Type    : MySQL
 Target Server Version : 80400
 File Encoding         : 65001

 Date: 22/06/2024 00:24:10
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `user_id` int NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `user_role` enum('访客','客服','审核员','基础数据管理员','系统管理员','超级管理员') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '访客' COMMENT '身份',
  `nickname` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '昵称',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (1, 'admin', 'admin123', '超级管理员', '超级管理员');
INSERT INTO `users` VALUES (2, 'customerservice', '123456', '客服', '客服');
INSERT INTO `users` VALUES (3, 'auditor', '123456', '审核员', '审核员');
INSERT INTO `users` VALUES (4, 'basicdata', '123456', '基础数据管理员', '基础数据管理员');
INSERT INTO `users` VALUES (5, 'system', '123456', '系统管理员', '系统管理员');
INSERT INTO `users` VALUES (6, 'visitor', '123456', '访客', '访客');

SET FOREIGN_KEY_CHECKS = 1;
