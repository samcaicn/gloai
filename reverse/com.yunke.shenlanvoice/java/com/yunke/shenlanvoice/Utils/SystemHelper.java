package com.yunke.shenlanvoice.Utils;
public class SystemHelper {

    public SystemHelper()
    {
        return;
    }

    public static boolean isRunningApp(android.content.Context p3)
    {
        java.util.Iterator v0_4 = ((android.app.ActivityManager) p3.getSystemService("activity")).getRunningAppProcesses().iterator();
        while (v0_4.hasNext()) {
            if (((android.app.ActivityManager$RunningAppProcessInfo) v0_4.next()).processName.equals(p3.getPackageName())) {
                return 1;
            }
        }
        return 0;
    }

    public static boolean isRunningForeground(android.content.Context p4)
    {
        java.util.Iterator v0_4 = ((android.app.ActivityManager) p4.getSystemService("activity")).getRunningAppProcesses().iterator();
        while (v0_4.hasNext()) {
            boolean v1_1 = ((android.app.ActivityManager$RunningAppProcessInfo) v0_4.next());
            if ((v1_1.importance == 100) && (v1_1.processName.equals(p4.getApplicationInfo().processName))) {
                return 1;
            }
        }
        return 0;
    }

    public static void setTopApp(android.content.Context p5)
    {
        if (!com.yunke.shenlanvoice.Utils.SystemHelper.isRunningForeground(p5)) {
            android.app.ActivityManager v0_3 = ((android.app.ActivityManager) p5.getSystemService("activity"));
            int v1_0 = v0_3.getRunningTasks(100).iterator();
            while (v1_0.hasNext()) {
                android.app.ActivityManager$RunningTaskInfo v2_2 = ((android.app.ActivityManager$RunningTaskInfo) v1_0.next());
                if (v2_2.topActivity.getPackageName().equals(p5.getPackageName())) {
                    v0_3.moveTaskToFront(v2_2.id, 0);
                    break;
                }
            }
        }
        return;
    }
}
