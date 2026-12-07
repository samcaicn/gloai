package com.yunke.live.business.avsync;
public final class h {
    public static final com.yunke.live.business.avsync.h a;
    public static volatile boolean b;
    public static volatile long c;
    public static volatile long d;
    public static volatile long e;
    public static volatile long f;
    public static volatile long g;
    public static final kotlin.collections.ArrayDeque h;
    public static final Object i;
    public static java.util.concurrent.atomic.AtomicLong j;
    public static java.util.concurrent.atomic.AtomicLong k;
    public static java.util.concurrent.atomic.AtomicLong l;
    public static java.util.concurrent.atomic.AtomicLong m;

    static h()
    {
        com.yunke.live.business.avsync.h.a = new com.yunke.live.business.avsync.h();
        com.yunke.live.business.avsync.h.c = -1;
        com.yunke.live.business.avsync.h.d = -1;
        com.yunke.live.business.avsync.h.h = new kotlin.collections.ArrayDeque();
        com.yunke.live.business.avsync.h.i = new Object();
        com.yunke.live.business.avsync.h.j = new java.util.concurrent.atomic.AtomicLong(0);
        com.yunke.live.business.avsync.h.k = new java.util.concurrent.atomic.AtomicLong(0);
        com.yunke.live.business.avsync.h.l = new java.util.concurrent.atomic.AtomicLong(0);
        com.yunke.live.business.avsync.h.m = new java.util.concurrent.atomic.AtomicLong(0);
        return;
    }

    private h()
    {
        return;
    }

    public final void a()
    {
        try {
            com.yunke.live.business.avsync.h.h.clear();
            return;
        } catch (Throwable v0_1) {
            throw v0_1;
        }
    }

    public final long b()
    {
        return com.yunke.live.business.avsync.h.g;
    }

    public final long c()
    {
        return com.yunke.live.business.avsync.h.f;
    }

    public final void d()
    {
        if (com.yunke.live.business.avsync.h.b) {
            com.yunke.live.business.avsync.h.g = android.os.SystemClock.elapsedRealtime();
            return;
        } else {
            return;
        }
    }

    public final void e()
    {
        if (com.yunke.live.business.avsync.h.b) {
            com.yunke.live.business.avsync.h.j.incrementAndGet();
            return;
        } else {
            return;
        }
    }

    public final void f()
    {
        if (com.yunke.live.business.avsync.h.b) {
            kotlin.Pair[] v0_4 = android.os.SystemClock.elapsedRealtimeNanos();
            long v2 = android.os.SystemClock.elapsedRealtime();
            com.yunke.live.business.avsync.h.d = v0_4;
            com.yunke.live.business.avsync.h.k.incrementAndGet();
            kotlin.Pair[] v0_5 = com.yunke.live.business.avsync.h.e;
            if (v0_5 > 0) {
                kotlin.Pair[] v0_0 = (v2 - v0_5);
                if (v0_0 > 120) {
                    com.yunke.live.business.avsync.AvSyncLog.a.n("FRAME_STALL", new kotlin.Pair[] {kotlin.f.a("gap_ms", Long.valueOf(v0_0))}));
                }
            }
            com.yunke.live.business.avsync.h.e = v2;
            return;
        } else {
            return;
        }
    }

    public final void g(long p14)
    {
        if ((com.yunke.live.business.avsync.h.b) && (p14 > 0)) {
            kotlin.l v14_1;
            kotlin.collections.ArrayDeque v2_4 = android.os.SystemClock.elapsedRealtimeNanos();
            com.yunke.live.business.avsync.h.f = (v2_4 / 1000000);
            long v11 = ((v2_4 - p14) / 1000000);
            kotlin.collections.ArrayDeque v2_1 = com.yunke.live.business.avsync.h.c;
            if ((1 > v2_1) || (v2_1 >= p14)) {
                v14_1 = -1;
            } else {
                v14_1 = ((p14 - v2_1) / 1000000);
            }
            if ((v11 >= 0) && ((v11 <= 5000) && (v14_1 <= 5000))) {
                com.yunke.live.business.avsync.h.l.incrementAndGet();
                kotlin.collections.ArrayDeque v2_3 = com.yunke.live.business.avsync.h.h;
                if (v2_3.size() >= 1024) {
                    v2_3.removeFirst();
                }
                Throwable v9;
                long v7 = System.currentTimeMillis();
                if (v14_1 >= 0) {
                    v9 = v14_1;
                } else {
                    v9 = 0;
                }
                v2_3.addLast(new com.yunke.live.business.avsync.h$a(v7, v9, v11));
                return;
            }
        }
        return;
    }

    public final void h()
    {
        if ((com.yunke.live.business.avsync.h.b) && ((com.yunke.live.business.avsync.h.m.incrementAndGet() % 100) == 1)) {
            timber.log.Timber$b v4_2 = timber.log.Timber.a.v("AvSyncMeasure");
            String v0_2 = com.yunke.live.business.avsync.h.m.get();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("DUP_SLOT: 合成帧未被消费即被覆盖，累计 ");
            v2_1.append(v0_2);
            Object[] v1_1 = new Object[0];
            v4_2.r(v2_1.toString(), v1_1);
        }
        return;
    }

    public final void i()
    {
        if (com.yunke.live.business.avsync.h.b) {
            com.yunke.live.business.avsync.h.c = android.os.SystemClock.elapsedRealtimeNanos();
            return;
        } else {
            return;
        }
    }

    public final long j(java.util.List p3, double p4)
    {
        if (!p3.isEmpty()) {
            return ((Number) p3.get(kotlin.ranges.a.l(((int) (((double) (p3.size() - 1)) * p4)), 0, (p3.size() - 1)))).longValue();
        } else {
            return 0;
        }
    }

    public final void k(boolean p1)
    {
        com.yunke.live.business.avsync.h.b = p1;
        return;
    }

    public final com.yunke.live.business.avsync.h$b l(long p35)
    {
        try {
            java.util.List v2_3 = (System.currentTimeMillis() - p35);
            java.util.ArrayList v5_1 = new java.util.ArrayList();
            long v4_7 = com.yunke.live.business.avsync.h.h.iterator();
        } catch (Long v0_1) {
            throw v0_1;
        }
        while (v4_7.hasNext()) {
            com.yunke.live.business.avsync.h$b v6_3 = v4_7.next();
            if (((com.yunke.live.business.avsync.h$a) v6_3).b() >= v2_3) {
                v5_1.add(v6_3);
            }
        }
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.p.t(v5_1, 10));
        long v3_1 = v5_1.size();
        long v4_0 = 0;
        com.yunke.live.business.avsync.h$b v6_2 = 0;
        while (v6_2 < v3_1) {
            long v7_6 = v5_1.get(v6_2);
            v6_2++;
            v1_1.add(Long.valueOf(((com.yunke.live.business.avsync.h$a) v7_6).a()));
        }
        java.util.ArrayList v1_2 = kotlin.collections.CollectionsKt___CollectionsKt.x0(v1_1);
        long v3_3 = new java.util.ArrayList(kotlin.collections.p.t(v5_1, 10));
        com.yunke.live.business.avsync.h$b v6_5 = v5_1.size();
        long v7_5 = 0;
        while (v7_5 < v6_5) {
            long v8_2 = v5_1.get(v7_5);
            v7_5++;
            v3_3.add(Long.valueOf(((com.yunke.live.business.avsync.h$a) v8_2).c()));
        }
        long v3_4 = kotlin.collections.CollectionsKt___CollectionsKt.x0(v3_3);
        com.yunke.live.business.avsync.h$b v6_7 = new java.util.ArrayList(kotlin.collections.p.t(v5_1, 10));
        java.util.List v2_4 = v5_1.size();
        while (v4_0 < v2_4) {
            long v7_2 = v5_1.get(v4_0);
            v4_0++;
            long v7_3 = ((com.yunke.live.business.avsync.h$a) v7_2);
            v6_7.add(Long.valueOf((v7_3.a() + v7_3.c())));
        }
        long v19;
        java.util.List v2_5 = kotlin.collections.CollectionsKt___CollectionsKt.x0(v6_7);
        long v15_1 = this.j(v1_2, 4602678819172646912);
        long v17_1 = this.j(v1_2, 4606732058837280358);
        java.util.ArrayList v1_4 = ((Long) kotlin.collections.CollectionsKt___CollectionsKt.n0(v1_2));
        if (v1_4 == null) {
            v19 = 0;
        } else {
            v19 = v1_4.longValue();
        }
        long v27_1;
        long v23_1 = v5_1;
        long v21_1 = this.j(v3_4, 4602678819172646912);
        java.util.ArrayList v1_5 = v23_1;
        long v23_2 = this.j(v3_4, 4606732058837280358);
        long v3_6 = ((Long) kotlin.collections.CollectionsKt___CollectionsKt.n0(v3_4));
        if (v3_6 == 0) {
            v27_1 = 0;
        } else {
            v27_1 = v3_6.longValue();
        }
        long v31;
        long v3_7 = this.j(v2_5, 4602678819172646912);
        long v29 = this.j(v2_5, 4606732058837280358);
        Long v0_3 = ((Long) kotlin.collections.CollectionsKt___CollectionsKt.n0(v2_5));
        if (v0_3 == null) {
            v31 = 0;
        } else {
            v31 = v0_3.longValue();
        }
        return new com.yunke.live.business.avsync.h$b(com.yunke.live.business.avsync.h.j.getAndSet(0), com.yunke.live.business.avsync.h.k.getAndSet(0), com.yunke.live.business.avsync.h.l.getAndSet(0), com.yunke.live.business.avsync.h.m.getAndSet(0), v15_1, v17_1, v19, v21_1, v23_2, v27_1, v3_7, v29, v31, v1_5.size());
    }
}
