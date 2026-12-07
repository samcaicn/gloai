package com.yunke.enterprisep.module_phone.service;
public class CallLogService extends android.app.Service {

    public CallLogService()
    {
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public int onStartCommand(android.content.Intent p1, int p2, int p3)
    {
        com.yunkelib.common.utils.YunKeLog.e("企业服务 -- 调用服务 -- CallLogService");
        if (p1 == 0) {
            p1 = new android.content.Intent();
        }
        com.yunkelib.push.NotificationUtil.startNotification(this);
        com.yunkelib.modulephone.service.CallLogManager.getInstance().uploadCalllogService(p1);
        com.yunkelib.push.NotificationUtil.stopNotioncation(this);
        return 1;
    }
}
