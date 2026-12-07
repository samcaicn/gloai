package com.yunke.live.interaction;
public final class LiveMetricsTracker {
    public static final com.yunke.live.interaction.LiveMetricsTracker$Companion Companion;
    public final String a;
    public final kotlinx.coroutines.m0 b;
    public final java.util.concurrent.ConcurrentLinkedQueue c;
    public final java.util.concurrent.atomic.AtomicLong d;
    public final java.util.concurrent.atomic.AtomicLong e;
    public final java.util.concurrent.atomic.AtomicLong f;
    public final java.util.concurrent.atomic.AtomicLong g;
    public kotlinx.coroutines.u1 h;

    static LiveMetricsTracker()
    {
        com.yunke.live.interaction.LiveMetricsTracker.Companion = new com.yunke.live.interaction.LiveMetricsTracker$Companion(0);
        return;
    }

    public LiveMetricsTracker(String p3, kotlinx.coroutines.m0 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "scope");
        this.a = p3;
        this.b = p4;
        this.c = new java.util.concurrent.ConcurrentLinkedQueue();
        this.d = new java.util.concurrent.atomic.AtomicLong(0);
        this.e = new java.util.concurrent.atomic.AtomicLong(0);
        this.f = new java.util.concurrent.atomic.AtomicLong(0);
        this.g = new java.util.concurrent.atomic.AtomicLong(0);
        return;
    }

    public static final synthetic void a(com.yunke.live.interaction.LiveMetricsTracker p0)
    {
        p0.i();
        return;
    }

    public static synthetic void f(com.yunke.live.interaction.LiveMetricsTracker p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.e(p1);
        return;
    }

    public static synthetic void h(com.yunke.live.interaction.LiveMetricsTracker p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.g(p1);
        return;
    }

    public static synthetic void k(com.yunke.live.interaction.LiveMetricsTracker p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.j(p1);
        return;
    }

    public static synthetic void m(com.yunke.live.interaction.LiveMetricsTracker p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.l(p1);
        return;
    }

    public final com.yunke.live.interaction.MinuteMetrics b()
    {
        return new com.yunke.live.interaction.MinuteMetrics(System.currentTimeMillis(), this.d.get(), this.e.get(), this.f.get(), this.g.get());
    }

    public final java.util.List c(int p2)
    {
        java.util.List v1_2 = kotlin.collections.CollectionsKt___CollectionsKt.F0(this.c);
        if (v1_2.size() > p2) {
            v1_2 = kotlin.collections.CollectionsKt___CollectionsKt.A0(v1_2, p2);
        }
        return v1_2;
    }

    public final com.yunke.live.interaction.d d()
    {
        Object v1_5 = kotlin.collections.CollectionsKt___CollectionsKt.F0(this.c);
        long v0_2 = this.b();
        int v3 = v1_5.size();
        boolean v2_19 = v1_5.iterator();
        long v4_0 = 0;
        long v6_0 = 0;
        while (v2_19.hasNext()) {
            v6_0 += ((com.yunke.live.interaction.MinuteMetrics) v2_19.next()).a();
        }
        long v8_3 = (v0_2.a() + v6_0);
        boolean v2_9 = v1_5.iterator();
        long v6_1 = 0;
        while (v2_9.hasNext()) {
            v6_1 += ((com.yunke.live.interaction.MinuteMetrics) v2_9.next()).b();
        }
        long v6_2 = (v6_1 + v0_2.b());
        boolean v2_10 = v1_5.iterator();
        long v10_1 = 0;
        while (v2_10.hasNext()) {
            v10_1 += ((com.yunke.live.interaction.MinuteMetrics) v2_10.next()).d();
        }
        long v12_6 = (v0_2.d() + v10_1);
        boolean v2_11 = v1_5.iterator();
        long v10_0 = 0;
        while (v2_11.hasNext()) {
            v10_0 += ((com.yunke.live.interaction.MinuteMetrics) v2_11.next()).c();
        }
        long v16_4;
        long v10_7 = (v10_0 + v0_2.c());
        if (v1_5.isEmpty()) {
            v16_4 = v0_2.a();
        } else {
            boolean v2_13 = v1_5.iterator();
            long v14_3 = 0;
            while (v2_13.hasNext()) {
                v14_3 = (((com.yunke.live.interaction.MinuteMetrics) v2_13.next()).a() + v14_3);
            }
            v16_4 = ((v0_2.a() + v14_3) / ((long) (v1_5.size() + 1)));
        }
        long v14_10;
        if (v1_5.isEmpty()) {
            v14_10 = v0_2.b();
        } else {
            boolean v2_17 = v1_5.iterator();
            while (v2_17.hasNext()) {
                v4_0 += ((com.yunke.live.interaction.MinuteMetrics) v2_17.next()).b();
            }
            v14_10 = ((v0_2.b() + v4_0) / ((long) (v1_5.size() + 1)));
        }
        boolean v2_0;
        long v0_5 = v1_5.iterator();
        long v4_1 = 0;
        if (v0_5.hasNext()) {
            v2_0 = v0_5.next();
            if (v0_5.hasNext()) {
                long v18_0 = ((com.yunke.live.interaction.MinuteMetrics) v2_0).a();
                do {
                    boolean v5_5 = v0_5.next();
                    long v20_1 = ((com.yunke.live.interaction.MinuteMetrics) v5_5).a();
                    if (v18_0 < v20_1) {
                        v2_0 = v5_5;
                        v18_0 = v20_1;
                    }
                } while(v0_5.hasNext());
            }
        } else {
            v2_0 = 0;
        }
        long v0_1;
        boolean v2_1 = ((com.yunke.live.interaction.MinuteMetrics) v2_0);
        if (!v2_1) {
            v0_1 = 0;
        } else {
            v0_1 = Long.valueOf(v2_1.e());
        }
        Object v1_2;
        boolean v5_1 = v1_5.iterator();
        if (v5_1.hasNext()) {
            v1_2 = v5_1.next();
            if (v5_1.hasNext()) {
                long v18_2 = ((com.yunke.live.interaction.MinuteMetrics) v1_2).b();
                do {
                    boolean v2_5 = v5_1.next();
                    long v20_4 = ((com.yunke.live.interaction.MinuteMetrics) v2_5).b();
                    if (v18_2 < v20_4) {
                        v1_2 = v2_5;
                        v18_2 = v20_4;
                    }
                } while(v5_1.hasNext());
            }
        } else {
            v1_2 = 0;
        }
        Object v1_3 = ((com.yunke.live.interaction.MinuteMetrics) v1_2);
        if (v1_3 != null) {
            v4_1 = Long.valueOf(v1_3.e());
        }
        return new com.yunke.live.interaction.d(v3, v8_3, v6_2, v12_6, v10_7, v16_4, v14_10, v0_1, v4_1);
    }

    public final void e(int p3)
    {
        this.d.addAndGet(((long) p3));
        return;
    }

    public final void g(int p3)
    {
        this.e.addAndGet(((long) p3));
        return;
    }

    public final void i()
    {
        String v1_1 = new com.yunke.live.interaction.MinuteMetrics(System.currentTimeMillis(), this.d.getAndSet(0), this.e.getAndSet(0), this.f.getAndSet(0), this.g.getAndSet(0));
        this.c.offer(v1_1);
        while (this.c.size() > 60) {
            this.c.poll();
        }
        timber.log.Timber$b v0_2 = timber.log.Timber.a.v("LiveMetricsTracker");
        Object[] v2_6 = new StringBuilder();
        v2_6.append("Recorded minute metrics: ");
        v2_6.append(v1_1);
        Object[] v2_8 = new Object[0];
        v0_2.a(v2_6.toString(), v2_8);
        return;
    }

    public final void j(int p3)
    {
        this.g.addAndGet(((long) p3));
        return;
    }

    public final void l(int p3)
    {
        this.f.addAndGet(((long) p3));
        return;
    }

    public final void n()
    {
        if (this.h == null) {
            this.h = kotlinx.coroutines.g.b(this.b, 0, 0, new com.yunke.live.interaction.LiveMetricsTracker$startTracking$1(this, 0), 3, 0);
            timber.log.Timber$b v0_3 = timber.log.Timber.a.v("LiveMetricsTracker");
            String v7_1 = this.a;
            Object[] v1_2 = new StringBuilder();
            v1_2.append("Started metrics tracking for live task: ");
            v1_2.append(v7_1);
            Object[] v1_5 = new Object[0];
            v0_3.a(v1_2.toString(), v1_5);
            return;
        } else {
            return;
        }
    }

    public final void o()
    {
        timber.log.Timber$b v0_0 = this.h;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.h = 0;
        this.i();
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("LiveMetricsTracker");
        String v3_1 = this.a;
        Object[] v1_2 = new StringBuilder();
        v1_2.append("Stopped metrics tracking for live task: ");
        v1_2.append(v3_1);
        Object[] v1_4 = new Object[0];
        v0_1.a(v1_2.toString(), v1_4);
        return;
    }
}
