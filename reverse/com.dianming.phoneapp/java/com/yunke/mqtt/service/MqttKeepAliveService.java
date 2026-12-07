package com.yunke.mqtt.service;
public final class MqttKeepAliveService extends android.app.Service {
    private static final String A = "extra_imei";
    private static volatile boolean B = False;
    public static final com.yunke.mqtt.service.MqttKeepAliveService$Companion q = None;
    private static final String r = "MqttKeepAliveService";
    private static final int s = 1001;
    private static final String t = "mqtt_keep_alive_channel";
    private static final String u = "YunkeMqtt:KeepAlive";
    private static final long v = 120000;
    private static final String w = "extra_app_id";
    private static final String x = "extra_user_id";
    private static final String y = "extra_package_name";
    private static final String z = "extra_version";
    private android.os.PowerManager$WakeLock a;
    private com.yunke.mqtt.YunkeMqttClient b;
    private android.net.ConnectivityManager c;
    private android.net.ConnectivityManager$NetworkCallback d;
    private java.util.concurrent.ScheduledExecutorService e;
    private java.util.concurrent.ScheduledFuture f;
    private final android.os.Handler g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private long m;
    private int n;
    private long o;
    private boolean p;

    static MqttKeepAliveService()
    {
        com.yunke.mqtt.service.MqttKeepAliveService.q = new com.yunke.mqtt.service.MqttKeepAliveService$Companion(0);
        return;
    }

    public MqttKeepAliveService()
    {
        this.g = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    private final void A()
    {
        try {
            int v0_0 = this.f;
        } catch (Exception) {
            return;
        }
        if ((v0_0 != 0) && ((!v0_0.isCancelled()) && (!v0_0.isDone()))) {
            v0_0.cancel(0);
        }
        this.f = 0;
        Thread v1_0 = this.e;
        if ((v1_0 != null) && (!v1_0.isShutdown())) {
            v1_0.shutdown();
            if (!v1_0.awaitTermination(1, java.util.concurrent.TimeUnit.SECONDS)) {
                v1_0.shutdownNow();
            }
        }
        this.e = 0;
        return;
    }

    public static synthetic void a(com.yunke.mqtt.service.MqttKeepAliveService p0)
    {
        com.yunke.mqtt.service.MqttKeepAliveService.v(p0);
        return;
    }

    public static synthetic Thread b(Runnable p0)
    {
        return com.yunke.mqtt.service.MqttKeepAliveService.u(p0);
    }

    public static synthetic void c(com.yunke.mqtt.service.MqttKeepAliveService p0)
    {
        com.yunke.mqtt.service.MqttKeepAliveService.w(p0);
        return;
    }

    public static final synthetic void d(com.yunke.mqtt.service.MqttKeepAliveService p0)
    {
        p0.n();
        return;
    }

    public static final synthetic android.os.Handler e(com.yunke.mqtt.service.MqttKeepAliveService p0)
    {
        return p0.g;
    }

    public static final synthetic long f(com.yunke.mqtt.service.MqttKeepAliveService p2)
    {
        return p2.o;
    }

    public static final synthetic com.yunke.mqtt.YunkeMqttClient g(com.yunke.mqtt.service.MqttKeepAliveService p0)
    {
        return p0.r();
    }

    public static final synthetic boolean h()
    {
        return com.yunke.mqtt.service.MqttKeepAliveService.B;
    }

    public static final synthetic void i(com.yunke.mqtt.service.MqttKeepAliveService p0, long p1)
    {
        p0.o = p1;
        return;
    }

    public static final synthetic void j(boolean p0)
    {
        com.yunke.mqtt.service.MqttKeepAliveService.B = p0;
        return;
    }

    private final void k()
    {
        try {
            android.os.PowerManager$WakeLock v0_1 = this.getSystemService("power");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type android.os.PowerManager");
            android.os.PowerManager$WakeLock v0_3 = ((android.os.PowerManager) v0_1).newWakeLock(1, "YunkeMqtt:KeepAlive");
            v0_3.acquire(3600000);
            this.a = v0_3;
        } catch (Exception) {
        }
        return;
    }

    private final void l(com.yunke.mqtt.YunkeMqttClient p3)
    {
        try {
            this.m = System.currentTimeMillis();
            p3.P();
            p3.O();
            p3.S();
        } catch (Exception) {
        }
        return;
    }

    private final void m()
    {
        try {
            this.n = (this.n + 1);
            com.yunke.mqtt.YunkeMqttClient v0_2 = this.r();
        } catch (Exception) {
            return;
        }
        if (v0_2 != null) {
            if (!this.x(v0_2)) {
                com.yunke.mqtt.MqttConnectionState v1_0 = v0_2.U();
                com.yunke.mqtt.MqttConnectionState v2 = v0_2.R();
                v0_2.P();
                java.util.Objects.toString(v2);
                if (v1_0 != null) {
                    this.l(v0_2);
                    return;
                } else {
                    if (v2 != com.yunke.mqtt.MqttConnectionState.b) {
                        v0_2.G();
                    }
                    return;
                }
            } else {
                return;
            }
        } else {
            return;
        }
    }

    private final void n()
    {
        try {
            com.yunke.mqtt.YunkeMqttClient v0 = this.r();
        } catch (Exception) {
            return;
        }
        if (v0 != null) {
            if (!this.x(v0)) {
                boolean v1_1 = v0.U();
                com.yunke.mqtt.MqttConnectionState v2 = v0.R();
                java.util.Objects.toString(v2);
                if ((v1_1) || (v2 == com.yunke.mqtt.MqttConnectionState.b)) {
                    if (!v1_1) {
                        return;
                    } else {
                        this.l(v0);
                        return;
                    }
                } else {
                    v0.G();
                    return;
                }
            } else {
                return;
            }
        } else {
            return;
        }
    }

    private final android.app.Notification o()
    {
        android.app.Notification v0_13 = new androidx.core.app.NotificationCompat$Builder(this, "mqtt_keep_alive_channel").setContentTitle("消息服务运行中").setContentText("关闭则无法接收实时消息").setSmallIcon(17301651).setContentIntent(android.app.PendingIntent.getActivity(this, 0, this.getPackageManager().getLaunchIntentForPackage(this.getPackageName()), 201326592)).setOngoing(1).setPriority(-2).setShowWhen(0).setSound(0).setVibrate(0).setLights(0, 0, 0).setCategory("service").setVisibility(-1).setOnlyAlertOnce(String v1_5).setLocalOnly(1).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "Builder(this, CHANNEL_ID…其他设备\n            .build()");
        return v0_13;
    }

    private final void p()
    {
        android.app.NotificationChannel v0_1 = new android.app.NotificationChannel("mqtt_keep_alive_channel", "MQTT保活服务", 1);
        v0_1.setDescription("保持MQTT连接活跃，确保消息正常收发");
        v0_1.setShowBadge(0);
        v0_1.enableLights(0);
        v0_1.enableVibration(0);
        v0_1.setSound(0, 0);
        v0_1.setLockscreenVisibility(-1);
        android.app.NotificationManager v1_4 = this.getSystemService("notification");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4, "null cannot be cast to non-null type android.app.NotificationManager");
        ((android.app.NotificationManager) v1_4).createNotificationChannel(v0_1);
        return;
    }

    private final void q()
    {
        java.util.concurrent.ScheduledExecutorService v0_0 = this.f;
        if ((v0_0 == null) || (v0_0.isCancelled() != 1)) {
            java.util.concurrent.ScheduledExecutorService v0_8 = this.f;
            if ((v0_8 == null) || (v0_8.isDone() != 1)) {
                java.util.concurrent.ScheduledExecutorService v0_1 = this.e;
                if ((v0_1 == null) || (v0_1.isShutdown() != 1)) {
                    java.util.concurrent.ScheduledExecutorService v0_3 = this.e;
                    if ((v0_3 == null) || (v0_3.isTerminated() != 1)) {
                        if ((this.f != null) && (this.e != null)) {
                            return;
                        } else {
                            this.t();
                            return;
                        }
                    }
                }
            }
        }
        this.t();
        return;
    }

    private final com.yunke.mqtt.YunkeMqttClient r()
    {
        try {
            com.yunke.mqtt.YunkeMqttClient v0_0 = com.yunke.mqtt.YunkeMqttClient.s;
            com.yunke.mqtt.YunkeMqttClient v1_2 = v0_0.b();
        } catch (Exception) {
            com.yunke.mqtt.YunkeMqttClient v1_0 = 0;
            return v1_0;
        }
        if (v1_2 == null) {
            if ((this.h == null) || (this.i == null)) {
                v1_0 = v1_2;
                return v1_0;
            } else {
                com.yunke.mqtt.MqttConnectionState v2_1 = this.h;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                String v3_0 = this.i;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_0);
                int v5_0 = this.j;
                if (v5_0 == 0) {
                    v5_0 = "";
                }
                String v6_0 = this.k;
                if (v6_0 == null) {
                    v6_0 = "";
                }
                int v5_1;
                String v6_1;
                int v4_0;
                String v7 = this.l;
                if (v7 != null) {
                    v4_0 = v5_0;
                    v5_1 = v6_0;
                    v6_1 = v7;
                } else {
                    v6_1 = "";
                    v4_0 = v5_0;
                    v5_1 = v6_0;
                }
                com.yunke.mqtt.YunkeMqttClient v0_1 = v0_0.c(this, v2_1, v3_0, v4_0, v5_1, v6_1);
                v0_1.hashCode();
                com.yunke.mqtt.YunkeMqttClient v1_3 = v0_1.R();
                try {
                    if ((v0_1.U()) || (v1_3 == com.yunke.mqtt.MqttConnectionState.b)) {
                        v0_1.U();
                        java.util.Objects.toString(v1_3);
                    } else {
                        v0_1.G();
                    }
                } catch (Exception) {
                }
                v1_0 = v0_1;
                return v1_0;
            }
        } else {
            if ((this.h == null) || (this.i == null)) {
                return v1_2;
            } else {
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_2.O(), this.h)) && (kotlin.jvm.internal.Intrinsics.areEqual(v1_2.S(), this.i))) {
                    return v1_2;
                } else {
                    v1_2.O();
                    v1_2.S();
                    com.yunke.mqtt.MqttConnectionState v2_6 = this.h;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_6);
                    String v3_9 = this.i;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_9);
                    com.yunke.mqtt.YunkeMqttClient v1_4 = this.j;
                    if (v1_4 == null) {
                        v1_4 = "";
                    }
                    int v5_2 = this.k;
                    if (v5_2 == 0) {
                        v5_2 = "";
                    }
                    String v6_2 = this.l;
                    if (v6_2 == null) {
                        v6_2 = "";
                    }
                    return v0_0.c(this, v2_6, v3_9, v1_4, v5_2, v6_2);
                }
            }
        }
    }

    private final void s()
    {
        try {
            android.net.NetworkRequest v0_5 = this.getSystemService("connectivity");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5, "null cannot be cast to non-null type android.net.ConnectivityManager");
            this.c = ((android.net.ConnectivityManager) v0_5);
            this.d = new com.yunke.mqtt.service.MqttKeepAliveService$initNetworkMonitoring$1(this);
            android.net.NetworkRequest v0_4 = new android.net.NetworkRequest$Builder().addCapability(12).build();
            android.net.ConnectivityManager v1_1 = this.c;
        } catch (Exception) {
            return;
        }
        if (v1_1 == null) {
            return;
        } else {
            android.net.ConnectivityManager$NetworkCallback v2 = this.d;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2);
            v1_1.registerNetworkCallback(v0_4, v2);
            return;
        }
    }

    private final void t()
    {
        int v0_1;
        this.A();
        java.util.concurrent.ScheduledExecutorService v1 = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new com.yunke.mqtt.service.b());
        this.e = v1;
        if (v1 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v1.scheduleWithFixedDelay(new com.yunke.mqtt.service.c(this), 120000, 120000, java.util.concurrent.TimeUnit.MILLISECONDS);
        }
        this.f = v0_1;
        return;
    }

    private static final Thread u(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "MqttKeepAliveThread");
        v0_1.setDaemon(1);
        return v0_1;
    }

    private static final void v(com.yunke.mqtt.service.MqttKeepAliveService p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.g.post(new com.yunke.mqtt.service.a(p2));
        return;
    }

    private static final void w(com.yunke.mqtt.service.MqttKeepAliveService p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.m();
        return;
    }

    private final boolean x(com.yunke.mqtt.YunkeMqttClient p1)
    {
        try {
            return p1.V();
        } catch (Exception) {
            return 0;
        }
    }

    private final void y()
    {
        try {
            int v0_0 = this.a;
        } catch (Exception) {
            return;
        }
        if ((v0_0 != 0) && (v0_0.isHeld())) {
            v0_0.release();
        }
        this.a = 0;
        return;
    }

    private final void z()
    {
        try {
            android.net.ConnectivityManager$NetworkCallback v0 = this.d;
        } catch (Exception) {
            return;
        }
        if (v0 == null) {
            return;
        } else {
            android.net.ConnectivityManager v1 = this.c;
            if (v1 == null) {
                return;
            } else {
                v1.unregisterNetworkCallback(v0);
                return;
            }
        }
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onCreate()
    {
        super.onCreate();
        com.yunke.mqtt.service.MqttKeepAliveService.B = 1;
        this.p = 0;
        this.p();
        this.k();
        this.s();
        this.t();
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        com.yunke.mqtt.service.MqttKeepAliveService.B = 0;
        this.p = 0;
        this.A();
        this.z();
        this.y();
        return;
    }

    public int onStartCommand(android.content.Intent p4, int p5, int p6)
    {
        if (p4 != null) {
            String v5_2 = p4.getStringExtra("extra_app_id");
            android.app.Notification v6_2 = p4.getStringExtra("extra_user_id");
            String v0_0 = p4.getStringExtra("extra_package_name");
            String v1_1 = p4.getStringExtra("extra_version");
            String v4_1 = p4.getStringExtra("extra_imei");
            if ((v5_2 != null) && (v6_2 != null)) {
                this.h = v5_2;
                this.i = v6_2;
                if (v0_0 == null) {
                    v0_0 = "";
                }
                this.j = v0_0;
                if (v1_1 == null) {
                    v1_1 = "";
                }
                this.k = v1_1;
                if (v4_1 == null) {
                    v4_1 = "";
                }
                this.l = v4_1;
            }
        }
        if (!this.p) {
            this.startForeground(1001, this.o());
            this.p = 1;
        }
        this.q();
        return 1;
    }
}
