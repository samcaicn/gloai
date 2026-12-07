package com.yunke.live.business.avsync;
public final class AvSyncLog {
    public static final com.yunke.live.business.avsync.AvSyncLog a;
    public static final java.util.concurrent.ExecutorService b;
    public static java.io.BufferedWriter c;
    public static java.io.File d;
    public static final java.util.concurrent.atomic.AtomicLong e;
    public static volatile boolean f;

    static AvSyncLog()
    {
        com.yunke.live.business.avsync.AvSyncLog.a = new com.yunke.live.business.avsync.AvSyncLog();
        com.yunke.live.business.avsync.AvSyncLog.b = java.util.concurrent.Executors.newSingleThreadExecutor(new com.yunke.live.business.avsync.d());
        com.yunke.live.business.avsync.AvSyncLog.e = new java.util.concurrent.atomic.AtomicLong(0);
        return;
    }

    private AvSyncLog()
    {
        return;
    }

    public static synthetic boolean a(java.io.File p0)
    {
        return com.yunke.live.business.avsync.AvSyncLog.f(p0);
    }

    public static synthetic void b(java.io.BufferedWriter p0)
    {
        com.yunke.live.business.avsync.AvSyncLog.h(p0);
        return;
    }

    public static synthetic Thread c(Runnable p0)
    {
        return com.yunke.live.business.avsync.AvSyncLog.j(p0);
    }

    public static synthetic void d(java.io.BufferedWriter p0, String p1)
    {
        com.yunke.live.business.avsync.AvSyncLog.q(p0, p1);
        return;
    }

    public static final boolean f(java.io.File p0)
    {
        return p0.isDirectory();
    }

    public static final void h(java.io.BufferedWriter p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$w");
        try {
            p1.flush();
            p1.close();
        } catch (Exception) {
        }
        return;
    }

    public static final Thread j(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "AvSyncLogWriter");
        v0_1.setDaemon(1);
        return v0_1;
    }

    public static synthetic String l(com.yunke.live.business.avsync.AvSyncLog p1, String p2, java.util.List p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 2) != 0) {
            p3 = kotlin.collections.o.j();
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        return p1.k(p2, p3, p4, p5);
    }

    public static final void q(java.io.BufferedWriter p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$w");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$line");
        try {
            p4.write(p5);
            p4.newLine();
            p4.flush();
            return;
        } catch (Exception v4_1) {
            if (com.yunke.live.business.avsync.AvSyncLog.e.getAndIncrement() == 0) {
                Object[] v0_5 = new Object[0];
                timber.log.Timber.a.v("AvSyncLog").t(v4_1, "avsync csv write failed, suppress further", v0_5);
            }
            return;
        }
    }

    public final void e(java.io.File p2)
    {
        java.util.Iterator v1_0 = new com.yunke.live.business.avsync.g;
        v1_0();
        java.util.Iterator v1_3 = p2.listFiles(v1_0);
        if (v1_3 != null) {
            java.util.Iterator v1_4 = kotlin.collections.i.S(v1_3, new com.yunke.live.business.avsync.AvSyncLog$b());
            if ((v1_4 != null) && (v1_4.size() >= 20)) {
                java.util.Iterator v1_2 = kotlin.collections.CollectionsKt___CollectionsKt.z0(v1_4, (v1_4.size() - 19)).iterator();
                while (v1_2.hasNext()) {
                    java.io.File v2_6 = ((java.io.File) v1_2.next());
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_6);
                    kotlin.io.i.h(v2_6);
                }
            }
        }
        return;
    }

    public final void g()
    {
        com.yunke.live.business.avsync.AvSyncLog.f = 0;
        java.io.BufferedWriter v2_1 = com.yunke.live.business.avsync.AvSyncLog.c;
        try {
            if (v2_1 != null) {
                com.yunke.live.business.avsync.AvSyncLog.c = 0;
                com.yunke.live.business.avsync.AvSyncLog.b.execute(new com.yunke.live.business.avsync.f(v2_1));
                return;
            }
        } catch (Exception) {
        }
        return;
    }

    public final String i(String p7)
    {
        return kotlin.text.t.B(p7, "\"", "\"\"", 0, 4, 0);
    }

    public final String k(String p4, java.util.List p5, String p6, String p7)
    {
        if (p5.size() > 24) {
            String v3_4 = p5.size();
            String v4_8 = new StringBuilder();
            v4_8.append("stat columns overflow: ");
            v4_8.append(v3_4);
            throw new IllegalArgumentException(v4_8.toString().toString());
        } else {
            String v3_3 = new StringBuilder;
            v3_3();
            v3_3.append(p4);
            v3_3.append(44);
            v3_3.append(System.currentTimeMillis());
            StringBuilder v1_1 = p5.iterator();
            while (v1_1.hasNext()) {
                Object v2_1 = v1_1.next();
                v3_3.append(44);
                v3_3.append(v2_1);
            }
            String v0_1 = (24 - p5.size());
            String v5_2 = 0;
            while (v5_2 < v0_1) {
                v3_3.append(44);
                v5_2++;
            }
            StringBuilder v6_2;
            v3_3.append(44);
            String v5_3 = "";
            if (p6 == null) {
                v6_2 = "";
            } else {
                StringBuilder v6_1 = com.yunke.live.business.avsync.AvSyncLog.a.i(p6);
                StringBuilder v1_4 = new StringBuilder();
                v1_4.append("\"");
                v1_4.append(v6_1);
                v1_4.append("\"");
                v6_2 = v1_4.toString();
                if (v6_2 == null) {
                }
            }
            v3_3.append(v6_2);
            v3_3.append(44);
            if (p7 != null) {
                String v4_5 = com.yunke.live.business.avsync.AvSyncLog.a.i(p7);
                StringBuilder v6_4 = new StringBuilder();
                v6_4.append("\"");
                v6_4.append(v4_5);
                v6_4.append("\"");
                String v4_7 = v6_4.toString();
                if (v4_7 != null) {
                    v5_3 = v4_7;
                }
            }
            v3_3.append(v5_3);
            String v3_5 = v3_3.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "toString(...)");
            return v3_5;
        }
    }

    public final void m(android.content.Context p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "extraInfo");
        this.g();
        String v9_19 = p9.getExternalFilesDir(0);
        if (v9_19 != null) {
            String v3_1 = new java.io.File(v9_19, "avlog/sessions");
            if ((v3_1.exists()) || (v3_1.mkdirs())) {
                this.e(v3_1);
                java.io.File v4_5 = new java.io.File(v3_1, new java.text.SimpleDateFormat("yyyyMMdd_HHmmss", java.util.Locale.US).format(new java.util.Date()));
                if (v4_5.mkdirs()) {
                    com.yunke.live.business.avsync.AvSyncLog.d = v4_5;
                    com.yunke.live.business.avsync.AvSyncLog.c = new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(new java.io.File(v4_5, "avsync.csv")), kotlin.text.c.b));
                    com.yunke.live.business.avsync.AvSyncLog.f = 1;
                    this.p("row_type,ts,ts,mode,fps_in,fps_out,fps_repl,dup_slot,l_comp_p50,l_comp_p95,l_comp_max,l_hold_p50,l_hold_p95,l_hold_max,l_p50,l_p95,l_max,samples,est_v_total,a_out_ms,d_cur,d_target,resid,audio_out,hookq_cnt,cpu_pct,model_base_k,kind,detail");
                    this.n("SESSION_START", new kotlin.Pair[] {kotlin.f.a("schema", Integer.valueOf(1)), kotlin.f.a("info", p10)}));
                    timber.log.Timber$b v8_3 = timber.log.Timber.a.v("AvSyncLog");
                    String v9_15 = v4_5.getAbsolutePath();
                    Object[] v10_4 = new StringBuilder();
                    v10_4.append("avsync session started: ");
                    v10_4.append(v9_15);
                    Object[] v10_5 = new Object[0];
                    v8_3.k(v10_4.toString(), v10_5);
                    return;
                } else {
                    timber.log.Timber$b v8_5 = timber.log.Timber.a.v("AvSyncLog");
                    String v9_17 = v4_5.getAbsolutePath();
                    Object[] v10_7 = new StringBuilder();
                    v10_7.append("mkdir session failed: ");
                    v10_7.append(v9_17);
                    Object[] v10_8 = new Object[0];
                    v8_5.r(v10_7.toString(), v10_8);
                    return;
                }
            } else {
                Object[] v10_9 = new Object[0];
                timber.log.Timber.a.v("AvSyncLog").r("mkdir avlog/sessions failed", v10_9);
                return;
            }
        } else {
            return;
        }
    }

    public final varargs void n(String p11, kotlin.Pair[] p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "kind");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "fields");
        if (com.yunke.live.business.avsync.AvSyncLog.f) {
            this.p(this.k("event", kotlin.collections.o.j(), p11, kotlin.collections.i.O(p12, ";", 0, 0, 0, 0, com.yunke.live.business.avsync.AvSyncLog$writeEvent$detail$1.INSTANCE, 30, 0)));
            return;
        } else {
            return;
        }
    }

    public final void o(int p2, int p3)
    {
        if (com.yunke.live.business.avsync.AvSyncLog.f) {
            this.n("HEARTBEAT", new kotlin.Pair[] {kotlin.f.a("mode", Integer.valueOf(p2)), kotlin.f.a("d_cur", Integer.valueOf(p3))}));
            return;
        } else {
            return;
        }
    }

    public final void p(String p3)
    {
        this = com.yunke.live.business.avsync.AvSyncLog.c;
        try {
            if (this != null) {
                com.yunke.live.business.avsync.AvSyncLog.b.execute(new com.yunke.live.business.avsync.e(this, p3));
            }
        } catch (java.util.concurrent.RejectedExecutionException) {
        }
        return;
    }

    public final void r(com.yunke.live.business.avsync.AvSyncLog$a p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "row");
        if (com.yunke.live.business.avsync.AvSyncLog.f) {
            String v0_5 = p28.k();
            java.util.List v4_0 = Long.valueOf(v0_5.e());
            Long.valueOf(v0_5.f());
            Long.valueOf(v0_5.g());
            Long.valueOf(v0_5.d());
            Long.valueOf(v0_5.b());
            Long.valueOf(v0_5.c());
            Long.valueOf(v0_5.a());
            Long.valueOf(v0_5.i());
            Long.valueOf(v0_5.j());
            Long.valueOf(v0_5.h());
            Long.valueOf(v0_5.l());
            Long.valueOf(v0_5.m());
            Long.valueOf(v0_5.k());
            Integer.valueOf(v0_5.n());
            Long.valueOf(p28.g());
            Integer.valueOf(p28.a());
            Integer.valueOf(p28.e());
            Integer.valueOf(p28.f());
            Integer.valueOf(p28.j());
            Integer.valueOf(p28.b());
            Integer.valueOf(p28.h());
            Integer.valueOf(p28.d());
            this.p(com.yunke.live.business.avsync.AvSyncLog.l(this, "stat", kotlin.collections.CollectionsKt___CollectionsKt.q0(kotlin.collections.n.e(Integer.valueOf(p28.i())), kotlin.collections.o.m(new Object[] {v4_0, Integer.valueOf(p28.c())}))), 0, 0, 12, 0));
            return;
        } else {
            return;
        }
    }
}
