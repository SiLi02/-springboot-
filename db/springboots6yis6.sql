/*
 Navicat Premium Dump SQL

 Source Server         : demo
 Source Server Type    : MySQL
 Source Server Version : 80043 (8.0.43)
 Source Host           : localhost:3306
 Source Schema         : springboots6yis6

 Target Server Type    : MySQL
 Target Server Version : 80043 (8.0.43)
 File Encoding         : 65001

 Date: 16/10/2025 00:31:13
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for charging_pile
-- ----------------------------
DROP TABLE IF EXISTS `charging_pile`;
CREATE TABLE `charging_pile`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `pile_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '充电桩编号',
  `voltage` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '电压V',
  `curren` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '电流A',
  `power` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '功率kW',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '运行状态故障/充电中/空闲',
  `location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '安装位置',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '充电桩信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of charging_pile
-- ----------------------------
INSERT INTO `charging_pile` VALUES (1, '01', '220', '5051', '666', '空闲', '被建议用户与用户有', '2025-10-16 00:09:54', '2025-10-16 00:09:54');

-- ----------------------------
-- Table structure for config
-- ----------------------------
DROP TABLE IF EXISTS `config`;
CREATE TABLE `config`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '名称',
  `value` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '参数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '配置文件' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of config
-- ----------------------------
INSERT INTO `config` VALUES (1, '图1', 'https://pic2.zhimg.com/v2-bbd05b643001014e28bd78e8a29fcf92_r.jpg?source=1940ef5c');
INSERT INTO `config` VALUES (2, '图2', 'https://pic2.zhimg.com/v2-7a9c3a109a2e9f46ba24da4d8dc9a141_r.jpg');
INSERT INTO `config` VALUES (4, '3', 'https://n.sinaimg.cn/sinakd20112/726/w2000h1126/20240324/66bd-19c9cb607f48466f2de6e7a3d7de28a0.jpg');

-- ----------------------------
-- Table structure for login_info
-- ----------------------------
DROP TABLE IF EXISTS `login_info`;
CREATE TABLE `login_info`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '用户名',
  `user_ip` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '登录ip',
  `user_agent` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '登录浏览器',
  `referer` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '来源URL',
  `login_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `session_id` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '会话id',
  `location` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '登录地点',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 25 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '登录日志' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of login_info
-- ----------------------------
INSERT INTO `login_info` VALUES (1, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-09 19:45:38', 'A718BA9F0BC05BA55B1FAFA5B64ABD7F', NULL);
INSERT INTO `login_info` VALUES (2, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-10 19:45:43', 'F78778E07753FC1571184EA34906E5F9', NULL);
INSERT INTO `login_info` VALUES (3, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-11 19:53:02', 'CC05AF4BFAF477717FE995C56EF0AD98', NULL);
INSERT INTO `login_info` VALUES (4, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-11 19:53:26', 'F630BBCEC85875D8480FA19B15587983', NULL);
INSERT INTO `login_info` VALUES (5, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-12 15:55:56', 'CB95BD8F92BA2A9F86101B9C3515AB79', NULL);
INSERT INTO `login_info` VALUES (6, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-12 17:53:49', '7F2C0661A41B216E072E4845BAEC8A5D', NULL);
INSERT INTO `login_info` VALUES (7, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-14 10:54:09', '1CE7C18F785EDDC164E9A0B5D7F4FF6A', NULL);
INSERT INTO `login_info` VALUES (8, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-14 15:37:36', 'A5CB4C58151B35CE912B587EB491B335', NULL);
INSERT INTO `login_info` VALUES (9, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-15 16:50:36', '8940971E3F8A0A02A75400E7017B2965', NULL);
INSERT INTO `login_info` VALUES (10, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-15 20:17:22', 'CCEEC013A57FE4AF12ED701B52D5C80B', NULL);
INSERT INTO `login_info` VALUES (11, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-15 21:35:55', '5AEAD1524454CF65E8F110874D4ED5C3', NULL);
INSERT INTO `login_info` VALUES (12, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-15 21:49:48', 'A35DEEDDF1330FAFD47E53B7B19250D2', NULL);
INSERT INTO `login_info` VALUES (13, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-15 21:49:50', '792CCC8B156AED8DD621004E7FCF0493', NULL);
INSERT INTO `login_info` VALUES (14, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-15 21:50:21', '475A513148CD78DA1B848F920105BE63', NULL);
INSERT INTO `login_info` VALUES (15, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-15 21:52:54', 'AA4521DEC63469A80ED523EF81F0E9BE', NULL);
INSERT INTO `login_info` VALUES (16, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-18 15:21:17', 'C481541259050F3D2484E03DD322A415', NULL);
INSERT INTO `login_info` VALUES (17, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36', 'http://localhost:7777/', '2025-02-18 15:49:38', '805ACC0956545181D7A98F0FB45B5615', NULL);
INSERT INTO `login_info` VALUES (18, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/135.0.0.0 Safari/537.36 Edg/135.0.0.0', 'http://localhost:9888/api/admin/dist/index.html', '2025-04-22 11:08:33', '0E4BFB264B42335B205EBE7D0474FBEB', NULL);
INSERT INTO `login_info` VALUES (19, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/135.0.0.0 Safari/537.36 Edg/135.0.0.0', 'http://localhost:9888/api/admin/dist/index.html', '2025-04-22 11:08:37', '0E4BFB264B42335B205EBE7D0474FBEB', NULL);
INSERT INTO `login_info` VALUES (20, 'admin', '127.0.0.1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/135.0.0.0 Safari/537.36 Edg/135.0.0.0', 'http://localhost:7777/', '2025-04-22 13:39:02', 'A0A4F25963950D2BF84E89A58A770DE4', NULL);
INSERT INTO `login_info` VALUES (21, 'admin', '0:0:0:0:0:0:0:1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/135.0.0.0 Safari/537.36 Edg/135.0.0.0', 'http://localhost:54351/code_name/admin/dist/index.html', '2025-05-06 14:33:19', '9DC9F052DCC0840ED195E3F73C83917B', NULL);
INSERT INTO `login_info` VALUES (22, 'admin', '127.0.0.1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36 Edg/141.0.0.0', 'http://localhost:7777/', '2025-10-15 23:11:23', '0FF22CA3B4387678165A6AE767DD0F77', NULL);
INSERT INTO `login_info` VALUES (23, 'admin', '127.0.0.1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36 Edg/141.0.0.0', 'http://localhost:7777/', '2025-10-15 23:18:47', 'D2686C0E1E017D6F2B3604371ADB58B0', NULL);
INSERT INTO `login_info` VALUES (24, 'admin', '127.0.0.1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36 Edg/141.0.0.0', 'http://localhost:7777/', '2025-10-16 00:19:48', '8F867274D25A3C4932E083C2D904D51E', NULL);

-- ----------------------------
-- Table structure for managers
-- ----------------------------
DROP TABLE IF EXISTS `managers`;
CREATE TABLE `managers`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `account_number` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '账号',
  `password` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '密码',
  `real_name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '姓名',
  `avatar` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '头像',
  `phone` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '手机号',
  `email` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '邮箱',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `role` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '角色',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '管理员' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of managers
-- ----------------------------
INSERT INTO `managers` VALUES (1, 'admin', 'admin', 'admin', 'https://a.520gexing.com/uploads/allimg/2023092610/wwyznshev4r.jpg', '18256568989', 'admin@qq.com', '2025-01-22 10:29:00', '管理员');
INSERT INTO `managers` VALUES (2, 'kd', 'kd', '杜兰特', 'https://a.520gexing.com/uploads/allimg/2023092610/wwyznshev4r.jpg', '15256569696', 'kd@126.com', '2025-02-06 18:10:41', '管理员');

-- ----------------------------
-- Table structure for notices
-- ----------------------------
DROP TABLE IF EXISTS `notices`;
CREATE TABLE `notices`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `title` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '标题',
  `content` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '内容',
  `pictures` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '图片',
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '公告' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of notices
-- ----------------------------
INSERT INTO `notices` VALUES (1, '系统维护通知', '<p>66666尊敬的各位用户，系统将于2024年3月20日凌晨2:00至5:00进行维护升级，期间将暂停服务。请提前做好相关准备，给您带来不便，敬请谅解。<br><img src=\"https://picsum.photos/600/400?random=1\" alt=\"维护图片\" data-href=\"\" style=\"\"/></p>', 'https://picsum.photos/300/200?random=1', '2025-02-10 19:00:26', '2025-02-12 16:43:33');
INSERT INTO `notices` VALUES (2, '新功能上线公告', '<p>我们很高兴地宣布，新功能“数据分析报告”已正式上线！您可以在系统中查看详细的数据分析结果，帮助您更好地决策。欢迎体验并提出宝贵意见。6666666666666<br><img src=\"https://picsum.photos/600/400?random=2\" alt=\"新功能图片\" data-href=\"\" style=\"\"/></p>', 'https://picsum.photos/500/400', '2025-02-10 19:00:26', '2025-02-12 16:37:12');
INSERT INTO `notices` VALUES (3, '春节放假安排', '根据国家法定节假日安排，公司将于2024年2月9日至2月15日放假，2月16日恢复正常工作。祝大家春节快乐，阖家幸福！<br><img src=\"https://picsum.photos/600/400?random=3\" alt=\"春节图片\" style=\"max-width:100%;border-radius:8px;margin:10px 0;\">', 'https://picsum.photos/300/200?random=3', '2025-02-10 19:00:26', '2025-02-10 19:15:22');
INSERT INTO `notices` VALUES (4, '安全升级提醒', '为了提升系统安全性，我们将在2024年3月25日进行安全升级。请各位用户及时修改密码，并确保账户信息的安全。如有问题，请联系客服。<br><img src=\"https://picsum.photos/600/400?random=4\" alt=\"安全升级图片\" style=\"max-width:100%;border-radius:8px;margin:10px 0;\">', 'https://picsum.photos/300/200?random=4', '2025-02-10 19:00:26', '2025-02-10 19:15:22');
INSERT INTO `notices` VALUES (5, '用户反馈奖励计划', '<p>为了感谢广大用户的支持，我们推出了用户反馈奖励计划。凡是在2024年4月1日前提交有效反馈的用户，将有机会获得精美礼品一份！777777777777777777777777<br><img src=\"https://picsum.photos/600/400?random=5\" alt=\"反馈奖励图片\" data-href=\"\" style=\"\"/></p>', 'https://picsum.photos/300/200?random=5', '2025-02-10 19:00:26', '2025-02-12 16:42:10');
INSERT INTO `notices` VALUES (6, '关于系统优化的通知', '我们已对系统进行了全面优化，提升了响应速度和稳定性。如果您在使用过程中遇到任何问题，请及时联系技术支持团队。感谢您的理解与支持！<br><img src=\"https://picsum.photos/600/400?random=6\" alt=\"系统优化图片\" style=\"max-width:100%;border-radius:8px;margin:10px 0;\">', 'https://picsum.photos/300/200?random=6', '2025-02-10 19:00:26', '2025-02-10 19:15:22');

-- ----------------------------
-- Table structure for pile_fault_report
-- ----------------------------
DROP TABLE IF EXISTS `pile_fault_report`;
CREATE TABLE `pile_fault_report`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `pile_id` bigint NULL DEFAULT NULL COMMENT '关联的充电桩ID',
  `reporter_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '报备人姓名',
  `contact_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `fault_description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '故障描述',
  `report_time` datetime NULL DEFAULT NULL COMMENT '报备时间',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '处理状态待处理/已处理/已取消',
  `process_result` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '处理结果',
  `process_time` datetime NULL DEFAULT NULL COMMENT '处理时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '充电桩故障报备表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of pile_fault_report
-- ----------------------------
INSERT INTO `pile_fault_report` VALUES (1, 3, '吴先生', '15759362508', '充电速度慢', '2025-10-16 00:27:20', '待处理', '正在处理', '2025-10-16 00:27:44');

-- ----------------------------
-- Table structure for pile_maintenance
-- ----------------------------
DROP TABLE IF EXISTS `pile_maintenance`;
CREATE TABLE `pile_maintenance`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `pile_id` bigint NULL DEFAULT NULL COMMENT '关联的充电桩ID',
  `maintainer` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '维护人员',
  `maintenance_time` datetime NULL DEFAULT NULL COMMENT '维护时间',
  `maintenance_content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '维护内容',
  `next_maintenance_date` datetime NULL DEFAULT NULL COMMENT '下次维护日期',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '充电桩维护记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of pile_maintenance
-- ----------------------------

-- ----------------------------
-- Table structure for power_consumption
-- ----------------------------
DROP TABLE IF EXISTS `power_consumption`;
CREATE TABLE `power_consumption`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint NULL DEFAULT NULL COMMENT '用户ID',
  `pile_id` bigint NULL DEFAULT NULL COMMENT '充电桩ID',
  `consumption` decimal(10, 0) NULL DEFAULT NULL COMMENT '用电量度',
  `start_time` datetime NULL DEFAULT NULL COMMENT '充电开始时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '充电结束时间',
  `create_time` datetime NULL DEFAULT NULL COMMENT '记录创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户用电量记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of power_consumption
-- ----------------------------
INSERT INTO `power_consumption` VALUES (1, 2, 1, 41, '2025-10-15 23:19:23', '2025-10-15 23:19:26', '2025-10-15 23:19:29');

-- ----------------------------
-- Table structure for token
-- ----------------------------
DROP TABLE IF EXISTS `token`;
CREATE TABLE `token`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` int NOT NULL COMMENT '用户id',
  `user_name` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '用户名',
  `table_name` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '表名',
  `role` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '角色',
  `token` varchar(200) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '凭证',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expirated_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '登录凭证表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of token
-- ----------------------------
INSERT INTO `token` VALUES (1, 1, 'admin', 'managers', '管理员', '633700564508741632', '2025-02-06 20:38:17', '2025-10-16 01:19:48');
INSERT INTO `token` VALUES (2, 1, 'zmm', 'users', '用户', '633699798079377408', '2025-02-09 18:03:17', '2025-10-16 01:16:45');
INSERT INTO `token` VALUES (3, 4, '2', 'users', '用户', '574849426061922304', '2025-02-09 20:01:03', '2025-05-06 15:46:23');
INSERT INTO `token` VALUES (4, 3, 'zs', 'users', '用户', '569758627439710208', '2025-02-11 16:44:05', '2025-04-22 14:37:22');

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_name` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '用户名',
  `password` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '密码',
  `avatar` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '头像',
  `balance` double(10, 2) NULL DEFAULT 0.00 COMMENT '余额',
  `email` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `phone` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '电话',
  `gender` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '性别',
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `user_name`(`user_name` ASC) USING BTREE,
  UNIQUE INDEX `email`(`email` ASC) USING BTREE,
  UNIQUE INDEX `phone`(`phone` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '用户' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (1, 'zmm', '123456', 'https://tse1-mm.cn.bing.net/th/id/OIP-C.Knh5i_ceDHm_cwzEcKFJ2gAAAA?w=221&h=220&c=7&r=0&o=5&pid=1.7', 0.00, 'zmm@qq.com', '18256456888', '女', '2025-02-09 17:59:51', '2025-04-22 13:43:33');
INSERT INTO `users` VALUES (3, 'zs', '123456', NULL, 0.00, '1@qq.com', '18256568989', NULL, '2025-02-09 18:31:12', '2025-02-11 16:43:59');
INSERT INTO `users` VALUES (4, '2', '123456', 'https://a.520gexing.com/uploads/allimg/2018041208/lqjjvsiti5y.jpg', 0.00, '2@qq.com', '18254545656', '男', '2025-02-09 18:31:38', '2025-05-06 14:46:02');

SET FOREIGN_KEY_CHECKS = 1;
