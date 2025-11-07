package com.jflyfox.system.notify;

import com.jfinal.plugin.activerecord.Model;
import com.jfinal.plugin.activerecord.Page;

/**
 * 通知组
 * 2023-01-01 12:00:00
 */
@SuppressWarnings("serial")
public class SysNotifyGroup extends Model<SysNotifyGroup> {
    public static final SysNotifyGroup dao = new SysNotifyGroup();

    /**
     * 分页查询
     * 
     * @param pageNumber
     * @param pageSize
     * @param keyword
     * @return
     */
    public Page<SysNotifyGroup> paginate(int pageNumber, int pageSize, String keyword) {
        String sql = " from sys_notify_group t where 1=1 ";
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql += " and (t.group_name like '" + keyword + "%' or t.group_code like '" + keyword + "%') ";
        }
        sql += " order by t.id desc ";
        return paginate(pageNumber, pageSize, "select t.*", sql);
    }
}
