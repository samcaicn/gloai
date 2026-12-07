package com.yunke.mqtt.manager;
public final class ReconnectManager {
    public static final synthetic int q;
    public final android.content.Context a;
    public final android.os.Handler b;
    public final java.util.concurrent.atomic.AtomicBoolean c;
    public final java.util.concurrent.atomic.AtomicInteger d;
    public j65 e;
    public j65 f;
    public mi4 g;
    public java.util.concurrent.ScheduledExecutorService h;
    public java.util.concurrent.ScheduledFuture i;
    public com.yunke.mqtt.manager.ReconnectManager$registerNetworkCallback$callback$1 j;
    public volatile long k;
    public long l;
    public final java.util.concurrent.atomic.AtomicBoolean m;
    public long n;
    public volatile long o;
    public final java.util.concurrent.atomic.AtomicBoolean p;

    static ReconnectManager()
    {
        new com.yunke.mqtt.manager.ReconnectManager$Companion(0);
        return;
    }

    public ReconnectManager(android.content.Context p4)
    {
        p4.getClass();
        this.a = p4.getApplicationContext();
        this.b = new android.os.Handler(android.os.Looper.getMainLooper());
        this.c = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.d = new java.util.concurrent.atomic.AtomicInteger(0);
        this.l = 3000;
        this.m = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.p = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public final void a()
    {
        if (this.c.get()) {
            android.os.Handler v1_1 = this.a;
            v1_1.getClass();
            com.yunke.mqtt.utils.NetworkUtils.a.getClass();
            if (com.yunke.mqtt.utils.NetworkUtils.b(v1_1)) {
                int v5_1;
                this.p.set(0);
                int v3_0 = System.currentTimeMillis();
                if (this.o <= 0) {
                    v5_1 = 9223372036854775807;
                } else {
                    v5_1 = (v3_0 - this.o);
                }
                long v0_7;
                if (this.f == null) {
                    v0_7 = 0;
                } else {
                    String v11_0 = this.n;
                    if ((v11_0 <= 0) || ((v3_0 - v11_0) <= 45000)) {
                    } else {
                        v0_7 = 1;
                    }
                }
                if ((v0_7 != 0) || (v5_1 >= 45000)) {
                    int v5_4 = this.d.incrementAndGet();
                    if (v5_4 <= 2147483647) {
                        mi4 v6_1 = wk4.a;
                        v6_1.g("ReconnectManager");
                        ph0 v12_1 = new Object[0];
                        mi4.a(v12_1);
                        this.e(new ph0(this, v5_4, 1));
                        this.o = v3_0;
                        if (v0_7 == 0) {
                            v6_1.g("ReconnectManager");
                            long v0_9 = new Object[0];
                            mi4.a(v0_9);
                            this.e(new wr3(this, 1));
                        } else {
                            v6_1.g("ReconnectManager");
                            long v0_12 = new Object[0];
                            mi4.a(v0_12);
                            this.n = v3_0;
                            this.e(new wr3(this, 0));
                        }
                        this.f(45000);
                        return;
                    } else {
                        wk4.a.g("ReconnectManager");
                        long v0_18 = new Object[0];
                        mi4.h(v0_18);
                        this.b.post(new vr3(this, 1));
                        return;
                    }
                } else {
                    long v9_1 = (45000 - v5_1);
                    wk4.a.g("ReconnectManager");
                    long v0_22 = new Object[0];
                    mi4.a(v0_22);
                    this.f(kotlin.ranges.RangesKt.coerceAtLeast(v9_1, 3000));
                    return;
                }
            } else {
                this.c(1);
                return;
            }
        } else {
            return;
        }
    }

    public final void b()
    {
        Object[] v0_0 = this.i;
        if ((v0_0 != null) && (!v0_0.isCancelled())) {
            v0_0.cancel(0);
            wk4.a.g("ReconnectManager");
            Object[] v0_1 = new Object[0];
            mi4.a(v0_1);
        }
        this.i = 0;
        return;
    }

    public final void c(boolean p4)
    {
        if (this.c.get()) {
            bc v0_8 = this.p.compareAndSet(0, 1);
            this.b();
            this.g();
            if (v0_8 != null) {
                wk4.a.g("ReconnectManager");
                bc v0_2 = new Object[0];
                mi4.h(v0_2);
                if (p4 != null) {
                    this.b.post(new bc(this, this.d.get(), 2));
                }
            }
            this.f(300000);
            return;
        } else {
            return;
        }
    }

    public final void d()
    {
        if (this.m.getAndSet(0)) {
            this.l = 3000;
            wk4.a.g("ReconnectManager");
            Object[] v4_1 = new Object[0];
            mi4.a(v4_1);
        }
        return;
    }

    public final void e(kotlin.jvm.functions.Function0 p3)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            this.b.post(new j2(p3, 1));
            return;
        } else {
            p3.invoke();
            return;
        }
    }

    public final void f(long p5)
    {
        if (this.c.get()) {
            this.b();
            String v5_3 = kotlin.ranges.RangesKt.coerceAtLeast(p5, 0);
            java.util.concurrent.ScheduledExecutorService v0_3 = this.h;
            if (v0_3 != null) {
                this.i = v0_3.schedule(new vr3(this, 0), v5_3, java.util.concurrent.TimeUnit.MILLISECONDS);
                wk4.a.g("ReconnectManager");
                Object[] v4_2 = new Object[0];
                mi4.a(v4_2);
            }
        }
        return;
    }

    public final void g()
    {
        if (!this.m.getAndSet(1)) {
            this.l = 300000;
            wk4.a.g("ReconnectManager");
            long v0_2 = new Object[0];
            mi4.a(v0_2);
            if ((this.c.get()) && (!this.p.get())) {
                this.f(this.l);
            }
        }
        return;
    }

    public final void h()
    {
        if (this.c.compareAndSet(1, 0)) {
            Object[] v0_9 = wk4.a;
            v0_9.g("ReconnectManager");
            Object[] v3_8 = new Object[0];
            mi4.a(v3_8);
            this.d.set(0);
            this.p.set(0);
            this.o = 0;
            this.d();
            Object[] v3_3 = this.j;
            if (v3_3 != null) {
                this.j = 0;
                try {
                    int v5_2;
                    int v5_1 = this.a.getSystemService("connectivity");
                } catch (Exception) {
                    wk4.a.g("ReconnectManager");
                    Object[] v0_2 = new Object[0];
                    mi4.i(v0_2);
                }
                if (!(v5_1 instanceof android.net.ConnectivityManager)) {
                    v5_2 = 0;
                } else {
                    v5_2 = ((android.net.ConnectivityManager) v5_1);
                }
                if (v5_2 != 0) {
                    v5_2.unregisterNetworkCallback(v3_3);
                }
                v0_9.g("ReconnectManager");
                Object[] v0_3 = new Object[0];
                mi4.a(v0_3);
            }
            this.b();
            Object[] v0_5 = this.h;
            if (v0_5 != null) {
                try {
                    v0_5.shutdown();
                } catch (InterruptedException) {
                    v0_5.shutdownNow();
                    Thread.currentThread().interrupt();
                    wk4.a.g("ReconnectManager");
                    Object[] v0_8 = new Object[0];
                    mi4.c(v0_8);
                }
                if (!v0_5.awaitTermination(1, java.util.concurrent.TimeUnit.SECONDS)) {
                    v0_5.shutdownNow();
                }
                wk4.a.g("ReconnectManager");
                Object[] v3_7 = new Object[0];
                mi4.a(v3_7);
            }
            this.h = 0;
        }
        return;
    }
}
