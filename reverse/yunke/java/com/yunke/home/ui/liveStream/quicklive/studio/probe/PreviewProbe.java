package com.yunke.home.ui.liveStream.quicklive.studio.probe;
public final class PreviewProbe {
    public static final com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$Companion Companion;
    public com.lansosdk.box.LSOLayerDisplayView a;
    public kotlinx.coroutines.u1 b;
    public String c;
    public java.io.File d;
    public com.yunke.base.probe.ProbeCsvWriter e;
    public com.yunke.base.probe.ProbeCsvWriter f;
    public long g;
    public long h;
    public long i;
    public long j;
    public final java.util.concurrent.atomic.AtomicLong k;
    public final java.util.concurrent.atomic.AtomicInteger l;

    static PreviewProbe()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe.Companion = new com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$Companion(0);
        return;
    }

    public PreviewProbe()
    {
        this.k = new java.util.concurrent.atomic.AtomicLong(0);
        this.l = new java.util.concurrent.atomic.AtomicInteger(0);
        return;
    }

    public static final synthetic com.yunke.base.probe.ProbeCsvWriter a(com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe p0)
    {
        return p0.e;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicInteger b(com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe p0)
    {
        return p0.l;
    }

    public static final synthetic Object c(com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe p0, kotlin.coroutines.c p1)
    {
        return p0.f(p1);
    }

    public static final synthetic String d(com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe p0, android.graphics.Bitmap p1, long p2, long p4)
    {
        return p0.i(p1, p2, p4);
    }

    public final void e(com.lansosdk.box.LSOLayerDisplayView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        this.a = p2;
        if (this.b == null) {
            this.j();
            return;
        } else {
            return;
        }
    }

    public final Object f(kotlin.coroutines.c p7)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$loop$1 v0_2;
        if (!(p7 instanceof com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$loop$1)) {
            v0_2 = new com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$loop$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$loop$1) p7);
            Object v1_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$loop$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$loop$1) p7).label = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        timber.log.Timber$b v2_0 = v0_2.label;
        if (v2_0 != null) {
            if (v2_0 != 1) {
                kotlin.l v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                this = ((com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe) v0_2.L$0);
            }
        }
        kotlin.e.b(v7_1);
        while (kotlinx.coroutines.w1.n(v0_2.getContext())) {
            try {
                this.l();
            } catch (Object v7_5) {
                long v4_2 = new Object[0];
                timber.log.Timber.a.v("PreviewProbe").t(v7_5, "tick failed", v4_2);
            }
            v0_2.L$0 = this;
            v0_2.label = 1;
            if (kotlinx.coroutines.DelayKt.b(200, v0_2) == v1_1) {
                return v1_1;
            }
        }
        return kotlin.l.a;
    }

    public final void g()
    {
        int v1_0 = this.c;
        if (v1_0 != 0) {
            com.yunke.base.probe.ProbeCsvWriter v9_1 = this.f;
            if (v9_1 != null) {
                Object[] v0_0 = com.yunke.base.probe.g.a.b(v1_0, "A", System.currentTimeMillis(), "preview_render_recreate", "", "", "");
                v9_1.y(java.util.Arrays.copyOf(v0_0, v0_0.length));
            }
        }
        return;
    }

    public final void h(com.lansosdk.box.LSOLayerDisplayView p22, boolean p23)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$sampleOnce$1 v0_8 = com.yunke.base.probe.b.a.c(p22.getWidth(), p22.getHeight(), 512);
        android.graphics.Bitmap v1_4 = com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper.a.c(p22, (((Number) v0_8.component1()).intValue() * 2), (((Number) v0_8.component2()).intValue() * 2));
        if (v1_4 != null) {
            long v6 = System.currentTimeMillis();
            long v11 = android.os.SystemClock.elapsedRealtime();
            String v8_0 = this.k.incrementAndGet();
            int v13 = p22.getWidth();
            int v14 = p22.getHeight();
            String v8_1 = this.c;
            if (v8_1 != null) {
                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$sampleOnce$1(v1_4, p23, this, v8_0, v6, v8_1, (v6 - this.g), v11, v13, v14, 0), 3, 0);
                return;
            } else {
                v1_4.recycle();
                return;
            }
        } else {
            return;
        }
    }

    public final String i(android.graphics.Bitmap p4, long p5, long p7)
    {
        String v3_1 = this.d;
        if (v3_1 != null) {
            java.io.File v1_1 = new java.io.File(v3_1, "preview/shots");
            if ((v1_1.isDirectory()) || ((v1_1.mkdirs()) || (v1_1.isDirectory()))) {
                String v3_5 = String.format(java.util.Locale.US, "shot_%06d_%d.jpg", java.util.Arrays.copyOf(new Object[] {Long.valueOf(p5), Long.valueOf(p7)}), 2));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "format(...)");
                try {
                    String v6_4 = new java.io.FileOutputStream(new java.io.File(v1_1, v3_5));
                    try {
                        p4.compress(android.graphics.Bitmap$CompressFormat.JPEG, 85, v6_4);
                    } catch (String v3_6) {
                        try {
                            throw v3_6;
                        } catch (Throwable v4_2) {
                            kotlin.io.b.a(v6_4, v3_6);
                            throw v4_2;
                        }
                    }
                    kotlin.io.b.a(v6_4, 0);
                    Throwable v4_4 = new StringBuilder();
                    v4_4.append("preview/shots/");
                    v4_4.append(v3_5);
                    return v4_4.toString();
                } catch (String v3_8) {
                    String v5_11 = new Object[0];
                    timber.log.Timber.a.v("PreviewProbe").t(v3_8, "save shot failed", v5_11);
                    return "";
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public final void j()
    {
        Object[] v2_1 = this.b;
        if (v2_1 == null) {
            v2_1 = 0;
            com.yunke.base.YKAppContext v5 = com.yunke.base.YKAppContext.Companion.getContext();
            String v3_14 = com.yunke.base.probe.k.a;
            v3_14.d(1);
            if (v3_14.c()) {
                int v10_0 = com.yunke.base.probe.j.a;
                if (v10_0.c(v5)) {
                    String v6_0 = v10_0.d(112);
                    Object[] v4_8 = v10_0.b(v5, v6_0, com.yunke.base.probe.l.a.e(v5, v6_0, System.currentTimeMillis(), "preview"));
                    if (v4_8 != null) {
                        this.c = v6_0;
                        this.d = v4_8;
                        this.g = System.currentTimeMillis();
                        this.h = 0;
                        this.i = (android.os.SystemClock.elapsedRealtime() - kotlin.ranges.a.e((v3_14.b() - 10000), 0));
                        this.j = 0;
                        this.k.set(0);
                        this.l.set(0);
                        this.e = new com.yunke.base.probe.ProbeCsvWriter(new java.io.File(v4_8, "preview/frames.csv"), "session_id,stage,seq,ts_ms,stage_ms,mono_ms,src_w,src_h,analysis_w,analysis_h,mean_y,std_y,p1,p5,p50,p95,p99,black_clip,white_clip,entropy,lap_var,lap_var_rel,lap_mean_sq,grad_mean,grad_p95,noise_sigma,noise_floor,mean_r,mean_g,mean_b,sat_mean,colorfulness,warmth_rb,wb_rg,wb_bg,dhash,shot,note");
                        String v3_13 = new com.yunke.base.probe.ProbeCsvWriter(new java.io.File(v4_8, "preview/events.csv"), "session_id,stage,ts_ms,event,from,to,detail");
                        this.f = v3_13;
                        com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$startInternal$1 v12_0 = v6_0;
                        Object[] v4_10 = com.yunke.base.probe.g.a.b(v12_0, "A", this.g, "preview_start", "", "", "");
                        String v6_1 = v12_0;
                        v3_13.y(java.util.Arrays.copyOf(v4_10, v4_10.length));
                        com.yunke.base.probe.i.a.g(v6_1, this.g);
                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$startInternal$1(v5, 0), 3, 0);
                        this.b = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe$startInternal$2(this, 0), 3, 0);
                        timber.log.Timber$b v0_2 = timber.log.Timber.a.v("PreviewProbe");
                        String v3_2 = new StringBuilder();
                        v3_2.append("started session: ");
                        v3_2.append(v6_1);
                        Object[] v4_1 = new Object[0];
                        v0_2.k(v3_2.toString(), v4_1);
                        return;
                    }
                } else {
                    Object[] v4_3 = new Object[0];
                    timber.log.Timber.a.v("PreviewProbe").r("skip, low storage", v4_3);
                    return;
                }
            } else {
            }
        }
        return;
    }

    public final void k(String p17)
    {
        String v7_0 = p17;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "reason");
        Object[] v2_0 = this.c;
        java.io.File v12 = this.d;
        String v3_3 = this.g;
        java.io.File v1_15 = this.b;
        if (v1_15 != null) {
            kotlinx.coroutines.u1$a.b(v1_15, 0, 1, 0);
        }
        this.b = 0;
        this.a = 0;
        if ((v2_0 != null) && (v12 != null)) {
            long v5_1 = System.currentTimeMillis();
            long v4 = v5_1;
            com.yunke.base.probe.j.a.i(new java.io.File(v12, "preview/meta.json"), com.yunke.base.probe.l.a.d(v2_0, v3_3, v5_1, p17, 0, 0, 0, 0));
            com.yunke.base.probe.ProbeCsvWriter v10_1 = this.f;
            if (v10_1 == null) {
                v7_0 = p17;
            } else {
                java.io.File v1_5 = com.yunke.base.probe.g.a.b(v2_0, "A", v4, "preview_stop", "", "", p17);
                v7_0 = p17;
                v10_1.y(java.util.Arrays.copyOf(v1_5, v1_5.length));
            }
            com.yunke.base.probe.i.a.e();
            new java.io.File(v12, ".heartbeat").delete();
        }
        java.io.File v1_10 = this.e;
        if (v1_10 != null) {
            v1_10.close();
        }
        java.io.File v1_11 = this.f;
        if (v1_11 != null) {
            v1_11.close();
        }
        this.e = 0;
        this.f = 0;
        this.c = 0;
        this.d = 0;
        timber.log.Timber$b v0_2 = timber.log.Timber.a.v("PreviewProbe");
        java.io.File v1_14 = new StringBuilder();
        v1_14.append("stopped: ");
        v1_14.append(v2_0);
        v1_14.append(", reason=");
        v1_14.append(v7_0);
        Object[] v2_3 = new Object[0];
        v0_2.k(v1_14.toString(), v2_3);
        return;
    }

    public final void l()
    {
        int v0_0 = com.yunke.base.probe.k.a;
        if (v0_0.c()) {
            this.m();
            com.lansosdk.box.LSOLayerDisplayView v1_1 = this.a;
            if ((v1_1 != null) && ((v1_1.getWidth() > 0) && (v1_1.getHeight() > 0))) {
                long v2_1 = android.os.SystemClock.elapsedRealtime();
                if ((v2_1 - this.h) >= v0_0.a()) {
                    int v0_2;
                    if ((v2_1 - this.i) < v0_0.b()) {
                        v0_2 = 0;
                    } else {
                        v0_2 = 1;
                    }
                    this.h = v2_1;
                    if (v0_2 != 0) {
                        this.i = v2_1;
                    }
                    this.h(v1_1, v0_2);
                }
            }
            return;
        } else {
            this.k("switch_off");
            return;
        }
    }

    public final void m()
    {
        java.io.File v0_0 = android.os.SystemClock.elapsedRealtime();
        try {
            if ((v0_0 - this.j) >= 5000) {
                this.j = v0_0;
                boolean v6_2 = this.d;
                if (v6_2) {
                    java.io.File v0_2 = new java.io.File(v6_2, ".heartbeat");
                    if (!v0_2.exists()) {
                        v0_2.createNewFile();
                    }
                    v0_2.setLastModified(System.currentTimeMillis());
                } else {
                }
            }
        } catch (Throwable) {
        }
        return;
    }
}
