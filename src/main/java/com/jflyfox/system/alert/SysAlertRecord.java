package com.jflyfox.system.alert;

import com.jfinal.plugin.activerecord.Model;
import com.jfinal.plugin.activerecord.Page;

/**
 * 预警记录
 * 2023-01-01 12:00:00
 */
@SuppressWarnings("serial")
public class SysAlertRecord extends Model<SysAlertRecord> {
    public static final SysAlertRecord dao = new SysAlertRecord();

    /**
     * 分页查询
     * 
     * @param pageNumber
     * @param pageSize
     * @param keyword
     * @return
     */
    public Page<SysAlertRecord> paginate(int pageNumber, int pageSize, String keyword) {
        String sql = " from sys_alert_record t where 1=1 ";
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql += " and (t.rule_name like '" + keyword + "%' or t.rule_code like '" + keyword + "%') ";
        }
        sql += " order by t.id desc ";
        return paginate(pageNumber, pageSize, "select t.*", sql);
    }

    /**
     * 状态：1-未处理，2-已处理
     */
    public static final int STATUS_UNHANDLED = 1;
    public static final int STATUS_HANDLED = 2;

    /**
     * 优先级：1-低，2-中，3-高
     */
    public static final int PRIORITY_LOW = 1;
    public static final int PRIORITY_MEDIUM = 2;
    public static final int PRIORITY_HIGH = 3;
}
