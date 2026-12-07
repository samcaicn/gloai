package com.yunke.helper;
public class y0 {

    public y0()
    {
        return;
    }

    public static boolean a(android.content.Context p0)
    {
        return androidx.core.app.NotificationManagerCompat.from(p0).areNotificationsEnabled();
    }

    public static boolean b(android.content.Context p5)
    {
        try {
            com.yunke.util.LogUtils v1_4 = ((android.app.AppOpsManager) p5.getSystemService("appops"));
        } catch (boolean v5_4) {
            com.yunke.util.LogUtils.a.c(v5_4.getMessage());
            return 0;
        }
        if (v1_4 != null) {
            com.yunke.util.LogUtils v1_1 = v1_4.checkOpNoThrow("android:system_alert_window", android.os.Process.myUid(), p5.getPackageName());
            if ((!android.provider.Settings.canDrawOverlays(p5)) && ((v1_1 != null) && (!com.yunke.helper.utils.k.f()))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }
}
