-- ----------------------------
-- Table structure for `sys_alert_rule`
-- ----------------------------
DROP TABLE IF EXISTS `sys_alert_rule`;
CREATE TABLE `sys_alert_rule` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `rule_name` varchar(128) NOT NULL COMMENT '规则名称',
  `rule_code` varchar(64) NOT NULL COMMENT '规则编码',
  `rule_type` varchar(32) NOT NULL COMMENT '规则类型',
  `rule_condition` text NOT NULL COMMENT '规则条件',
  `notify_channels` varchar(256) NOT NULL COMMENT '通知渠道，逗号分隔',
  `notify_groups` varchar(256) NOT NULL COMMENT '通知组，逗号分隔',
  `priority` int(11) NOT NULL DEFAULT '1' COMMENT '优先级：1-低，2-中，3-高',
  `status` int(11) NOT NULL DEFAULT '1' COMMENT '状态：1-启用，2-禁用',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `update_time` varchar(64) DEFAULT NULL COMMENT '更新时间',
  `update_id` int(11) DEFAULT '0' COMMENT '更新人',
  `create_time` varchar(64) DEFAULT NULL COMMENT '创建时间',
  `create_id` int(11) DEFAULT '0' COMMENT '创建者',
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_SYS_ALERT_RULE_CODE` (`rule_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='预警规则表';

-- ----------------------------
-- Table structure for `sys_notify_channel`
-- ----------------------------
DROP TABLE IF EXISTS `sys_notify_channel`;
CREATE TABLE `sys_notify_channel` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `channel_name` varchar(64) NOT NULL COMMENT '渠道名称',
  `channel_code` varchar(32) NOT NULL COMMENT '渠道编码',
  `channel_type` varchar(32) NOT NULL COMMENT '渠道类型：sms-短信，email-邮件，message-站内信',
  `config` text NOT NULL COMMENT '渠道配置',
  `status` int(11) NOT NULL DEFAULT '1' COMMENT '状态：1-启用，2-禁用',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `update_time` varchar(64) DEFAULT NULL COMMENT '更新时间',
  `update_id` int(11) DEFAULT '0' COMMENT '更新人',
  `create_time` varchar(64) DEFAULT NULL COMMENT '创建时间',
  `create_id` int(11) DEFAULT '0' COMMENT '创建者',
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_SYS_NOTIFY_CHANNEL_CODE` (`channel_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='通知渠道表';

-- ----------------------------
-- Table structure for `sys_notify_group`
-- ----------------------------
DROP TABLE IF EXISTS `sys_notify_group`;
CREATE TABLE `sys_notify_group` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `group_name` varchar(128) NOT NULL COMMENT '组名称',
  `group_code` varchar(64) NOT NULL COMMENT '组编码',
  `group_type` varchar(32) NOT NULL COMMENT '组类型',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `update_time` varchar(64) DEFAULT NULL COMMENT '更新时间',
  `update_id` int(11) DEFAULT '0' COMMENT '更新人',
  `create_time` varchar(64) DEFAULT NULL COMMENT '创建时间',
  `create_id` int(11) DEFAULT '0' COMMENT '创建者',
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_SYS_NOTIFY_GROUP_CODE` (`group_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='通知组表';

-- ----------------------------
-- Table structure for `sys_notify_group_user`
-- ----------------------------
DROP TABLE IF EXISTS `sys_notify_group_user`;
CREATE TABLE `sys_notify_group_user` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `group_id` int(11) NOT NULL COMMENT '通知组ID',
  `user_id` int(11) NOT NULL COMMENT '用户ID',
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_SYS_NOTIFY_GROUP_USER` (`group_id`, `user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='通知组用户关联表';

-- ----------------------------
-- Table structure for `sys_alert_record`
-- ----------------------------
DROP TABLE IF EXISTS `sys_alert_record`;
CREATE TABLE `sys_alert_record` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `rule_id` int(11) NOT NULL COMMENT '规则ID',
  `rule_name` varchar(128) NOT NULL COMMENT '规则名称',
  `rule_code` varchar(64) NOT NULL COMMENT '规则编码',
  `alert_time` varchar(64) NOT NULL COMMENT '预警时间',
  `alert_content` text NOT NULL COMMENT '预警内容',
  `priority` int(11) NOT NULL DEFAULT '1' COMMENT '优先级：1-低，2-中，3-高',
  `status` int(11) NOT NULL DEFAULT '1' COMMENT '状态：1-未处理，2-已处理',
  `handle_time` varchar(64) DEFAULT NULL COMMENT '处理时间',
  `handle_user` int(11) DEFAULT NULL COMMENT '处理人',
  `handle_content` text DEFAULT NULL COMMENT '处理内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='预警记录表';

-- ----------------------------
-- Table structure for `sys_notify_record`
-- ----------------------------
DROP TABLE IF EXISTS `sys_notify_record`;
CREATE TABLE `sys_notify_record` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `alert_id` int(11) NOT NULL COMMENT '预警ID',
  `channel_id` int(11) NOT NULL COMMENT '渠道ID',
  `channel_name` varchar(64) NOT NULL COMMENT '渠道名称',
  `channel_code` varchar(32) NOT NULL COMMENT '渠道编码',
  `user_id` int(11) NOT NULL COMMENT '用户ID',
  `user_name` varchar(64) NOT NULL COMMENT '用户名',
  `notify_time` varchar(64) NOT NULL COMMENT '通知时间',
  `notify_content` text NOT NULL COMMENT '通知内容',
  `status` int(11) NOT NULL DEFAULT '1' COMMENT '状态：1-发送中，2-已发送，3-发送失败',
  `error_msg` varchar(500) DEFAULT NULL COMMENT '错误信息',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='通知记录表';

-- ----------------------------
-- Records of sys_notify_channel
-- ----------------------------
INSERT INTO `sys_notify_channel` VALUES ('1', '邮件通知', 'email', 'email', '{"host":"smtp.example.com","port":25,"username":"notify@example.com","password":"password"}', '1', '邮件通知渠道', '2023-01-01 00:00:00', '1', '2023-01-01 00:00:00', '1');
INSERT INTO `sys_notify_channel` VALUES ('2', '短信通知', 'sms', 'sms', '{"api_url":"http://sms.example.com/send","api_key":"1234567890"}', '1', '短信通知渠道', '2023-01-01 00:00:00', '1', '2023-01-01 00:00:00', '1');
INSERT INTO `sys_notify_channel` VALUES ('3', '站内信通知', 'message', 'message', '{}', '1', '站内信通知渠道', '2023-01-01 00:00:00', '1', '2023-01-01 00:00:00', '1');

-- ----------------------------
-- Records of sys_notify_group
-- ----------------------------
INSERT INTO `sys_notify_group` VALUES ('1', '系统管理员组', 'admin_group', 'system', '系统管理员通知组', '2023-01-01 00:00:00', '1', '2023-01-01 00:00:00', '1');
INSERT INTO `sys_notify_group` VALUES ('2', '开发人员组', 'dev_group', 'system', '开发人员通知组', '2023-01-01 00:00:00', '1', '2023-01-01 00:00:00', '1');

-- ----------------------------
-- Records of sys_notify_group_user
-- ----------------------------
INSERT INTO `sys_notify_group_user` VALUES ('1', '1', '1');
INSERT INTO `sys_notify_group_user` VALUES ('2', '2', '1');