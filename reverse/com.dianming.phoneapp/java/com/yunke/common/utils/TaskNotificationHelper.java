package com.yunke.common.utils;
public class TaskNotificationHelper {
    private static final String c = "task_id";
    private android.content.Context a;
    private android.app.NotificationManager b;

    public TaskNotificationHelper(android.content.Context p2)
    {
        this.a = p2;
        this.b = ((android.app.NotificationManager) p2.getSystemService("notification"));
        this.a(p2);
        return;
    }

    private void a(android.content.Context p4)
    {
        android.app.NotificationChannel v4_1 = new android.app.NotificationChannel("task_id", "channel_name", 4);
        v4_1.enableLights(1);
        v4_1.setLightColor(-65536);
        v4_1.setShowBadge(1);
        v4_1.setLockscreenVisibility(1);
        this.b.createNotificationChannel(v4_1);
        return;
    }

    public void b(android.content.Context p5, String p6, String p7)
    {
        int v0_1 = ((int) System.currentTimeMillis());
        int v1_3 = new android.content.Intent();
        v1_3.setClassName(p5, "com.yunke.helper.ui.UiTestActivity");
        v1_3.setFlags(268468224);
        int v1_0 = android.app.PendingIntent.getActivity(p5, v0_1, v1_3, 201326592);
        android.app.Notification$Builder v2_1 = new android.app.Notification$Builder(p5, "task_id");
        v2_1.setContentTitle(p6).setContentText(p7).setSmallIcon(com.yunke.enterprise.R$drawable.icon_notification).setAutoCancel(1).setContentIntent(v1_0).setFullScreenIntent(v1_0, 1).setDefaults(-1);
        v2_1.setPriority(1);
        v2_1.setGroup("YOUR_NOTIFICATION_GROUP");
        ((android.app.NotificationManager) p5.getSystemService("notification")).notify(v0_1, v2_1.build());
        return;
    }
}
