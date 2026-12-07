package com.yunke.live.business.avsync;
public final class AvSyncController {
    public static final com.yunke.live.business.avsync.AvSyncController$Companion Companion;
    public final j4.l a;
    public final j4.a b;
    public final j4.a c;
    public final j4.a d;
    public final kotlinx.coroutines.m0 e;
    public volatile int f;
    public volatile boolean g;
    public volatile long h;
    public double i;
    public long j;
    public int k;
    public long l;
    public long m;
    public long n;
    public long o;
    public int p;
    public boolean q;

    static AvSyncController()
    {
        com.yunke.live.business.avsync.AvSyncController.Companion = new com.yunke.live.business.avsync.AvSyncController$Companion(0);
        return;
    }

    public AvSyncController(j4.l p2, j4.a p3, j4.a p4, j4.a p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "applyDelay");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "currentDelay");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "audioOutType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "hookQueueCount");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = kotlinx.coroutines.n0.a(kotlinx.coroutines.m2.b(0, 1, 0).plus(kotlinx.coroutines.x0.a()));
        this.i = -4616189618054758400;
        this.k = -1;
        this.n = -1;
        this.p = -1;
        return;
    }

    public static final synthetic void a(com.yunke.live.business.avsync.AvSyncController p0)
    {
        p0.j();
        return;
    }

    public final int b()
    {
        double v0 = this.i;
        if (v0 < 0) {
            return -1;
        } else {
            return k4.b.a(v0);
        }
    }

    public final String c(java.io.File p3)
    {
        try {
            java.io.BufferedReader v3_3 = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(p3), kotlin.text.c.b), 8192);
            try {
                Throwable v0_1 = v3_3.readLine();
            } catch (Throwable v0_2) {
                try {
                    throw v0_2;
                } catch (Throwable v1_0) {
                    kotlin.io.b.a(v3_3, v0_2);
                    throw v1_0;
                }
            }
            kotlin.io.b.a(v3_3, 0);
            return v0_1;
        } catch (Exception) {
            return 0;
        }
    }

    public final void d(int p5)
    {
        this.h = (System.currentTimeMillis() + 60000);
        com.yunke.live.business.avsync.AvSyncLog.a.n("D_APPLY", new kotlin.Pair[] {kotlin.f.a("source", "manual"), kotlin.f.a("new", Integer.valueOf(p5))}));
        return;
    }

    public final void e(boolean p3)
    {
        this.g = p3;
        com.yunke.live.business.avsync.AvSyncLog.a.n("PAUSE_RESUME", new kotlin.Pair[] {kotlin.f.a("paused", Boolean.valueOf(p3))}));
        if (!p3) {
            com.yunke.live.business.avsync.h.a.a();
        }
        return;
    }

    public final int f()
    {
        try {
            double v1_9 = this.c(new java.io.File("/proc/self/stat"));
        } catch (Exception) {
            return -1;
        }
        if (v1_9 != 0) {
            long v2_0 = kotlin.text.StringsKt__StringsKt.T0(kotlin.text.StringsKt__StringsKt.N0(v1_9, 41, 0, 2, 0)).toString();
            double v3_0 = new char[1];
            v3_0[0] = 32;
            double v1_5 = kotlin.text.StringsKt__StringsKt.y0(v2_0, v3_0, 0, 0, 6, 0);
            long v2_6 = (Long.parseLong(((String) v1_5.get(11))) + Long.parseLong(((String) v1_5.get(12))));
            double v4_4 = System.currentTimeMillis();
            long v6_1 = this.n;
            long v8 = this.o;
            this.n = v2_6;
            this.o = v4_4;
            if (v6_1 < 0) {
                return -1;
            } else {
                if (v4_4 > v8) {
                    return k4.b.a((((((double) (v2_6 - v6_1)) / 4636737291354636288) / (((double) (v4_4 - v8)) / 4652007308841189376)) * ((double) 100)));
                } else {
                    return -1;
                }
            }
        } else {
            return -1;
        }
    }

    public final void g(int p3, String p4)
    {
        if (this.f != p3) {
            String v2_1;
            kotlin.Pair v0_3 = this.f;
            this.f = p3;
            if (p3 == null) {
                v2_1 = "LOOP_OFF";
            } else {
                if (p3 == 1) {
                    v2_1 = "LOOP_ON";
                } else {
                    return;
                }
            }
            com.yunke.live.business.avsync.AvSyncLog.a.n(v2_1, new kotlin.Pair[] {kotlin.f.a("from", Integer.valueOf(v0_3)), kotlin.f.a("reason", p4)}));
            return;
        }
        return;
    }

    public final void h()
    {
        kotlinx.coroutines.m0 v3_3;
        int v0_0 = com.yunke.live.business.avsync.h.a;
        v0_0.a();
        v0_0.k(1);
        int v0_6 = com.yunke.live.business.avsync.a.a;
        v0_6.g();
        v0_6.h(0);
        this.m = android.os.SystemClock.elapsedRealtime();
        this.i = -4616189618054758400;
        this.j = 0;
        this.k = -1;
        this.p = -1;
        this.q = 0;
        this.l = 0;
        this.f = com.yunke.api.live.LiveConfig.a.m();
        if (this.f != 1) {
            v3_3 = "LOOP_OFF";
        } else {
            v3_3 = "LOOP_ON";
        }
        String v1_1;
        if (this.f != 1) {
            v1_1 = "config_disabled";
        } else {
            v1_1 = "program_start";
        }
        com.yunke.live.business.avsync.AvSyncLog.a.n(v3_3, new kotlin.Pair[] {kotlin.f.a("reason", v1_1)}));
        int v0_7 = timber.log.Timber.a.v("AvSync");
        String v1_5 = this.f;
        kotlinx.coroutines.m0 v3_5 = new StringBuilder();
        v3_5.append("controller started, mode=");
        v3_5.append(v1_5);
        Object[] v2_0 = new Object[0];
        v0_7.k(v3_5.toString(), v2_0);
        kotlinx.coroutines.g.b(this.e, 0, 0, new com.yunke.live.business.avsync.AvSyncController$start$1(this, 0), 3, 0);
        return;
    }

    public final void i()
    {
        com.yunke.live.business.avsync.h.a.k(0);
        Object[] v0_3 = com.yunke.live.business.avsync.a.a;
        v0_3.h(1);
        v0_3.g();
        kotlinx.coroutines.n0.c(this.e, 0, 1, 0);
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.v("AvSync").k("controller stopped", v0_2);
        return;
    }

    public final void j()
    {
        timber.log.Timber$b v2_0 = Integer.valueOf(-1);
        com.yunke.live.business.avsync.h$b v7 = com.yunke.live.business.avsync.h.a.l(2000);
        com.yunke.live.business.avsync.AvSyncLog$a v5_8 = System.currentTimeMillis();
        Object[] v0_1 = com.yunke.api.live.LiveConfig.a;
        long v8_0 = v0_1.g();
        int v9_0 = 0;
        Integer v18 = Integer.valueOf(0);
        long v8_1 = kotlin.ranges.a.l(v8_0, 0, 1000);
        com.yunke.live.business.avsync.c.a.b(v0_1.h());
        try {
            Object[] v0_35 = kotlin.Result.constructor-impl(this.c.invoke());
        } catch (Object[] v0_39) {
            v0_35 = kotlin.Result.constructor-impl(kotlin.e.a(v0_39));
        }
        if (kotlin.Result.isFailure-impl(v0_35)) {
            v0_35 = v2_0;
        }
        int v16_1;
        Object[] v0_69 = ((Number) v0_35).intValue();
        if (v0_69 < null) {
            v16_1 = 2000;
        } else {
            String v11_34 = this.p;
            if ((v11_34 < null) || ((v11_34 >= 4) || (v0_69 == v11_34))) {
                v16_1 = 2000;
            } else {
                v16_1 = 2000;
                com.yunke.live.business.avsync.AvSyncLog.a.n("AUDIO_OUT_SWITCH", new kotlin.Pair[] {kotlin.f.a("from", Integer.valueOf(v11_34)), kotlin.f.a("to", Integer.valueOf(v0_69)), kotlin.f.a("d_cur", this.b.invoke()), kotlin.f.a("headset", Boolean.valueOf(com.yunke.live.business.HeadsetDetectionManager.a.e()))}));
            }
            this.p = v0_69;
        }
        try {
            Object[] v0_74 = kotlin.Result.constructor-impl(this.d.invoke());
        } catch (Object[] v0_75) {
            v0_74 = kotlin.Result.constructor-impl(kotlin.e.a(v0_75));
        }
        if (kotlin.Result.isFailure-impl(v0_74)) {
            v0_74 = v2_0;
        }
        Object[] v0_78 = ((Number) v0_74).intValue();
        if (v0_78 < 24) {
            this.q = 0;
        } else {
            if (!this.q) {
                this.q = 1;
                com.yunke.live.business.avsync.AvSyncLog.a.n("HOOK_PCM_QUEUE_FULL", new kotlin.Pair[] {kotlin.f.a("blocks", Integer.valueOf(v0_78))}));
            }
        }
        if (com.yunke.api.live.LiveConfig.a.m()) {
            if (!this.g) {
                if (v5_8 >= this.h) {
                    if (this.f != 2) {
                        if (this.f != 0) {
                            this.f = 1;
                        }
                    } else {
                        this.g(1, "manual_suspend_expired");
                    }
                } else {
                    if (this.f != 2) {
                        this.f = 2;
                        com.yunke.live.business.avsync.AvSyncLog.a.n("LOOP_SUSPEND", new kotlin.Pair[] {kotlin.f.a("until_ms", Long.valueOf(this.h)), kotlin.f.a("reason", "manual_priority")}));
                    }
                }
            } else {
                this.f = 3;
            }
        } else {
            this.g(0, "config_disabled");
        }
        String v11_12;
        Object[] v0_16 = com.yunke.live.business.avsync.a.a;
        if ((!this.g) && ((this.f == 1) && (v5_8 >= this.h))) {
            v11_12 = 0;
        } else {
            v11_12 = 1;
        }
        v0_16.h(v11_12);
        if (!v0_16.b()) {
            try {
                v0_16.i();
                kotlin.Result.constructor-impl(kotlin.l.a);
            } catch (Object[] v0_18) {
                kotlin.Result.constructor-impl(kotlin.e.a(v0_18));
            }
        }
        if ((this.f != 1) || (v7.n() < 10)) {
            Integer v19_0 = 0;
        } else {
            int v14_0 = v7.l();
            v19_0 = 0;
            String v11_14 = this.i;
            if (v11_14 >= 0) {
                int v9_1 = ((double) v14_0);
                if (Math.abs((v9_1 - v11_14)) <= 4643985272004935680) {
                    this.i = ((v9_1 * 4596373779694328218) + (this.i * 4605380978949069210));
                } else {
                    com.yunke.live.business.avsync.AvSyncLog.a.n("SURGE_DISCARD", new kotlin.Pair[] {kotlin.f.a("median", Long.valueOf(v14_0)), kotlin.f.a("ema", Integer.valueOf(((int) this.i)))}));
                }
            } else {
                this.i = ((double) v14_0);
            }
            v9_0 = 0;
            Object[] v0_28 = kotlin.ranges.a.l(k4.b.a(((this.i + ((double) v8_1)) - ((double) 0))), 0, 1000);
            this.k = v0_28;
            int v10_11 = ((Number) this.b.invoke()).intValue();
            if ((Math.abs((v0_28 - v10_11)) >= 15) && ((v5_8 - this.j) >= v16_1)) {
                this.a.invoke(Integer.valueOf(v0_28));
                this.j = v5_8;
                com.yunke.live.business.avsync.AvSyncLog.a.n("D_APPLY", new kotlin.Pair[] {kotlin.f.a("source", "auto"), kotlin.f.a("old", Integer.valueOf(v10_11)), kotlin.f.a("new", Integer.valueOf(v0_28)), kotlin.f.a("reason", "ema")}));
            }
        }
        Object[] v0_38;
        String v11_32 = ((Number) this.b.invoke()).intValue();
        double v3_5 = this.i;
        if (v3_5 < v19_0) {
            v0_38 = v9_0;
        } else {
            v0_38 = k4.b.a((v3_5 + ((double) v8_1)));
        }
        double v3_7 = this.i;
        if (v3_7 >= v19_0) {
            v9_0 = k4.b.a((((v3_7 + ((double) v8_1)) - ((double) 0)) - ((double) v11_32)));
        }
        kotlin.Pair v6_2 = this.f;
        long v4_3 = ((long) v0_38);
        Integer v12_6 = this.k;
        try {
            Object[] v0_42 = kotlin.Result.constructor-impl(this.c.invoke());
        } catch (Object[] v0_43) {
            v0_42 = kotlin.Result.constructor-impl(kotlin.e.a(v0_43));
        }
        if (kotlin.Result.isFailure-impl(v0_42)) {
            v0_42 = v18;
        }
        int v14_3 = ((Number) v0_42).intValue();
        try {
            Object[] v0_49 = kotlin.Result.constructor-impl(this.d.invoke());
        } catch (Object[] v0_50) {
            v0_49 = kotlin.Result.constructor-impl(kotlin.e.a(v0_50));
        }
        if (!kotlin.Result.isFailure-impl(v0_49)) {
            v2_0 = v0_49;
        }
        com.yunke.live.business.avsync.AvSyncLog.a.r(new com.yunke.live.business.avsync.AvSyncLog$a(v6_2, v7, v4_3, 0, v11_32, v12_6, v9_0, v14_3, ((Number) v2_0).intValue(), this.f(), v8_1));
        timber.log.Timber$b v2_3 = (this.l + 1);
        this.l = v2_3;
        if ((v2_3 % ((long) 5)) == 0) {
            com.yunke.live.business.avsync.AvSyncLog.a.o(this.f, v11_32);
        }
        if ((this.l % ((long) 30)) == 0) {
            timber.log.Timber$b v2_9 = timber.log.Timber.a.v("AvSync");
            Integer v19_1 = Integer.valueOf(this.f);
            Integer.valueOf(v11_32);
            Integer.valueOf(this.k);
            Long.valueOf(v7.l());
            Long.valueOf(v7.m());
            Integer.valueOf(((int) this.i));
            Integer.valueOf(this.f());
            try {
                Object[] v0_66 = kotlin.Result.constructor-impl(this.c.invoke());
            } catch (Object[] v0_67) {
                v0_66 = kotlin.Result.constructor-impl(kotlin.e.a(v0_67));
            }
            // Both branches of the condition point to the same code.
            // if (!kotlin.Result.isFailure-impl(v0_66)) {
                v2_9.k("mode=%d d_cur=%d d_target=%d l_p50=%d l_p95=%d ema=%d cpu=%d%% out=%d fps_out=%d", new Object[] {v19_1, Long.valueOf(v7.f())}));
            // }
        }
        return;
    }
}
