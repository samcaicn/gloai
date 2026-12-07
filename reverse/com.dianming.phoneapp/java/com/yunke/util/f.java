package com.yunke.util;
public class f {

    public f()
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
        } catch (int v5_4) {
            com.yunke.util.LogUtils.a.c(v5_4.getMessage());
            return 0;
        }
        if (v1_4 != null) {
            com.yunke.util.LogUtils v1_1 = v1_4.checkOpNoThrow("android:system_alert_window", android.os.Process.myUid(), p5.getPackageName());
            if ((!android.provider.Settings.canDrawOverlays(p5)) && ((v1_1 != null) && (com.yunke.common.utils.b0.e("key_work_phone_install", 0) != 1))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }
}
