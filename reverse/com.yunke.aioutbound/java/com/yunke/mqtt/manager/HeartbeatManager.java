package com.yunke.mqtt.manager;
public final class HeartbeatManager {
    public static final synthetic int h;
    public final j65 a;
    public final String b;
    public final long c;
    public final android.os.Handler d;
    public final java.util.concurrent.atomic.AtomicBoolean e;
    public java.util.concurrent.ScheduledExecutorService f;
    public java.util.concurrent.ScheduledFuture g;

    static HeartbeatManager()
    {
        new com.yunke.mqtt.manager.HeartbeatManager$Companion(0);
        return;
    }

    public HeartbeatManager(android.content.Context p1, j65 p2, long p3)
    {
        p1.getClass();
        this.a = p2;
        this.b = "$heartbeat";
        this.c = p3;
        this.d = new android.os.Handler(android.os.Looper.getMainLooper());
        this.e = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public final void a()
    {
        Object[] v0_0 = this.g;
        if ((v0_0 != null) && ((!v0_0.isCancelled()) && (!v0_0.isDone()))) {
            v0_0.cancel(1);
            wk4.a.g("HeartbeatManager");
            Object[] v0_2 = new Object[0];
            mi4.a(v0_2);
        }
        this.g = 0;
        mi4 v3_1 = this.f;
        if ((v3_1 != null) && (!v3_1.isShutdown())) {
            try {
                v3_1.shutdown();
            } catch (InterruptedException) {
                v3_1.shutdownNow();
                Thread.currentThread().interrupt();
                wk4.a.g("HeartbeatManager");
                Object[] v1_1 = new Object[0];
                mi4.i(v1_1);
            }
            if (!v3_1.awaitTermination(500, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                v3_1.shutdownNow();
                wk4.a.g("HeartbeatManager");
                Object[] v4_4 = new Object[0];
                mi4.a(v4_4);
            }
        }
        this.f = 0;
        return;
    }

    public final org.eclipse.paho.client.mqttv3.MqttMessage b()
    {
        int v4_9;
        org.eclipse.paho.client.mqttv3.MqttMessage v0_0 = System.currentTimeMillis();
        int v4_8 = this.a.b.d;
        if (v4_8 == 0) {
            v4_9 = "unknown";
        } else {
            v4_9 = v4_8.getClientId();
            if (v4_9 == 0) {
            }
        }
        int v4_1 = s12.n(v0_0, "\n            {\n                \"type\": \"heartbeat\",\n                \"timestamp\": ", ",\n                \"clientId\": \"", v4_9);
        v4_1.append("\"\n            }\n        ");
        int v4_5 = kotlin.text.StringsKt.trimIndent(v4_1.toString()).getBytes(kotlin.text.Charsets.UTF_8);
        v4_5.getClass();
        org.eclipse.paho.client.mqttv3.MqttMessage v0_3 = new org.eclipse.paho.client.mqttv3.MqttMessage(v4_5);
        v0_3.setQos(0);
        v0_3.setRetained(0);
        return v0_3;
    }

    public final void c()
    {
        if (this.e.compareAndSet(1, 0)) {
            kotlin.Unit v0_3 = wk4.a;
            v0_3.g("HeartbeatManager");
            java.util.concurrent.ScheduledExecutorService v4_2 = new Object[0];
            mi4.a(v4_2);
            java.util.concurrent.ScheduledExecutorService v4_0 = this.g;
            if (v4_0 == null) {
                v0_3.g("HeartbeatManager");
                Object[] v1_1 = new Object[0];
                mi4.a(v1_1);
            } else {
                if ((v4_0.isCancelled()) || (v4_0.isDone())) {
                    v0_3.g("HeartbeatManager");
                    Object[] v1_2 = new Object[0];
                    mi4.a(v1_2);
                } else {
                    v4_0.cancel(1);
                    v0_3.g("HeartbeatManager");
                    v4_0.hashCode();
                    Object[] v1_3 = new Object[0];
                    mi4.a(v1_3);
                }
            }
            this.g = 0;
            java.util.concurrent.ScheduledExecutorService v4_1 = this.f;
            if (v4_1 == null) {
                wk4.a.g("HeartbeatManager");
                kotlin.Unit v0_13 = new Object[0];
                mi4.a(v0_13);
            } else {
                try {
                    v0_3.g("HeartbeatManager");
                    boolean v5_2 = new Object[0];
                    mi4.a(v5_2);
                    v4_1.shutdown();
                    boolean v5_3 = java.util.concurrent.TimeUnit.SECONDS;
                } catch (InterruptedException) {
                    wk4.a.g("HeartbeatManager");
                    kotlin.Unit v0_10 = new Object[0];
                    mi4.i(v0_10);
                    v4_1.shutdownNow();
                    Thread.currentThread().interrupt();
                    kotlin.Unit v0_8 = kotlin.Unit.INSTANCE;
                    if (v0_8 == null) {
                    }
                } catch (InterruptedException) {
                    wk4.a.g("HeartbeatManager");
                    kotlin.Unit v0_7 = new Object[0];
                    mi4.c(v0_7);
                    v0_8 = v4_1.shutdownNow();
                }
                if (v4_1.awaitTermination(2, v5_3)) {
                    v0_3.g("HeartbeatManager");
                    kotlin.Unit v0_2 = new Object[0];
                    mi4.a(v0_2);
                } else {
                    v0_3.g("HeartbeatManager");
                    long v6_2 = new Object[0];
                    mi4.h(v6_2);
                    long v6_3 = v4_1.shutdownNow();
                    v0_3.g("HeartbeatManager");
                    v6_3.size();
                    long v6_4 = new Object[0];
                    mi4.a(v6_4);
                    if (v4_1.awaitTermination(1, v5_3)) {
                        v0_3.g("HeartbeatManager");
                        kotlin.Unit v0_4 = new Object[0];
                        mi4.a(v0_4);
                    } else {
                        v0_3.g("HeartbeatManager");
                        kotlin.Unit v0_5 = new Object[0];
                        mi4.b(v0_5);
                    }
                }
                v0_8 = kotlin.Unit.INSTANCE;
            }
            this.f = 0;
        }
        return;
    }
}
