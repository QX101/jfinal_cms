package com.jflyfox.system.alert;

import com.jflyfox.util.task.AsyncTask;

/**
 * 预警检查任务
 * 2023-01-01 12:00:00
 */
public class AlertCheckTask extends AsyncTask {

    @Override
    public void customRun() {
        // 执行预警检查
        AlertService.me().checkAndTriggerAlert();
    }
}
