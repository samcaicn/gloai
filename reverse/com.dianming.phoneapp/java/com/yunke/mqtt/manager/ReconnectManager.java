package com.yunke.mqtt.manager;
public final class ReconnectManager {
    public static final com.yunke.mqtt.manager.ReconnectManager$Companion o = None;
    private static final String p = "ReconnectManager";
    private final android.content.Context a;
    private final long b;
    private final long c;
    private final int d;
    private final android.os.Handler e;
    private final java.util.concurrent.atomic.AtomicBoolean f;
    private final java.util.concurrent.atomic.AtomicInteger g;
    private kotlin.jvm.functions.Function0 h;
    private kotlin.jvm.functions.Function0 i;
    private com.yunke.mqtt.callback.MqttConnectionCallback j;
    private java.util.concurrent.ScheduledExecutorService k;
    private java.util.concurrent.ScheduledFuture l;
    private long m;
    private java.util.concurrent.atomic.AtomicBoolean n;

    static ReconnectManager()
    {
        com.yunke.mqtt.manager.ReconnectManager.o = new com.yunke.mqtt.manager.ReconnectManager$Companion(0);
        return;
    }

    public ReconnectManager(android.content.Context p2, long p3, long p5, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        this.b = p3;
        this.c = p5;
        this.d = p7;
        this.e = new android.os.Handler(android.os.Looper.getMainLooper());
        this.f = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.g = new java.util.concurrent.atomic.AtomicInteger(0);
        this.m = p3;
        this.n = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public synthetic ReconnectManager(android.content.Context p8, long p9, long p11, int p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 2) != 0) {
            p9 = 3000;
        }
        if ((p14 & 4) != 0) {
            p11 = 300000;
        }
        if ((p14 & 8) != 0) {
            p13 = 2147483647;
        }
        this(p8, p9, p11, p13);
        return;
    }

    private final void B()
    {
        if (!this.n.getAndSet(1)) {
            this.m = this.c;
            if (this.f.get()) {
                this.w();
            }
        }
        return;
    }

    private final void E()
    {
        Thread v0_0 = this.k;
        if (v0_0 != null) {
            try {
                v0_0.shutdown();
            } catch (InterruptedException) {
                v0_0.shutdownNow();
                Thread.currentThread().interrupt();
            }
            if (!v0_0.awaitTermination(1, java.util.concurrent.TimeUnit.SECONDS)) {
                v0_0.shutdownNow();
            }
        }
        this.k = 0;
        return;
    }

    public static synthetic void a(com.yunke.mqtt.manager.ReconnectManager p0)
    {
        com.yunke.mqtt.manager.ReconnectManager.z(p0);
        return;
    }

    public static synthetic void b(com.yunke.mqtt.manager.ReconnectManager p0, int p1)
    {
        com.yunke.mqtt.manager.ReconnectManager.n(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.mqtt.manager.ReconnectManager p0, int p1, Exception p2)
    {
        com.yunke.mqtt.manager.ReconnectManager.k(p0, p1, p2);
        return;
    }

    public static synthetic Thread d(Runnable p0)
    {
        return com.yunke.mqtt.manager.ReconnectManager.s(p0);
    }

    public static synthetic void e(com.yunke.mqtt.manager.ReconnectManager p0)
    {
        com.yunke.mqtt.manager.ReconnectManager.o(p0);
        return;
    }

    public static synthetic void f(com.yunke.mqtt.manager.ReconnectManager p0)
    {
        com.yunke.mqtt.manager.ReconnectManager.j(p0);
        return;
    }

    public static synthetic void g(com.yunke.mqtt.manager.ReconnectManager p0)
    {
        com.yunke.mqtt.manager.ReconnectManager.l(p0);
        return;
    }

    public static synthetic void h(com.yunke.mqtt.manager.ReconnectManager p0, int p1)
    {
        com.yunke.mqtt.manager.ReconnectManager.m(p0, p1);
        return;
    }

    private final void i()
    {
        if (this.f.get()) {
            android.os.Handler v0_4 = this.g.incrementAndGet();
            if (v0_4 <= this.d) {
                System.currentTimeMillis();
                this.e.post(new l3.e(this, v0_4));
                if (com.yunke.mqtt.utils.NetworkUtils.a.k(this.a)) {
                    if ((v0_4 <= 5) || (this.i == null)) {
                        this.e.post(new l3.h(this));
                        return;
                    } else {
                        this.e.post(new l3.g(this));
                        return;
                    }
                } else {
                    this.e.post(new l3.f(this, v0_4));
                    return;
                }
            } else {
                this.e.post(new l3.d(this));
                return;
            }
        }
        return;
    }

    private static final void j(com.yunke.mqtt.manager.ReconnectManager p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.functions.Function0 v1_1 = p1.h;
        if (v1_1 != null) {
            v1_1.invoke();
        }
        return;
    }

    private static final void k(com.yunke.mqtt.manager.ReconnectManager p1, int p2, Exception p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$e");
        com.yunke.mqtt.callback.MqttConnectionCallback v1_1 = p1.j;
        if (v1_1 != null) {
            v1_1.b(p2, p3);
        }
        return;
    }

    private static final void l(com.yunke.mqtt.manager.ReconnectManager p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.G();
        return;
    }

    private static final void m(com.yunke.mqtt.manager.ReconnectManager p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.mqtt.callback.MqttConnectionCallback v1_1 = p1.j;
        if (v1_1 != null) {
            v1_1.e(p2);
        }
        return;
    }

    private static final void n(com.yunke.mqtt.manager.ReconnectManager p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.mqtt.callback.MqttConnectionCallback v2_1 = p2.j;
        if (v2_1 != null) {
            v2_1.b(p3, new Exception("网络不可用"));
        }
        return;
    }

    private static final void o(com.yunke.mqtt.manager.ReconnectManager p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.functions.Function0 v1_1 = p1.i;
        if (v1_1 != null) {
            v1_1.invoke();
        }
        return;
    }

    private final void p()
    {
        int v0_0 = this.l;
        if ((v0_0 != 0) && (!v0_0.isCancelled())) {
            v0_0.cancel(0);
        }
        this.l = 0;
        return;
    }

    private final void r()
    {
        boolean v0_0 = this.k;
        if ((v0_0) && ((!v0_0) || (v0_0.isShutdown() != 1))) {
            return;
        } else {
            this.k = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new l3.k());
            return;
        }
    }

    private static final Thread s(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "ReconnectThread");
        v0_1.setDaemon(1);
        return v0_1;
    }

    private final void w()
    {
        if (this.f.get()) {
            this.p();
            this.y();
            return;
        } else {
            return;
        }
    }

    private final void x()
    {
        if (this.n.getAndSet(0)) {
            this.m = this.b;
        }
        return;
    }

    private final void y()
    {
        if (this.f.get()) {
            java.util.concurrent.ScheduledExecutorService v1 = this.k;
            if (v1 != null) {
                long v3 = this.m;
                this.l = v1.scheduleWithFixedDelay(new l3.j(this), v3, v3, java.util.concurrent.TimeUnit.MILLISECONDS);
            }
        }
        return;
    }

    private static final void z(com.yunke.mqtt.manager.ReconnectManager p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p1.f.get()) {
            p1.i();
        }
        return;
    }

    public final void A(com.yunke.mqtt.callback.MqttConnectionCallback p1)
    {
        this.j = p1;
        return;
    }

    public final void C(kotlin.jvm.functions.Function0 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "action");
        this.i = p2;
        return;
    }

    public final void D(kotlin.jvm.functions.Function0 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "action");
        this.h = p2;
        return;
    }

    public final void F()
    {
        if (this.f.compareAndSet(0, 1)) {
            this.g.set(0);
            this.r();
            this.y();
        }
        return;
    }

    public final void G()
    {
        if (this.f.compareAndSet(1, 0)) {
            this.g.set(0);
            this.x();
            this.p();
            this.E();
        }
        return;
    }

    public final int q()
    {
        return this.g.get();
    }

    public final boolean t()
    {
        return this.f.get();
    }

    public final void u()
    {
        this.B();
        return;
    }

    public final void v()
    {
        int v0_1 = this.g.get();
        this.x();
        this.G();
        com.yunke.mqtt.callback.MqttConnectionCallback v1 = this.j;
        if (v1 != null) {
            v1.f(v0_1);
        }
        return;
    }
}
