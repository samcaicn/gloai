package com.yunke.live.business.probe;
public final class LiveProbeController {
    public static volatile long A;
    public static volatile long B;
    public static volatile boolean C;
    public static final com.yunke.live.business.probe.LiveProbeController a;
    public static volatile boolean b;
    public static volatile String c;
    public static volatile java.io.File d;
    public static volatile long e;
    public static volatile com.yunke.api.live.model.LiveInfo f;
    public static volatile boolean g;
    public static com.yunke.base.probe.ProbeCsvWriter h;
    public static com.yunke.base.probe.ProbeCsvWriter i;
    public static com.yunke.base.probe.ProbeCsvWriter j;
    public static final com.yunke.live.business.probe.EncoderReportSink k;
    public static kotlinx.coroutines.u1 l;
    public static java.util.concurrent.ExecutorService m;
    public static final java.util.concurrent.atomic.AtomicInteger n;
    public static final java.util.concurrent.atomic.AtomicIntegerArray o;
    public static final java.util.concurrent.atomic.AtomicLong p;
    public static final java.util.concurrent.atomic.AtomicInteger q;
    public static final java.util.concurrent.atomic.AtomicBoolean r;
    public static final java.util.concurrent.atomic.AtomicBoolean s;
    public static volatile long t;
    public static volatile long u;
    public static volatile int v;
    public static volatile int w;
    public static volatile long x;
    public static volatile long y;
    public static volatile long z;

    static LiveProbeController()
    {
        com.yunke.live.business.probe.LiveProbeController.a = new com.yunke.live.business.probe.LiveProbeController();
        com.yunke.live.business.probe.LiveProbeController.k = new com.yunke.live.business.probe.EncoderReportSink();
        com.yunke.live.business.probe.LiveProbeController.n = new java.util.concurrent.atomic.AtomicInteger(0);
        com.yunke.live.business.probe.LiveProbeController.o = new java.util.concurrent.atomic.AtomicIntegerArray(256);
        com.yunke.live.business.probe.LiveProbeController.p = new java.util.concurrent.atomic.AtomicLong(0);
        com.yunke.live.business.probe.LiveProbeController.q = new java.util.concurrent.atomic.AtomicInteger(0);
        com.yunke.live.business.probe.LiveProbeController.r = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.live.business.probe.LiveProbeController.s = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.live.business.probe.LiveProbeController.t = -9223372036854775808;
        com.yunke.live.business.probe.LiveProbeController.A = 5000;
        com.yunke.live.business.probe.LiveProbeController.B = 60000;
        return;
    }

    private LiveProbeController()
    {
        return;
    }

    public static synthetic Thread a(Runnable p0)
    {
        return com.yunke.live.business.probe.LiveProbeController.r(p0);
    }

    public static synthetic void b(String p0, com.yunke.api.live.model.FrameDataFormatType p1, byte[] p2, int p3, int p4, long p5, long p7, long p9, long p11, boolean p13)
    {
        com.yunke.live.business.probe.LiveProbeController.k(p0, p1, p2, p3, p4, p5, p7, p9, p11, p13);
        return;
    }

    public static final synthetic void c(com.yunke.live.business.probe.LiveProbeController p0)
    {
        p0.g();
        return;
    }

    public static final synthetic boolean d()
    {
        return com.yunke.live.business.probe.LiveProbeController.b;
    }

    public static final synthetic void e(com.yunke.live.business.probe.LiveProbeController p0)
    {
        p0.i();
        return;
    }

    public static final void k(String p16, com.yunke.api.live.model.FrameDataFormatType p17, byte[] p18, int p19, int p20, long p21, long p23, long p25, long p27, boolean p29)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "$type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "$copy");
        try {
            int v2_1 = p16;
            try {
                com.yunke.live.business.probe.LiveProbeController.a.f(p16, p17, p18, p19, p20, p21, p23, p25, p27, p29);
                com.yunke.live.business.probe.LiveProbeController.r.set(0);
                return;
            } catch (Throwable v0_1) {
                v2_1 = 0;
                try {
                    Object[] v4_0 = new Object[v2_1];
                    timber.log.Timber.a.v("LiveProbeController").t(v0_1, "analyze failed", v4_0);
                    com.yunke.live.business.probe.LiveProbeController.r.set(v2_1);
                    return;
                } catch (Throwable v0_5) {
                    com.yunke.live.business.probe.LiveProbeController.r.set(v2_1);
                    throw v0_5;
                }
            }
        } catch (Throwable v0_1) {
        }
        com.yunke.live.business.probe.LiveProbeController.a.f(p16, p17, p18, p19, p20, p21, p23, p25, p27, p29);
        com.yunke.live.business.probe.LiveProbeController.r.set(0);
        return;
    }

    public static final Thread r(Runnable p2)
    {
        return new Thread(p2, "probe-analyze");
    }

    public final void f(String p20, com.yunke.api.live.model.FrameDataFormatType p21, byte[] p22, int p23, int p24, long p25, long p27, long p29, long p31, boolean p33)
    {
        if (p20 != null) {
            com.yunke.base.probe.ProbeCsvWriter v0_1;
            com.yunke.base.probe.ProbeCsvWriter v0_11 = com.yunke.live.business.probe.LiveProbeController$a.a[p21.ordinal()];
            long v4_0 = 0;
            if (v0_11 == 1) {
                v0_1 = com.yunke.base.probe.b.a.b(p22, p23, p24, 0);
            } else {
                if (v0_11 == 2) {
                    v0_1 = com.yunke.base.probe.b.a.b(p22, p23, p24, 1);
                } else {
                    v0_1 = 0;
                }
            }
            com.yunke.base.probe.a v9 = v0_1;
            if (v9 != null) {
                com.yunke.base.probe.ProbeCsvWriter v0_5;
                com.yunke.base.probe.e v16 = com.yunke.base.probe.d.a.a(v9);
                if (!p33) {
                    v0_5 = "";
                } else {
                    long v10_0 = com.yunke.live.business.probe.LiveProbeController.q;
                    if (v10_0.get() >= 120) {
                    } else {
                        if (p21 == com.yunke.api.live.model.FrameDataFormatType.NV21) {
                            v4_0 = 1;
                        }
                        v0_5 = this.v(p22, p23, p24, v4_0, p31, p25);
                        if (v0_5.length() > 0) {
                            v10_0.incrementAndGet();
                        }
                    }
                }
                com.yunke.base.probe.ProbeCsvWriter v0_9 = com.yunke.live.business.probe.LiveProbeController.h;
                if (v0_9 != null) {
                    Object[] v1_3 = com.yunke.base.probe.g.a.c(p20, "B", p31, p25, p27, p29, p23, p24, v9.d(), v9.b(), v16, v0_5, "");
                    v0_9.y(java.util.Arrays.copyOf(v1_3, v1_3.length));
                }
            } else {
                if (com.yunke.live.business.probe.LiveProbeController.s.compareAndSet(0, 1)) {
                    com.yunke.base.probe.ProbeCsvWriter v0_13 = p21.name();
                    Object[] v1_5 = p22.length;
                    long v4_4 = new StringBuilder();
                    v4_4.append("w=");
                    v4_4.append(p23);
                    v4_4.append(",h=");
                    v4_4.append(p24);
                    v4_4.append(",size=");
                    v4_4.append(v1_5);
                    this.y("B", "unsupported_format", "", v0_13, v4_4.toString());
                    return;
                }
            }
        }
        return;
    }

    public final void g()
    {
        com.yunke.live.business.probe.LiveProbeController v2_0 = com.yunke.live.business.probe.LiveProbeController.c;
        if (v2_0 != null) {
            String v4_7 = System.currentTimeMillis();
            String v6_1 = (v4_7 - com.yunke.live.business.probe.LiveProbeController.x);
            StringBuilder v0_6 = 0;
            if (v6_1 > 0) {
                com.yunke.live.business.probe.LiveProbeController.x = v4_7;
                int v8_0 = 0;
                int v10 = com.yunke.live.business.probe.LiveProbeController.n.getAndSet(0);
                String v3_4 = 256;
                int v9_0 = new int[256];
                long v14 = 0;
                long v16 = 0;
                double v11_0 = 0;
                int v12 = 0;
                long v13_0 = 0;
                double v20_0 = 0;
                while (v13_0 < v3_4) {
                    double v23_0;
                    String v3_3 = com.yunke.live.business.probe.LiveProbeController.o.getAndSet(v13_0, v8_0);
                    if (v3_3 == null) {
                        v23_0 = v4_7;
                    } else {
                        v9_0[v13_0] = v3_3;
                        int v8_2 = (v13_0 * 4);
                        v23_0 = v4_7;
                        String v4_1 = ((long) v3_3);
                        v14 += v4_1;
                        v20_0 = (((((double) v8_2) * ((double) v8_2)) * ((double) v3_3)) + v20_0);
                        if (v8_2 > v11_0) {
                            v11_0 = v8_2;
                        }
                        if (v8_2 > 66) {
                            v12 += v3_3;
                        }
                        v0_6 += (((long) v8_2) * v4_1);
                    }
                    v13_0++;
                    v4_7 = v23_0;
                    v3_4 = 256;
                    v8_0 = 0;
                }
                StringBuilder v0_7;
                double v23_1 = v4_7;
                String v3_5 = v14 cmp 0;
                if (v3_5 <= null) {
                    v0_7 = 0;
                } else {
                    v0_7 = (((double) v0_6) / ((double) v14));
                }
                StringBuilder v0_9;
                if (v3_5 <= null) {
                    v0_9 = 0;
                } else {
                    v0_9 = Math.sqrt(Math.max(0, ((v20_0 / ((double) v14)) - (v0_7 * v0_7))));
                }
                String v5_2;
                if (v3_5 <= null) {
                    v5_2 = 0;
                } else {
                    String v3_8 = Math.max(4607182418800017408, (((double) v14) * 4606732058837280358));
                    String v5_1 = 0;
                    while (v5_1 < 256) {
                        long v13_5 = (v16 + ((long) v9_0[v5_1]));
                        if (((double) v13_5) < v3_8) {
                            v5_1++;
                            v16 = v13_5;
                        } else {
                            v5_2 = (v5_1 * 4);
                        }
                    }
                }
                int v22;
                String v3_11 = ((((double) v10) * 4652007308841189376) / ((double) v6_1));
                int v8_8 = com.yunke.live.business.probe.LiveProbeController.v;
                int v9_1 = com.yunke.live.business.probe.LiveProbeController.w;
                StringBuilder v0_19 = com.yunke.live.business.probe.LiveProbeController.i;
                if (v0_19 == null) {
                    v22 = 0;
                } else {
                    v22 = 0;
                    String v1_0 = com.yunke.base.probe.g.a.d(v2_0, "B", v23_1, v6_1, v8_8, v9_1, v10, v3_11, (((((((double) v8_8) * ((double) v9_1)) * 4609434218613702656) * v3_11) * ((double) 8)) / 4696837146684686336), v0_9, ((double) v5_2), ((double) v11_0), v12);
                    v0_19.y(java.util.Arrays.copyOf(v1_0, v1_0.length));
                }
                if ((com.yunke.live.business.probe.LiveProbeController.C) && (v10 == 0)) {
                    StringBuilder v0_2 = new StringBuilder();
                    v0_2.append("no frame in ");
                    v0_2.append(v6_1);
                    v0_2.append("ms");
                    this.y("B", "stall", "", "", v0_2.toString());
                }
                int v8_1;
                if (v10 <= 0) {
                    v8_1 = v22;
                } else {
                    v8_1 = 1;
                }
                com.yunke.live.business.probe.LiveProbeController.C = v8_1;
                return;
            }
        }
        return;
    }

    public final String h(com.yunke.api.live.model.LiveInfo p11)
    {
        if (p11 != null) {
            String v2_5;
            int v0_1 = new StringBuilder();
            v0_1.append(p11.getTaskInfo().getLivePlatform().name());
            v0_1.append(124);
            v0_1.append(p11.getTaskInfo().getRatioType().name());
            v0_1.append(124);
            String v2_4 = p11.getTaskInfo().getRenderFormat();
            if (v2_4 == null) {
                v2_5 = "";
            } else {
                v2_5 = v2_4.toString();
                if (v2_5 == null) {
                }
            }
            v0_1.append(v2_5);
            v0_1.append(124);
            byte[] v11_3 = kotlin.collections.CollectionsKt___CollectionsKt.y0(p11.getComponents(), new com.yunke.live.business.probe.LiveProbeController$b()).iterator();
            while (v11_3.hasNext()) {
                java.util.List v1_11 = ((com.yunke.api.studio.model.BaseComponent) v11_3.next());
                v0_1.append(v1_11.getType().name());
                v0_1.append(58);
                v0_1.append(v1_11.getZIndex());
                v0_1.append(58);
                v0_1.append(v1_11.isVisible());
                v0_1.append(44);
            }
            try {
                byte[] v11_5 = java.security.MessageDigest.getInstance("SHA-1");
                int v0_2 = v0_1.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "toString(...)");
                int v0_3 = v0_2.getBytes(kotlin.text.c.b);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getBytes(...)");
                byte[] v11_6 = v11_5.digest(v0_3);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v11_6);
            } catch (Throwable) {
            }
            return kotlin.collections.CollectionsKt___CollectionsKt.k0(kotlin.collections.i.T(v11_6, 8), "", 0, 0, 0, 0, com.yunke.live.business.probe.LiveProbeController$fingerprint$3.INSTANCE, 30, 0);
        } else {
            return "";
        }
    }

    public final void i()
    {
        boolean v5_0 = com.yunke.live.business.probe.LiveProbeController.d;
        try {
            if (v5_0) {
                com.yunke.base.probe.i.d(com.yunke.base.probe.i.a, 0, 1, 0);
                java.io.File v0_2 = new java.io.File(v5_0, ".heartbeat");
                if (!v0_2.exists()) {
                    v0_2.createNewFile();
                }
                v0_2.setLastModified(System.currentTimeMillis());
            }
        } catch (Throwable) {
        }
        return;
    }

    public final void j(com.yunke.api.live.model.FrameDataFormatType p18, byte[] p19, int p20, int p21, long p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "data");
        if (com.yunke.live.business.probe.LiveProbeController.b) {
            com.yunke.live.business.probe.LiveProbeController.v = p20;
            com.yunke.live.business.probe.LiveProbeController.w = p21;
            com.yunke.live.business.probe.LiveProbeController.n.incrementAndGet();
            int v1_2 = com.yunke.live.business.probe.LiveProbeController.t;
            byte[] v5_0 = android.os.SystemClock.elapsedRealtime();
            if (v1_2 != -9223372036854775808) {
                int v1_5;
                if (p22 <= v1_2) {
                    v1_5 = kotlin.ranges.a.e((v5_0 - com.yunke.live.business.probe.LiveProbeController.u), 0);
                } else {
                    v1_5 = ((p22 - v1_2) / 1000);
                }
                if ((v1_5 < 0) || (v1_5 >= 1024)) {
                    if (v1_5 >= 1024) {
                        com.yunke.live.business.probe.LiveProbeController.o.incrementAndGet(255);
                    }
                } else {
                    com.yunke.live.business.probe.LiveProbeController.o.incrementAndGet(((int) (v1_5 / ((long) 4))));
                }
            }
            com.yunke.live.business.probe.LiveProbeController.t = p22;
            com.yunke.live.business.probe.LiveProbeController.u = v5_0;
            long v8 = System.currentTimeMillis();
            if ((v8 - com.yunke.live.business.probe.LiveProbeController.y) >= com.yunke.live.business.probe.LiveProbeController.A) {
                com.yunke.live.business.probe.LiveProbeController.y = v8;
                int v1_15 = com.yunke.live.business.probe.LiveProbeController.r;
                if (v1_15.compareAndSet(0, 1)) {
                    byte[] v5_3 = com.yunke.live.business.probe.LiveProbeController.m;
                    if (v5_3 != null) {
                        int v16;
                        if ((v8 - com.yunke.live.business.probe.LiveProbeController.z) < com.yunke.live.business.probe.LiveProbeController.B) {
                            v16 = 0;
                        } else {
                            v16 = 1;
                        }
                        if (v16 != 0) {
                            com.yunke.live.business.probe.LiveProbeController.z = v8;
                        }
                        long v14 = com.yunke.live.business.probe.LiveProbeController.p.incrementAndGet();
                        long v12 = android.os.SystemClock.elapsedRealtime();
                        long v10_1 = (v8 - com.yunke.live.business.probe.LiveProbeController.e);
                        java.util.concurrent.atomic.AtomicBoolean v0_1 = java.util.Arrays.copyOf(p19, p19.length);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "copyOf(...)");
                        try {
                            v5_3.execute(new com.yunke.live.business.probe.b(com.yunke.live.business.probe.LiveProbeController.c, p18, v0_1, p20, p21, v8, v10_1, v12, v14, v16));
                            return;
                        } catch (Throwable) {
                            com.yunke.live.business.probe.LiveProbeController.r.set(0);
                            return;
                        }
                    } else {
                        v1_15.set(0);
                        return;
                    }
                }
            }
        }
        return;
    }

    public final void l(String p1)
    {
        if (com.yunke.live.business.probe.LiveProbeController.b) {
            com.yunke.live.business.probe.LiveProbeController.k.c(p1);
            return;
        } else {
            return;
        }
    }

    public final void m(String p1)
    {
        if (com.yunke.live.business.probe.LiveProbeController.b) {
            com.yunke.live.business.probe.LiveProbeController.k.d(p1);
            return;
        } else {
            return;
        }
    }

    public final void n()
    {
        if (com.yunke.live.business.probe.LiveProbeController.b) {
            this.y("B", "live_start", "", "", "");
            com.yunke.base.probe.i.d(com.yunke.base.probe.i.a, 0, 1, 0);
            return;
        } else {
            return;
        }
    }

    public final void o()
    {
        this.x("live_stop");
        return;
    }

    public final void p(com.yunke.api.live.model.RenderFormat p7, com.yunke.api.live.model.RenderFormat p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "to");
        if (com.yunke.live.business.probe.LiveProbeController.b) {
            String v7_1;
            if (p7 == null) {
                v7_1 = "";
            } else {
                v7_1 = p7.toString();
                if (v7_1 == null) {
                }
            }
            this.y("B", "format_change", v7_1, p8.toString(), "");
            return;
        } else {
            return;
        }
    }

    public final boolean q(com.yunke.api.live.model.LiveInfo p25)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "liveInfo");
        this.x("restart");
        com.yunke.base.YKAppContext v10 = com.yunke.base.YKAppContext.Companion.getContext();
        String v2_1 = com.yunke.base.probe.k.a;
        v2_1.d(1);
        if (v2_1.c()) {
            int v3_6 = com.yunke.base.probe.j.a;
            if (v3_6.c(v10)) {
                String v5_1;
                long v12 = System.currentTimeMillis();
                Object[] v4_5 = com.yunke.base.probe.i.a;
                com.yunke.base.probe.i$a v16 = v4_5.f(v10, v12);
                if (v16 == null) {
                    v5_1 = v3_6.d(108);
                } else {
                    v5_1 = v16.a();
                    if (v5_1 == null) {
                    }
                }
                String v11 = v5_1;
                String v5_3;
                if (v16 == null) {
                    v5_3 = "live";
                } else {
                    v5_3 = "preview";
                }
                String v14 = v5_3;
                java.io.File v9_1 = v3_6.b(v10, v11, com.yunke.base.probe.l.a.e(v10, v11, v12, v14));
                if (v9_1 != null) {
                    timber.log.Timber$b v0_12;
                    com.yunke.live.business.probe.LiveProbeController.c = v11;
                    com.yunke.live.business.probe.LiveProbeController.d = v9_1;
                    com.yunke.live.business.probe.LiveProbeController.e = v12;
                    com.yunke.live.business.probe.LiveProbeController.f = p25;
                    if (v16 == null) {
                        v0_12 = 0;
                    } else {
                        v0_12 = 1;
                    }
                    String v6_1;
                    int v17;
                    com.yunke.live.business.probe.LiveProbeController.g = v0_12;
                    com.yunke.live.business.probe.LiveProbeController.A = v2_1.a();
                    com.yunke.live.business.probe.LiveProbeController.B = v2_1.b();
                    this.u();
                    com.yunke.live.business.probe.LiveProbeController.h = new com.yunke.base.probe.ProbeCsvWriter(new java.io.File(v9_1, "live/frames.csv"), "session_id,stage,seq,ts_ms,stage_ms,mono_ms,src_w,src_h,analysis_w,analysis_h,mean_y,std_y,p1,p5,p50,p95,p99,black_clip,white_clip,entropy,lap_var,lap_var_rel,lap_mean_sq,grad_mean,grad_p95,noise_sigma,noise_floor,mean_r,mean_g,mean_b,sat_mean,colorfulness,warmth_rb,wb_rg,wb_bg,dhash,shot,note");
                    com.yunke.live.business.probe.LiveProbeController.i = new com.yunke.base.probe.ProbeCsvWriter(new java.io.File(v9_1, "live/rates.csv"), "session_id,stage,ts_ms,window_ms,width,height,frames,out_fps,raw_mbps,pts_jitter_ms,pts_gap_p95_ms,pts_gap_max_ms,gap_count");
                    com.yunke.live.business.probe.LiveProbeController.j = new com.yunke.base.probe.ProbeCsvWriter(new java.io.File(v9_1, "live/events.csv"), "session_id,stage,ts_ms,event,from,to,detail");
                    com.yunke.live.business.probe.LiveProbeController.k.a(v11, v9_1);
                    timber.log.Timber$b v0_20 = v4_5;
                    if (v16 == null) {
                        v6_1 = 0;
                        v17 = 1;
                    } else {
                        v6_1 = 1;
                        v17 = 1;
                    }
                    String v2_3;
                    StringBuilder v15_2 = new StringBuilder();
                    v15_2.append("adopted_pending=");
                    v15_2.append(v6_1);
                    v15_2.append(",origin=");
                    v15_2.append(v14);
                    this.y("B", "live_prepare", "", "", v15_2.toString());
                    v0_20.h(v11, v12);
                    this.z(v9_1, v11, 0);
                    com.yunke.live.business.probe.LiveProbeController.m = java.util.concurrent.Executors.newSingleThreadExecutor(new com.yunke.live.business.probe.a());
                    com.yunke.live.business.probe.LiveProbeController.b = v17;
                    this.w();
                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.probe.LiveProbeController$prepare$2(v10, v11, 0), 3, 0);
                    timber.log.Timber$b v0_7 = timber.log.Timber.a.v("LiveProbeController");
                    if (v16 == null) {
                        v2_3 = 0;
                    } else {
                        v2_3 = v17;
                    }
                    int v3_1 = new StringBuilder();
                    v3_1.append("prepare ok: ");
                    v3_1.append(v11);
                    v3_1.append(", adopted=");
                    v3_1.append(v2_3);
                    Object[] v4_2 = new Object[0];
                    v0_7.k(v3_1.toString(), v4_2);
                    return v17;
                } else {
                    return 0;
                }
            } else {
                int v3_3 = new Object[0];
                timber.log.Timber.a.v("LiveProbeController").r("skip, low storage", v3_3);
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean s()
    {
        boolean v3_0 = com.yunke.base.probe.k.a;
        com.yunke.base.probe.k.e(v3_0, 0, 1, 0);
        return v3_0.c();
    }

    public final String t()
    {
        String v4_0 = com.yunke.live.business.probe.LiveProbeController.c;
        if (v4_0 != null) {
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("1|");
            v2_1.append(v4_0);
            v2_1.append("|");
            v2_1.append(com.yunke.live.business.probe.LiveProbeController.e);
            return v2_1.toString();
        } else {
            return "0";
        }
    }

    public final void u()
    {
        com.yunke.live.business.probe.LiveProbeController.n.set(0);
        java.util.concurrent.atomic.AtomicBoolean v5_3 = 0;
        while (v5_3 < 256) {
            com.yunke.live.business.probe.LiveProbeController.o.set(v5_3, 0);
            v5_3++;
        }
        com.yunke.live.business.probe.LiveProbeController.p.set(0);
        com.yunke.live.business.probe.LiveProbeController.q.set(0);
        com.yunke.live.business.probe.LiveProbeController.r.set(0);
        com.yunke.live.business.probe.LiveProbeController.s.set(0);
        com.yunke.live.business.probe.LiveProbeController.t = -9223372036854775808;
        com.yunke.live.business.probe.LiveProbeController.u = 0;
        com.yunke.live.business.probe.LiveProbeController.v = 0;
        com.yunke.live.business.probe.LiveProbeController.w = 0;
        com.yunke.live.business.probe.LiveProbeController.x = System.currentTimeMillis();
        com.yunke.live.business.probe.LiveProbeController.y = 0;
        com.yunke.live.business.probe.LiveProbeController.z = 0;
        com.yunke.live.business.probe.LiveProbeController.C = 0;
        return;
    }

    public final String v(byte[] p9, int p10, int p11, boolean p12, long p13, long p15)
    {
        boolean v8_0 = com.yunke.live.business.probe.LiveProbeController.d;
        if (v8_0) {
            Throwable v0_2 = new java.io.File(v8_0, "live/shots");
            if ((v0_2.isDirectory()) || ((v0_2.mkdirs()) || (v0_2.isDirectory()))) {
                boolean v8_3 = com.yunke.base.probe.f.a.c(p9, p10, p11, 1080, p12);
                if (v8_3) {
                    try {
                        Throwable v9_2 = String.format(java.util.Locale.US, "shot_%06d_%d.jpg", java.util.Arrays.copyOf(new Object[] {Long.valueOf(p13), Long.valueOf(p15)}), 2));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "format(...)");
                        StringBuilder v10_4 = new java.io.FileOutputStream(new java.io.File(v0_2, v9_2));
                        try {
                            v8_3.compress(android.graphics.Bitmap$CompressFormat.JPEG, 85, v10_4);
                        } catch (Throwable v0_1) {
                            Throwable v9_3 = v0_1;
                            try {
                                throw v9_3;
                            } catch (Throwable v0_3) {
                                Throwable v11_8 = v0_3;
                                kotlin.io.b.a(v10_4, v9_3);
                                throw v11_8;
                            }
                        }
                        kotlin.io.b.a(v10_4, 0);
                        StringBuilder v10_6 = new StringBuilder();
                        v10_6.append("live/shots/");
                        v10_6.append(v9_2);
                        Throwable v9_4 = v10_6.toString();
                        v8_3.recycle();
                        return v9_4;
                    } catch (Throwable v0_4) {
                        try {
                            Object[] v12_5 = new Object[0];
                            timber.log.Timber.a.v("LiveProbeController").t(v0_4, "save shot failed", v12_5);
                            v8_3.recycle();
                            return "";
                        } catch (Throwable v0_5) {
                            Throwable v9_6 = v0_5;
                            v8_3.recycle();
                            throw v9_6;
                        }
                    }
                } else {
                    return "";
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public final void w()
    {
        com.yunke.live.business.probe.LiveProbeController.l = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.probe.LiveProbeController$startTicker$1(0), 3, 0);
        return;
    }

    public final void x(String p12)
    {
        Object[] v0_0 = com.yunke.live.business.probe.LiveProbeController.c;
        String v1_0 = com.yunke.live.business.probe.LiveProbeController.d;
        com.yunke.live.business.probe.LiveProbeController.b = 0;
        java.util.concurrent.ExecutorService v3_1 = com.yunke.live.business.probe.LiveProbeController.l;
        if (v3_1 != null) {
            kotlinx.coroutines.u1$a.b(v3_1, 0, 1, 0);
        }
        com.yunke.live.business.probe.LiveProbeController.l = 0;
        java.util.concurrent.ExecutorService v3_0 = com.yunke.live.business.probe.LiveProbeController.m;
        if (v3_0 != null) {
            v3_0.shutdown();
        }
        String v10;
        com.yunke.live.business.probe.LiveProbeController.m = 0;
        if ((v0_0 == null) || (v1_0 == null)) {
            v10 = p12;
        } else {
            v10 = p12;
            this.y("B", "live_stop", "", "", p12);
            this.z(v1_0, v0_0, System.currentTimeMillis());
            timber.log.Timber$b v11_2 = com.yunke.base.probe.i.a;
            v11_2.a();
            v11_2.b(v0_0);
            timber.log.Timber$b v11_3 = new java.io.File;
            v11_3(v1_0, ".heartbeat");
            v11_3.delete();
        }
        timber.log.Timber$b v11_4 = com.yunke.live.business.probe.LiveProbeController.h;
        if (v11_4 != null) {
            v11_4.close();
        }
        timber.log.Timber$b v11_5 = com.yunke.live.business.probe.LiveProbeController.i;
        if (v11_5 != null) {
            v11_5.close();
        }
        timber.log.Timber$b v11_6 = com.yunke.live.business.probe.LiveProbeController.j;
        if (v11_6 != null) {
            v11_6.close();
        }
        com.yunke.live.business.probe.LiveProbeController.h = 0;
        com.yunke.live.business.probe.LiveProbeController.i = 0;
        com.yunke.live.business.probe.LiveProbeController.j = 0;
        com.yunke.live.business.probe.LiveProbeController.k.b();
        com.yunke.live.business.probe.LiveProbeController.c = 0;
        com.yunke.live.business.probe.LiveProbeController.d = 0;
        com.yunke.live.business.probe.LiveProbeController.f = 0;
        timber.log.Timber$b v11_9 = timber.log.Timber.a.v("LiveProbeController");
        String v12_4 = new StringBuilder();
        v12_4.append("stopped: ");
        v12_4.append(v0_0);
        v12_4.append(", reason=");
        v12_4.append(v10);
        Object[] v0_2 = new Object[0];
        v11_9.k(v12_4.toString(), v0_2);
        return;
    }

    public final void y(String p10, String p11, String p12, String p13, String p14)
    {
        String v1 = com.yunke.live.business.probe.LiveProbeController.c;
        if (v1 != null) {
            this = com.yunke.live.business.probe.LiveProbeController.j;
            if (this != null) {
                Object[] v10_1 = com.yunke.base.probe.g.a.b(v1, p10, System.currentTimeMillis(), p11, p12, p13, p14);
                this.y(java.util.Arrays.copyOf(v10_1, v10_1.length));
            }
        }
        return;
    }

    public final void z(java.io.File p21, String p22, long p23)
    {
        String v2_0;
        String v0_0 = com.yunke.live.business.probe.LiveProbeController.f;
        com.yunke.live.business.probe.LiveProbeController v1_0 = 0;
        if (v0_0 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v0_0.getTaskInfo();
        }
        if (v2_0 != null) {
            v1_0 = v2_0.getRenderFormat();
        }
        String v13;
        java.io.File v4_1 = new java.io.File(p21, "live/meta.json");
        if (v2_0 == null) {
            v13 = "";
        } else {
            String v7_1 = Long.valueOf(v2_0.getTaskId()).toString();
            if (v7_1 != null) {
                v13 = v7_1;
            }
        }
        String v14;
        if (v0_0 == null) {
            v14 = "";
        } else {
            String v7_2 = v0_0.getLiveTaskId();
            if (v7_2 != null) {
                v14 = v7_2;
            }
        }
        String v15;
        if (v2_0 == null) {
            v15 = "";
        } else {
            String v7_3 = v2_0.getLivePlatform();
            if (v7_3 == null) {
            } else {
                String v7_4 = v7_3.name();
                if (v7_4 != null) {
                    v15 = v7_4;
                }
            }
        }
        String v16;
        if (v2_0 == null) {
            v16 = "";
        } else {
            String v2_1 = v2_0.getRatioType();
            if (v2_1 == null) {
            } else {
                String v2_2 = v2_1.name();
                if (v2_2 != null) {
                    v16 = v2_2;
                }
            }
        }
        String v17;
        if (v1_0 == null) {
            v17 = "";
        } else {
            String v2_3 = v1_0.getCompWith();
            String v7_5 = v1_0.getCompHeight();
            long v11_2 = v1_0.getFormatType().name();
            com.yunke.live.business.probe.LiveProbeController v1_2 = v1_0.getDataSizeType().name();
            StringBuilder v12_1 = new StringBuilder();
            v12_1.append(v2_3);
            v12_1.append("x");
            v12_1.append(v7_5);
            v12_1.append("/");
            v12_1.append(v11_2);
            v12_1.append("/");
            v12_1.append(v1_2);
            com.yunke.live.business.probe.LiveProbeController v1_3 = v12_1.toString();
            if (v1_3 != null) {
                v17 = v1_3;
            }
        }
        com.yunke.live.business.probe.LiveProbeController v1_5;
        if (v0_0 == null) {
            v1_5 = 0;
        } else {
            com.yunke.live.business.probe.LiveProbeController v1_4 = v0_0.getComponents();
            if (v1_4 == null) {
            } else {
                v1_5 = v1_4.size();
            }
        }
        com.yunke.base.probe.j.a.i(v4_1, com.yunke.base.probe.l.a.c(p22, com.yunke.live.business.probe.LiveProbeController.g, com.yunke.live.business.probe.LiveProbeController.e, p23, v13, v14, v15, v16, v17, v1_5, this.h(v0_0)));
        return;
    }
}
