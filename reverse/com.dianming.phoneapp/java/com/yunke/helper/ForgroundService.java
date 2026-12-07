package com.yunke.helper;
public class ForgroundService extends android.app.Service {
    private static final int b = 1001;
    private static final String c = "channel_forground";
    private static final String d = "Foreground Service";
    private static final String e = "VERTU";
    private android.app.NotificationManager a;

    public ForgroundService()
    {
        return;
    }

    private void a()
    {
        if (this.a != null) {
            this.a.createNotificationChannel(new android.app.NotificationChannel("channel_forground", "Foreground Service", 1));
        }
        return;
    }

    private android.app.PendingIntent b(Class p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(this, p3);
        v0_1.addFlags(268435456);
        return android.app.PendingIntent.getActivity(this, 0, v0_1, 201326592);
    }

    private android.widget.RemoteViews c()
    {
        int v0_2;
        if (!android.os.Build.MANUFACTURER.equals("VERTU")) {
            v0_2 = 2131559758;
        } else {
            v0_2 = 2131559759;
        }
        return new android.widget.RemoteViews(this.getPackageName(), v0_2);
    }

    private void d()
    {
        this.startForeground(1001, new androidx.core.app.NotificationCompat$Builder(this, "channel_forground").setContentIntent(this.b(com.yunke.helper.ui.SplashActivity)).setOngoing(1).setAutoCancel(0).setSmallIcon(2131232379).setContentTitle(com.blankj.utilcode.util.h.l()).setContent(this.c()).build());
        return;
    }

    private void e()
    {
        this.startForegroundService(new android.content.Intent(this, com.yunke.helper.ForgroundService$InnerService));
        com.yunke.util.j.a("startInnerService", "111");
        return;
    }

    public static void f(android.content.Context p2)
    {
        p2.startForegroundService(new android.content.Intent(p2, com.yunke.helper.ForgroundService));
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onCreate()
    {
        super.onCreate();
        this.a = ((android.app.NotificationManager) this.getSystemService("notification"));
        this.a();
        this.d();
        this.e();
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        com.yunke.helper.ForgroundService.f(this);
        return;
    }

    public int onStartCommand(android.content.Intent p1, int p2, int p3)
    {
        this.d();
        return 1;
    }
}
