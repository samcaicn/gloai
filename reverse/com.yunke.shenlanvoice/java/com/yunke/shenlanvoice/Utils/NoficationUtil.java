package com.yunke.shenlanvoice.Utils;
public class NoficationUtil {
    private static final String NOTIFICATION_CHANNEL_ID = "com.yunkelib.upload.notification_channel.id";
    private static int notificationID = 134;

    static NoficationUtil()
    {
        return;
    }

    public NoficationUtil()
    {
        return;
    }

    private static String createNotificationChannel(android.content.Context p2, String p3, String p4)
    {
        android.app.NotificationChannel v0_1 = new android.app.NotificationChannel(p3, p4, 4);
        v0_1.setLightColor(-16776961);
        v0_1.setLockscreenVisibility(0);
        ((android.app.NotificationManager) p2.getSystemService("notification")).createNotificationChannel(v0_1);
        return p3;
    }

    private static android.app.PendingIntent getPendingIntent(android.content.Intent p3)
    {
        android.app.PendingIntent v3_1;
        if (android.os.Build$VERSION.SDK_INT < 31) {
            v3_1 = android.app.PendingIntent.getActivity(com.yunke.shenlanvoice.VoiceApp.mContext, 0, p3, 134217728);
        } else {
            v3_1 = android.app.PendingIntent.getActivity(com.yunke.shenlanvoice.VoiceApp.mContext, 0, p3, 67108864);
        }
        return v3_1;
    }

    public static void removeNotioncation()
    {
        android.app.NotificationManager v0_2 = ((android.app.NotificationManager) com.yunke.shenlanvoice.VoiceApp.mContext.getSystemService("notification"));
        if (v0_2 != null) {
            v0_2.cancel(com.yunke.shenlanvoice.Utils.NoficationUtil.notificationID);
            if (android.os.Build$VERSION.SDK_INT >= 26) {
                v0_2.deleteNotificationChannel("com.yunkelib.upload.notification_channel.id");
            }
            return;
        } else {
            return;
        }
    }

    public static void removeNotioncation(int p2)
    {
        android.app.NotificationManager v0_2 = ((android.app.NotificationManager) com.yunke.shenlanvoice.VoiceApp.mContext.getSystemService("notification"));
        if (v0_2 != null) {
            v0_2.cancel(p2);
            return;
        } else {
            return;
        }
    }

    public static void startNotifation(android.app.Service p4, String p5)
    {
        android.app.PendingIntent v0_1 = new android.content.Intent();
        v0_1.addFlags(536870912);
        v0_1.setComponent(new android.content.ComponentName(com.yunke.shenlanvoice.VoiceApp.mContext, com.yunke.shenlanvoice.activity.VoiceActivity));
        com.yunke.shenlanvoice.Utils.NoficationUtil.startNotification(p4, "录音", p5, com.yunke.shenlanvoice.Utils.NoficationUtil.getPendingIntent(v0_1));
        return;
    }

    public static void startNotification(int p2, android.app.Service p3, int p4, String p5, String p6, android.app.PendingIntent p7)
    {
        android.app.Notification v2_8;
        if (android.os.Build$VERSION.SDK_INT < 26) {
            v2_8 = "";
        } else {
            v2_8 = com.yunke.shenlanvoice.Utils.NoficationUtil.createNotificationChannel(p3, "com.yunkelib.upload.notification_channel.id", "深蓝录音");
        }
        int v4_2;
        if (android.os.Build$VERSION.SDK_INT < 26) {
            v4_2 = new androidx.core.app.NotificationCompat$Builder(p3);
        } else {
            v4_2 = new androidx.core.app.NotificationCompat$Builder(p3, v2_8);
        }
        android.app.Notification v2_13 = v4_2.setLargeIcon(android.graphics.BitmapFactory.decodeResource(p3.getResources(), 2131492887)).setSmallIcon(2131492887).setContentText(p6).setContentTitle(p5).setPriority(1).setWhen(System.currentTimeMillis()).setShowWhen(1).setSound(0).setAutoCancel(1);
        int v6_3 = new long[4];
        v6_3 = {0.0, 4.94e-321, 4.94e-321, 4.94e-321};
        v2_13.setVibrate(v6_3).setLights(-16711936, 1000, 1000).setContentIntent(p7).setVisibility(1);
        p3.startForeground(com.yunke.shenlanvoice.Utils.NoficationUtil.notificationID, v4_2.build());
        return;
    }

    public static void startNotification(int p6, android.app.Service p7, String p8, String p9, android.app.PendingIntent p10)
    {
        com.yunke.shenlanvoice.Utils.NoficationUtil.startNotification(com.yunke.shenlanvoice.Utils.NoficationUtil.notificationID, p7, 2131492887, p8, p9, p10);
        return;
    }

    public static void startNotification(android.app.Service p1, String p2, String p3, android.app.PendingIntent p4)
    {
        com.yunke.shenlanvoice.Utils.NoficationUtil.startNotification(com.yunke.shenlanvoice.Utils.NoficationUtil.notificationID, p1, p2, p3, p4);
        return;
    }

    public static void stopNotioncation(android.app.Service p1, int p2)
    {
        com.yunke.shenlanvoice.Utils.NoficationUtil.stopNotioncation(p1, p2, 1);
        return;
    }

    public static void stopNotioncation(android.app.Service p0, int p1, int p2)
    {
        if (android.os.Build$VERSION.SDK_INT >= 26) {
            p0.stopSelf();
            android.app.NotificationManager v0_3 = ((android.app.NotificationManager) com.yunke.shenlanvoice.VoiceApp.mContext.getSystemService("notification"));
            if (v0_3 != null) {
                v0_3.cancel(com.yunke.shenlanvoice.Utils.NoficationUtil.notificationID);
            } else {
                return;
            }
        }
        return;
    }
}
