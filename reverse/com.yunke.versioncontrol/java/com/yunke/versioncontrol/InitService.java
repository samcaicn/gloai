package com.yunke.versioncontrol;
public class InitService extends android.app.Service {
    static final String CHANNEL_ID = "InitServiceChannel";
    private static final int SERVICE_ID = 11113;
    private static final long STOP_DELAY_MS = 1000;
    private static final String TAG = "InitService";
    private static volatile boolean sChannelCreated = False;
    private boolean foregroundStarted;
    private final android.os.Handler handler;

    public InitService()
    {
        this.handler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.foregroundStarted = 0;
        return;
    }

    private android.app.Notification buildNotification()
    {
        try {
            D.q v3_4 = new D.q(this, "InitServiceChannel");
            v3_4.e = D.q.b(this.getString(2131755042));
            v3_4.f = D.q.b(this.getString(2131755107));
            v3_4.l.icon = 2131558409;
            v3_4.g = -1;
            android.app.Notification v0_1 = v3_4.a();
            return v0_1;
        } catch (D.q v3_0) {
            String v4_5 = new StringBuilder("buildNotification error: ");
            v4_5.append(v3_0);
            com.elvishew.xlog.XLog$Log.e("InitService", v4_5.toString(), v3_0);
            D.q v3_3 = new D.q(this, v0_1);
            v3_3.l.icon = 2131558409;
            v3_3.g = -1;
            return v3_3.a();
        }
    }

    public static void ensureNotificationChannel(android.content.Context p4)
    {
        if (!com.yunke.versioncontrol.InitService.sChannelCreated) {
            try {
                int v4_4 = ((android.app.NotificationManager) p4.getSystemService("notification"));
            } catch (int v4_2) {
                String v0_2 = new StringBuilder("ensureNotificationChannel error: ");
                v0_2.append(v4_2);
                com.elvishew.xlog.XLog$Log.e("InitService", v0_2.toString(), v4_2);
            }
            if (v4_4 != 0) {
                if (v4_4.getNotificationChannel("InitServiceChannel") == null) {
                    v4_4.createNotificationChannel(new android.app.NotificationChannel("InitServiceChannel", "后台服务", 2));
                }
                com.yunke.versioncontrol.InitService.sChannelCreated = 1;
                return;
            } else {
            }
        }
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onCreate()
    {
        super.onCreate();
        com.yunke.versioncontrol.InitService.ensureNotificationChannel(this);
        int v0_2 = this.buildNotification();
        if (android.os.Build$VERSION.SDK_INT < 34) {
            this.startForeground(11113, v0_2);
        } else {
            B.a.q(this, v0_2);
        }
        this.foregroundStarted = 1;
        return;
    }

    public int onStartCommand(android.content.Intent p3, int p4, int p5)
    {
        if (!this.foregroundStarted) {
            int v3_7 = this.buildNotification();
            if (android.os.Build$VERSION.SDK_INT < 34) {
                this.startForeground(11113, v3_7);
            } else {
                B.a.q(this, v3_7);
            }
            this.foregroundStarted = 1;
        }
        if (this.foregroundStarted) {
            com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.watchAsync(this.getApplicationContext());
            this.handler.postDelayed(new com.yunke.versioncontrol.InitService$1(this), 1000);
            return 2;
        } else {
            com.elvishew.xlog.XLog$Log.e("InitService", "startForeground failed, skip stopSelf");
            return 2;
        }
    }
}
