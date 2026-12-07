package com.yunke.remotecontrol;
public abstract class e {

    public static void a(com.yunke.remotecontrol.RemoteControlService p7)
    {
        android.app.Notification v0_7 = ((android.app.NotificationManager) p7.getSystemService("notification"));
        int v1_8 = new android.app.NotificationChannel("remote", "远控", 4);
        v1_8.setDescription("远控服务通知");
        v1_8.enableLights(0);
        v0_7.createNotificationChannel(v1_8);
        p7.startForeground(2000, new androidx.core.app.NotificationCompat$Builder(p7, "remote").setContentTitle("导播台").setContentText("远程控制中...").setSmallIcon(com.yunke.base.R$mipmap.ic_notify).setWhen(java.util.Calendar.getInstance().getTimeInMillis()).setShowWhen(0).setAutoCancel(0).setOngoing(1).setPriority(0).setSound(0).setChannelId("remote").build());
        return;
    }
}
