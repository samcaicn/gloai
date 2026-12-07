package com.yunke.mqtt.manager;
public final class HeartbeatManager {
    public static final com.yunke.mqtt.manager.HeartbeatManager$Companion i = None;
    private static final String j = "HeartbeatManager";
    private final android.content.Context a;
    private final kotlin.jvm.functions.Function0 b;
    private final String c;
    private final long d;
    private final android.os.Handler e;
    private final java.util.concurrent.atomic.AtomicBoolean f;
    private java.util.concurrent.ScheduledExecutorService g;
    private java.util.concurrent.ScheduledFuture h;

    static HeartbeatManager()
    {
        com.yunke.mqtt.manager.HeartbeatManager.i = new com.yunke.mqtt.manager.HeartbeatManager$Companion(0);
        return;
    }

    public HeartbeatManager(android.content.Context p2, kotlin.jvm.functions.Function0 p3, String p4, long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mqttClientProvider");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "heartbeatTopic");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = new android.os.Handler(android.os.Looper.getMainLooper());
        this.f = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public synthetic HeartbeatManager(android.content.Context p7, kotlin.jvm.functions.Function0 p8, String p9, long p10, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 4) != 0) {
            p9 = "$heartbeat";
        }
        if ((p12 & 8) != 0) {
            p10 = 50000;
        }
        this(p7, p8, p9, p10);
        return;
    }

    public static synthetic void a(com.yunke.mqtt.manager.HeartbeatManager p0)
    {
        com.yunke.mqtt.manager.HeartbeatManager.m(p0);
        return;
    }

    public static synthetic void b(com.yunke.mqtt.manager.HeartbeatManager p0)
    {
        com.yunke.mqtt.manager.HeartbeatManager.l(p0);
        return;
    }

    public static synthetic Thread c(Runnable p0)
    {
        return com.yunke.mqtt.manager.HeartbeatManager.i(p0);
    }

    private final void d()
    {
        int v0_0 = this.h;
        if ((v0_0 != 0) && ((!v0_0.isCancelled()) && (!v0_0.isDone()))) {
            v0_0.cancel(1);
            v0_0.hashCode();
        }
        this.h = 0;
        return;
    }

    private final void e()
    {
        int v0_0 = this.h;
        if ((v0_0 != 0) && ((!v0_0.isCancelled()) && (!v0_0.isDone()))) {
            v0_0.cancel(1);
        }
        this.h = 0;
        Thread v1_0 = this.g;
        if ((v1_0 != null) && (!v1_0.isShutdown())) {
            try {
                v1_0.shutdown();
            } catch (InterruptedException) {
                v1_0.shutdownNow();
                Thread.currentThread().interrupt();
            }
            if (!v1_0.awaitTermination(500, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                v1_0.shutdownNow();
            }
        }
        this.g = 0;
        return;
    }

    private final org.eclipse.paho.client.mqttv3.MqttMessage f()
    {
        String v2_0;
        int v0_0 = System.currentTimeMillis();
        String v2_5 = ((info.mqtt.android.service.MqttAndroidClient) this.b.invoke());
        if (v2_5 == null) {
            v2_0 = "unknown";
        } else {
            v2_0 = v2_5.getClientId();
            if (v2_0 == null) {
            }
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("\n            {\n                \"type\": \"heartbeat\",\n                \"timestamp\": ");
        v3_1.append(v0_0);
        v3_1.append(",\n                \"clientId\": \"");
        v3_1.append(v2_0);
        v3_1.append("\"\n            }\n        ");
        int v0_5 = kotlin.text.StringsKt.trimIndent(v3_1.toString()).getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "this as java.lang.String).getBytes(charset)");
        org.eclipse.paho.client.mqttv3.MqttMessage v1_1 = new org.eclipse.paho.client.mqttv3.MqttMessage(v0_5);
        v1_1.setQos(0);
        v1_1.setRetained(0);
        return v1_1;
    }

    private final void h()
    {
        if (this.g != null) {
            this.e();
        }
        this.g = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new l3.b());
        return;
    }

    private static final Thread i(Runnable p5)
    {
        String v1_0 = System.currentTimeMillis();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("HeartbeatThread-");
        v3_1.append(v1_0);
        Thread v0_1 = new Thread(p5, v3_1.toString());
        v0_1.setDaemon(1);
        return v0_1;
    }

    private final void k()
    {
        if (this.f.get()) {
            java.util.concurrent.ScheduledFuture v0_6 = this.h;
            if (v0_6 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
                if (!v0_6.isCancelled()) {
                    java.util.concurrent.ScheduledFuture v0_1 = this.h;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                    if (!v0_1.isDone()) {
                        return;
                    }
                }
            }
            java.util.concurrent.ScheduledExecutorService v1 = this.g;
            if (v1 != null) {
                if (!v1.isShutdown()) {
                    long v3 = this.d;
                    java.util.concurrent.ScheduledFuture v0_5 = v1.scheduleWithFixedDelay(new l3.a(this), v3, v3, java.util.concurrent.TimeUnit.MILLISECONDS);
                    this.h = v0_5;
                    if (v0_5 != null) {
                        v0_5.hashCode();
                    }
                } else {
                    return;
                }
            }
            return;
        } else {
            return;
        }
    }

    private static final void l(com.yunke.mqtt.manager.HeartbeatManager p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p2.f.get()) {
            p2.e.post(new l3.c(p2));
        }
        return;
    }

    private static final void m(com.yunke.mqtt.manager.HeartbeatManager p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.n();
        return;
    }

    private final void n()
    {
        try {
            boolean v0_3 = ((info.mqtt.android.service.MqttAndroidClient) this.b.invoke());
        } catch (Exception) {
            return;
        }
        if ((!v0_3) || (v0_3.isConnected() != 1)) {
            if ((!v0_3) || (v0_3.isConnected() != 1)) {
                this.q();
                return;
            } else {
                return;
            }
        } else {
            v0_3.publish(this.c, this.f());
            System.currentTimeMillis();
            return;
        }
    }

    private final void o()
    {
        kotlin.Unit v0_0 = this.g;
        if (v0_0 != null) {
            try {
                v0_0.shutdown();
                java.util.concurrent.TimeUnit v1 = java.util.concurrent.TimeUnit.SECONDS;
            } catch (InterruptedException) {
                v0_0.shutdownNow();
                Thread.currentThread().interrupt();
            } catch (InterruptedException) {
                v0_0.shutdownNow();
            }
            if (!v0_0.awaitTermination(2, v1)) {
                v0_0.shutdownNow().size();
                v0_0.awaitTermination(1, v1);
            }
        }
        this.g = 0;
        return;
    }

    public final String g()
    {
        String v0_1;
        String v0_0 = this.h;
        String v1 = "不存在";
        if (v0_0 == null) {
            v0_1 = "不存在";
        } else {
            long v3_5 = v0_0.isCancelled();
            String v4_2 = v0_0.isDone();
            String v0_7 = v0_0.hashCode();
            String v5_1 = new StringBuilder();
            v5_1.append("存在(已取消=");
            v5_1.append(v3_5);
            v5_1.append(", 已完成=");
            v5_1.append(v4_2);
            v5_1.append(", 哈希=");
            v5_1.append(v0_7);
            v5_1.append(")");
            v0_1 = v5_1.toString();
            if (v0_1 == null) {
            }
        }
        long v3_2 = this.g;
        if (v3_2 != 0) {
            String v4_0 = v3_2.isShutdown();
            long v3_3 = v3_2.isTerminated();
            String v5_3 = new StringBuilder();
            v5_3.append("存在(已关闭=");
            v5_3.append(v4_0);
            v5_3.append(", 已终止=");
            v5_3.append(v3_3);
            v5_3.append(")");
            String v2_1 = v5_3.toString();
            if (v2_1 != null) {
                v1 = v2_1;
            }
        }
        String v2_3 = this.f.get();
        long v3_4 = this.d;
        String v5_4 = this.c;
        StringBuilder v6_3 = new StringBuilder();
        v6_3.append("\n            心跳管理器状态:\n            - 运行状态: ");
        v6_3.append(v2_3);
        v6_3.append("\n            - 心跳间隔: ");
        v6_3.append(v3_4);
        v6_3.append("ms\n            - 心跳任务: ");
        v6_3.append(v0_1);
        v6_3.append("\n            - 定时执行器: ");
        v6_3.append(v1);
        v6_3.append("\n            - 心跳主题: ");
        v6_3.append(v5_4);
        v6_3.append("\n        ");
        return kotlin.text.StringsKt.trimIndent(v6_3.toString());
    }

    public final boolean j()
    {
        return this.f.get();
    }

    public final void p()
    {
        if (this.f.compareAndSet(0, 1)) {
            this.e();
            this.h();
            this.k();
        }
        return;
    }

    public final void q()
    {
        if (this.f.compareAndSet(1, 0)) {
            this.d();
            this.o();
        }
        return;
    }
}
