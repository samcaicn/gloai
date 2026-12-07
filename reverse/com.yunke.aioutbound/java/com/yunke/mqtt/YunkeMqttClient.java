package com.yunke.mqtt;
public final class YunkeMqttClient {
    public static final com.yunke.mqtt.YunkeMqttClient$Companion p;
    public static volatile com.yunke.mqtt.YunkeMqttClient q;
    public final android.content.Context a;
    public final String b;
    public final String c;
    public info.mqtt.android.service.MqttAndroidClient d;
    public final java.util.concurrent.atomic.AtomicReference e;
    public final java.util.concurrent.ConcurrentHashMap f;
    public final com.yunke.mqtt.MqttConfig g;
    public com.yunke.mqtt.manager.HeartbeatManager h;
    public com.yunke.mqtt.manager.ReconnectManager i;
    public mi4 j;
    public mc4 k;
    public com.yunke.mqtt.YunkeMqttClient$createMqttCallback$1 l;
    public final java.util.LinkedHashMap m;
    public final long n;
    public volatile boolean o;

    static YunkeMqttClient()
    {
        com.yunke.mqtt.YunkeMqttClient.p = new com.yunke.mqtt.YunkeMqttClient$Companion(0);
        return;
    }

    public YunkeMqttClient(android.content.Context p2, String p3, String p4, String p5, String p6, String p7, int p8)
    {
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.e = new java.util.concurrent.atomic.AtomicReference(com.yunke.mqtt.MqttConnectionState.a);
        this.f = new java.util.concurrent.ConcurrentHashMap();
        this.g = new com.yunke.mqtt.MqttConfig(this.e(), p8, p5, p6, p7);
        this.m = new java.util.LinkedHashMap();
        this.n = 1000;
        return;
    }

    public final void a()
    {
        if (!this.o) {
            String v0_3 = this.d;
            if ((v0_3 == null) || (v0_3.isConnected() != 1)) {
                mi4 v1_1;
                String v0_2 = ((com.yunke.mqtt.MqttConnectionState) this.e.get());
                if (v0_2 != null) {
                    v1_1 = com.yunke.mqtt.YunkeMqttClient$WhenMappings.$EnumSwitchMapping$0[v0_2.ordinal()];
                } else {
                    v1_1 = -1;
                }
                switch (v1_1) {
                    case 1:
                        break;
                    case 2:
                        mi4 v1_2 = this.i;
                        if ((v1_2 != null) && (v1_2.c.get())) {
                            Object[] v5_1 = wk4.a;
                            v5_1.g("YunkeMqttClient");
                            String v0_5 = new Object[0];
                            mi4.a(v0_5);
                            if (v1_2.c.get()) {
                                if (v1_2.p.get()) {
                                    android.content.Context v2_2 = v1_2.a;
                                    v2_2.getClass();
                                    com.yunke.mqtt.utils.NetworkUtils.a.getClass();
                                    if (!com.yunke.mqtt.utils.NetworkUtils.b(v2_2)) {
                                    }
                                }
                                v1_2.b();
                                v5_1.g("ReconnectManager");
                                Object[] v5_2 = new Object[0];
                                mi4.a(v5_2);
                                v1_2.a();
                                return;
                            }
                        } else {
                            wk4.a.g("YunkeMqttClient");
                            java.util.Objects.toString(v0_2);
                            String v0_4 = new Object[0];
                            mi4.a(v0_4);
                            this.b();
                        }
                    default:
                        wq1.q();
                        return;
                }
            }
        }
        return;
    }

    public final void b()
    {
        Object[] v0_0 = this.e;
        if ((v0_0.get() != com.yunke.mqtt.MqttConnectionState.b) && (v0_0.get() != com.yunke.mqtt.MqttConnectionState.c)) {
            wk4.a.g("YunkeMqttClient");
            Object[] v0_2 = new Object[0];
            mi4.d(v0_2);
            this.c();
            return;
        } else {
            wk4.a.g("YunkeMqttClient");
            Object[] v5_2 = new Object[0];
            mi4.h(v5_2);
            return;
        }
    }

    public final void c()
    {
        if (!this.o) {
            this.j(com.yunke.mqtt.MqttConnectionState.b);
            mi4 v0_13 = this.d;
            if (v0_13 != null) {
                wk4.a.g("YunkeMqttClient");
                Exception v3_0 = new Object[0];
                mi4.a(v3_0);
            } else {
                wk4.a.g("YunkeMqttClient");
                mi4 v0_9 = new Object[0];
                mi4.d(v0_9);
                com.yunke.mqtt.YunkeMqttClient$connectInternal$1 v4_3 = this.a;
                this.g.getClass();
                Exception v3_3 = new info.mqtt.android.service.MqttAndroidClient(v4_3, "tcp://mqtt-broker.yunkecn.com:1883", this.g.a, 0, 0, 24, 0);
                this.d = v3_3;
                v0_13 = v3_3;
            }
            if (!this.o) {
                Exception v3_5 = this.l;
                if (v3_5 == null) {
                    v3_5 = new com.yunke.mqtt.YunkeMqttClient$createMqttCallback$1(this);
                    this.l = v3_5;
                }
                com.yunke.mqtt.YunkeMqttClient$connectInternal$1 v4_4 = wk4.a;
                v4_4.g("YunkeMqttClient");
                int v5_1 = new Object[0];
                mi4.a(v5_1);
                v4_4.g("YunkeMqttClient");
                int v5_2 = new Object[0];
                mi4.a(v5_2);
                v0_13.setCallback(v3_5);
                Exception v3_7 = this.d();
                v4_4.g("YunkeMqttClient");
                this.g.getClass();
                int v5_5 = new Object[0];
                mi4.d(v5_5);
                try {
                    int v5_6 = v0_13.getClientId();
                } catch (mi4 v0_18) {
                    wk4.a.g("YunkeMqttClient");
                    Exception v3_9 = new Object[0];
                    mi4.c(v3_9);
                    this.j(com.yunke.mqtt.MqttConnectionState.e);
                    Exception v3_12 = this.j;
                    if (v3_12 != null) {
                        v3_12.e(v0_18);
                    }
                }
                if (v5_6 != 0) {
                    if (v5_6.length() != 0) {
                        v4_4.g("YunkeMqttClient");
                        com.yunke.mqtt.YunkeMqttClient$connectInternal$1 v4_5 = new Object[0];
                        mi4.a(v4_5);
                        v0_13.connect(v3_7, 0, new com.yunke.mqtt.YunkeMqttClient$connectInternal$1(this));
                        return;
                    } else {
                    }
                }
                v4_4.g("YunkeMqttClient");
                mi4 v0_15 = new Object[0];
                mi4.b(v0_15);
                this.j(com.yunke.mqtt.MqttConnectionState.e);
                mi4 v0_17 = this.j;
                if (v0_17 != null) {
                    v0_17.e(new Exception("客户端ID无效"));
                    return;
                }
            } else {
                wk4.a.g("YunkeMqttClient");
                mi4 v0_20 = new Object[0];
                mi4.h(v0_20);
                return;
            }
        } else {
            wk4.a.g("YunkeMqttClient");
            mi4 v0_22 = new Object[0];
            mi4.h(v0_22);
            return;
        }
        return;
    }

    public final org.eclipse.paho.client.mqttv3.MqttConnectOptions d()
    {
        org.eclipse.paho.client.mqttv3.MqttConnectOptions v0_1 = new org.eclipse.paho.client.mqttv3.MqttConnectOptions();
        char[] v6_2 = this.g;
        v6_2.getClass();
        v0_1.setCleanSession(1);
        v0_1.setConnectionTimeout(30);
        v0_1.setKeepAliveInterval(45);
        v0_1.setAutomaticReconnect(0);
        v0_1.setUserName("yk_client_1.0.1");
        char[] v6_1 = v6_2.d;
        StringBuilder v1_3 = qq0.m("{\"packageName\":\"", v6_2.b, "\",\"version\":\"", v6_2.c, "\",\"imei\":\"");
        v1_3.append(v6_1);
        v1_3.append("\"}");
        char[] v6_5 = v1_3.toString().toCharArray();
        v6_5.getClass();
        v0_1.setPassword(v6_5);
        return v0_1;
    }

    public final String e()
    {
        return ec4.c(this.b, "-", this.c);
    }

    public final void f()
    {
        try {
            this.o = 1;
            Object[] v5_17 = wk4.a;
            v5_17.g("YunkeMqttClient");
            String v6_7 = new Object[0];
            mi4.a(v6_7);
            this.i();
            String v6_0 = this.h;
        } catch (Exception) {
            wk4.a.g("YunkeMqttClient");
            android.os.Handler v0_1 = new Object[0];
            mi4.c(v0_1);
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new k65(this, 1), 2000);
            return;
        }
        if (v6_0 != null) {
            v6_0.c();
        }
        String v6_4 = this.i;
        if (v6_4 != null) {
            v6_4.h();
        }
        String v6_5 = this.d;
        if (v6_5 == null) {
            v5_17.g("YunkeMqttClient");
            Object[] v5_2 = new Object[0];
            mi4.a(v5_2);
        } else {
            v5_17.g("YunkeMqttClient");
            Object[] v5_3 = new Object[0];
            mi4.a(v5_3);
            v6_5.setCallback(new com.yunke.mqtt.YunkeMqttClient$release$1());
            if (!v6_5.isConnected()) {
                wk4.a.g("YunkeMqttClient");
                Object[] v5_10 = new Object[0];
                mi4.a(v5_10);
            } else {
                wk4.a.g("YunkeMqttClient");
                Object[] v5_12 = new Object[0];
                mi4.a(v5_12);
                v6_5.disconnect();
            }
            wk4.a.g("YunkeMqttClient");
            Object[] v5_16 = new Object[0];
            mi4.a(v5_16);
            v6_5.unregisterResources();
            try {
                wk4.a.g("YunkeMqttClient");
                Object[] v5_21 = new Object[0];
                mi4.a(v5_21);
                v6_5.close();
            } catch (Object[] v5_22) {
                Object[] v5_23 = v5_22.getMessage();
                if (v5_23 != null) {
                    if (kotlin.text.StringsKt.q(v5_23, "Invalid ClientHandle") == 1) {
                        wk4.a.g("YunkeMqttClient");
                        Object[] v5_28 = new Object[0];
                        mi4.a(v5_28);
                    }
                }
                wk4.a.g("YunkeMqttClient");
                Object[] v5_26 = new Object[0];
                mi4.i(v5_26);
            }
        }
        this.d = 0;
        this.l = 0;
        this.f.clear();
        this.m.clear();
        this.j(com.yunke.mqtt.MqttConnectionState.a);
        wk4.a.g("YunkeMqttClient");
        Object[] v5_35 = new Object[0];
        mi4.d(v5_35);
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new k65(this, 0), 2000);
        return;
    }

    public final void g()
    {
        if (!this.o) {
            Object[] v5_1 = this.a;
            com.yunke.mqtt.MqttKeepAlive.a.getClass();
            v5_1.getClass();
            Object[] v5_6 = v5_1.getApplicationContext();
            com.yunke.mqtt.MqttKeepAlive.d = 90000;
            if (com.yunke.mqtt.MqttKeepAlive.e == null) {
                int v1_1 = v5_6.getPackageName();
                int v2_1 = new StringBuilder();
                v2_1.append(v1_1);
                v2_1.append(".mqtt.KEEP_ALIVE_TICK");
                int v1_3 = v2_1.toString();
                int v2_3 = new com.yunke.mqtt.MqttKeepAlive$start$1$r$1();
                af2.c0(v5_6, v2_3, new android.content.IntentFilter(v1_3), 4);
                com.yunke.mqtt.MqttKeepAlive.e = v2_3;
                com.yunke.mqtt.MqttKeepAlive.f = android.app.PendingIntent.getBroadcast(v5_6, 19793, new android.content.Intent(v1_3).setPackage(v5_6.getPackageName()), 201326592);
            }
            com.yunke.mqtt.MqttKeepAlive.c = 1;
            v5_6.getClass();
            com.yunke.mqtt.MqttKeepAlive.b(v5_6);
            wk4.a.g("MqttKeepAlive");
            Object[] v5_5 = new Object[0];
            mi4.a(v5_5);
            return;
        } else {
            return;
        }
    }

    public final void h()
    {
        if (!this.o) {
            if (this.i == null) {
                Object[] v0_13 = new com.yunke.mqtt.manager.ReconnectManager(this.a);
                v0_13.e = new j65(this, 1);
                v0_13.f = new j65(this, 2);
                v0_13.g = this.j;
                this.i = v0_13;
            }
            this.g();
            this.j(com.yunke.mqtt.MqttConnectionState.d);
            com.yunke.mqtt.manager.ReconnectManager v6_1 = this.i;
            if ((v6_1 != null) && (v6_1.c.compareAndSet(0, 1))) {
                v6_1.d.set(0);
                v6_1.n = System.currentTimeMillis();
                v6_1.o = 0;
                v6_1.p.set(0);
                Object[] v0_7 = wk4.a;
                v0_7.g("ReconnectManager");
                com.yunke.mqtt.manager.ReconnectManager$registerNetworkCallback$callback$1 v4_1 = new Object[0];
                mi4.a(v4_1);
                com.yunke.mqtt.manager.ReconnectManager$registerNetworkCallback$callback$1 v4_2 = v6_1.h;
                if ((v4_2 == null) || (v4_2.isShutdown() == 1)) {
                    v6_1.h = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new pi(12));
                }
                if (v6_1.j == null) {
                    int v2_7;
                    int v2_6 = v6_1.a.getSystemService("connectivity");
                    if (!(v2_6 instanceof android.net.ConnectivityManager)) {
                        v2_7 = 0;
                    } else {
                        v2_7 = ((android.net.ConnectivityManager) v2_6);
                    }
                    if (v2_7 != 0) {
                        com.yunke.mqtt.manager.ReconnectManager$registerNetworkCallback$callback$1 v4_8 = new com.yunke.mqtt.manager.ReconnectManager$registerNetworkCallback$callback$1(v6_1);
                        v6_1.j = v4_8;
                        try {
                            v2_7.registerDefaultNetworkCallback(v4_8);
                            v0_7.g("ReconnectManager");
                            Object[] v0_9 = new Object[0];
                            mi4.a(v0_9);
                        } catch (Exception) {
                            v6_1.j = 0;
                            wk4.a.g("ReconnectManager");
                            Object[] v0_11 = new Object[0];
                            mi4.c(v0_11);
                        }
                    }
                }
                int v2_8 = v6_1.a;
                v2_8.getClass();
                com.yunke.mqtt.utils.NetworkUtils.a.getClass();
                if (com.yunke.mqtt.utils.NetworkUtils.b(v2_8)) {
                    v6_1.f(v6_1.l);
                } else {
                    v6_1.c(0);
                }
            }
            return;
        } else {
            wk4.a.g("YunkeMqttClient");
            com.yunke.mqtt.manager.ReconnectManager v6_3 = new Object[0];
            mi4.a(v6_3);
            return;
        }
    }

    public final void i()
    {
        Object[] v4_1 = this.a;
        com.yunke.mqtt.MqttKeepAlive.a.getClass();
        v4_1.getClass();
        Object[] v4_6 = v4_1.getApplicationContext();
        com.yunke.mqtt.MqttKeepAlive.c = 0;
        com.yunke.mqtt.MqttKeepAlive$start$1$r$1 v2_1 = com.yunke.mqtt.MqttKeepAlive.f;
        if (v2_1 != null) {
            v4_6.getClass();
            android.app.AlarmManager v3_1 = v4_6.getSystemService("alarm");
            v3_1.getClass();
            ((android.app.AlarmManager) v3_1).cancel(v2_1);
        }
        com.yunke.mqtt.MqttKeepAlive$start$1$r$1 v2_0 = com.yunke.mqtt.MqttKeepAlive.e;
        if (v2_0 != null) {
            v4_6.unregisterReceiver(v2_0);
        }
        com.yunke.mqtt.MqttKeepAlive.e = 0;
        com.yunke.mqtt.MqttKeepAlive.f = 0;
        wk4.a.g("MqttKeepAlive");
        Object[] v4_4 = new Object[0];
        mi4.a(v4_4);
        return;
    }

    public final void j(com.yunke.mqtt.MqttConnectionState p4)
    {
        String v0_5 = ((com.yunke.mqtt.MqttConnectionState) this.e.getAndSet(p4));
        if (v0_5 != p4) {
            wk4.a.g("YunkeMqttClient");
            java.util.Objects.toString(v0_5);
            p4.toString();
            String v0_2 = new Object[0];
            mi4.a(v0_2);
            if (this.j != null) {
                String v3_2 = new StringBuilder;
                v3_2("连接状态: ");
                v3_2.append(p4);
                com.yunke.lib_common.util.LogUtil.w("YunkePushMqttClient", v3_2.toString());
            }
        }
        return;
    }
}
