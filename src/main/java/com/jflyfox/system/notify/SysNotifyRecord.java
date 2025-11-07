package com.jflyfox.system.notify;

import com.jfinal.plugin.activerecord.Model;
import com.jfinal.plugin.activerecord.Page;

/**
 * 通知记录
 * 2023-01-01 12:00:00
 */
@SuppressWarnings("serial")
public class SysNotifyRecord extends Model<SysNotifyRecord> {
    public static final SysNotifyRecord dao = new SysNotifyRecord();

    /**
     * 分页查询
     * 
     * @param pageNumber
     * @param pageSize
     * @param keyword
     * @return
     */
    public Page<SysNotifyRecord> paginate(int pageNumber, int pageSize, String keyword) {
        String sql = " from sys_notify_record t where 1=1 ";
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql += " and (t.channel_name like '" + keyword + "%' or t.user_name like '" + keyword + "%') ";
        }
        sql += " order by t.id desc ";
        return paginate(pageNumber, pageSize, "select t.*", sql);
    }

    /**
     * 状态：1-发送中，2-已发送，3-发送失败
     */
    public static final int STATUS_SENDING = 1;
    public static final int STATUS_SENT = 2;
    public static final int STATUS_FAILED = 3;
}
