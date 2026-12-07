package com.yunke.home.business.alarm;
public final class ScheduleKeepAliveService extends android.app.Service {
    public static final com.yunke.home.business.alarm.ScheduleKeepAliveService$Companion Companion;

    static ScheduleKeepAliveService()
    {
        com.yunke.home.business.alarm.ScheduleKeepAliveService.Companion = new com.yunke.home.business.alarm.ScheduleKeepAliveService$Companion(0);
        return;
    }

    public ScheduleKeepAliveService()
    {
        return;
    }

    public final android.app.Notification a()
    {
        String v0_2 = new androidx.core.app.NotificationCompat$Builder(this, "yk_schedule_keep_alive").setContentTitle(this.getString(com.yunke.home.R$string.schedule_keep_alive_notification_title)).setContentText(this.getString(com.yunke.home.R$string.schedule_keep_alive_notification_text)).setSmallIcon(com.yunke.base.R$mipmap.ic_notify);
        android.content.Intent v1_4 = new android.content.Intent(this, com.yunke.home.ui.MainActivity);
        v1_4.setFlags(805306368);
        android.app.Notification v4_6 = v0_2.setContentIntent(android.app.PendingIntent.getActivity(this, 0, v1_4, 201326592)).setOngoing(1).setPriority(-1).setCategory("service").build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "build(...)");
        return v4_6;
    }

    public final void b()
    {
        android.app.NotificationManager v0_2 = ((android.app.NotificationManager) this.getSystemService(android.app.NotificationManager));
        if ((v0_2 != null) && (v0_2.getNotificationChannel("yk_schedule_keep_alive") == null)) {
            android.app.NotificationChannel v2_0 = new android.app.NotificationChannel("yk_schedule_keep_alive", this.getString(com.yunke.home.R$string.schedule_keep_alive_channel_name), 2);
            v2_0.setShowBadge(0);
            v0_2.createNotificationChannel(v2_0);
            return;
        } else {
            return;
        }
    }

    public final void c()
    {
        this.startForeground(91001, this.a());
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onCreate()
    {
        super.onCreate();
        this.b();
        this.c();
        return;
    }

    public void onDestroy()
    {
        androidx.core.app.ServiceCompat.stopForeground(this, 1);
        super.onDestroy();
        return;
    }

    public int onStartCommand(android.content.Intent p1, int p2, int p3)
    {
        this.c();
        return 1;
    }
}
