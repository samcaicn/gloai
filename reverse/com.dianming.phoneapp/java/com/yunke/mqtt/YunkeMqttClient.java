package com.yunke.mqtt;
public final class YunkeMqttClient {
    public static final com.yunke.mqtt.YunkeMqttClient$Companion s = None;
    private static final String t = "YunkeMqttClient";
    private static volatile com.yunke.mqtt.YunkeMqttClient u;
    private final android.content.Context a;
    private final String b;
    private String c;
    private final String d;
    private final String e;
    private final String f;
    private info.mqtt.android.service.MqttAndroidClient g;
    private final java.util.concurrent.atomic.AtomicReference h;
    private final java.util.concurrent.ConcurrentHashMap i;
    private com.yunke.mqtt.MqttConfig j;
    private com.yunke.mqtt.manager.HeartbeatManager k;
    private com.yunke.mqtt.manager.ReconnectManager l;
    private com.yunke.mqtt.callback.MqttConnectionCallback m;
    private com.yunke.mqtt.callback.MqttMessageCallback n;
    private org.eclipse.paho.client.mqttv3.MqttCallback o;
    private final java.util.Map p;
    private final long q;
    private volatile boolean r;

    static YunkeMqttClient()
    {
        com.yunke.mqtt.YunkeMqttClient.s = new com.yunke.mqtt.YunkeMqttClient$Companion(0);
        return;
    }

    private YunkeMqttClient(android.content.Context p13, String p14, String p15, String p16, String p17, String p18)
    {
        this.a = p13;
        this.b = p14;
        this.c = p15;
        this.d = p16;
        this.e = p17;
        this.f = p18;
        this.h = new java.util.concurrent.atomic.AtomicReference(com.yunke.mqtt.MqttConnectionState.a);
        this.i = new java.util.concurrent.ConcurrentHashMap();
        this.j = new com.yunke.mqtt.MqttConfig(this.P(), p16, p17, p18, 0, 0, 0, 0, 1, 240, 0);
        this.p = new java.util.LinkedHashMap();
        this.q = 1000;
        return;
    }

    public synthetic YunkeMqttClient(android.content.Context p1, String p2, String p3, String p4, String p5, String p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        this(p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void A(com.yunke.mqtt.YunkeMqttClient p0)
    {
        p0.g0();
        return;
    }

    public static final synthetic void B(com.yunke.mqtt.YunkeMqttClient p0, com.yunke.mqtt.MqttConnectionState p1)
    {
        p0.l0(p1);
        return;
    }

    private final void C(String p15)
    {
        this.P();
        com.yunke.mqtt.b v0_0 = this.U();
        kotlin.collections.MapsKt.toMap(this.i);
        if (v0_0 != null) {
            this.L();
        }
        this.c = p15;
        this.j = new com.yunke.mqtt.MqttConfig(this.P(), this.d, this.e, this.f, 0, 0, 0, 0, 1, 240, 0);
        if (v0_0 != null) {
            this.P();
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.mqtt.b(this), 1000);
        }
        return;
    }

    private static final void D(com.yunke.mqtt.YunkeMqttClient p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.G();
        return;
    }

    private final void E()
    {
        try {
            info.mqtt.android.service.MqttAndroidClient v1 = this.g;
        } catch (Exception) {
            this.g = 0;
            return;
        }
        if (v1 == null) {
            return;
        } else {
            if (v1.isConnected()) {
                v1.disconnect();
                Thread.sleep(500);
            }
            v1.unregisterResources();
            v1.close();
            this.g = 0;
            return;
        }
    }

    private final void F(long p6)
    {
        java.util.Iterator v0_2 = this.p.entrySet().iterator();
        while (v0_2.hasNext()) {
            if ((p6 - ((Number) ((java.util.Map$Entry) v0_2.next()).getValue()).longValue()) > this.q) {
                v0_2.remove();
            }
        }
        return;
    }

    private final void H()
    {
        if (!this.r) {
            this.l0(com.yunke.mqtt.MqttConnectionState.b);
            this.E();
            if (!this.r) {
                Exception v1_0 = new info.mqtt.android.service.MqttAndroidClient(this.a, this.j.v(), this.j.l(), 0, 0, 24, 0);
                this.g = v1_0;
                com.yunke.mqtt.callback.MqttConnectionCallback v0_3 = this.o;
                if (v0_3 == null) {
                    v0_3 = this.J();
                    this.o = v0_3;
                }
                v0_3.hashCode();
                v0_3.hashCode();
                v1_0.setCallback(v0_3);
                com.yunke.mqtt.callback.MqttConnectionCallback v0_4 = this.I();
                this.j.v();
                this.j.l();
                try {
                    String v2_2 = v1_0.getClientId();
                } catch (com.yunke.mqtt.callback.MqttConnectionCallback v0_8) {
                    this.l0(com.yunke.mqtt.MqttConnectionState.e);
                    Exception v1_2 = this.m;
                    if (v1_2 != null) {
                        v1_2.a(v0_8);
                    }
                }
                if ((v2_2 != null) && (v2_2.length() != 0)) {
                    v1_0.connect(v0_4, 0, new com.yunke.mqtt.YunkeMqttClient$connectInternal$1(this));
                    return;
                } else {
                    this.l0(com.yunke.mqtt.MqttConnectionState.e);
                    com.yunke.mqtt.callback.MqttConnectionCallback v0_6 = this.m;
                    if (v0_6 != null) {
                        v0_6.a(new Exception("客户端ID无效"));
                        return;
                    }
                }
            } else {
                return;
            }
        } else {
            return;
        }
        return;
    }

    private final org.eclipse.paho.client.mqttv3.MqttConnectOptions I()
    {
        org.eclipse.paho.client.mqttv3.MqttConnectOptions v0_1 = new org.eclipse.paho.client.mqttv3.MqttConnectOptions();
        v0_1.setCleanSession(this.j.n());
        v0_1.setConnectionTimeout(this.j.p());
        v0_1.setKeepAliveInterval(this.j.s());
        v0_1.setAutomaticReconnect(this.j.m());
        String v1_6 = this.j.w();
        if (v1_6 != null) {
            v0_1.setUserName(v1_6);
        }
        String v1_8 = this.j.u();
        if (v1_8 != null) {
            String v1_9 = v1_8.toCharArray();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "this as java.lang.String).toCharArray()");
            v0_1.setPassword(v1_9);
        }
        String v1_11 = this.j.B();
        byte[] v2_2 = this.j.y();
        if ((v1_11 != null) && (v2_2 != null)) {
            byte[] v2_3 = v2_2.getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "this as java.lang.String).getBytes(charset)");
            v0_1.setWill(v1_11, v2_3, this.j.z(), this.j.A());
        }
        return v0_1;
    }

    private final org.eclipse.paho.client.mqttv3.MqttCallback J()
    {
        return new com.yunke.mqtt.YunkeMqttClient$createMqttCallback$1(this);
    }

    private final void L()
    {
        try {
            com.yunke.mqtt.service.MqttKeepAliveService.q.c(this.a);
            this.g0();
            this.h0();
            com.yunke.mqtt.MqttConnectionState v0_1 = this.g;
        } catch (Exception) {
            this.l0(com.yunke.mqtt.MqttConnectionState.a);
            return;
        }
        if (v0_1 == null) {
            return;
        } else {
            v0_1.disconnect(0, new com.yunke.mqtt.YunkeMqttClient$disconnectInternal$1(this));
            return;
        }
    }

    private final void M()
    {
        java.util.Objects.toString(this.h.get());
        this.L();
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.mqtt.a(this), 1000);
        return;
    }

    private static final void N(com.yunke.mqtt.YunkeMqttClient p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.H();
        return;
    }

    private final java.util.Map T()
    {
        return kotlin.collections.MapsKt.toMap(this.i);
    }

    private final void W(String p3, String p4, int p5, boolean p6)
    {
        try {
            if (this.U()) {
                info.mqtt.android.service.MqttAndroidClient v4_2 = p4.getBytes(kotlin.text.Charsets.UTF_8);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "this as java.lang.String).getBytes(charset)");
                org.eclipse.paho.client.mqttv3.MqttMessage v0_2 = new org.eclipse.paho.client.mqttv3.MqttMessage(v4_2);
                v0_2.setQos(p5);
                v0_2.setRetained(p6);
                info.mqtt.android.service.MqttAndroidClient v4_1 = this.g;
                if (v4_1 != null) {
                    v4_1.publish(p3, v0_2, 0, new com.yunke.mqtt.YunkeMqttClient$publish$1(p3));
                }
            } else {
                return;
            }
        } catch (Exception) {
        }
        return;
    }

    static synthetic void X(com.yunke.mqtt.YunkeMqttClient p1, String p2, String p3, int p4, boolean p5, int p6, Object p7)
    {
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        p1.W(p2, p3, p4, p5);
        return;
    }

    private static final void Z(com.yunke.mqtt.YunkeMqttClient p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.r = 0;
        return;
    }

    public static synthetic void a(com.yunke.mqtt.YunkeMqttClient p0)
    {
        com.yunke.mqtt.YunkeMqttClient.a0(p0);
        return;
    }

    private static final void a0(com.yunke.mqtt.YunkeMqttClient p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.r = 0;
        return;
    }

    public static synthetic void b(com.yunke.mqtt.YunkeMqttClient p0)
    {
        com.yunke.mqtt.YunkeMqttClient.Z(p0);
        return;
    }

    private final void b0()
    {
        if (!this.i.isEmpty()) {
            this.i.size();
            java.util.Iterator v0_1 = this.i.entrySet().iterator();
            while (v0_1.hasNext()) {
                int v1_2 = ((java.util.Map$Entry) v0_1.next());
                this.i0(((String) v1_2.getKey()), ((Number) v1_2.getValue()).intValue());
            }
        }
        return;
    }

    public static synthetic void c(com.yunke.mqtt.YunkeMqttClient p0)
    {
        com.yunke.mqtt.YunkeMqttClient.D(p0);
        return;
    }

    public static synthetic void d(com.yunke.mqtt.YunkeMqttClient p0)
    {
        com.yunke.mqtt.YunkeMqttClient.N(p0);
        return;
    }

    public static final synthetic void e(com.yunke.mqtt.YunkeMqttClient p0, long p1)
    {
        p0.F(p1);
        return;
    }

    private final void e0()
    {
        if (this.k == null) {
            this.k = new com.yunke.mqtt.manager.HeartbeatManager(this.a, new com.yunke.mqtt.YunkeMqttClient$a(this), 0, 0, 12, 0);
            com.yunke.mqtt.manager.HeartbeatManager v0_1 = this.l;
            if (v0_1 != null) {
                v0_1.A(this.m);
            }
        }
        com.yunke.mqtt.manager.HeartbeatManager v0_2 = this.k;
        if (v0_2 != null) {
            v0_2.p();
        }
        return;
    }

    public static final synthetic void f(com.yunke.mqtt.YunkeMqttClient p0)
    {
        p0.M();
        return;
    }

    private final void f0()
    {
        if (!this.r) {
            if (this.l == null) {
                com.yunke.mqtt.manager.ReconnectManager v1_0 = new com.yunke.mqtt.manager.ReconnectManager(this.a, 0, 0, 0, 14, 0);
                v1_0.D(new com.yunke.mqtt.YunkeMqttClient$b(this));
                v1_0.C(new com.yunke.mqtt.YunkeMqttClient$c(this));
                v1_0.A(this.m);
                this.l = v1_0;
            }
            this.l0(com.yunke.mqtt.MqttConnectionState.d);
            com.yunke.mqtt.manager.ReconnectManager v0_8 = this.l;
            if (v0_8 != null) {
                v0_8.F();
            }
            return;
        } else {
            return;
        }
    }

    public static final synthetic String g(com.yunke.mqtt.YunkeMqttClient p0)
    {
        return p0.b;
    }

    private final void g0()
    {
        com.yunke.mqtt.manager.HeartbeatManager v0 = this.k;
        if (v0 != null) {
            v0.q();
        }
        return;
    }

    public static final synthetic com.yunke.mqtt.MqttConfig h(com.yunke.mqtt.YunkeMqttClient p0)
    {
        return p0.j;
    }

    private final void h0()
    {
        com.yunke.mqtt.manager.ReconnectManager v0 = this.l;
        if (v0 != null) {
            v0.G();
        }
        return;
    }

    public static final synthetic com.yunke.mqtt.callback.MqttConnectionCallback i(com.yunke.mqtt.YunkeMqttClient p0)
    {
        return p0.m;
    }

    private final void i0(String p12, int p13)
    {
        try {
            if (this.U()) {
                if (!this.i.containsKey(p12)) {
                    this.P();
                    java.util.Objects.toString(this.i);
                    info.mqtt.android.service.MqttAndroidClient v0_2 = Thread.currentThread().getStackTrace();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "currentThread().stackTrace");
                    kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.ArraysKt.take(v0_2, 5), "\n", 0, 0, 0, 0, 0, 62, 0);
                    info.mqtt.android.service.MqttAndroidClient v0_3 = this.g;
                    if (v0_3 != null) {
                        v0_3.subscribe(p12, p13, 0, new com.yunke.mqtt.YunkeMqttClient$subscribe$1(p12, this, p13));
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } catch (Exception) {
        }
        return;
    }

    public static final synthetic android.content.Context j(com.yunke.mqtt.YunkeMqttClient p0)
    {
        return p0.a;
    }

    static synthetic void j0(com.yunke.mqtt.YunkeMqttClient p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.i0(p1, p2);
        return;
    }

    public static final synthetic com.yunke.mqtt.YunkeMqttClient k()
    {
        return com.yunke.mqtt.YunkeMqttClient.u;
    }

    private final void k0(String p4)
    {
        try {
            if (this.U()) {
                info.mqtt.android.service.MqttAndroidClient v0_1 = this.g;
                if (v0_1 != null) {
                    v0_1.unsubscribe(p4, 0, new com.yunke.mqtt.YunkeMqttClient$unsubscribe$1(p4, this));
                }
            } else {
                return;
            }
        } catch (Exception) {
        }
        return;
    }

    public static final synthetic String l(com.yunke.mqtt.YunkeMqttClient p0)
    {
        return p0.f;
    }

    private final void l0(com.yunke.mqtt.MqttConnectionState p2)
    {
        com.yunke.mqtt.callback.MqttConnectionCallback v0_2 = ((com.yunke.mqtt.MqttConnectionState) this.h.getAndSet(p2));
        if (v0_2 != p2) {
            java.util.Objects.toString(v0_2);
            java.util.Objects.toString(p2);
            com.yunke.mqtt.callback.MqttConnectionCallback v0_3 = this.m;
            if (v0_3 != null) {
                v0_3.c(p2);
            }
        }
        return;
    }

    public static final synthetic com.yunke.mqtt.callback.MqttMessageCallback m(com.yunke.mqtt.YunkeMqttClient p0)
    {
        return p0.n;
    }

    public static final synthetic long n(com.yunke.mqtt.YunkeMqttClient p2)
    {
        return p2.q;
    }

    public static final synthetic info.mqtt.android.service.MqttAndroidClient o(com.yunke.mqtt.YunkeMqttClient p0)
    {
        return p0.g;
    }

    public static final synthetic String p(com.yunke.mqtt.YunkeMqttClient p0)
    {
        return p0.d;
    }

    public static final synthetic java.util.Map q(com.yunke.mqtt.YunkeMqttClient p0)
    {
        return p0.p;
    }

    public static final synthetic com.yunke.mqtt.manager.ReconnectManager r(com.yunke.mqtt.YunkeMqttClient p0)
    {
        return p0.l;
    }

    public static final synthetic java.util.concurrent.ConcurrentHashMap s(com.yunke.mqtt.YunkeMqttClient p0)
    {
        return p0.i;
    }

    public static final synthetic String t(com.yunke.mqtt.YunkeMqttClient p0)
    {
        return p0.c;
    }

    public static final synthetic String u(com.yunke.mqtt.YunkeMqttClient p0)
    {
        return p0.e;
    }

    public static final synthetic boolean v(com.yunke.mqtt.YunkeMqttClient p0)
    {
        return p0.r;
    }

    public static final synthetic void w(com.yunke.mqtt.YunkeMqttClient p0)
    {
        p0.b0();
        return;
    }

    public static final synthetic void x(com.yunke.mqtt.YunkeMqttClient p0)
    {
        com.yunke.mqtt.YunkeMqttClient.u = p0;
        return;
    }

    public static final synthetic void y(com.yunke.mqtt.YunkeMqttClient p0)
    {
        p0.e0();
        return;
    }

    public static final synthetic void z(com.yunke.mqtt.YunkeMqttClient p0)
    {
        p0.f0();
        return;
    }

    public final void G()
    {
        if ((this.h.get() != com.yunke.mqtt.MqttConnectionState.b) && (this.h.get() != com.yunke.mqtt.MqttConnectionState.c)) {
            this.H();
        }
        return;
    }

    public final void K()
    {
        this.L();
        return;
    }

    public final String O()
    {
        return this.b;
    }

    public final String P()
    {
        String v0_0 = this.b;
        String v1 = this.c;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(v0_0);
        v2_1.append("-");
        v2_1.append(v1);
        return v2_1.toString();
    }

    public final String Q()
    {
        int v7_1;
        String v0_0 = this.b;
        String v1 = this.c;
        String v2 = this.P();
        String v3_1 = this.j.v();
        Object v4_1 = this.h.get();
        boolean v5 = this.U();
        int v6_1 = this.i.size();
        int v7_0 = this.k;
        int v8 = 0;
        if (v7_0 == 0) {
            v7_1 = 0;
        } else {
            v7_1 = v7_0.j();
        }
        int v9_1;
        int v9_0 = this.l;
        if (v9_0 == 0) {
            v9_1 = 0;
        } else {
            v9_1 = v9_0.t();
        }
        int v10_0 = this.l;
        if (v10_0 != 0) {
            v8 = v10_0.q();
        }
        int v10_1 = this.hashCode();
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("\n            应用ID: ");
        v11_1.append(v0_0);
        v11_1.append("\n            用户ID: ");
        v11_1.append(v1);
        v11_1.append("\n            客户端ID: ");
        v11_1.append(v2);
        v11_1.append("\n            服务器地址: ");
        v11_1.append(v3_1);
        v11_1.append("\n            连接状态: ");
        v11_1.append(v4_1);
        v11_1.append("\n            是否连接: ");
        v11_1.append(v5);
        v11_1.append("\n            订阅主题数: ");
        v11_1.append(v6_1);
        v11_1.append("\n            心跳运行: ");
        v11_1.append(v7_1);
        v11_1.append("\n            重连运行: ");
        v11_1.append(v9_1);
        v11_1.append("\n            重连次数: ");
        v11_1.append(v8);
        v11_1.append("\n            实例哈希: ");
        v11_1.append(v10_1);
        v11_1.append("\n        ");
        return kotlin.text.StringsKt.trimIndent(v11_1.toString());
    }

    public final com.yunke.mqtt.MqttConnectionState R()
    {
        com.yunke.mqtt.MqttConnectionState v0_1 = this.h.get();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "connectionState.get()");
        return ((com.yunke.mqtt.MqttConnectionState) v0_1);
    }

    public final String S()
    {
        return this.c;
    }

    public final boolean U()
    {
        boolean v0_0 = this.g;
        if ((!v0_0) || (v0_0.isConnected() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean V()
    {
        return this.r;
    }

    public final void Y()
    {
        try {
            this.r = 1;
            com.yunke.mqtt.service.MqttKeepAliveService.q.c(this.a);
            this.g0();
            this.h0();
            boolean v3_9 = this.g;
        } catch (Exception) {
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.mqtt.d(this), 2000);
            return;
        }
        if (v3_9) {
            v3_9.setCallback(new com.yunke.mqtt.YunkeMqttClient$release$1());
            if (v3_9.isConnected()) {
                v3_9.disconnect();
            }
            v3_9.unregisterResources();
            try {
                v3_9.close();
            } catch (boolean v3_0) {
                boolean v3_1 = v3_0.getMessage();
                if (v3_1) {
                    kotlin.text.StringsKt.contains$default(v3_1, "Invalid ClientHandle", 0, 2, 0);
                }
            }
        }
        this.g = 0;
        this.o = 0;
        this.i.clear();
        this.p.clear();
        this.l0(com.yunke.mqtt.MqttConnectionState.a);
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.mqtt.c(this), 2000);
        return;
    }

    public final void c0(com.yunke.mqtt.callback.MqttConnectionCallback p2)
    {
        this.m = p2;
        com.yunke.mqtt.manager.ReconnectManager v0 = this.l;
        if (v0 != null) {
            v0.A(p2);
        }
        return;
    }

    public final void d0(com.yunke.mqtt.callback.MqttMessageCallback p1)
    {
        this.n = p1;
        return;
    }
}
