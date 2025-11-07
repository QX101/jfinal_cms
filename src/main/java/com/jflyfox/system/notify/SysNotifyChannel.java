package com.jflyfox.system.notify;

import com.jfinal.plugin.activerecord.Model;
import com.jfinal.plugin.activerecord.Page;

/**
 * 通知渠道
 * 2023-01-01 12:00:00
 */
@SuppressWarnings("serial")
public class SysNotifyChannel extends Model<SysNotifyChannel> {
    public static final SysNotifyChannel dao = new SysNotifyChannel();

    /**
     * 分页查询
     * 
     * @param pageNumber
     * @param pageSize
     * @param keyword
     * @return
     */
    public Page<SysNotifyChannel> paginate(int pageNumber, int pageSize, String keyword) {
        String sql = " from sys_notify_channel t where 1=1 ";
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql += " and (t.channel_name like '" + keyword + "%' or t.channel_code like '" + keyword + "%') ";
        }
        sql += " order by t.id desc ";
        return paginate(pageNumber, pageSize, "select t.*", sql);
    }

    /**
     * 状态：1-启用，2-禁用
     */
    public static final int STATUS_ENABLE = 1;
    public static final int STATUS_DISABLE = 2;

    /**
     * 渠道类型：sms-短信，email-邮件，message-站内信
     */
    public static final String TYPE_SMS = "sms";
    public static final String TYPE_EMAIL = "email";
    public static final String TYPE_MESSAGE = "message";
}
