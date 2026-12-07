package com.yunke.common.utils;
public class x {
    private static final String a = "foreground";
    private static final String b = "automatic_hosting_id";

    public x()
    {
        return;
    }

    private static android.app.Notification a(android.content.Context p4)
    {
        com.yunke.common.utils.x.b(p4);
        return new androidx.core.app.NotificationCompat$Builder(p4, "foreground").setContentTitle(com.blankj.utilcode.util.h.l()).setContentText("").setSmallIcon(com.yunke.enterprise.R$drawable.wechat_helper_logo).setWhen(System.currentTimeMillis()).setShowWhen(0).setChannelId("foreground").build();
    }

    private static void b(android.content.Context p4)
    {
        android.app.NotificationManager v4_2 = ((android.app.NotificationManager) p4.getSystemService("notification"));
        android.app.NotificationChannel v0_2 = new android.app.NotificationChannel("foreground", com.blankj.utilcode.util.h.l(), 2);
        v0_2.setDescription("");
        v0_2.enableLights(0);
        v4_2.createNotificationChannel(v0_2);
        return;
    }

    public static void c(android.content.Context p5, String p6)
    {
        android.app.NotificationManager v0_2 = ((android.app.NotificationManager) p5.getSystemService("notification"));
        String v1_4 = new android.app.NotificationChannel("automatic_hosting_id", "Automatic_hosting", 3);
        v1_4.setDescription("Channel Description");
        v0_2.createNotificationChannel(v1_4);
        v0_2.notify(1, new androidx.core.app.NotificationCompat$Builder(p5, "automatic_hosting_id").setSmallIcon(com.yunke.enterprise.R$drawable.icon_notification).setContentTitle(com.blankj.utilcode.util.h.l()).setContentText(p6).setPriority(0).build());
        return;
    }

    public static void d(android.app.Service p2)
    {
        p2.startForeground(888, com.yunke.common.utils.x.a(p2));
        return;
    }
}
