package com.yunke.oppo.voip;
public class NotificationUtils {
    private static final String CHANEL_ID = ".foreground";

    public NotificationUtils()
    {
        return;
    }

    private static android.app.Notification buildNotification(android.content.Context p4)
    {
        com.yunke.oppo.voip.NotificationUtils.createNotificationChannel(p4);
        return new androidx.core.app.NotificationCompat$Builder(p4, ".foreground").setContentTitle(p4.getString(2131623963)).setContentText("").setSmallIcon(2131165293).setWhen(java.util.Calendar.getInstance().getTimeInMillis()).setShowWhen(0).setChannelId(".foreground").build();
    }

    private static void createNotificationChannel(android.content.Context p4)
    {
        android.app.NotificationManager v0_2 = ((android.app.NotificationManager) p4.getSystemService("notification"));
        android.app.NotificationChannel v1_0 = new android.app.NotificationChannel(".foreground", p4.getString(2131623963), 2);
        v1_0.setDescription("");
        v1_0.enableLights(0);
        v0_2.createNotificationChannel(v1_0);
        return;
    }

    public static void startForeground(android.app.Service p2)
    {
        p2.startForeground(899, com.yunke.oppo.voip.NotificationUtils.buildNotification(p2));
        return;
    }
}
