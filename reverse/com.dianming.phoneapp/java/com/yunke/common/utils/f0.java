package com.yunke.common.utils;
public class f0 {

    public f0()
    {
        return;
    }

    public static boolean a(android.content.Context p3, String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            int v3_2 = ((java.util.ArrayList) ((android.app.ActivityManager) p3.getSystemService("activity")).getRunningServices(1000));
            int v0_1 = 0;
            while (v0_1 < v3_2.size()) {
                ((android.app.ActivityManager$RunningServiceInfo) v3_2.get(v0_1)).service.getClassName();
                if (!((android.app.ActivityManager$RunningServiceInfo) v3_2.get(v0_1)).service.getClassName().equals(p4)) {
                    v0_1++;
                } else {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }
}
