package com.yunke.helper.receiver;
public class ScreenOnReceiver extends android.content.BroadcastReceiver {

    public ScreenOnReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        if (com.yunke.common.net.PrivateDomainAddress.a.b()) {
            com.yunke.util.LogUtils v3_4 = p3.getAction();
            if ((!"android.intent.action.SCREEN_ON".equals(v3_4)) && (!"android.intent.action.USER_PRESENT".equals(v3_4))) {
                if ("android.intent.action.SCREEN_OFF".equals(v3_4)) {
                    com.yunke.util.LogUtils.a.c("当前屏幕锁屏状态---");
                    com.yunke.helper.service.FloatWindowRefreshService.k(p2);
                }
                return;
            } else {
                com.yunke.util.LogUtils.a.c("当前屏幕开启状态---");
                com.yunke.helper.service.FloatWindowRefreshService.i(p2);
                return;
            }
        } else {
            com.yunke.helper.service.FloatWindowRefreshService.k(p2);
            return;
        }
    }
}
