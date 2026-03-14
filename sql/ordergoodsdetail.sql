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

 Date: 22/06/2024 00:23:47
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for ordergoodsdetail
-- ----------------------------
DROP TABLE IF EXISTS `ordergoodsdetail`;
CREATE TABLE `ordergoodsdetail`  (
  `ordergoods_id` int NOT NULL AUTO_INCREMENT COMMENT '订单货物详情ID',
  `order_id` int NULL DEFAULT NULL COMMENT '订单ID',
  `goods_id` int NULL DEFAULT NULL COMMENT '货物ID',
  `goods_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '货物名称',
  `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '货物所属类型',
  `packaging` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '包装方式',
  `unit` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '计量单位',
  `length` decimal(10, 2) NULL DEFAULT NULL COMMENT '单位长度',
  `width` decimal(10, 2) NULL DEFAULT NULL COMMENT '单位宽度',
  `height` decimal(10, 2) NULL DEFAULT NULL COMMENT '单位高度',
  `weight` decimal(10, 2) NULL DEFAULT NULL COMMENT '单位重量',
  `temperature` decimal(10, 2) NULL DEFAULT NULL COMMENT '保鲜温度',
  `shelf_life` int NULL DEFAULT NULL COMMENT '保质期',
  PRIMARY KEY (`ordergoods_id`) USING BTREE,
  INDEX `detailorderid`(`order_id` ASC) USING BTREE,
  INDEX `detailgoodid`(`goods_id` ASC) USING BTREE,
  CONSTRAINT `ordergoodsdetail_ibfk_1` FOREIGN KEY (`goods_id`) REFERENCES `goods` (`goods_id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `ordergoodsdetail_ibfk_2` FOREIGN KEY (`order_id`) REFERENCES `orders` (`orders_id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ordergoodsdetail
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
