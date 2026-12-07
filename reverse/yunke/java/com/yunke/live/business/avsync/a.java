package com.yunke.live.business.avsync;
public final class a {
    public static final com.yunke.live.business.avsync.a a;
    public static final Object b;
    public static final com.yunke.live.business.avsync.a$a c;
    public static final com.yunke.live.business.avsync.a$a d;
    public static final java.util.ArrayList e;
    public static double f;
    public static int g;
    public static volatile boolean h;

    static a()
    {
        com.yunke.live.business.avsync.a.a = new com.yunke.live.business.avsync.a();
        com.yunke.live.business.avsync.a.b = new Object();
        com.yunke.live.business.avsync.a.c = new com.yunke.live.business.avsync.a$a();
        com.yunke.live.business.avsync.a.d = new com.yunke.live.business.avsync.a$a();
        com.yunke.live.business.avsync.a.e = new java.util.ArrayList(31);
        com.yunke.live.business.avsync.a.f = 9221120237041090560;
        com.yunke.live.business.avsync.a.h = 1;
        return;
    }

    private a()
    {
        return;
    }

    public final void a(double p4, String p6)
    {
        String v5_5 = com.yunke.api.live.LiveConfig.a;
        com.yunke.live.business.avsync.AvSyncLog.a.n("AUTOCAL_ESTIMATE", new kotlin.Pair[] {kotlin.f.a("median", Integer.valueOf(((int) p4))), kotlin.f.a("anchor", Integer.valueOf(v5_5.f())), kotlin.f.a("k", Integer.valueOf(v5_5.g())), kotlin.f.a("n", Integer.valueOf(30)), kotlin.f.a("status", p6)}));
        return;
    }

    public final boolean b()
    {
        return com.yunke.live.business.avsync.a.h;
    }

    public final double c()
    {
        try {
            return com.yunke.live.business.avsync.a.a.d(kotlin.collections.CollectionsKt___CollectionsKt.C0(com.yunke.live.business.avsync.a.e));
        } catch (Throwable v0_2) {
            throw v0_2;
        }
    }

    public final double d(double[] p1)
    {
        kotlin.collections.h.w(p1);
        return p1[(p1.length / 2)];
    }

    public final void e(long p19, int p21, String p22, long p23, long p25, long p27)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "mime");
        if (p23 > 0) {
            if (!kotlin.text.t.F(p22, "video/", 0, 2, 0)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p22, "audio/mp4a-latm")) {
                    com.yunke.live.business.avsync.a$a v3_2 = com.yunke.live.business.avsync.a.d;
                    if ((v3_2.a() == p21) || ((v3_2.c() == 0) || ((p19 - v3_2.c()) > 5000))) {
                        if ((v3_2.c() != 0) && (v3_2.a() != p21)) {
                            com.yunke.live.business.avsync.a.a.f("audio", p21);
                        }
                        v3_2.f(p21);
                        v3_2.g(p23);
                        v3_2.h(p19);
                        v3_2.d(p27);
                        v3_2.e(p25);
                    }
                }
            } else {
                com.yunke.live.business.avsync.a$a v3_3 = com.yunke.live.business.avsync.a.c;
                if ((v3_3.a() != p21) && (v3_3.c() != 0)) {
                    if ((p19 - v3_3.c()) <= 5000) {
                        return;
                    } else {
                    }
                }
                if ((v3_3.c() != 0) && (v3_3.a() != p21)) {
                    com.yunke.live.business.avsync.a.a.f("video", p21);
                }
                v3_3.f(p21);
                v3_3.g(p23);
                v3_3.h(p19);
                v3_3.d(p27);
                v3_3.e(p25);
            }
            return;
        } else {
            return;
        }
    }

    public final void f(String p3, int p4)
    {
        com.yunke.live.business.avsync.a.e.clear();
        com.yunke.live.business.avsync.a.f = 9221120237041090560;
        com.yunke.live.business.avsync.a.g = 0;
        com.yunke.live.business.avsync.AvSyncLog v2_3 = com.yunke.api.live.LiveConfig.a;
        if (v2_3.f() != -2147483648) {
            v2_3.L();
            com.yunke.live.business.avsync.AvSyncLog.a.n("AUTOCAL_REANCHOR", new kotlin.Pair[] {kotlin.f.a("kind", p3), kotlin.f.a("inst", Integer.valueOf(p4))}));
        }
        return;
    }

    public final void g()
    {
        try {
            com.yunke.live.business.avsync.a.e.clear();
            com.yunke.live.business.avsync.a.f = 9221120237041090560;
            com.yunke.live.business.avsync.a.g = 0;
            Throwable v0_5 = com.yunke.live.business.avsync.a.c;
            v0_5.f(-1);
            v0_5.h(0);
            v0_5.g(0);
            v0_5.d(0);
            Throwable v0_1 = com.yunke.live.business.avsync.a.d;
            v0_1.f(-1);
            v0_1.h(0);
            v0_1.g(0);
            v0_1.e(0);
            return;
        } catch (Throwable v0_2) {
            throw v0_2;
        }
    }

    public final void h(boolean p1)
    {
        com.yunke.live.business.avsync.a.h = p1;
        return;
    }

    public final void i()
    {
        if (!com.yunke.live.business.avsync.a.h) {
            String v1_9 = com.yunke.api.live.LiveConfig.a;
            if (v1_9.n()) {
                String v2_19 = System.currentTimeMillis();
                int v4_0 = android.os.SystemClock.elapsedRealtime();
                try {
                    String v7_2 = com.yunke.live.business.avsync.a.c;
                } catch (Throwable v0_14) {
                    throw v0_14;
                }
                if (v7_2.c() > 0) {
                    String v8_11 = com.yunke.live.business.avsync.a.d;
                    if (v8_11.c() > 0) {
                        if ((v2_19 - v7_2.c()) <= 3000) {
                            if ((v2_19 - v8_11.c()) <= 3000) {
                                String v2_7 = com.yunke.live.business.avsync.h.a;
                                kotlin.Pair v12_5 = v2_7.c();
                                String v2_8 = v2_7.b();
                                if ((v12_5 > 0) && ((v2_8 > 0) && (((v4_0 - v12_5) <= 3000) && ((v4_0 - v2_8) <= 3000)))) {
                                    try {
                                        int v4_7 = ((((double) (v7_2.b() - v8_11.b())) / 4652007308841189376) - ((double) (v12_5 - v2_8)));
                                    } catch (Throwable v0_15) {
                                        throw v0_15;
                                    }
                                    if ((Double.isInfinite(v4_7)) || (Double.isNaN(v4_7))) {
                                        return;
                                    } else {
                                        if (Double.isNaN(com.yunke.live.business.avsync.a.f)) {
                                            com.yunke.live.business.avsync.a.f = v4_7;
                                        }
                                        if (Math.abs((v4_7 - com.yunke.live.business.avsync.a.f)) <= 4656510908468559872) {
                                            String v2_20 = com.yunke.live.business.avsync.a.e;
                                            v2_20.add(Double.valueOf(v4_7));
                                            if (v2_20.size() > 30) {
                                                v2_20.remove(0);
                                            }
                                            if (v2_20.size() >= 30) {
                                                double v3_3 = this.c();
                                                String v7_7 = v1_9.f();
                                                if (v7_7 != -2147483648) {
                                                    String v9_0 = (v3_3 - ((double) v7_7));
                                                    String v7_1 = ((int) v9_0);
                                                    String v8_2 = new StringBuilder();
                                                    v8_2.append("diff=");
                                                    v8_2.append(v7_1);
                                                    this.a(v3_3, v8_2.toString());
                                                    if (Math.abs(v9_0) < 4624633867356078080) {
                                                        com.yunke.live.business.avsync.a.g = 0;
                                                        return;
                                                    } else {
                                                        Throwable v0_3 = (com.yunke.live.business.avsync.a.g + 1);
                                                        com.yunke.live.business.avsync.a.g = v0_3;
                                                        if (v0_3 < 2) {
                                                            return;
                                                        } else {
                                                            Throwable v0_4 = ((int) kotlin.ranges.a.j(v9_0, -4592545720011063296, 4630826316843712512));
                                                            String v8_6 = v1_9.g();
                                                            String v9_2 = kotlin.ranges.a.l((v8_6 + v0_4), 0, 1000);
                                                            v1_9.b(v9_2);
                                                            v1_9.a(v0_4);
                                                            kotlin.Pair v12_0 = kotlin.f.a("k", Integer.valueOf(v9_2));
                                                            kotlin.f.a("k_old", Integer.valueOf(v8_6));
                                                            kotlin.f.a("step", Integer.valueOf(v0_4));
                                                            kotlin.f.a("diff", Integer.valueOf(v7_1));
                                                            kotlin.f.a("anchor", Integer.valueOf(v1_9.f()));
                                                            com.yunke.live.business.avsync.AvSyncLog.a.n("AUTOCAL_CORRECT", new kotlin.Pair[] {v12_0, kotlin.f.a("median", Integer.valueOf(((int) v3_3)))}));
                                                            com.yunke.live.business.avsync.a.g = 0;
                                                            try {
                                                                v2_20.clear();
                                                                com.yunke.live.business.avsync.a.f = 9221120237041090560;
                                                                return;
                                                            } catch (Throwable v0_13) {
                                                                throw v0_13;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    if (v1_9.J()) {
                                                        String v2_1 = ((int) v3_3);
                                                        v1_9.M(v2_1);
                                                        com.yunke.live.business.avsync.AvSyncLog.a.n("AUTOCAL_ANCHOR", new kotlin.Pair[] {kotlin.f.a("anchor", Integer.valueOf(v2_1)), kotlin.f.a("k", Integer.valueOf(v1_9.g()))}));
                                                    }
                                                    this.a(v3_3, "no_anchor");
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                            } else {
                            }
                        }
                        return;
                    } else {
                    }
                }
                return;
            }
        }
        return;
    }
}
