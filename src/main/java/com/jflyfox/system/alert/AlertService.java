package com.jflyfox.system.alert;

import com.jflyfox.system.notify.SysNotifyChannel;
import com.jflyfox.system.notify.SysNotifyGroup;
import com.jflyfox.system.notify.SysNotifyGroupUser;
import com.jflyfox.system.notify.SysNotifyRecord;
import com.jflyfox.system.user.SysUser;
import com.jflyfox.util.DateUtils;
import com.jflyfox.util.StrUtils;
import com.jfinal.plugin.activerecord.Db;
import com.jfinal.plugin.activerecord.Record;

import java.util.ArrayList;
import java.util.List;

/**
 * 预警服务
 * 2023-01-01 12:00:00
 */
public class AlertService {

    private static final AlertService me = new AlertService();

    public static AlertService me() {
        return me;
    }

    /**
     * 检查并触发预警
     */
    public void checkAndTriggerAlert() {
        // 获取所有启用的预警规则
        List<SysAlertRule> rules = SysAlertRule.dao.find("select * from sys_alert_rule where status = ?", SysAlertRule.STATUS_ENABLE);
        
        for (SysAlertRule rule : rules) {
            // 这里可以根据规则条件进行检查，实际项目中需要根据具体业务实现
            // 这里简单模拟触发所有规则
            triggerAlert(rule);
        }
    }

    /**
     * 触发预警
     * 
     * @param rule
     */
    public void triggerAlert(SysAlertRule rule) {
        // 创建预警记录
        SysAlertRecord alertRecord = new SysAlertRecord();
        alertRecord.set("rule_id", rule.getInt("id"));
        alertRecord.set("rule_name", rule.getStr("rule_name"));
        alertRecord.set("rule_code", rule.getStr("rule_code"));
        alertRecord.set("alert_time", DateUtils.getNow());
        alertRecord.set("alert_content", "触发预警：" + rule.getStr("rule_name"));
        alertRecord.set("priority", rule.getInt("priority"));
        alertRecord.set("status", SysAlertRecord.STATUS_UNHANDLED);
        alertRecord.save();

        // 发送通知
        sendNotifications(alertRecord, rule);
    }

    /**
     * 发送通知
     * 
     * @param alertRecord
     * @param rule
     */
    private void sendNotifications(SysAlertRecord alertRecord, SysAlertRule rule) {
        // 获取通知渠道
        String channelCodes = rule.getStr("notify_channels");
        List<SysNotifyChannel> channels = new ArrayList<>();
        if (StrUtils.isNotEmpty(channelCodes)) {
            for (String code : channelCodes.split(",")) {
                SysNotifyChannel channel = SysNotifyChannel.dao.findFirst("select * from sys_notify_channel where channel_code = ? and status = ?", code, SysNotifyChannel.STATUS_ENABLE);
                if (channel != null) {
                    channels.add(channel);
                }
            }
        }

        // 获取通知组
        String groupCodes = rule.getStr("notify_groups");
        List<Integer> userIds = new ArrayList<>();
        if (StrUtils.isNotEmpty(groupCodes)) {
            for (String code : groupCodes.split(",")) {
                SysNotifyGroup group = SysNotifyGroup.dao.findFirst("select * from sys_notify_group where group_code = ?", code);
                if (group != null) {
                    // 获取组内用户
                    List<SysNotifyGroupUser> groupUsers = SysNotifyGroupUser.dao.find("select * from sys_notify_group_user where group_id = ?", group.getInt("id"));
                    for (SysNotifyGroupUser groupUser : groupUsers) {
                        userIds.add(groupUser.getInt("user_id"));
                    }
                }
            }
        }

        // 发送通知
        for (SysNotifyChannel channel : channels) {
            for (Integer userId : userIds) {
                SysUser user = SysUser.dao.findById(userId);
                if (user != null) {
                    sendNotification(alertRecord, channel, user);
                }
            }
        }
    }

    /**
     * 发送通知
     * 
     * @param alertRecord
     * @param channel
     * @param user
     */
    private void sendNotification(SysAlertRecord alertRecord, SysNotifyChannel channel, SysUser user) {
        // 创建通知记录
        SysNotifyRecord notifyRecord = new SysNotifyRecord();
        notifyRecord.set("alert_id", alertRecord.getInt("id"));
        notifyRecord.set("channel_id", channel.getInt("id"));
        notifyRecord.set("channel_name", channel.getStr("channel_name"));
        notifyRecord.set("channel_code", channel.getStr("channel_code"));
        notifyRecord.set("user_id", user.getInt("userid"));
        notifyRecord.set("user_name", user.getStr("username"));
        notifyRecord.set("notify_time", DateUtils.getNow());
        notifyRecord.set("notify_content", alertRecord.getStr("alert_content"));
        notifyRecord.set("status", SysNotifyRecord.STATUS_SENDING);
        notifyRecord.save();

        try {
            // 根据渠道类型发送通知
            String channelType = channel.getStr("channel_type");
            if (SysNotifyChannel.TYPE_EMAIL.equals(channelType)) {
                // 发送邮件
                sendEmail(channel, user, alertRecord.getStr("alert_content"));
            } else if (SysNotifyChannel.TYPE_SMS.equals(channelType)) {
                // 发送短信
                sendSms(channel, user, alertRecord.getStr("alert_content"));
            } else if (SysNotifyChannel.TYPE_MESSAGE.equals(channelType)) {
                // 发送站内信
                sendMessage(channel, user, alertRecord.getStr("alert_content"));
            }

            // 更新通知记录为已发送
            notifyRecord.set("status", SysNotifyRecord.STATUS_SENT);
            notifyRecord.update();
        } catch (Exception e) {
            // 更新通知记录为发送失败
            notifyRecord.set("status", SysNotifyRecord.STATUS_FAILED);
            notifyRecord.set("error_msg", e.getMessage());
            notifyRecord.update();
        }
    }

    /**
     * 发送邮件
     * 
     * @param channel
     * @param user
     * @param content
     */
    private void sendEmail(SysNotifyChannel channel, SysUser user, String content) {
        // 这里实现邮件发送逻辑，实际项目中需要使用邮件服务器配置
        System.out.println("发送邮件给用户 " + user.getStr("username") + "，内容：" + content);
    }

    /**
     * 发送短信
     * 
     * @param channel
     * @param user
     * @param content
     */
    private void sendSms(SysNotifyChannel channel, SysUser user, String content) {
        // 这里实现短信发送逻辑，实际项目中需要调用短信API
        System.out.println("发送短信给用户 " + user.getStr("username") + "，内容：" + content);
    }

    /**
     * 发送站内信
     * 
     * @param channel
     * @param user
     * @param content
     */
    private void sendMessage(SysNotifyChannel channel, SysUser user, String content) {
        // 这里实现站内信发送逻辑，实际项目中需要创建站内信记录
        System.out.println("发送站内信给用户 " + user.getStr("username") + "，内容：" + content);
    }

    /**
     * 处理预警
     * 
     * @param alertId
     * @param handleUser
     * @param handleContent
     */
    public void handleAlert(int alertId, int handleUser, String handleContent) {
        SysAlertRecord alertRecord = SysAlertRecord.dao.findById(alertId);
        if (alertRecord != null) {
            alertRecord.set("status", SysAlertRecord.STATUS_HANDLED);
            alertRecord.set("handle_time", DateUtils.getNow());
            alertRecord.set("handle_user", handleUser);
            alertRecord.set("handle_content", handleContent);
            alertRecord.update();
        }
    }
}
