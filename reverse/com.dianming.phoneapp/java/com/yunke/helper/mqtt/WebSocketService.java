package com.yunke.helper.mqtt;
public class WebSocketService extends android.app.Service {
    private static final String d = "WebSocketService";
    public static final String e = "com.yunke.helper.mqtt.action.START_WEBSOCKET";
    public static final String f = "com.yunke.helper.mqtt.action.STOP_WEBSOCKET";
    public static final String g = "com.yunke.helper.mqtt.action.RECONNECT_WEBSOCKET";
    private static final int h = 101;
    private static final String i = "websocket_service_channel";
    private static final String j = "WebSocket Service Channel";
    public static final boolean k = False;
    private com.yunke.helper.mqtt.j a;
    private android.net.ConnectivityManager$NetworkCallback b;
    private android.net.ConnectivityManager c;

    public WebSocketService()
    {
        return;
    }

    static bridge synthetic com.yunke.helper.mqtt.j a(com.yunke.helper.mqtt.WebSocketService p0)
    {
        return p0.a;
    }

    static bridge synthetic void b(com.yunke.helper.mqtt.WebSocketService p0)
    {
        p0.h();
        return;
    }

    private void c()
    {
        android.app.NotificationChannel v0_1 = new android.app.NotificationChannel("websocket_service_channel", "WebSocket Service Channel", 1);
        v0_1.setDescription("WebSocket notification");
        android.app.NotificationManager v1_1 = ((android.app.NotificationManager) this.getSystemService(android.app.NotificationManager));
        if (v1_1 != null) {
            v1_1.createNotificationChannel(v0_1);
        }
        return;
    }

    public static void d(android.content.Context p0)
    {
        return;
    }

    private void e()
    {
        android.net.NetworkRequest v0_5 = ((android.net.ConnectivityManager) this.getSystemService("connectivity"));
        this.c = v0_5;
        if (v0_5 != null) {
            this.b = new com.yunke.helper.mqtt.WebSocketService$c(this);
            try {
                this.c.registerNetworkCallback(new android.net.NetworkRequest$Builder().addCapability(12).build(), this.b);
            } catch (Exception) {
            }
            return;
        } else {
            return;
        }
    }

    private void f()
    {
        this.startForeground(101, new androidx.core.app.NotificationCompat$Builder(this, "websocket_service_channel").setSilent(1).setContentTitle("").setContentText("").setSmallIcon(2131233240).setPriority(-1).build());
        return;
    }

    public static void g(android.content.Context p0)
    {
        return;
    }

    private void h()
    {
        com.yunke.helper.mqtt.j v0 = this.a;
        if (v0 != null) {
            v0.j();
        }
        return;
    }

    public static void i(android.content.Context p0)
    {
        return;
    }

    private void j()
    {
        com.yunke.helper.mqtt.j v0 = this.a;
        if (v0 != null) {
            v0.i();
        }
        return;
    }

    private void k()
    {
        IllegalArgumentException v0_0 = this.c;
        try {
            if (v0_0 != null) {
                android.net.ConnectivityManager$NetworkCallback v1 = this.b;
                if (v1 != null) {
                    try {
                        v0_0.unregisterNetworkCallback(v1);
                    } catch (IllegalArgumentException v0_1) {
                        v0_1.getMessage();
                    }
                }
            }
        } catch (Exception) {
        }
        this.b = 0;
        this.c = 0;
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onCreate()
    {
        super.onCreate();
        this.c();
        this.a = com.yunke.helper.mqtt.j.k();
        this.e();
        return;
    }

    public void onDestroy()
    {
        this.j();
        this.k();
        this.stopForeground(1);
        super.onDestroy();
        return;
    }

    public int onStartCommand(android.content.Intent p1, int p2, int p3)
    {
        if (p1 == null) {
            this.f();
        } else {
            Thread v1_8 = p1.getAction();
            if (!"com.yunke.helper.mqtt.action.START_WEBSOCKET".equals(v1_8)) {
                if (!"com.yunke.helper.mqtt.action.STOP_WEBSOCKET".equals(v1_8)) {
                    if (!"com.yunke.helper.mqtt.action.RECONNECT_WEBSOCKET".equals(v1_8)) {
                        this.f();
                    } else {
                        this.f();
                        this.j();
                        new Thread(new com.yunke.helper.mqtt.WebSocketService$b(this)).start();
                    }
                } else {
                    this.j();
                    this.stopForeground(1);
                    this.stopSelf();
                }
            } else {
                this.f();
                Thread v1_4 = this.a;
                if ((v1_4 != null) && ((v1_4.l() != com.yunke.helper.mqtt.j$a.b) && (this.a.l() != com.yunke.helper.mqtt.j$a.c))) {
                    new Thread(new com.yunke.helper.mqtt.WebSocketService$a(this)).start();
                }
            }
        }
        return 1;
    }
}
