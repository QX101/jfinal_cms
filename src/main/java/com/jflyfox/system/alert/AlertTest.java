package com.jflyfox.system.alert;

import com.jflyfox.system.notify.SysNotifyChannel;
import com.jflyfox.system.notify.SysNotifyGroup;
import com.jflyfox.system.notify.SysNotifyGroupUser;
import com.jflyfox.system.user.SysUser;
import com.jfinal.plugin.activerecord.Db;

/**
 * 预警与通知中心测试类
 * 2023-01-01 12:00:00
 */
public class AlertTest {

    public static void main(String[] args) {
        // 初始化数据库连接
        // 注意：这里需要根据实际项目配置进行初始化
        // 例如：DruidPlugin druidPlugin = new DruidPlugin(...);
        // druidPlugin.start();
        // ActiveRecordPlugin arp = new ActiveRecordPlugin(druidPlugin);
        // arp.start();

        // 创建测试数据
        createTestData();

        // 测试预警检查
        AlertService.me().checkAndTriggerAlert();

        System.out.println("测试完成！");
    }

    /**
     * 创建测试数据
     */
    private static void createTestData() {
        // 创建测试用户
        SysUser user = new SysUser();
        user.set("username", "testuser");
        user.set("email", "test@example.com");
        user.set("telphone", "13800138000");
        user.save();

        // 创建通知渠道
        SysNotifyChannel emailChannel = new SysNotifyChannel();
        emailChannel.set("channel_name", "邮件通知");
        emailChannel.set("channel_code", "email");
        emailChannel.set("channel_type", "email");
        emailChannel.set("status", "1");
        emailChannel.save();

        SysNotifyChannel smsChannel = new SysNotifyChannel();
        smsChannel.set("channel_name", "短信通知");
        smsChannel.set("channel_code", "sms");
        smsChannel.set("channel_type", "sms");
        smsChannel.set("status", "1");
        smsChannel.save();

        SysNotifyChannel messageChannel = new SysNotifyChannel();
        messageChannel.set("channel_name", "站内信通知");
        messageChannel.set("channel_code", "message");
        messageChannel.set("channel_type", "message");
        messageChannel.set("status", "1");
        messageChannel.save();

        // 创建通知组
        SysNotifyGroup group = new SysNotifyGroup();
        group.set("group_name", "测试组");
        group.set("group_code", "test_group");
        group.save();

        // 添加用户到通知组
        SysNotifyGroupUser groupUser = new SysNotifyGroupUser();
        groupUser.set("group_id", group.getInt("id"));
        groupUser.set("user_id", user.getInt("userid"));
        groupUser.save();

        // 创建预警规则
        SysAlertRule rule = new SysAlertRule();
        rule.set("rule_name", "测试预警规则");
        rule.set("rule_code", "test_rule");
        rule.set("rule_type", "system");
        rule.set("condition", "test condition");
        rule.set("notify_channels", "email,sms,message");
        rule.set("notify_groups", "test_group");
        rule.set("priority", "1");
        rule.set("status", "1");
        rule.save();
    }
}