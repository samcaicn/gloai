package com.yunke.helper;
public class ForgroundService$InnerService extends android.app.Service {

    public ForgroundService$InnerService()
    {
        return;
    }

    private android.app.PendingIntent a(Class p3)
    {
        int v0_2 = new java.security.SecureRandom().nextInt();
        android.content.Intent v1_1 = new android.content.Intent(this, p3);
        v1_1.addFlags(268435456);
        return android.app.PendingIntent.getActivity(this, v0_2, v1_1, 201326592);
    }

    private android.widget.RemoteViews b()
    {
        int v0_2;
        if (!android.os.Build.MANUFACTURER.equals("VERTU")) {
            v0_2 = 2131559758;
        } else {
            v0_2 = 2131559759;
        }
        return new android.widget.RemoteViews(this.getPackageName(), v0_2);
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public int onStartCommand(android.content.Intent p2, int p3, int p4)
    {
        this.startForeground(1001, new androidx.core.app.NotificationCompat$Builder(this, "channel_forground").setContentIntent(this.a(com.yunke.helper.ui.SplashActivity)).setOngoing(1).setAutoCancel(0).setSmallIcon(2131232379).setContentTitle(com.blankj.utilcode.util.h.l()).setContent(this.b()).build());
        this.stopSelf();
        return 2;
    }
}
