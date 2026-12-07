package com.yunke.tts;
public final class PlaybackController {
    public static final com.yunke.tts.PlaybackController$Companion Companion;
    public j4.p A;
    public j4.p B;
    public j4.a C;
    public j4.l D;
    public final com.yunke.tts.TTSSynthesisScheduler a;
    public final com.yunke.tts.TTSSynthesisScheduler b;
    public final com.yunke.tts.ITTSAudioPlayer c;
    public final com.yunke.tts.ITTSAudioPlayer d;
    public final kotlinx.coroutines.m0 e;
    public final String f;
    public final kotlinx.coroutines.flow.q g;
    public final kotlinx.coroutines.flow.y h;
    public final java.util.concurrent.PriorityBlockingQueue i;
    public com.yunke.tts.InterruptRequest j;
    public long k;
    public final long l;
    public java.util.List m;
    public int n;
    public String o;
    public String p;
    public com.yunke.tts.ITTSClient$TTSConfig q;
    public long r;
    public long s;
    public java.util.List t;
    public int u;
    public kotlinx.coroutines.u1 v;
    public kotlinx.coroutines.u1 w;
    public volatile boolean x;
    public volatile kotlinx.coroutines.l y;
    public volatile kotlinx.coroutines.r0 z;

    static PlaybackController()
    {
        com.yunke.tts.PlaybackController.Companion = new com.yunke.tts.PlaybackController$Companion(0);
        return;
    }

    public PlaybackController(com.yunke.tts.TTSSynthesisScheduler p2, com.yunke.tts.TTSSynthesisScheduler p3, com.yunke.tts.ITTSAudioPlayer p4, com.yunke.tts.ITTSAudioPlayer p5, kotlinx.coroutines.m0 p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "synthesisScheduler");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "interruptSynthesizer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "scriptPlayer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "interruptPlayer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "scope");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "audioFormat");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        java.util.List v2_2 = kotlinx.coroutines.flow.z.a(com.yunke.tts.c$c.a);
        this.g = v2_2;
        this.h = kotlinx.coroutines.flow.e.b(v2_2);
        this.i = new java.util.concurrent.PriorityBlockingQueue(11, new com.yunke.tts.b(com.yunke.tts.PlaybackController$pendingInterrupts$1.INSTANCE));
        this.l = 5000;
        this.m = kotlin.collections.o.j();
        this.o = "";
        this.p = "";
        this.r = 300;
        this.s = 800;
        this.t = kotlin.collections.o.j();
        return;
    }

    public static final int L(j4.p p1, Object p2, Object p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        return ((Number) p1.invoke(p2, p3)).intValue();
    }

    public static synthetic int a(j4.p p0, Object p1, Object p2)
    {
        return com.yunke.tts.PlaybackController.L(p0, p1, p2);
    }

    public static final synthetic Object b(com.yunke.tts.PlaybackController p0, kotlin.coroutines.c p1)
    {
        return p0.z(p1);
    }

    public static final synthetic Object c(com.yunke.tts.PlaybackController p0, com.yunke.tts.InterruptRequest p1, kotlin.coroutines.c p2)
    {
        return p0.A(p1, p2);
    }

    public static final synthetic Object d(com.yunke.tts.PlaybackController p0, com.yunke.tts.InterruptRequest p1, kotlin.coroutines.c p2)
    {
        return p0.B(p1, p2);
    }

    public static final synthetic String e(com.yunke.tts.PlaybackController p0)
    {
        return p0.f;
    }

    public static final synthetic String f(com.yunke.tts.PlaybackController p0)
    {
        return p0.o;
    }

    public static final synthetic String g(com.yunke.tts.PlaybackController p0)
    {
        return p0.p;
    }

    public static final synthetic com.yunke.tts.ITTSAudioPlayer h(com.yunke.tts.PlaybackController p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.tts.TTSSynthesisScheduler i(com.yunke.tts.PlaybackController p0)
    {
        return p0.b;
    }

    public static final synthetic j4.l j(com.yunke.tts.PlaybackController p0)
    {
        return p0.D;
    }

    public static final synthetic java.util.concurrent.PriorityBlockingQueue k(com.yunke.tts.PlaybackController p0)
    {
        return p0.i;
    }

    public static final synthetic kotlinx.coroutines.l l(com.yunke.tts.PlaybackController p0)
    {
        return p0.y;
    }

    public static final synthetic kotlinx.coroutines.flow.q m(com.yunke.tts.PlaybackController p0)
    {
        return p0.g;
    }

    public static final synthetic Object n(com.yunke.tts.PlaybackController p0, com.yunke.tts.TextSegmenter$b p1, kotlin.coroutines.c p2)
    {
        return p0.K(p1, p2);
    }

    public static final synthetic Object o(com.yunke.tts.PlaybackController p0, kotlin.coroutines.c p1)
    {
        return p0.N(p1);
    }

    public static final synthetic Object p(com.yunke.tts.PlaybackController p0, int p1, kotlin.coroutines.c p2)
    {
        return p0.O(p1, p2);
    }

    public static final synthetic Object q(com.yunke.tts.PlaybackController p0, kotlin.coroutines.c p1)
    {
        return p0.P(p1);
    }

    public static final synthetic Object r(com.yunke.tts.PlaybackController p0, com.yunke.tts.InterruptRequest p1, kotlin.coroutines.c p2)
    {
        return p0.Q(p1, p2);
    }

    public static final synthetic Object s(com.yunke.tts.PlaybackController p0, com.yunke.tts.TextSegmenter$b p1, kotlin.coroutines.c p2)
    {
        return p0.R(p1, p2);
    }

    public static final synthetic Object t(com.yunke.tts.PlaybackController p0, com.yunke.tts.c$d p1, com.yunke.tts.TTSConfig$InterruptTransitionMode p2, kotlin.coroutines.c p3)
    {
        return p0.W(p1, p2, p3);
    }

    public static final synthetic void u(com.yunke.tts.PlaybackController p0, kotlinx.coroutines.l p1)
    {
        p0.y = p1;
        return;
    }

    public static final synthetic Object v(com.yunke.tts.PlaybackController p0, kotlin.coroutines.c p1)
    {
        return p0.g0(p1);
    }

    public final Object A(com.yunke.tts.InterruptRequest p29, kotlin.coroutines.c p30)
    {
        Throwable v2_2;
        int v1_0 = this;
        if (!(p30 instanceof com.yunke.tts.PlaybackController$executeAfterSentenceInterrupt$1)) {
            v2_2 = new com.yunke.tts.PlaybackController$executeAfterSentenceInterrupt$1(this, p30);
        } else {
            v2_2 = ((com.yunke.tts.PlaybackController$executeAfterSentenceInterrupt$1) p30);
            Throwable v3_27 = ((com.yunke.tts.PlaybackController$executeAfterSentenceInterrupt$1) p30).label;
            if ((v3_27 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.PlaybackController$executeAfterSentenceInterrupt$1) p30).label = (v3_27 - -2147483648);
            }
        }
        kotlin.l v0_1 = v2_2;
        try {
            int v13_2;
            int v17;
            int v6_16;
            kotlin.l v0_11;
            Throwable v2_5;
            kotlin.l v0_12;
            int v14_0;
            int v5_4;
            Throwable v2_24;
            int v1_4;
            Throwable v3_4;
            int v5_5;
            com.yunke.tts.c$f v16_1;
            int v7_2;
            int v6_1;
            Throwable v3_5;
            String v4_8;
            com.yunke.tts.c$f v16_2;
            int v9_2;
            int v14_3;
            Throwable v3_6;
            int v1_7;
            int v19_0;
            int v7_4;
            int v6_3;
            String v4_10;
            int v19_1;
            String v4_0;
            int v7_6;
            Throwable v3_9;
            Throwable v3_10;
            int v11_2;
            int v5_11;
            int v1_11;
            Exception v8_13;
            int v6_7;
            kotlin.l v0_2;
            Throwable v3_11;
            int v7_9;
            int v9_8;
            int v6_8;
            int v12_0;
            int v7_10;
            int v6_9;
            int v12_1;
            String v20_2;
            int v9_10;
            int v6_10;
            Throwable v3_14;
            Throwable v2_0;
            int v7_12;
            int v10_0;
            int v6_30;
            int v12_4;
            Exception v8_1;
            int v26_2;
            int v10_1;
            String v4_1;
            int v13_0;
            Throwable v2_3;
            String v4_2;
            int v7_15;
            Throwable v3_0;
            int v5_1;
            int v1_1;
            Throwable v2_4 = v0_1.result;
            int v11_0 = kotlin.coroutines.intrinsics.a.e();
            switch (v0_1.label) {
                case 0:
                    String v4_3;
                    kotlin.e.b(v2_4);
                    Throwable v2_8 = ((com.yunke.tts.c) this.g.getValue());
                    v9_8 = p29.f();
                    Throwable v3_12 = (v2_8 instanceof com.yunke.tts.c$f);
                    if (v3_12 == null) {
                        v4_3 = "";
                    } else {
                        v4_3 = ((com.yunke.tts.c$f) v2_8).a();
                    }
                    Throwable v2_9;
                    if (v3_12 == null) {
                        v2_9 = this.n;
                    } else {
                        v2_9 = ((com.yunke.tts.c$f) v2_8).b();
                    }
                    this.j = p29;
                    if (this.k == 0) {
                        this.k = System.currentTimeMillis();
                    }
                    try {
                        Throwable v3_1 = v4_3;
                        v4_2 = v2_9;
                        try {
                            this.g.setValue(new com.yunke.tts.c$d(v3_1, v4_2, 0, 0, p29));
                            int v5_10 = com.yunke.tts.TTSConfig.a.d(p29.e());
                        } catch (kotlin.l v0_0) {
                            v13_0 = this;
                            v1_4 = p29;
                            int v6_32 = new Object[0];
                            timber.log.Timber.a.f(v0_0, "句后插播执行失败", v6_32);
                            int v1_13 = v1_4.c();
                            if (v1_13 != 0) {
                                v1_13.invoke(com.yunke.tts.InterruptResult.Companion.failure(v0_0));
                            }
                            v13_0.g.setValue(new com.yunke.tts.c$f(v3_1, v4_2, 0, 0, v13_0.m.size()));
                            int v15_7 = 0;
                            v13_0.j = v15_7;
                            return kotlin.l.a;
                        }
                        if (v5_10 <= 0) {
                            v7_12 = v3_1;
                            v6_10 = v4_2;
                            v13_2 = p29;
                            v3_6 = 0;
                            v2_5 = 0;
                            v5_4 = 0;
                            v12_4 = v9_8;
                            try {
                                Exception v8_14 = v1_0.I();
                                int v9_11 = v13_2.g();
                                try {
                                    if ((v9_11 == 0) || ((kotlin.text.StringsKt__StringsKt.W(v9_11.b())) || (v8_14 == null))) {
                                        v8_1 = v0_1;
                                        Throwable v28_1 = v1_0;
                                        v17 = 0;
                                        v1_0 = 0;
                                        v0_2 = v2_5;
                                        v3_14 = v12_4;
                                        v4_2 = v6_10;
                                        v2_3 = v28_1;
                                        v12_1 = v5_4;
                                        v5_11 = v7_12;
                                        v14_3 = v3_6;
                                        if (v3_14 != null) {
                                            try {
                                                v6_1 = v3_14.a();
                                            } catch (kotlin.l v0_0) {
                                                v3_1 = v5_11;
                                                v1_4 = v13_2;
                                                v13_0 = v2_3;
                                            }
                                            if (v6_1 != 0) {
                                                v1_1 = v0_2;
                                                v10_0 = v4_2;
                                                v7_15 = v5_11;
                                                v4_0 = v14_3;
                                                try {
                                                    kotlin.l v0_8 = v2_3.d;
                                                    int v9_20 = v6_1.a();
                                                    int v14_5 = v2_3.f;
                                                    v8_1.L$0 = v2_3;
                                                    v8_1.L$1 = v13_2;
                                                    v8_1.L$2 = v3_14;
                                                    v8_1.L$3 = v7_15;
                                                    v8_1.L$4 = v6_1;
                                                    v8_1.I$0 = v10_0;
                                                    v8_1.J$0 = v4_0;
                                                    v8_1.I$1 = v12_1;
                                                    v8_1.I$2 = v1_1;
                                                    v8_1.label = 6;
                                                } catch (kotlin.l v0_0) {
                                                    v3_1 = v7_15;
                                                    v4_2 = v10_0;
                                                }
                                                if (v0_8.c(v9_20, v14_5, v8_1) != v11_0) {
                                                    v9_2 = v13_2;
                                                    v13_0 = v2_3;
                                                    v2_0 = v7_15;
                                                    v7_2 = v3_14;
                                                    v3_0 = v12_1;
                                                    try {
                                                        v4_10 = (v4_0 + v6_1.b());
                                                        kotlin.l v0_10 = v13_0.J();
                                                        int v6_19 = v9_2.j();
                                                    } catch (kotlin.l v0_0) {
                                                        v3_1 = v2_0;
                                                        v1_4 = v9_2;
                                                        v4_2 = v10_0;
                                                    }
                                                    if ((v6_19 == 0) || ((kotlin.text.StringsKt__StringsKt.W(v6_19.b())) || (v0_10 == null))) {
                                                        v12_0 = 1;
                                                        v0_12 = v1_1;
                                                        v1_4 = v9_2;
                                                        v26_2 = v4_10;
                                                        v5_5 = 1;
                                                        v6_9 = v3_0;
                                                        String v4_15 = v2_0;
                                                        Throwable v2_23 = v26_2;
                                                        try {
                                                            int v14_10 = com.yunke.tts.TTSConfig.a.c(v1_4.d());
                                                        } catch (kotlin.l v0_0) {
                                                            v3_1 = v4_15;
                                                        }
                                                        if (v14_10 <= v17) {
                                                            v2_24 = v6_9;
                                                            v6_30 = v2_23;
                                                            v20_2 = v4_15;
                                                            int v21 = v10_0;
                                                            v13_0.g.setValue(new com.yunke.tts.c$f(v20_2, v21, 0, 0, v13_0.m.size()));
                                                            Exception v8_21 = v1_4.c();
                                                            if (v8_21 != null) {
                                                                Throwable v3_32;
                                                                if (v2_24 == null) {
                                                                    v3_32 = 0;
                                                                } else {
                                                                    v3_32 = v12_0;
                                                                }
                                                                String v4_19;
                                                                if (v5_5 == 0) {
                                                                    v4_19 = 0;
                                                                } else {
                                                                    v4_19 = v12_0;
                                                                }
                                                                int v5_19;
                                                                if (v0_12 == null) {
                                                                    v5_19 = 0;
                                                                } else {
                                                                    v5_19 = v12_0;
                                                                }
                                                                v8_21.invoke(com.yunke.tts.InterruptResult.Companion.success(v3_32, v4_19, v5_19, v6_30));
                                                            }
                                                            if (v13_0.J()) {
                                                                v13_0.k = v17;
                                                            }
                                                            v15_7 = 0;
                                                        } else {
                                                            v8_1.L$0 = v13_0;
                                                            v8_1.L$1 = v1_4;
                                                            v8_1.L$2 = v4_15;
                                                            v8_1.L$3 = 0;
                                                            v8_1.L$4 = 0;
                                                            v8_1.I$0 = v10_0;
                                                            v8_1.J$0 = v2_23;
                                                            v8_1.I$1 = v6_9;
                                                            v8_1.I$2 = v5_5;
                                                            v8_1.I$3 = v0_12;
                                                            v8_1.J$1 = v14_10;
                                                            v8_1.label = 10;
                                                            if (kotlinx.coroutines.DelayKt.b(v14_10, v8_1) != v11_0) {
                                                                v9_10 = v1_4;
                                                                v7_10 = v2_23;
                                                                v11_2 = v4_15;
                                                                v16_1 = v13_0;
                                                                v3_10 = v14_10;
                                                                v1_7 = v0_12;
                                                                v2_24 = v6_9;
                                                                v6_30 = (v7_10 + v3_10);
                                                                v0_12 = v1_7;
                                                                v1_4 = v9_10;
                                                                v20_2 = v11_2;
                                                                v13_0 = v16_1;
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                        kotlin.l v0_13 = v9_2.j();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_13);
                                                        if (v0_13.a() <= v17) {
                                                            v12_0 = 1;
                                                            v0_11 = 1;
                                                            int v14_8 = v4_10;
                                                            v1_4 = v9_2;
                                                            String v4_11 = v2_0;
                                                            Throwable v2_21 = v3_0;
                                                            Throwable v3_26 = v10_0;
                                                            if (v7_2 != 0) {
                                                                try {
                                                                    int v5_16 = v7_2.c();
                                                                } catch (kotlin.l v0_0) {
                                                                    v4_2 = v3_26;
                                                                    v3_1 = v4_11;
                                                                }
                                                                if (v5_16 != 0) {
                                                                    v10_0 = v3_26;
                                                                    v6_16 = v5_16;
                                                                    v3_0 = v2_21;
                                                                    v2_0 = v4_11;
                                                                    v4_8 = v14_8;
                                                                    try {
                                                                        int v7_21 = v13_0.d;
                                                                        int v9_23 = v6_16.a();
                                                                        int v14_9 = v13_0.f;
                                                                        v8_1.L$0 = v13_0;
                                                                        v8_1.L$1 = v1_4;
                                                                        v8_1.L$2 = v2_0;
                                                                        v8_1.L$3 = v6_16;
                                                                        v8_1.L$4 = 0;
                                                                        v8_1.I$0 = v10_0;
                                                                        v8_1.J$0 = v4_8;
                                                                        v8_1.I$1 = v3_0;
                                                                        v8_1.I$2 = v0_11;
                                                                        v8_1.label = 9;
                                                                    } catch (kotlin.l v0_0) {
                                                                        v3_1 = v2_0;
                                                                    }
                                                                    if (v7_21.c(v9_23, v14_9, v8_1) != v11_0) {
                                                                        v26_2 = (v4_8 + v6_16.b());
                                                                        v5_5 = v0_11;
                                                                        v0_12 = v12_0;
                                                                    } else {
                                                                    }
                                                                }
                                                            }
                                                            try {
                                                                int v5_17 = v13_0.b;
                                                                int v6_25 = v1_4.j().b();
                                                                int v7_19 = v5_17;
                                                                int v5_18 = v1_4.i();
                                                                int v9_21 = v6_25;
                                                                int v6_26 = v13_0.p;
                                                                v8_1.L$0 = v13_0;
                                                                v8_1.L$1 = v1_4;
                                                                v8_1.L$2 = v4_11;
                                                                v8_1.L$3 = 0;
                                                                v8_1.L$4 = 0;
                                                                v8_1.I$0 = v3_26;
                                                                v8_1.J$0 = v14_8;
                                                                v8_1.I$1 = v2_21;
                                                                v8_1.I$2 = v0_11;
                                                                v8_1.label = 8;
                                                                Throwable v3_28 = v7_19;
                                                                v16_2 = v4_11;
                                                                String v4_12 = v9_21;
                                                                int v19_5 = v3_26;
                                                                try {
                                                                    Throwable v3_29 = com.yunke.tts.TTSSynthesisScheduler.t(v3_28, v4_12, v5_18, v6_26, 0, v8_1, 8, 0);
                                                                } catch (kotlin.l v0_0) {
                                                                    v3_1 = v16_2;
                                                                    v4_2 = v19_5;
                                                                }
                                                                if (v3_29 != v11_0) {
                                                                    v3_0 = v2_21;
                                                                    v2_4 = v3_29;
                                                                    v4_8 = v14_8;
                                                                    v10_0 = v19_5;
                                                                    try {
                                                                        v6_16 = ((com.yunke.tts.TTSSynthesisScheduler$c) v2_4);
                                                                        v2_0 = v16_2;
                                                                    } catch (kotlin.l v0_0) {
                                                                        v4_2 = v10_0;
                                                                        v3_1 = v16_2;
                                                                    }
                                                                } else {
                                                                }
                                                            } catch (kotlin.l v0_0) {
                                                                v19_5 = v3_28;
                                                                v16_2 = v4_12;
                                                            }
                                                        } else {
                                                            kotlin.l v0_17 = v9_2.j().a();
                                                            v8_1.L$0 = v13_0;
                                                            v8_1.L$1 = v9_2;
                                                            v8_1.L$2 = v7_2;
                                                            v8_1.L$3 = v2_0;
                                                            v8_1.L$4 = 0;
                                                            v8_1.I$0 = v10_0;
                                                            v8_1.J$0 = v4_10;
                                                            v8_1.I$1 = v3_0;
                                                            v12_0 = 1;
                                                            v8_1.I$2 = 1;
                                                            v8_1.label = 7;
                                                            if (kotlinx.coroutines.DelayKt.b(v0_17, v8_1) != v11_0) {
                                                                v1_11 = 1;
                                                                v4_10 += v9_2.j().a();
                                                                v0_11 = v1_11;
                                                            } else {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                }
                                            }
                                        }
                                        try {
                                            int v6_17 = v2_3.b;
                                            int v7_16 = v13_2.k();
                                            int v9_17 = v13_2.i();
                                            int v10_5 = v6_17;
                                            int v6_18 = v2_3.p;
                                            v8_1.L$0 = v2_3;
                                            v8_1.L$1 = v13_2;
                                            v8_1.L$2 = v3_14;
                                            v8_1.L$3 = v5_11;
                                            v8_1.L$4 = v1_0;
                                            v8_1.I$0 = v4_2;
                                            v8_1.J$0 = v14_3;
                                            v8_1.I$1 = v12_1;
                                            v8_1.I$2 = v0_2;
                                            v8_1.label = 5;
                                            int v1_10 = v4_2;
                                            v4_2 = v7_16;
                                            v19_0 = v5_11;
                                            int v5_15 = v9_17;
                                            String v20_0 = v3_14;
                                            try {
                                                v3_4 = com.yunke.tts.TTSSynthesisScheduler.t(v10_5, v4_2, v5_15, v6_18, 0, v8_1, 8, 0);
                                            } catch (kotlin.l v0_0) {
                                                v4_2 = v1_10;
                                                v1_4 = v13_2;
                                                v3_1 = v19_0;
                                            }
                                            if (v3_4 != v11_0) {
                                                v10_0 = v1_10;
                                                v4_0 = v14_3;
                                                v7_4 = v20_0;
                                                v1_1 = v0_2;
                                                try {
                                                    v6_1 = ((com.yunke.tts.TTSSynthesisScheduler$c) v3_4);
                                                    v3_14 = v7_4;
                                                    v7_15 = v19_0;
                                                } catch (kotlin.l v0_0) {
                                                    v4_2 = v10_0;
                                                }
                                            } else {
                                            }
                                        } catch (kotlin.l v0_0) {
                                            v19_0 = v5_15;
                                        }
                                    } else {
                                        if (v12_4 != 0) {
                                            try {
                                                v5_1 = v12_4.b();
                                            } catch (kotlin.l v0_0) {
                                                v13_0 = v1_0;
                                                v1_4 = v13_2;
                                                v4_2 = v6_10;
                                                v3_1 = v7_12;
                                            }
                                            if (v5_1 != 0) {
                                                v8_1 = v0_1;
                                                v0_2 = v2_5;
                                                v10_0 = v6_10;
                                                v17 = 0;
                                                v2_3 = v1_0;
                                                v14_0 = v7_12;
                                                v1_0 = 0;
                                                int v6_12 = v2_3.d;
                                                int v7_13 = v5_1.a();
                                                int v9_16 = v2_3.f;
                                                v8_1.L$0 = v2_3;
                                                v8_1.L$1 = v13_2;
                                                v8_1.L$2 = v12_4;
                                                v8_1.L$3 = v14_0;
                                                v8_1.L$4 = v5_1;
                                                v8_1.I$0 = v10_0;
                                                v8_1.J$0 = v3_6;
                                                v8_1.I$1 = v0_2;
                                                v8_1.label = 3;
                                                if (v6_12.c(v7_13, v9_16, v8_1) != v11_0) {
                                                    v7_6 = v12_4;
                                                    v4_1 = (v3_6 + v5_1.b());
                                                    Throwable v3_18 = v13_2.g();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_18);
                                                    if (v3_18.a() <= v17) {
                                                        v5_11 = v14_0;
                                                        v14_3 = v4_1;
                                                        v3_14 = v7_6;
                                                        v4_2 = v10_0;
                                                        v12_1 = 1;
                                                    } else {
                                                        String v30_1 = v11_0;
                                                        int v11_3 = v13_2.g().a();
                                                        v8_1.L$0 = v2_3;
                                                        v8_1.L$1 = v13_2;
                                                        v8_1.L$2 = v7_6;
                                                        v8_1.L$3 = v14_0;
                                                        v8_1.L$4 = v1_0;
                                                        v8_1.I$0 = v10_0;
                                                        v8_1.J$0 = v4_1;
                                                        v8_1.I$1 = 1;
                                                        v8_1.I$2 = v0_2;
                                                        v8_1.label = 4;
                                                        v11_0 = v30_1;
                                                        if (kotlinx.coroutines.DelayKt.b(v11_3, v8_1) != v11_0) {
                                                            v3_5 = 1;
                                                            v5_11 = v14_0;
                                                            v14_3 = (v4_1 + v13_2.g().a());
                                                            v12_1 = v3_5;
                                                            v3_14 = v7_6;
                                                            v4_2 = v10_0;
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            }
                                        }
                                        int v5_12 = v1_0.b;
                                        Exception v8_15 = v13_2.g();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_15);
                                        Exception v8_16 = v8_15.b();
                                        int v9_14 = v5_12;
                                        int v5_13 = v13_2.i();
                                        int v10_3 = v1_0.p;
                                        v0_1.L$0 = v1_0;
                                        v0_1.L$1 = v13_2;
                                        v0_1.L$2 = v12_4;
                                        v0_1.L$3 = v7_12;
                                        v0_1.I$0 = v6_10;
                                        v0_1.J$0 = v3_6;
                                        v0_1.I$1 = v2_5;
                                        v17 = 0;
                                        v0_1.label = 2;
                                        v14_0 = v7_12;
                                        v7_12 = 0;
                                        v19_1 = v3_6;
                                        String v4_6 = v6_10;
                                        v6_10 = v10_3;
                                        this = v1_0;
                                        int v15_0 = v4_6;
                                        v1_0 = 0;
                                        v8_1 = v0_1;
                                        try {
                                            kotlin.l v0_7 = com.yunke.tts.TTSSynthesisScheduler.t(v9_14, v8_16, v5_13, v6_10, 0, v8_1, 8, 0);
                                        } catch (kotlin.l v0_0) {
                                            v1_4 = v13_2;
                                            v3_1 = v14_0;
                                            v4_2 = v15_0;
                                            v13_0 = this;
                                        } catch (kotlin.l v0_3) {
                                        }
                                        if (v0_7 != v11_0) {
                                            v3_9 = v0_7;
                                            v0_2 = v2_5;
                                            v6_7 = v12_4;
                                            v10_0 = v15_0;
                                            v2_3 = this;
                                            v5_1 = ((com.yunke.tts.TTSSynthesisScheduler$c) v3_9);
                                            v12_4 = v6_7;
                                            v3_6 = v19_1;
                                        } else {
                                        }
                                    }
                                } catch (kotlin.l v0_4) {
                                    this = v1_0;
                                    v13_0 = this;
                                    throw v0_4;
                                } catch (kotlin.l v0_0) {
                                    this = v1_0;
                                    v15_0 = v6_10;
                                    v14_0 = v7_12;
                                } catch (kotlin.l v0_3) {
                                    this = v1_0;
                                    v1_0 = 0;
                                }
                                v13_0 = this;
                                int v15_2 = v1_0;
                                v13_0.j = v15_2;
                                throw v0_3;
                            } catch (kotlin.l v0_4) {
                                this = v1_0;
                            } catch (kotlin.l v0_0) {
                                this = v1_0;
                                v15_0 = v6_10;
                                v14_0 = v7_12;
                            } catch (kotlin.l v0_3) {
                                this = v1_0;
                                v13_0 = this;
                                v15_2 = 0;
                            }
                        } else {
                            try {
                                v0_1.L$0 = this;
                                v0_1.L$1 = p29;
                                v0_1.L$2 = v9_8;
                                v0_1.L$3 = v3_1;
                                v0_1.I$0 = v4_2;
                                v0_1.J$0 = 0;
                                v0_1.I$1 = 0;
                                v0_1.I$2 = 0;
                                v0_1.J$1 = v5_10;
                                v0_1.label = 1;
                            } catch (kotlin.l v0_0) {
                                v13_0 = this;
                            }
                            if (kotlinx.coroutines.DelayKt.b(v5_10, v0_1) != v11_0) {
                                v10_1 = v4_2;
                                v13_2 = p29;
                                v2_5 = 0;
                                v8_13 = v3_1;
                                v3_11 = v5_10;
                                v6_8 = 0;
                                v5_4 = 0;
                                v3_6 = (v6_8 + v3_11);
                                v7_12 = v8_13;
                                v6_10 = v10_1;
                            } else {
                            }
                        }
                    } catch (kotlin.l v0_0) {
                        v3_1 = v4_2;
                        v4_2 = v2_9;
                    } catch (kotlin.l v0_3) {
                    }
                case 1:
                    v3_11 = v0_1.J$1;
                    int v1_6 = v0_1.I$2;
                    v5_4 = v0_1.I$1;
                    v6_8 = v0_1.J$0;
                    v10_1 = v0_1.I$0;
                    v8_13 = ((String) v0_1.L$3);
                    v9_8 = ((com.yunke.tts.d) v0_1.L$2);
                    v13_2 = ((com.yunke.tts.InterruptRequest) v0_1.L$1);
                    int v12_3 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                    try {
                        kotlin.e.b(v2_4);
                        v2_5 = v1_6;
                        v1_0 = v12_3;
                    } catch (kotlin.l v0_4) {
                        v13_0 = v12_3;
                    } catch (kotlin.l v0_0) {
                        v3_1 = v8_13;
                        v4_2 = v10_1;
                        v1_4 = v13_2;
                        v13_0 = v12_3;
                    } catch (kotlin.l v0_3) {
                        v13_0 = v12_3;
                    }
                    break;
                case 2:
                    int v1_5 = v0_1.I$1;
                    Throwable v3_8 = v0_1.J$0;
                    v10_0 = v0_1.I$0;
                    int v5_3 = ((String) v0_1.L$3);
                    v6_7 = ((com.yunke.tts.d) v0_1.L$2);
                    v7_9 = ((com.yunke.tts.InterruptRequest) v0_1.L$1);
                    Exception v8_11 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                    try {
                        kotlin.e.b(v2_4);
                        v19_1 = v3_8;
                        v13_2 = v7_9;
                        v17 = 0;
                        v3_9 = v2_4;
                        v14_0 = v5_3;
                        v2_3 = v8_11;
                        v8_1 = v0_1;
                        v0_2 = v1_5;
                        v1_0 = 0;
                    } catch (kotlin.l v0_0) {
                        v3_1 = v5_3;
                        v1_4 = v7_9;
                        v13_0 = v8_1;
                    }
                    break;
                case 3:
                    int v1_3 = v0_1.I$1;
                    v3_6 = v0_1.J$0;
                    v10_0 = v0_1.I$0;
                    v5_1 = ((com.yunke.tts.TTSSynthesisScheduler$c) v0_1.L$4);
                    v6_3 = ((String) v0_1.L$3);
                    v7_6 = ((com.yunke.tts.d) v0_1.L$2);
                    Exception v8_9 = ((com.yunke.tts.InterruptRequest) v0_1.L$1);
                    v9_2 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                    kotlin.e.b(v2_4);
                    v13_2 = v8_9;
                    v2_3 = v9_2;
                    v17 = 0;
                    v8_1 = v0_1;
                    v0_2 = v1_3;
                    v14_0 = v6_3;
                    v1_0 = 0;
                    break;
                case 4:
                    int v1_2 = v0_1.I$2;
                    v3_5 = v0_1.I$1;
                    v4_1 = v0_1.J$0;
                    v10_0 = v0_1.I$0;
                    v6_3 = ((String) v0_1.L$3);
                    v7_6 = ((com.yunke.tts.d) v0_1.L$2);
                    Exception v8_7 = ((com.yunke.tts.InterruptRequest) v0_1.L$1);
                    v9_2 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                    kotlin.e.b(v2_4);
                    v13_2 = v8_7;
                    v2_3 = v9_2;
                    v17 = 0;
                    v8_1 = v0_1;
                    v0_2 = v1_2;
                    v14_0 = v6_3;
                    v1_0 = 0;
                    break;
                case 5:
                    v1_1 = v0_1.I$2;
                    Throwable v3_3 = v0_1.I$1;
                    v4_0 = v0_1.J$0;
                    v10_0 = v0_1.I$0;
                    v6_3 = ((String) v0_1.L$3);
                    v7_4 = ((com.yunke.tts.d) v0_1.L$2);
                    Exception v8_5 = ((com.yunke.tts.InterruptRequest) v0_1.L$1);
                    v9_2 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                    kotlin.e.b(v2_4);
                    v12_1 = v3_3;
                    v19_0 = v6_3;
                    v13_2 = v8_5;
                    v17 = 0;
                    v8_1 = v0_1;
                    v3_4 = v2_4;
                    v2_3 = v9_2;
                    break;
                case 6:
                    v1_1 = v0_1.I$2;
                    v3_0 = v0_1.I$1;
                    v4_0 = v0_1.J$0;
                    v10_0 = v0_1.I$0;
                    v6_1 = ((com.yunke.tts.TTSSynthesisScheduler$c) v0_1.L$4);
                    int v7_1 = ((String) v0_1.L$3);
                    Exception v8_3 = ((com.yunke.tts.d) v0_1.L$2);
                    v9_2 = ((com.yunke.tts.InterruptRequest) v0_1.L$1);
                    v13_0 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                    try {
                        kotlin.e.b(v2_4);
                        v2_0 = v7_1;
                        v7_2 = v8_3;
                        v17 = 0;
                        v8_1 = v0_1;
                    } catch (kotlin.l v0_0) {
                        v3_1 = v7_2;
                    }
                    break;
                case 7:
                    v1_11 = v0_1.I$2;
                    v3_0 = v0_1.I$1;
                    v4_10 = v0_1.J$0;
                    v10_0 = v0_1.I$0;
                    v6_3 = ((String) v0_1.L$3);
                    v7_2 = ((com.yunke.tts.d) v0_1.L$2);
                    Exception v8_24 = ((com.yunke.tts.InterruptRequest) v0_1.L$1);
                    int v9_1 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                    kotlin.e.b(v2_4);
                    v2_0 = v6_3;
                    v13_0 = v9_1;
                    v17 = 0;
                    v12_0 = 1;
                    v9_2 = v8_24;
                    v8_1 = v0_1;
                    break;
                case 8:
                    int v1_12 = v0_1.I$2;
                    v3_0 = v0_1.I$1;
                    v4_8 = v0_1.J$0;
                    v10_0 = v0_1.I$0;
                    int v6_28 = ((String) v0_1.L$2);
                    v7_9 = ((com.yunke.tts.InterruptRequest) v0_1.L$1);
                    Exception v8_20 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                    try {
                        kotlin.e.b(v2_4);
                        v16_2 = v6_28;
                        v13_0 = v8_20;
                        v17 = 0;
                        v12_0 = 1;
                        v8_1 = v0_1;
                        v0_11 = v1_12;
                        v1_4 = v7_9;
                    } catch (kotlin.l v0_0) {
                        v3_1 = v6_28;
                    }
                    break;
                case 9:
                    int v1_8 = v0_1.I$2;
                    v3_0 = v0_1.I$1;
                    v4_8 = v0_1.J$0;
                    v10_0 = v0_1.I$0;
                    v6_16 = ((com.yunke.tts.TTSSynthesisScheduler$c) v0_1.L$3);
                    int v7_17 = ((String) v0_1.L$2);
                    Exception v8_18 = ((com.yunke.tts.InterruptRequest) v0_1.L$1);
                    v9_2 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                    try {
                        kotlin.e.b(v2_4);
                        v8_1 = v0_1;
                        v0_11 = v1_8;
                        v1_4 = v8_18;
                        v2_0 = v7_17;
                        v13_0 = v9_2;
                        v17 = 0;
                        v12_0 = 1;
                    } catch (kotlin.l v0_0) {
                        v3_1 = v7_17;
                        v1_4 = v8_1;
                        v13_0 = v9_2;
                    }
                    break;
                case 10:
                    v3_10 = v0_1.J$1;
                    v1_7 = v0_1.I$3;
                    v5_5 = v0_1.I$2;
                    v6_9 = v0_1.I$1;
                    v7_10 = v0_1.J$0;
                    v10_0 = v0_1.I$0;
                    v11_2 = ((String) v0_1.L$2);
                    v9_10 = ((com.yunke.tts.InterruptRequest) v0_1.L$1);
                    v16_1 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                    try {
                        kotlin.e.b(v2_4);
                        v17 = 0;
                        v12_0 = 1;
                    } catch (kotlin.l v0_4) {
                        v13_0 = v16_1;
                    } catch (kotlin.l v0_0) {
                        v1_4 = v9_10;
                        v4_2 = v10_0;
                        v3_1 = v11_2;
                        v13_0 = v16_1;
                    } catch (kotlin.l v0_3) {
                        v13_0 = v16_1;
                    }
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (kotlin.l v0_4) {
            v13_0 = v8_1;
        } catch (kotlin.l v0_3) {
            v13_0 = v8_1;
        } catch (kotlin.l v0_4) {
            v13_0 = v9_2;
        } catch (kotlin.l v0_0) {
            v3_1 = v6_3;
        } catch (kotlin.l v0_3) {
            v13_0 = v9_2;
        } catch (kotlin.l v0_4) {
        } catch (kotlin.l v0_3) {
        } catch (kotlin.l v0_4) {
            v13_0 = v2_3;
        } catch (kotlin.l v0_0) {
            v4_2 = v10_0;
            v1_4 = v13_2;
            v3_1 = v14_0;
        } catch (kotlin.l v0_3) {
            v15_2 = v1_0;
            v13_0 = v2_3;
        } catch (kotlin.l v0_3) {
            v13_0 = v2_3;
        } catch (kotlin.l v0_4) {
        } catch (kotlin.l v0_4) {
            v13_0 = v1_0;
        } catch (kotlin.l v0_3) {
            v13_0 = v1_0;
        }
        return v11_0;
    }

    public final Object B(com.yunke.tts.InterruptRequest p31, kotlin.coroutines.c p32)
    {
        int v2_1;
        int v1_0 = this;
        if (!(p32 instanceof com.yunke.tts.PlaybackController$executeInterrupt$1)) {
            v2_1 = new com.yunke.tts.PlaybackController$executeInterrupt$1(this, p32);
        } else {
            v2_1 = ((com.yunke.tts.PlaybackController$executeInterrupt$1) p32);
            Object v3_35 = ((com.yunke.tts.PlaybackController$executeInterrupt$1) p32).label;
            if ((v3_35 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.PlaybackController$executeInterrupt$1) p32).label = (v3_35 - -2147483648);
            }
        }
        kotlin.l v0_4 = v2_1;
        try {
            String v13_2;
            String v4_1;
            Object v3_26;
            int v7_1;
            long v9_1;
            int v6_19;
            Exception v8_1;
            int v6_1;
            String v4_2;
            Exception v5_8;
            Object v3_9;
            Object v3_0;
            Object v3_10;
            long v20_0;
            String v4_4;
            Object v3_29;
            int v6_3;
            Object v3_11;
            Object v3_30;
            long v17_3;
            long v11_2;
            int v10_3;
            int v6_5;
            Object v3_13;
            int v12_0;
            String v4_7;
            String v13_9;
            String v4_8;
            Object v3_33;
            int v12_2;
            int v7_9;
            String v4_10;
            int v6_9;
            int v7_10;
            int v6_10;
            Exception v5_5;
            kotlin.l v0_0;
            int v12_5;
            int v1_6;
            int v6_11;
            Object v3_1;
            Exception v5_0;
            Exception v8_12;
            int v15_0;
            Exception v5_2;
            Object v3_22;
            Object v3_4;
            Object v3_23;
            kotlin.l v0_5;
            Object v3_5;
            Exception v5_4;
            Object v3_6;
            String v13_1;
            String v4_0;
            int v2_2;
            int v2_3 = v0_4.result;
            long v11_0 = kotlin.coroutines.intrinsics.a.e();
            v9_1 = 2;
            v15_0 = 1;
            switch (v0_4.label) {
                case 0:
                    kotlin.e.b(v2_3);
                    int v10_5 = ((com.yunke.tts.c) this.g.getValue());
                    if ((v10_5 instanceof com.yunke.tts.c$f)) {
                        int v12_3 = com.yunke.tts.TTSConfig.a;
                        long v17_0 = v12_3.j();
                        int v2_7 = p31.f();
                        this.j = p31;
                        if (this.k == 0) {
                            this.k = System.currentTimeMillis();
                        }
                        try {
                            Exception v5_9 = this.c.getCurrentPosition();
                            int v7_11 = this.D(v5_9);
                            this.e0();
                            v20_0 = 0;
                            v13_2 = v2_7;
                            this.g.setValue(new com.yunke.tts.c$d(((com.yunke.tts.c$f) v10_5).a(), ((com.yunke.tts.c$f) v10_5).b(), v5_9, v7_11, p31));
                            int v2_12 = com.yunke.tts.PlaybackController$a.a[v17_0.ordinal()];
                        } catch (kotlin.l v0_2) {
                            v15_0 = 0;
                            v2_2 = p31;
                            v9_1 = v10_5;
                            Exception v5_23 = new Object[0];
                            timber.log.Timber.a.f(v0_2, "插播执行失败", v5_23);
                            v1_0.g.setValue(new com.yunke.tts.c$f(((com.yunke.tts.c$f) v9_1).a(), ((com.yunke.tts.c$f) v9_1).b(), 0, 0, v1_0.m.size()));
                            int v2_21 = v2_2.c();
                            if (v2_21 == 0) {
                                v1_0.j = v15_0;
                                return kotlin.l.a;
                            } else {
                                v2_21.invoke(com.yunke.tts.InterruptResult.Companion.failure(v0_2));
                            }
                        }
                        if (v2_12 == 1) {
                            int v2_13 = this.c;
                            Object v3_21 = v12_3.g();
                            v0_4.L$0 = this;
                            v0_4.L$1 = p31;
                            v0_4.L$2 = v10_5;
                            v0_4.L$3 = v13_2;
                            v0_4.label = 1;
                            v2_2 = v2_13.a(v3_21, v0_4);
                            if (v2_2 != v11_0) {
                                v4_4 = p31;
                                v3_13 = v10_5;
                                try {
                                    v1_0.c.stop();
                                } catch (kotlin.l v0_2) {
                                    v15_0 = 0;
                                    v9_1 = v3_13;
                                    v2_2 = v4_4;
                                }
                                v8_12 = v13_2;
                                Exception v5_11 = com.yunke.tts.TTSConfig.a.d(v4_4.e());
                                if (v5_11 <= v20_0) {
                                    v2_2 = v4_4;
                                    v5_5 = 0;
                                    v12_0 = 0;
                                    v13_1 = 0;
                                    v4_7 = v3_13;
                                    v3_22 = v8_12;
                                    try {
                                        int v6_13 = v1_0.I();
                                        int v7_12 = v2_2.g();
                                    } catch (kotlin.l v0_2) {
                                        v17_3 = v4_7;
                                        v15_0 = 0;
                                        v9_1 = v17_3;
                                    }
                                    if ((v7_12 == 0) || ((kotlin.text.StringsKt__StringsKt.W(v7_12.b())) || (v6_13 == 0))) {
                                        v8_1 = v0_4;
                                        v15_0 = 0;
                                        v3_23 = v3_22;
                                        v0_5 = v5_5;
                                        v4_8 = v4_7;
                                        if (v3_23 != null) {
                                            try {
                                                Exception v5_14 = v3_23.a();
                                            } catch (kotlin.l v0_2) {
                                                v9_1 = v4_8;
                                            }
                                            if (v5_14 != null) {
                                                v9_1 = v4_8;
                                                v6_1 = v5_14;
                                                v4_1 = v13_1;
                                                int v7_22 = v1_0.d;
                                                int v10_11 = v6_1.a();
                                                String v13_7 = v1_0.f;
                                                v8_1.L$0 = v1_0;
                                                v8_1.L$1 = v2_2;
                                                v8_1.L$2 = v9_1;
                                                v8_1.L$3 = v3_23;
                                                v8_1.L$4 = v6_1;
                                                v8_1.J$0 = v4_1;
                                                v8_1.I$0 = v0_5;
                                                v8_1.I$1 = v12_0;
                                                v8_1.label = 7;
                                                if (v7_22.c(v10_11, v13_7, v8_1) != v11_0) {
                                                    v7_1 = v3_23;
                                                    v3_1 = v0_5;
                                                    String v4_13 = (v4_1 + v6_1.b());
                                                    kotlin.l v0_19 = v1_0.J();
                                                    int v6_22 = v2_2.j();
                                                    if ((v6_22 == 0) || ((kotlin.text.StringsKt__StringsKt.W(v6_22.b())) || (v0_19 == null))) {
                                                        v0_0 = 1;
                                                        v6_11 = v3_1;
                                                        v3_29 = v4_13;
                                                        v5_8 = 1;
                                                        String v13_11 = com.yunke.tts.TTSConfig.a.c(v2_2.d());
                                                        if (v13_11 <= 0) {
                                                            int v7_33 = v3_29;
                                                            v1_0.g.setValue(new com.yunke.tts.c$f(((com.yunke.tts.c$f) v9_1).a(), ((com.yunke.tts.c$f) v9_1).b(), 0, 0, v1_0.m.size()));
                                                            int v10_17 = v2_2.c();
                                                            if (v10_17 != 0) {
                                                                String v4_22;
                                                                if (v6_11 == 0) {
                                                                    v4_22 = 0;
                                                                } else {
                                                                    v4_22 = v0_0;
                                                                }
                                                                Exception v5_21;
                                                                if (v5_8 == null) {
                                                                    v5_21 = 0;
                                                                } else {
                                                                    v5_21 = v0_0;
                                                                }
                                                                int v6_33;
                                                                if (v12_0 == 0) {
                                                                    v6_33 = 0;
                                                                } else {
                                                                    v6_33 = v0_0;
                                                                }
                                                                v10_17.invoke(com.yunke.tts.InterruptResult.Companion.success(v4_22, v5_21, v6_33, v7_33));
                                                            }
                                                            if (!v1_0.J()) {
                                                            } else {
                                                                v1_0.k = 0;
                                                            }
                                                        } else {
                                                            v8_1.L$0 = v1_0;
                                                            v8_1.L$1 = v2_2;
                                                            v8_1.L$2 = v9_1;
                                                            v8_1.L$3 = v15_0;
                                                            v8_1.L$4 = v15_0;
                                                            v8_1.J$0 = v3_29;
                                                            v8_1.I$0 = v6_11;
                                                            v8_1.I$1 = v5_8;
                                                            v8_1.I$2 = v12_0;
                                                            v8_1.J$1 = v13_11;
                                                            v8_1.label = 11;
                                                            if (kotlinx.coroutines.DelayKt.b(v13_11, v8_1) != v11_0) {
                                                                v11_2 = v2_2;
                                                                v7_10 = v3_29;
                                                                v3_11 = v13_11;
                                                                v2_2 = v1_0;
                                                                v1_0 = v12_0;
                                                                v3_29 = (v3_11 + v7_10);
                                                                v12_0 = v1_0;
                                                                v1_0 = v2_2;
                                                                v2_2 = v11_2;
                                                            } else {
                                                                return v11_0;
                                                            }
                                                        }
                                                    } else {
                                                        kotlin.l v0_20 = v2_2.j();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_20);
                                                        if (v0_20.a() <= 0) {
                                                            v0_0 = 1;
                                                            v12_5 = 1;
                                                            v13_9 = v3_1;
                                                            v3_30 = v4_13;
                                                            int v14_2 = v9_1;
                                                            if (v7_1 != 0) {
                                                                Exception v5_18 = v7_1.c();
                                                                if (v5_18 != null) {
                                                                    v6_19 = v5_18;
                                                                    v9_1 = v14_2;
                                                                    v4_10 = v3_30;
                                                                    v3_26 = v13_9;
                                                                    int v7_26 = v1_0.d;
                                                                    int v10_15 = v6_19.a();
                                                                    String v13_10 = v1_0.f;
                                                                    v8_1.L$0 = v1_0;
                                                                    v8_1.L$1 = v2_2;
                                                                    v8_1.L$2 = v9_1;
                                                                    v8_1.L$3 = v6_19;
                                                                    v8_1.L$4 = v15_0;
                                                                    v8_1.J$0 = v4_10;
                                                                    v8_1.I$0 = v3_26;
                                                                    v8_1.I$1 = v12_5;
                                                                    v8_1.label = 10;
                                                                    if (v7_26.c(v10_15, v13_10, v8_1) != v11_0) {
                                                                        v6_11 = v3_26;
                                                                        v3_29 = (v4_10 + v6_19.b());
                                                                        v5_8 = v12_5;
                                                                        v12_0 = v0_0;
                                                                    } else {
                                                                        return v11_0;
                                                                    }
                                                                } else {
                                                                }
                                                            }
                                                            Exception v5_19 = v1_0.b;
                                                            int v6_28 = v2_2.j().b();
                                                            int v7_24 = v5_19;
                                                            Exception v5_20 = v2_2.i();
                                                            long v9_12 = v6_28;
                                                            int v6_29 = v1_0.p;
                                                            v8_1.L$0 = v1_0;
                                                            v8_1.L$1 = v2_2;
                                                            v8_1.L$2 = v14_2;
                                                            v8_1.L$3 = v15_0;
                                                            v8_1.L$4 = v15_0;
                                                            v8_1.J$0 = v3_30;
                                                            v8_1.I$0 = v13_9;
                                                            v8_1.I$1 = v12_5;
                                                            v8_1.label = 9;
                                                            long v17_4 = v3_30;
                                                            v9_1 = 8;
                                                            v3_33 = com.yunke.tts.TTSSynthesisScheduler.t(v7_24, v9_12, v5_20, v6_29, 0, v8_1, 8, 0);
                                                            if (v3_33 != v11_0) {
                                                                v9_1 = v14_2;
                                                                v4_10 = v17_4;
                                                                v6_19 = ((com.yunke.tts.TTSSynthesisScheduler$c) v3_33);
                                                            } else {
                                                                return v11_0;
                                                            }
                                                        } else {
                                                            int v12_7 = v2_2.j().a();
                                                            v8_1.L$0 = v1_0;
                                                            v8_1.L$1 = v2_2;
                                                            v8_1.L$2 = v9_1;
                                                            v8_1.L$3 = v7_1;
                                                            v8_1.L$4 = v15_0;
                                                            v8_1.J$0 = v4_13;
                                                            v8_1.I$0 = v3_1;
                                                            v0_0 = 1;
                                                            v8_1.I$1 = 1;
                                                            v8_1.label = 8;
                                                            if (kotlinx.coroutines.DelayKt.b(v12_7, v8_1) != v11_0) {
                                                                v5_0 = v4_13;
                                                                v4_0 = v3_1;
                                                                v3_0 = 1;
                                                                v12_5 = v3_0;
                                                                v13_9 = v4_0;
                                                                v3_30 = (v5_0 + v2_2.j().a());
                                                            } else {
                                                                return v11_0;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    return v11_0;
                                                }
                                            }
                                        }
                                        try {
                                            Exception v5_15 = v1_0.b;
                                            int v6_20 = v2_2.k();
                                            int v7_19 = v5_15;
                                            Exception v5_16 = v2_2.i();
                                            long v9_11 = v6_20;
                                            int v6_21 = v1_0.p;
                                            v8_1.L$0 = v1_0;
                                            v8_1.L$1 = v2_2;
                                            v8_1.L$2 = v4_8;
                                            v8_1.L$3 = v3_23;
                                            v8_1.L$4 = v15_0;
                                            v8_1.J$0 = v13_1;
                                            v8_1.I$0 = v0_5;
                                            v8_1.I$1 = v12_0;
                                            v8_1.label = 6;
                                            v17_3 = v4_8;
                                            String v4_12 = v9_11;
                                            v9_1 = 8;
                                            int v18_3 = v3_23;
                                        } catch (kotlin.l v0_2) {
                                            v17_3 = v4_12;
                                        }
                                        v3_4 = com.yunke.tts.TTSSynthesisScheduler.t(v7_19, v4_12, v5_16, v6_21, 0, v8_1, 8, 0);
                                        if (v3_4 != v11_0) {
                                            v4_1 = v13_1;
                                            v9_1 = v17_3;
                                            v6_3 = v18_3;
                                            v6_1 = ((com.yunke.tts.TTSSynthesisScheduler$c) v3_4);
                                            v3_23 = v6_3;
                                        } else {
                                            return v11_0;
                                        }
                                    } else {
                                        if (v3_22 != null) {
                                            try {
                                                v5_2 = v3_22.b();
                                            } catch (kotlin.l v0_2) {
                                                v9_1 = v4_7;
                                                v15_0 = 0;
                                            }
                                            if (v5_2 != null) {
                                                v8_1 = v0_4;
                                                v9_1 = v4_7;
                                                v15_0 = 0;
                                                kotlin.l v0_10 = v1_0.d;
                                                String v4_9 = v5_2.a();
                                                int v6_17 = v1_0.f;
                                                v8_1.L$0 = v1_0;
                                                v8_1.L$1 = v2_2;
                                                v8_1.L$2 = v9_1;
                                                v8_1.L$3 = v3_22;
                                                v8_1.L$4 = v5_2;
                                                v8_1.J$0 = v13_1;
                                                v8_1.I$0 = v12_0;
                                                v8_1.label = 4;
                                                if (v0_10.c(v4_9, v6_17, v8_1) != v11_0) {
                                                    v6_5 = v3_22;
                                                    v3_6 = v13_1;
                                                    v4_2 = (v3_6 + v5_2.b());
                                                    kotlin.l v0_12 = v2_2.g();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_12);
                                                    if (v0_12.a() <= 0) {
                                                        v13_1 = v4_2;
                                                        v3_23 = v6_5;
                                                        v4_8 = v9_1;
                                                        v0_5 = 1;
                                                    } else {
                                                        String v13_5 = v2_2.g().a();
                                                        v8_1.L$0 = v1_0;
                                                        v8_1.L$1 = v2_2;
                                                        v8_1.L$2 = v9_1;
                                                        v8_1.L$3 = v6_5;
                                                        v8_1.L$4 = v15_0;
                                                        v8_1.J$0 = v4_2;
                                                        v8_1.I$0 = 1;
                                                        v8_1.I$1 = v12_0;
                                                        v8_1.label = 5;
                                                        if (kotlinx.coroutines.DelayKt.b(v13_5, v8_1) != v11_0) {
                                                            v3_5 = 1;
                                                            v0_5 = v3_5;
                                                            v13_1 = (v4_2 + v2_2.g().a());
                                                            v3_23 = v6_5;
                                                            v4_8 = v9_1;
                                                        } else {
                                                            return v11_0;
                                                        }
                                                    }
                                                } else {
                                                    return v11_0;
                                                }
                                            }
                                        }
                                        Exception v5_12 = v1_0.b;
                                        int v6_14 = v2_2.g();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_14);
                                        int v6_15 = v6_14.b();
                                        int v7_15 = v5_12;
                                        Exception v5_13 = v2_2.i();
                                        Exception v8_13 = v6_15;
                                        int v6_16 = v1_0.p;
                                        v0_4.L$0 = v1_0;
                                        v0_4.L$1 = v2_2;
                                        v0_4.L$2 = v4_7;
                                        v0_4.L$3 = v3_22;
                                        v0_4.J$0 = v13_1;
                                        v0_4.I$0 = v12_0;
                                        v0_4.label = 3;
                                        v9_1 = 8;
                                        v8_1 = v0_4;
                                        kotlin.l v0_9 = v3_22;
                                        v17_3 = v4_7;
                                        v4_7 = v8_13;
                                        v15_0 = 0;
                                        v3_9 = com.yunke.tts.TTSSynthesisScheduler.t(v7_15, v4_7, v5_13, v6_16, 0, v8_1, 8, 0);
                                        if (v3_9 != v11_0) {
                                            v5_4 = v0_9;
                                            v9_1 = v17_3;
                                            v5_2 = ((com.yunke.tts.TTSSynthesisScheduler$c) v3_9);
                                            v3_22 = v5_4;
                                        } else {
                                            return v11_0;
                                        }
                                    }
                                } else {
                                    try {
                                        v0_4.L$0 = v1_0;
                                        v0_4.L$1 = v4_4;
                                        v0_4.L$2 = v3_13;
                                        v0_4.L$3 = v8_12;
                                        v0_4.J$0 = v20_0;
                                        v0_4.I$0 = 0;
                                        v0_4.I$1 = 0;
                                        v0_4.J$1 = v5_11;
                                        v0_4.label = 2;
                                        v2_2 = kotlinx.coroutines.DelayKt.b(v5_11, v0_4);
                                    } catch (kotlin.l v0_2) {
                                        v9_1 = v3_13;
                                        v2_2 = v4_4;
                                    }
                                    if (v2_2 != v11_0) {
                                        v12_2 = v1_0;
                                        v9_1 = v3_13;
                                        v10_3 = v4_4;
                                        v3_10 = v5_11;
                                        v1_6 = 0;
                                        v5_5 = 0;
                                        v6_10 = 0;
                                        v12_0 = v1_6;
                                        v1_0 = v12_2;
                                        v13_1 = (v6_10 + v3_10);
                                        v4_7 = v9_1;
                                        v2_2 = v10_3;
                                    } else {
                                        return v11_0;
                                    }
                                }
                            } else {
                                return v11_0;
                            }
                        } else {
                            if (v2_12 == 2) {
                                try {
                                    this.c.stop();
                                } catch (kotlin.l v0_2) {
                                    v2_2 = p31;
                                    v9_1 = v10_5;
                                }
                            }
                            v4_4 = p31;
                            v3_13 = v10_5;
                        }
                    } else {
                        kotlin.l v0_27 = p31.c();
                        if (v0_27 != null) {
                            v0_27.invoke(com.yunke.tts.InterruptResult.Companion.failure(new IllegalStateException("Not playing")));
                        }
                        return kotlin.l.a;
                    }
                case 1:
                    int v1_8 = ((com.yunke.tts.d) v0_4.L$3);
                    v3_13 = ((com.yunke.tts.c) v0_4.L$2);
                    v4_4 = ((com.yunke.tts.InterruptRequest) v0_4.L$1);
                    Exception v5_7 = ((com.yunke.tts.PlaybackController) v0_4.L$0);
                    try {
                        kotlin.e.b(v2_3);
                        v20_0 = 0;
                        v13_2 = v1_8;
                        v1_0 = v5_7;
                    } catch (kotlin.l v0_3) {
                        v1_0 = v5_7;
                        v15_0 = 0;
                        throw v0_3;
                    } catch (kotlin.l v0_2) {
                        v9_1 = v3_13;
                        v2_2 = v4_4;
                        v1_0 = v5_7;
                    } catch (kotlin.l v0_1) {
                        v1_0 = v5_7;
                        v15_0 = 0;
                    }
                    break;
                case 2:
                    v3_10 = v0_4.J$1;
                    v1_6 = v0_4.I$1;
                    v5_5 = v0_4.I$0;
                    v6_10 = v0_4.J$0;
                    v8_12 = ((com.yunke.tts.d) v0_4.L$3);
                    v9_1 = ((com.yunke.tts.c) v0_4.L$2);
                    v10_3 = ((com.yunke.tts.InterruptRequest) v0_4.L$1);
                    v12_2 = ((com.yunke.tts.PlaybackController) v0_4.L$0);
                    try {
                        kotlin.e.b(v2_3);
                    } catch (kotlin.l v0_3) {
                        v1_0 = v12_2;
                    } catch (kotlin.l v0_2) {
                        v2_2 = v10_3;
                        v1_0 = v12_2;
                    } catch (kotlin.l v0_1) {
                        v1_0 = v12_2;
                    }
                    break;
                case 3:
                    int v1_5 = v0_4.I$0;
                    Object v3_8 = v0_4.J$0;
                    v5_4 = ((com.yunke.tts.d) v0_4.L$3);
                    v9_1 = ((com.yunke.tts.c) v0_4.L$2);
                    v6_9 = ((com.yunke.tts.InterruptRequest) v0_4.L$1);
                    v7_9 = ((com.yunke.tts.PlaybackController) v0_4.L$0);
                    kotlin.e.b(v2_3);
                    v8_1 = v0_4;
                    v12_0 = v1_5;
                    v13_1 = v3_8;
                    v1_0 = v7_9;
                    v15_0 = 0;
                    v3_9 = v2_3;
                    v2_2 = v6_9;
                    break;
                case 4:
                    int v1_4 = v0_4.I$0;
                    v3_6 = v0_4.J$0;
                    v5_2 = ((com.yunke.tts.TTSSynthesisScheduler$c) v0_4.L$4);
                    v6_5 = ((com.yunke.tts.d) v0_4.L$3);
                    v9_1 = ((com.yunke.tts.c) v0_4.L$2);
                    v7_1 = ((com.yunke.tts.InterruptRequest) v0_4.L$1);
                    Exception v8_10 = ((com.yunke.tts.PlaybackController) v0_4.L$0);
                    kotlin.e.b(v2_3);
                    v12_0 = v1_4;
                    v2_2 = v7_1;
                    v1_0 = v8_10;
                    v15_0 = 0;
                    v8_1 = v0_4;
                    break;
                case 5:
                    int v1_3 = v0_4.I$1;
                    v3_5 = v0_4.I$0;
                    v4_2 = v0_4.J$0;
                    v6_5 = ((com.yunke.tts.d) v0_4.L$3);
                    v9_1 = ((com.yunke.tts.c) v0_4.L$2);
                    v7_1 = ((com.yunke.tts.InterruptRequest) v0_4.L$1);
                    Exception v8_8 = ((com.yunke.tts.PlaybackController) v0_4.L$0);
                    kotlin.e.b(v2_3);
                    v12_0 = v1_3;
                    v2_2 = v7_1;
                    v1_0 = v8_8;
                    v15_0 = 0;
                    v8_1 = v0_4;
                    break;
                case 6:
                    int v1_2 = v0_4.I$1;
                    Object v3_3 = v0_4.I$0;
                    v4_1 = v0_4.J$0;
                    v6_3 = ((com.yunke.tts.d) v0_4.L$3);
                    v9_1 = ((com.yunke.tts.c) v0_4.L$2);
                    v7_1 = ((com.yunke.tts.InterruptRequest) v0_4.L$1);
                    Exception v8_6 = ((com.yunke.tts.PlaybackController) v0_4.L$0);
                    kotlin.e.b(v2_3);
                    v12_0 = v1_2;
                    v1_0 = v8_6;
                    v15_0 = 0;
                    v8_1 = v0_4;
                    v0_5 = v3_3;
                    v3_4 = v2_3;
                    v2_2 = v7_1;
                    break;
                case 7:
                    int v1_1 = v0_4.I$1;
                    v3_1 = v0_4.I$0;
                    v4_1 = v0_4.J$0;
                    v6_1 = ((com.yunke.tts.TTSSynthesisScheduler$c) v0_4.L$4);
                    v7_1 = ((com.yunke.tts.d) v0_4.L$3);
                    v9_1 = ((com.yunke.tts.c) v0_4.L$2);
                    Exception v8_4 = ((com.yunke.tts.InterruptRequest) v0_4.L$1);
                    int v10_1 = ((com.yunke.tts.PlaybackController) v0_4.L$0);
                    try {
                        kotlin.e.b(v2_3);
                        v12_0 = v1_1;
                        v2_2 = v8_4;
                        v1_0 = v10_1;
                        v15_0 = 0;
                        v8_1 = v0_4;
                    } catch (kotlin.l v0_3) {
                        v1_0 = v10_1;
                    } catch (kotlin.l v0_2) {
                        v2_2 = v8_1;
                        v1_0 = v10_1;
                    } catch (kotlin.l v0_1) {
                        v1_0 = v10_1;
                    }
                    break;
                case 8:
                    int v1_14 = v0_4.I$1;
                    Object v3_42 = v0_4.I$0;
                    String v4_29 = v0_4.J$0;
                    int v6_35 = ((com.yunke.tts.d) v0_4.L$3);
                    v9_1 = ((com.yunke.tts.c) v0_4.L$2);
                    int v7_36 = ((com.yunke.tts.InterruptRequest) v0_4.L$1);
                    Exception v8_17 = ((com.yunke.tts.PlaybackController) v0_4.L$0);
                    kotlin.e.b(v2_3);
                    v2_2 = v7_36;
                    v7_1 = v6_35;
                    v5_0 = v4_29;
                    v4_0 = v3_42;
                    v3_0 = v1_14;
                    v1_0 = v8_17;
                    v8_1 = v0_4;
                    v0_0 = 1;
                    v15_0 = 0;
                    break;
                case 9:
                    int v1_10 = v0_4.I$1;
                    Object v3_31 = v0_4.I$0;
                    v4_10 = v0_4.J$0;
                    v9_1 = ((com.yunke.tts.c) v0_4.L$2);
                    v6_9 = ((com.yunke.tts.InterruptRequest) v0_4.L$1);
                    v7_9 = ((com.yunke.tts.PlaybackController) v0_4.L$0);
                    kotlin.e.b(v2_3);
                    v8_1 = v0_4;
                    v12_5 = v1_10;
                    v13_9 = v3_31;
                    v1_0 = v7_9;
                    v0_0 = 1;
                    v15_0 = 0;
                    v3_33 = v2_3;
                    v2_2 = v6_9;
                    break;
                case 10:
                    int v1_9 = v0_4.I$1;
                    v3_26 = v0_4.I$0;
                    v4_10 = v0_4.J$0;
                    v6_19 = ((com.yunke.tts.TTSSynthesisScheduler$c) v0_4.L$3);
                    v9_1 = ((com.yunke.tts.c) v0_4.L$2);
                    v7_1 = ((com.yunke.tts.InterruptRequest) v0_4.L$1);
                    Exception v8_15 = ((com.yunke.tts.PlaybackController) v0_4.L$0);
                    kotlin.e.b(v2_3);
                    v12_5 = v1_9;
                    v2_2 = v7_1;
                    v1_0 = v8_15;
                    v8_1 = v0_4;
                    v0_0 = 1;
                    v15_0 = 0;
                    break;
                case 11:
                    v3_11 = v0_4.J$1;
                    v1_0 = v0_4.I$2;
                    v5_8 = v0_4.I$1;
                    v6_11 = v0_4.I$0;
                    v7_10 = v0_4.J$0;
                    v9_1 = ((com.yunke.tts.c) v0_4.L$2);
                    v11_2 = ((com.yunke.tts.InterruptRequest) v0_4.L$1);
                    com.yunke.tts.c$f v16_1 = ((com.yunke.tts.PlaybackController) v0_4.L$0);
                    try {
                        kotlin.e.b(v2_3);
                        v0_0 = 1;
                        v2_2 = v16_1;
                        v15_0 = 0;
                    } catch (kotlin.l v0_3) {
                        v1_0 = v16_1;
                    } catch (kotlin.l v0_2) {
                        v2_2 = v11_2;
                        v1_0 = v16_1;
                    } catch (kotlin.l v0_1) {
                        v1_0 = v16_1;
                    }
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (kotlin.l v0_3) {
            v1_0 = v7_9;
        } catch (kotlin.l v0_2) {
            v2_2 = v6_9;
            v1_0 = v7_9;
        } catch (kotlin.l v0_1) {
            v1_0 = v7_9;
        } catch (kotlin.l v0_3) {
            v1_0 = v8_1;
        } catch (kotlin.l v0_2) {
            v2_2 = v7_1;
            v1_0 = v8_1;
        } catch (kotlin.l v0_1) {
            v1_0 = v8_1;
        } catch (kotlin.l v0_3) {
        } catch (kotlin.l v0_1) {
        } catch (kotlin.l v0_3) {
        } catch (kotlin.l v0_2) {
        } catch (kotlin.l v0_1) {
        } catch (kotlin.l v0_2) {
        }
        v1_0.j = v15_0;
        throw v0_1;
    }

    public final java.util.List C(long p7)
    {
        if (this.n < this.m.size()) {
            if (!this.t.isEmpty()) {
                Object v0_2 = ((com.yunke.tts.TextSegmenter$b) this.m.get(this.n));
                if (!v0_2.c().isEmpty()) {
                    int v1_5 = this.t.iterator();
                    int v2 = 0;
                    while (v1_5.hasNext()) {
                        int v3_2 = ((com.yunke.tts.TextSegmenter$d) v1_5.next());
                        if (p7 < v3_2.a()) {
                            break;
                        }
                        v2 += v3_2.c().length();
                    }
                    java.util.List v7_1 = v0_2.c();
                    java.util.ArrayList v8_1 = new java.util.ArrayList();
                    java.util.List v7_2 = v7_1.iterator();
                    while (v7_2.hasNext()) {
                        Object v0_4 = v7_2.next();
                        int v1_8 = ((com.yunke.tts.TextSegmenter$a) v0_4);
                        if ((v1_8.a() > this.u) && (v1_8.a() <= v2)) {
                            v8_1.add(v0_4);
                        }
                    }
                    java.util.List v7_5 = kotlin.collections.CollectionsKt___CollectionsKt.y0(v8_1, new com.yunke.tts.PlaybackController$b());
                    this.u = v2;
                    return v7_5;
                } else {
                    return kotlin.collections.o.j();
                }
            } else {
                return kotlin.collections.o.j();
            }
        } else {
            return kotlin.collections.o.j();
        }
    }

    public final int D(long p7)
    {
        java.util.Iterator v6_2 = this.t.iterator();
        int v1 = 0;
        while (v6_2.hasNext()) {
            long v3_1 = ((com.yunke.tts.TextSegmenter$d) v6_2.next());
            if ((p7 < v3_1.b()) || (p7 > v3_1.a())) {
                v1++;
            } else {
                return v1;
            }
        }
        return 0;
    }

    public final int E()
    {
        return this.n;
    }

    public final long F(boolean p7)
    {
        long v6_0;
        if (p7 == null) {
            v6_0 = new kotlin.ranges.LongRange;
            v6_0(300, 500);
        } else {
            v6_0 = new kotlin.ranges.LongRange;
            v6_0(700, 1500);
        }
        return kotlin.random.Random.Default.nextLong(v6_0.a(), (v6_0.b() + 1));
    }

    public final kotlinx.coroutines.flow.y G()
    {
        return this.h;
    }

    public final int H()
    {
        return this.m.size();
    }

    public final boolean I()
    {
        if ((this.j != null) || (this.i.isEmpty())) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean J()
    {
        if ((!this.i.isEmpty()) && ((this.k <= 0) || ((System.currentTimeMillis() - this.k) <= this.l))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final Object K(com.yunke.tts.TextSegmenter$b p12, kotlin.coroutines.c p13)
    {
        com.yunke.tts.PlaybackController$maybePauseAtSentenceBoundary$1 v0_2;
        if (!(p13 instanceof com.yunke.tts.PlaybackController$maybePauseAtSentenceBoundary$1)) {
            v0_2 = new com.yunke.tts.PlaybackController$maybePauseAtSentenceBoundary$1(this, p13);
        } else {
            v0_2 = ((com.yunke.tts.PlaybackController$maybePauseAtSentenceBoundary$1) p13);
            Object v1_2 = ((com.yunke.tts.PlaybackController$maybePauseAtSentenceBoundary$1) p13).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.PlaybackController$maybePauseAtSentenceBoundary$1) p13).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.tts.PlaybackController$maybePauseAtSentenceBoundary$2$1 v13_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.flow.q v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v13_1);
            if (this.x) {
                this.x = 0;
                this.e0();
                v0_2.L$0 = this;
                v0_2.L$1 = p12;
                v0_2.label = 1;
                if (this.N(v0_2) != v1_1) {
                    com.yunke.tts.PlaybackController$maybePauseAtSentenceBoundary$2$1 v13_8;
                    com.yunke.tts.PlaybackController$maybePauseAtSentenceBoundary$2$1 v13_7 = ((com.yunke.tts.TextSegmenter$b) kotlin.collections.CollectionsKt___CollectionsKt.e0(this.m, this.n));
                    kotlinx.coroutines.flow.q v2_2 = this.g;
                    if (v13_7 == null) {
                        v13_8 = p12.d();
                    } else {
                        v13_8 = v13_7.d();
                        if (v13_8 == null) {
                        }
                    }
                    v2_2.setValue(new com.yunke.tts.c$e(v13_8, this.n, 0, 1));
                    v0_2.L$0 = this;
                    v0_2.L$1 = 0;
                    v0_2.label = 2;
                    Object v12_4 = new kotlinx.coroutines.n(kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.c(v0_2), 1);
                    v12_4.initCancellability();
                    com.yunke.tts.PlaybackController.u(this, v12_4);
                    v12_4.invokeOnCancellation(new com.yunke.tts.PlaybackController$maybePauseAtSentenceBoundary$2$1(this, v12_4));
                    Object v11_4 = v12_4.getResult();
                    if (v11_4 == kotlin.coroutines.intrinsics.a.e()) {
                        d4.f.c(v0_2);
                    }
                    if (v11_4 == v1_1) {
                        return v1_1;
                    }
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            if (v2_0 == 1) {
                p12 = ((com.yunke.tts.TextSegmenter$b) v0_2.L$1);
                this = ((com.yunke.tts.PlaybackController) v0_2.L$0);
                kotlin.e.b(v13_1);
            } else {
                if (v2_0 != 2) {
                    Object v11_5 = new IllegalStateException;
                    v11_5("call to \'resume\' before \'invoke\' with coroutine");
                    throw v11_5;
                } else {
                    kotlin.e.b(v13_1);
                }
            }
        }
        return kotlin.l.a;
    }

    public final Object M(com.yunke.tts.f p9, kotlin.coroutines.c p10)
    {
        kotlin.Result$Companion v0_5;
        if (!(p10 instanceof com.yunke.tts.PlaybackController$playContinueSuffixThenResume$1)) {
            v0_5 = new com.yunke.tts.PlaybackController$playContinueSuffixThenResume$1(this, p10);
        } else {
            v0_5 = ((com.yunke.tts.PlaybackController$playContinueSuffixThenResume$1) p10);
            String v1_3 = ((com.yunke.tts.PlaybackController$playContinueSuffixThenResume$1) p10).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.PlaybackController$playContinueSuffixThenResume$1) p10).label = (v1_3 - -2147483648);
            }
        }
        java.util.concurrent.CancellationException v10_4;
        Object v9_5;
        java.util.concurrent.CancellationException v10_1 = v0_5.result;
        String v1_2 = kotlin.coroutines.intrinsics.a.e();
        int v2_1 = v0_5.label;
        try {
            if (v2_1 == 0) {
                kotlin.e.b(v10_1);
                java.util.concurrent.CancellationException v10_3 = this.g.getValue();
                if (!(v10_3 instanceof com.yunke.tts.c$e)) {
                    v10_4 = 0;
                } else {
                    v10_4 = ((com.yunke.tts.c$e) v10_3);
                }
                if (v10_4 != null) {
                    if (!kotlin.text.StringsKt__StringsKt.W(p9.b())) {
                        int v2_6 = new com.yunke.tts.PlaybackController$playContinueSuffixThenResume$finished$1(p9, this, 0);
                        v0_5.L$0 = this;
                        v0_5.L$1 = v10_4;
                        v0_5.label = 1;
                        v9_5 = kotlinx.coroutines.TimeoutKt.d(12000, v2_6, v0_5);
                        if (v9_5 != v1_2) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(((Boolean) v9_5), d4.a.a(1))) {
                                String v1_4 = new Object[0];
                                timber.log.Timber.a.r("恢复后置引导词合成或播放超时，直接恢复剧本", v1_4);
                                try {
                                    this.d.stop();
                                    kotlin.Result.constructor-impl(kotlin.l.a);
                                } catch (kotlin.Result$Companion v0_10) {
                                    kotlin.Result.constructor-impl(kotlin.e.a(v0_10));
                                }
                            }
                        } else {
                            return v1_2;
                        }
                    }
                } else {
                    return kotlin.l.a;
                }
            } else {
                if (v2_1 != 1) {
                    kotlin.l v8_6 = new IllegalStateException;
                    v8_6("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_6;
                } else {
                    kotlin.l v8_8 = ((com.yunke.tts.c$e) v0_5.L$1);
                    Object v9_8 = ((com.yunke.tts.PlaybackController) v0_5.L$0);
                    try {
                        kotlin.e.b(v10_1);
                        v10_4 = v8_8;
                        this = v9_8;
                        v9_5 = v10_1;
                    } catch (kotlin.Result$Companion v0_6) {
                        v10_4 = this;
                        this = v9_5;
                        Object v9_9 = v0_6;
                        int v2_8 = new Object[0];
                        timber.log.Timber.a.f(v9_9, "恢复后置引导词播放失败，直接恢复剧本", v2_8);
                        try {
                            this.d.stop();
                            kotlin.Result.constructor-impl(kotlin.l.a);
                        } catch (kotlin.Result$Companion v0_13) {
                            kotlin.Result.constructor-impl(kotlin.e.a(v0_13));
                        }
                    }
                }
            }
        } catch (kotlin.Result$Companion v0_1) {
            throw v0_1;
        } catch (kotlin.Result$Companion v0_11) {
            v9_9 = v0_11;
        }
        if (!v10_4.a()) {
            this.c.d();
            this.c0();
            this.g.setValue(new com.yunke.tts.c$f(v10_4.c(), v10_4.d(), v10_4.b(), this.D(v10_4.b()), this.m.size()));
            return kotlin.l.a;
        } else {
            this.X();
            return kotlin.l.a;
        }
    }

    public final Object N(kotlin.coroutines.c p10)
    {
        kotlin.Result$Companion v0_2;
        if (!(p10 instanceof com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$1)) {
            v0_2 = new com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$1(this, p10);
        } else {
            v0_2 = ((com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$1) p10);
            Object[] v1_2 = ((com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$1) p10).label = (v1_2 - -2147483648);
            }
        }
        Object v10_5;
        Object v10_1 = v0_2.result;
        Object[] v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$finished$1 v2_1 = v0_2.label;
        try {
            if (v2_1 == null) {
                kotlin.e.b(v10_1);
                Object v10_2 = this.z;
                this.z = 0;
                com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$finished$1 v2_3 = new com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$prefixText$1(v10_2, 0);
                v0_2.L$0 = this;
                v0_2.label = 1;
                v10_1 = kotlinx.coroutines.TimeoutKt.d(3000, v2_3, v0_2);
                if (v10_1 != v1_1) {
                    Object v10_3 = ((String) v10_1);
                    if (v10_3 == null) {
                        v10_5 = 0;
                        if ((v10_5 != null) && (!kotlin.text.StringsKt__StringsKt.W(v10_5))) {
                            com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$finished$1 v2_9 = new com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$finished$1(this, v10_5, 0);
                            v0_2.L$0 = this;
                            v0_2.label = 2;
                            v10_1 = kotlinx.coroutines.TimeoutKt.d(12000, v2_9, v0_2);
                            if (v10_1 != v1_1) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(((Boolean) v10_1), d4.a.a(1))) {
                                    Object[] v1_3 = new Object[0];
                                    timber.log.Timber.a.r("暂停前衔接词合成或播放超时，跳过并进入暂停状态", v1_3);
                                    try {
                                        this.d.stop();
                                        kotlin.Result.constructor-impl(kotlin.l.a);
                                    } catch (Object v10_13) {
                                        kotlin.Result.constructor-impl(kotlin.e.a(v10_13));
                                    }
                                }
                            } else {
                                return v1_1;
                            }
                        } else {
                            return kotlin.l.a;
                        }
                    } else {
                        v10_5 = kotlin.text.StringsKt__StringsKt.T0(v10_3).toString();
                        if ((v10_5 == null) || (kotlin.text.StringsKt__StringsKt.W(v10_5))) {
                        }
                    }
                } else {
                    return v1_1;
                }
            } else {
                if (v2_1 == 1) {
                    this = ((com.yunke.tts.PlaybackController) v0_2.L$0);
                    kotlin.e.b(v10_1);
                } else {
                    if (v2_1 != 2) {
                        Object v9_10 = new IllegalStateException;
                        v9_10("call to \'resume\' before \'invoke\' with coroutine");
                        throw v9_10;
                    } else {
                        this = ((com.yunke.tts.PlaybackController) v0_2.L$0);
                        kotlin.e.b(v10_1);
                    }
                }
            }
        } catch (Object v9_8) {
            throw v9_8;
        } catch (Object v10_6) {
            Object[] v8 = new Object[0];
            timber.log.Timber.a.f(v10_6, "暂停前衔接词获取失败，跳过播放", v8);
        } catch (Object v9_5) {
            throw v9_5;
        } catch (Object v10_15) {
            com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$finished$1 v2_0 = new Object[0];
            timber.log.Timber.a.f(v10_15, "暂停前衔接词播放失败，继续暂停剧本", v2_0);
            try {
                this.d.stop();
                kotlin.Result.constructor-impl(kotlin.l.a);
            } catch (Object v9_3) {
                kotlin.Result.constructor-impl(kotlin.e.a(v9_3));
            }
        }
        return kotlin.l.a;
    }

    public final Object O(int p12, kotlin.coroutines.c p13)
    {
        Object v0_3;
        if (!(p13 instanceof com.yunke.tts.PlaybackController$playSegmentAt$1)) {
            v0_3 = new com.yunke.tts.PlaybackController$playSegmentAt$1(this, p13);
        } else {
            v0_3 = ((com.yunke.tts.PlaybackController$playSegmentAt$1) p13);
            kotlin.l v1_7 = ((com.yunke.tts.PlaybackController$playSegmentAt$1) p13).label;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.PlaybackController$playSegmentAt$1) p13).label = (v1_7 - -2147483648);
            }
        }
        kotlin.l v1_9;
        com.yunke.tts.c$a v12_1;
        kotlin.l v1_6;
        kotlin.l v1_2;
        Object v13_9;
        j4.a v11_14;
        com.yunke.tts.PlaybackController$playSegmentAt$1 v6 = v0_3;
        Object v13_4 = v6.result;
        Object v0_1 = kotlin.coroutines.intrinsics.a.e();
        kotlin.l v1_3 = v6.label;
        if (v1_3 == null) {
            kotlin.e.b(v13_4);
            if (p12 < this.m.size()) {
                v13_9 = ((com.yunke.tts.TextSegmenter$b) this.m.get(p12));
                kotlin.l v1_4 = this.A;
                if (v1_4 != null) {
                    v1_4.invoke(d4.a.c(p12), v13_9);
                }
                v1_6 = this.a.k(v13_9.d());
                if (v1_6 != null) {
                    v12_1 = v13_9;
                    this.t = v1_6.c();
                    this.V();
                    this.c0();
                    Integer v2_6 = this.c;
                    kotlin.l v1_12 = v1_6.a();
                    String v3_2 = this.f;
                    v6.L$0 = this;
                    v6.L$1 = v12_1;
                    v6.I$0 = p12;
                    v6.label = 2;
                    kotlin.l v1_13 = v2_6.c(v1_12, v3_2, v6);
                    if (v1_13 != v0_1) {
                        v1_2 = this;
                        v11_14 = p12;
                        v13_4 = v1_13;
                        Object v13_2 = ((Boolean) v13_4).booleanValue();
                        v1_2.e0();
                        if (v13_2 != null) {
                            Object v13_3 = v1_2.B;
                            if (v13_3 != null) {
                                v13_3.invoke(d4.a.c(v11_14), v12_1);
                            }
                            if ((v1_2.g.getValue() instanceof com.yunke.tts.c$f)) {
                                j4.a v11_1 = (v11_14 + 1);
                                v1_2.n = v11_1;
                                if (v11_1 >= v1_2.m.size()) {
                                    v1_2.g.setValue(com.yunke.tts.c$a.a);
                                    j4.a v11_3 = v1_2.C;
                                    if (v11_3 != null) {
                                        v11_3.invoke();
                                    }
                                } else {
                                    j4.a v11_5 = v1_2.n;
                                    v6.L$0 = 0;
                                    v6.L$1 = 0;
                                    v6.label = 3;
                                    if (v1_2.O(v11_5, v6) != v0_1) {
                                        return kotlin.l.a;
                                    } else {
                                        return v0_1;
                                    }
                                }
                            }
                            return kotlin.l.a;
                        } else {
                            return kotlin.l.a;
                        }
                    }
                } else {
                    kotlin.l v1_8 = this.a;
                    Integer v2_3 = v13_9.e();
                    String v3_0 = this.o;
                    String v4 = this.p;
                    com.yunke.tts.ITTSClient$TTSConfig v5 = this.q;
                    v6.L$0 = this;
                    v6.L$1 = v13_9;
                    v6.I$0 = p12;
                    v6.label = 1;
                    v1_9 = v1_8.s(v2_3, v3_0, v4, v5, v6);
                    if (v1_9 != v0_1) {
                        v1_6 = ((com.yunke.tts.TTSSynthesisScheduler$c) v1_9);
                    }
                }
            } else {
                this.g.setValue(com.yunke.tts.c$a.a);
                j4.a v11_10 = this.C;
                if (v11_10 != null) {
                    v11_10.invoke();
                }
                return kotlin.l.a;
            }
        } else {
            if (v1_3 == 1) {
                p12 = v6.I$0;
                j4.a v11_13 = ((com.yunke.tts.TextSegmenter$b) v6.L$1);
                kotlin.l v1_11 = ((com.yunke.tts.PlaybackController) v6.L$0);
                kotlin.e.b(v13_4);
                v13_9 = v11_13;
                this = v1_11;
                v1_9 = v13_4;
            } else {
                if (v1_3 == 2) {
                    v11_14 = v6.I$0;
                    v12_1 = ((com.yunke.tts.TextSegmenter$b) v6.L$1);
                    v1_2 = ((com.yunke.tts.PlaybackController) v6.L$0);
                    kotlin.e.b(v13_4);
                } else {
                    if (v1_3 != 3) {
                        j4.a v11_8 = new IllegalStateException;
                        v11_8("call to \'resume\' before \'invoke\' with coroutine");
                        throw v11_8;
                    } else {
                        kotlin.e.b(v13_4);
                    }
                }
            }
        }
        return kotlin.l.a;
    }

    public final Object P(kotlin.coroutines.c p12)
    {
        Object v0_1;
        if (!(p12 instanceof com.yunke.tts.PlaybackController$playSegments$1)) {
            v0_1 = new com.yunke.tts.PlaybackController$playSegments$1(this, p12);
        } else {
            v0_1 = ((com.yunke.tts.PlaybackController$playSegments$1) p12);
            Object v1_2 = ((com.yunke.tts.PlaybackController$playSegments$1) p12).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.PlaybackController$playSegments$1) p12).label = (v1_2 - -2147483648);
            }
        }
        Object v2_2;
        Object v12_1;
        long v11_5;
        Object v12_3 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        switch (v0_1.label) {
            case 0:
                kotlin.e.b(v12_3);
                if (this.n >= this.m.size()) {
                    this.g.setValue(com.yunke.tts.c$a.a);
                    long v11_11 = this.C;
                    if (v11_11 != 0) {
                        v11_11.invoke();
                    }
                    return kotlin.l.a;
                } else {
                    Object v12_27 = ((com.yunke.tts.TextSegmenter$b) this.m.get(this.n));
                    this.g.setValue(new com.yunke.tts.c$f(v12_27.d(), this.n, 0, 0, this.m.size()));
                    Object v2_13 = this.A;
                    if (v2_13 != null) {
                        v2_13.invoke(d4.a.c(this.n), v12_27);
                    }
                    Object v2_14 = this.a;
                    long v4_13 = v12_27.d();
                    v0_1.L$0 = this;
                    v0_1.L$1 = v12_27;
                    v0_1.label = 1;
                    Object v2_15 = v2_14.h(v4_13, v0_1);
                    if (v2_15 != v1_1) {
                        v2_2 = this;
                        v11_5 = v12_27;
                        v12_3 = v2_15;
                        Object v9_0 = v0_1;
                        v12_1 = ((com.yunke.tts.TTSSynthesisScheduler$c) v12_3);
                        if (v12_1 != null) {
                            v0_1 = v9_0;
                            v2_2.t = v12_1.c();
                            v2_2.V();
                            v2_2.c0();
                            long v4_2 = v2_2.c;
                            Object v12_4 = v12_1.a();
                            String v5_1 = v2_2.f;
                            v0_1.L$0 = v2_2;
                            v0_1.L$1 = v11_5;
                            v0_1.label = 3;
                            v12_3 = v4_2.c(v12_4, v5_1, v0_1);
                            if (v12_3 != v1_1) {
                                Object v12_6 = ((Boolean) v12_3).booleanValue();
                                v2_2.e0();
                                if ((v12_6 != null) && (!(v2_2.g.getValue() instanceof com.yunke.tts.c$d))) {
                                    Object v12_12 = v2_2.B;
                                    if (v12_12 != null) {
                                        v12_12.invoke(d4.a.c(v2_2.n), v11_5);
                                    }
                                    v0_1.L$0 = v2_2;
                                    v0_1.L$1 = v11_5;
                                    v0_1.label = 5;
                                    v12_3 = v2_2.R(v11_5, v0_1);
                                    if (v12_3 != v1_1) {
                                        Object v12_15 = ((Boolean) v12_3).booleanValue();
                                        long v4_6 = (v2_2.n + 1);
                                        v2_2.n = v4_6;
                                        if (v4_6 >= v2_2.m.size()) {
                                            v0_1.L$0 = v2_2;
                                            v0_1.L$1 = 0;
                                            v0_1.label = 7;
                                            if (v2_2.K(v11_5, v0_1) != v1_1) {
                                                this = v2_2;
                                            } else {
                                            }
                                        } else {
                                            if (v12_15 != null) {
                                                v2_2.a.r(v2_2.m, v2_2.n, v2_2.o, v2_2.p, v2_2.q);
                                            } else {
                                                long v4_7 = v2_2.F(v11_5.g());
                                                if (v4_7 <= 0) {
                                                } else {
                                                    v0_1.L$0 = v2_2;
                                                    v0_1.L$1 = v11_5;
                                                    v0_1.label = 6;
                                                    if (kotlinx.coroutines.DelayKt.b(v4_7, v0_1) != v1_1) {
                                                    } else {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    v0_1.L$0 = v2_2;
                                    v0_1.L$1 = v11_5;
                                    v0_1.label = 4;
                                    if (v2_2.g0(v0_1) != v1_1) {
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            long v4_0 = v2_2.a;
                            String v5_0 = v11_5.e();
                            long v6_0 = v2_2.o;
                            String v7_0 = v2_2.p;
                            com.yunke.tts.ITTSClient$TTSConfig v8_0 = v2_2.q;
                            v9_0.L$0 = v2_2;
                            v9_0.L$1 = v11_5;
                            v9_0.label = 2;
                            v12_3 = v4_0.s(v5_0, v6_0, v7_0, v8_0, v9_0);
                            if (v12_3 != v1_1) {
                                v0_1 = v9_0;
                                v12_1 = ((com.yunke.tts.TTSSynthesisScheduler$c) v12_3);
                            } else {
                            }
                        }
                    } else {
                    }
                }
            case 1:
                v11_5 = ((com.yunke.tts.TextSegmenter$b) v0_1.L$1);
                v2_2 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                kotlin.e.b(v12_3);
                break;
            case 2:
                v11_5 = ((com.yunke.tts.TextSegmenter$b) v0_1.L$1);
                v2_2 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                kotlin.e.b(v12_3);
                break;
            case 3:
                v11_5 = ((com.yunke.tts.TextSegmenter$b) v0_1.L$1);
                v2_2 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                kotlin.e.b(v12_3);
                break;
            case 4:
                v11_5 = ((com.yunke.tts.TextSegmenter$b) v0_1.L$1);
                v2_2 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                kotlin.e.b(v12_3);
                break;
            case 5:
                v11_5 = ((com.yunke.tts.TextSegmenter$b) v0_1.L$1);
                v2_2 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                kotlin.e.b(v12_3);
                break;
            case 6:
                v11_5 = ((com.yunke.tts.TextSegmenter$b) v0_1.L$1);
                v2_2 = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                kotlin.e.b(v12_3);
                break;
            case 7:
                this = ((com.yunke.tts.PlaybackController) v0_1.L$0);
                break;
            default:
                long v11_4 = new IllegalStateException;
                v11_4("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_4;
        }
        return v1_1;
    }

    public final Object Q(com.yunke.tts.InterruptRequest p14, kotlin.coroutines.c p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.tts.PlaybackController$preSynthesizeInterrupt$1)) {
            v0_3 = new com.yunke.tts.PlaybackController$preSynthesizeInterrupt$1(this, p15);
        } else {
            v0_3 = ((com.yunke.tts.PlaybackController$preSynthesizeInterrupt$1) p15);
            com.yunke.tts.TTSSynthesisScheduler v1_5 = ((com.yunke.tts.PlaybackController$preSynthesizeInterrupt$1) p15).label;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.PlaybackController$preSynthesizeInterrupt$1) p15).label = (v1_5 - -2147483648);
            }
        }
        String v14_2;
        Object v15_2;
        com.yunke.tts.TTSSynthesisScheduler$c v13_1;
        com.yunke.tts.TTSSynthesisScheduler v1_8;
        Object v15_4;
        com.yunke.tts.TTSSynthesisScheduler$c v13_4;
        com.yunke.tts.PlaybackController$preSynthesizeInterrupt$1 v6 = v0_3;
        Object v15_1 = v6.result;
        Object v0_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.TTSSynthesisScheduler v1_1 = v6.label;
        com.yunke.tts.TTSSynthesisScheduler$c v11_1 = 0;
        if (v1_1 == null) {
            kotlin.e.b(v15_1);
            Object v15_3 = p14.g();
            if ((v15_3 == null) || (kotlin.text.StringsKt__StringsKt.W(v15_3.b()))) {
                v15_4 = 0;
                com.yunke.tts.TTSSynthesisScheduler v1_6 = this.b;
                String v2_3 = p14.k();
                String v3_3 = p14.i();
                String v4_1 = this.p;
                v6.L$0 = this;
                v6.L$1 = p14;
                v6.L$2 = v15_4;
                v6.label = 2;
                com.yunke.tts.TTSSynthesisScheduler v1_7 = com.yunke.tts.TTSSynthesisScheduler.t(v1_6, v2_3, v3_3, v4_1, 0, v6, 8, 0);
                if (v1_7 != v0_1) {
                    v1_8 = this;
                    v13_4 = v15_4;
                    v15_1 = v1_7;
                    v15_2 = ((com.yunke.tts.TTSSynthesisScheduler$c) v15_1);
                    String v2_4 = p14.j();
                    if ((v2_4 != null) && (!kotlin.text.StringsKt__StringsKt.W(v2_4.b()))) {
                        String v3_6 = v1_8;
                        com.yunke.tts.TTSSynthesisScheduler v1_10 = v3_6.b;
                        String v2_5 = v2_4.b();
                        String v14_9 = p14.i();
                        String v4_2 = v3_6.p;
                        v6.L$0 = v13_4;
                        v6.L$1 = v15_2;
                        v6.L$2 = 0;
                        v6.label = 3;
                        String v14_1 = com.yunke.tts.TTSSynthesisScheduler.t(v1_10, v2_5, v14_9, v4_2, 0, v6, 8, 0);
                        if (v14_1 != v0_1) {
                            v14_2 = v13_4;
                            v13_1 = v15_2;
                            v15_1 = v14_1;
                            v11_1 = ((com.yunke.tts.TTSSynthesisScheduler$c) v15_1);
                            v15_2 = v13_1;
                            v13_4 = v14_2;
                        } else {
                            return v0_1;
                        }
                    }
                }
            } else {
                com.yunke.tts.TTSSynthesisScheduler v1_4 = this.b;
                Object v15_5 = v15_3.b();
                String v3_1 = p14.i();
                String v4_0 = this.p;
                v6.L$0 = this;
                v6.L$1 = p14;
                v6.label = 1;
                v15_1 = com.yunke.tts.TTSSynthesisScheduler.t(v1_4, v15_5, v3_1, v4_0, 0, v6, 8, 0);
                if (v15_1 != v0_1) {
                    v15_4 = ((com.yunke.tts.TTSSynthesisScheduler$c) v15_1);
                }
            }
        } else {
            if (v1_1 == 1) {
                p14 = ((com.yunke.tts.InterruptRequest) v6.L$1);
                this = ((com.yunke.tts.PlaybackController) v6.L$0);
                kotlin.e.b(v15_1);
            } else {
                if (v1_1 == 2) {
                    v13_4 = ((com.yunke.tts.TTSSynthesisScheduler$c) v6.L$2);
                    p14 = ((com.yunke.tts.InterruptRequest) v6.L$1);
                    v1_8 = ((com.yunke.tts.PlaybackController) v6.L$0);
                    kotlin.e.b(v15_1);
                } else {
                    if (v1_1 != 3) {
                        com.yunke.tts.TTSSynthesisScheduler$c v13_2 = new IllegalStateException;
                        v13_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v13_2;
                    } else {
                        v13_1 = ((com.yunke.tts.TTSSynthesisScheduler$c) v6.L$1);
                        v14_2 = ((com.yunke.tts.TTSSynthesisScheduler$c) v6.L$0);
                        kotlin.e.b(v15_1);
                    }
                }
            }
        }
        return new com.yunke.tts.d(v13_4, v15_2, v11_1);
    }

    public final Object R(com.yunke.tts.TextSegmenter$b p7, kotlin.coroutines.c p8)
    {
        com.yunke.tts.PlaybackController$processAfterSentenceInterrupt$1 v0_2;
        if (!(p8 instanceof com.yunke.tts.PlaybackController$processAfterSentenceInterrupt$1)) {
            v0_2 = new com.yunke.tts.PlaybackController$processAfterSentenceInterrupt$1(this, p8);
        } else {
            v0_2 = ((com.yunke.tts.PlaybackController$processAfterSentenceInterrupt$1) p8);
            Object v1_2 = ((com.yunke.tts.PlaybackController$processAfterSentenceInterrupt$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.PlaybackController$processAfterSentenceInterrupt$1) p8).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.tts.InterruptRequest v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v8_1);
            if (!this.i.isEmpty()) {
                com.yunke.tts.InterruptRequest v8_6 = ((com.yunke.tts.InterruptRequest) this.i.peek());
                if (v8_6 != null) {
                    java.util.concurrent.PriorityBlockingQueue v7_2;
                    com.yunke.tts.TextSegmenter$SegmentType v4_2 = com.yunke.tts.PlaybackController$a.b[v8_6.h().ordinal()];
                    if (v4_2 == 1) {
                        if ((p7.f() != com.yunke.tts.TextSegmenter$SegmentType.SENTENCE) && ((p7.f() != com.yunke.tts.TextSegmenter$SegmentType.PARAGRAPH) && (!p7.g()))) {
                            v7_2 = 0;
                        } else {
                            v7_2 = 1;
                        }
                    } else {
                        if (v4_2 == 2) {
                            v7_2 = p7.g();
                        } else {
                            if (v4_2 != 3) {
                                Object v6_1 = new kotlin.NoWhenBranchMatchedException;
                                v6_1();
                                throw v6_1;
                            }
                        }
                    }
                    if (v7_2 != null) {
                        this.i.poll();
                        v0_2.label = 1;
                        if (this.A(v8_6, v0_2) == v1_1) {
                            return v1_1;
                        }
                    } else {
                        return d4.a.a(0);
                    }
                } else {
                    return d4.a.a(0);
                }
            } else {
                return d4.a.a(0);
            }
        } else {
            if (v2_0 != 1) {
                Object v6_6 = new IllegalStateException;
                v6_6("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_6;
            } else {
                kotlin.e.b(v8_1);
            }
        }
        return d4.a.a(1);
    }

    public final void S()
    {
        this.f0();
        this.b.m();
        this.c.release();
        this.d.release();
        return;
    }

    public final void T(com.yunke.tts.InterruptRequest p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "request");
        kotlinx.coroutines.g.b(this.e, 0, 0, new com.yunke.tts.PlaybackController$requestInterrupt$1(this, p8, 0), 3, 0);
        return;
    }

    public final void U(kotlinx.coroutines.r0 p2)
    {
        this.x = 1;
        this.z = p2;
        return;
    }

    public final void V()
    {
        this.u = 0;
        return;
    }

    public final Object W(com.yunke.tts.c$d p12, com.yunke.tts.TTSConfig$InterruptTransitionMode p13, kotlin.coroutines.c p14)
    {
        com.yunke.tts.PlaybackController$resumeScriptPlayer$1 v0_2;
        if (!(p14 instanceof com.yunke.tts.PlaybackController$resumeScriptPlayer$1)) {
            v0_2 = new com.yunke.tts.PlaybackController$resumeScriptPlayer$1(this, p14);
        } else {
            v0_2 = ((com.yunke.tts.PlaybackController$resumeScriptPlayer$1) p14);
            Object v1_2 = ((com.yunke.tts.PlaybackController$resumeScriptPlayer$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.PlaybackController$resumeScriptPlayer$1) p14).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.tts.TTSConfig v14_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        java.util.List v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v14_1);
            this.g.setValue(new com.yunke.tts.c$f(p12.b(), p12.c(), p12.a(), p12.d(), this.m.size()));
            com.yunke.tts.ITTSAudioPlayer v13_2 = com.yunke.tts.PlaybackController$a.a[p13.ordinal()];
            if (v13_2 == 1) {
                com.yunke.tts.ITTSAudioPlayer v13_3 = this.c;
                long v4_2 = com.yunke.tts.TTSConfig.a.f();
                v0_2.L$0 = this;
                v0_2.L$1 = p12;
                v0_2.label = 1;
                if (v13_3.b(v4_2, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v13_2 == 2) {
                    this.c.d();
                }
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v11_1 = new IllegalStateException;
                v11_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_1;
            } else {
                p12 = ((com.yunke.tts.c$d) v0_2.L$1);
                this = ((com.yunke.tts.PlaybackController) v0_2.L$0);
                kotlin.e.b(v14_1);
            }
        }
        this.u = this.w(p12.a());
        this.c0();
        return kotlin.l.a;
    }

    public final void X()
    {
        kotlinx.coroutines.l v0 = this.y;
        com.yunke.tts.c$e v1_0 = 0;
        this.y = 0;
        kotlinx.coroutines.flow.q v2_3 = this.g.getValue();
        if ((v2_3 instanceof com.yunke.tts.c$e)) {
            v1_0 = ((com.yunke.tts.c$e) v2_3);
        }
        if ((v1_0 != null) && (this.n < this.m.size())) {
            this.g.setValue(new com.yunke.tts.c$f(v1_0.c(), v1_0.d(), 0, 0, this.m.size()));
        }
        if (v0 != null) {
            v0.resumeWith(kotlin.Result.constructor-impl(kotlin.l.a));
        }
        return;
    }

    public final void Y(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        this.a.o(p2);
        return;
    }

    public final void Z(long p1)
    {
        this.s = p1;
        return;
    }

    public final void a0(j4.p p1, j4.p p2, j4.a p3, j4.l p4)
    {
        this.A = p1;
        this.B = p2;
        this.C = p3;
        this.D = p4;
        return;
    }

    public final void b0(long p1)
    {
        this.r = p1;
        return;
    }

    public final void c0()
    {
        this.e0();
        this.w = kotlinx.coroutines.g.b(this.e, 0, 0, new com.yunke.tts.PlaybackController$startBreakPointMonitor$1(this, 0), 3, 0);
        return;
    }

    public final void d0(String p18, String p19, String p20, int p21, com.yunke.tts.ITTSClient$TTSConfig p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "script");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "speakerVersion");
        this.f0();
        kotlinx.coroutines.u1 v1_1 = com.yunke.tts.TextSegmenter.f(new com.yunke.tts.TextSegmenter(), p18, 0, 2, 0);
        this.m = v1_1;
        if (!v1_1.isEmpty()) {
            com.yunke.tts.ITTSClient$TTSConfig v6_1;
            com.yunke.tts.ITTSClient$TTSConfig v15_1;
            this.n = kotlin.ranges.a.l(p21, 0, (this.m.size() - 1));
            this.o = p19;
            this.p = p20;
            if (p22 != null) {
                v15_1 = 0;
                v6_1 = p22;
            } else {
                v15_1 = 0;
                v6_1 = new com.yunke.tts.ITTSClient$TTSConfig(p19, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2046, 0);
            }
            this.q = v6_1;
            this.a.p(this.m, this.n, p19, p20, v6_1);
            this.v = kotlinx.coroutines.g.b(this.e, 0, 0, new com.yunke.tts.PlaybackController$startPlayback$1(this, v15_1), 3, 0);
            return;
        } else {
            this.g.setValue(com.yunke.tts.c$a.a);
            j4.a v0_1 = this.C;
            if (v0_1 != null) {
                v0_1.invoke();
            }
            return;
        }
    }

    public final void e0()
    {
        kotlinx.coroutines.u1 v0 = this.w;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        this.w = 0;
        return;
    }

    public final void f0()
    {
        com.yunke.tts.c$c v0_0 = this.v;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.v = 0;
        this.e0();
        this.c.stop();
        this.c.release();
        this.d.stop();
        this.d.release();
        this.a.i();
        this.b.i();
        this.i.clear();
        this.x = 0;
        this.z = 0;
        com.yunke.tts.c$c v0_7 = this.y;
        if (v0_7 != null) {
            kotlinx.coroutines.l$a.a(v0_7, 0, 1, 0);
        }
        this.y = 0;
        this.g.setValue(com.yunke.tts.c$c.a);
        return;
    }

    public final Object g0(kotlin.coroutines.c p13)
    {
        String v0_2;
        if (!(p13 instanceof com.yunke.tts.PlaybackController$waitForInterruptComplete$1)) {
            v0_2 = new com.yunke.tts.PlaybackController$waitForInterruptComplete$1(this, p13);
        } else {
            v0_2 = ((com.yunke.tts.PlaybackController$waitForInterruptComplete$1) p13);
            Object v1_2 = ((com.yunke.tts.PlaybackController$waitForInterruptComplete$1) p13).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.PlaybackController$waitForInterruptComplete$1) p13).label = (v1_2 - -2147483648);
            }
        }
        long v8_1;
        long v4_1;
        long v6;
        Object[] v13_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v13_1);
            v6 = 100;
            v8_1 = 60000;
            v4_1 = 0;
        } else {
            if (v2_0 != 1) {
                kotlin.l v12_1 = new IllegalStateException;
                v12_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v12_1;
            } else {
                v4_1 = v0_2.J$2;
                v6 = v0_2.J$1;
                v8_1 = v0_2.J$0;
                this = ((com.yunke.tts.PlaybackController) v0_2.L$0);
                kotlin.e.b(v13_1);
                v4_1 += v6;
            }
        }
        if ((!(this.g.getValue() instanceof com.yunke.tts.c$d)) || (v4_1 >= v8_1)) {
            if (v4_1 >= v8_1) {
                Object[] v13_8 = new Object[0];
                timber.log.Timber.a.r("等待插播完成超时", v13_8);
            }
            return kotlin.l.a;
        } else {
            v0_2.L$0 = this;
            v0_2.J$0 = v8_1;
            v0_2.J$1 = v6;
            v0_2.J$2 = v4_1;
            v0_2.label = 1;
            if (kotlinx.coroutines.DelayKt.b(v6, v0_2) != v1_1) {
            } else {
                return v1_1;
            }
        }
    }

    public final int w(long p5)
    {
        java.util.Iterator v4_2 = this.t.iterator();
        int v0 = 0;
        while (v4_2.hasNext()) {
            int v1_4 = ((com.yunke.tts.TextSegmenter$d) v4_2.next());
            if (p5 < v1_4.a()) {
                break;
            }
            v0 += v1_4.c().length();
        }
        return v0;
    }

    public final void x()
    {
        this.x = 0;
        this.z = 0;
        return;
    }

    public final void y()
    {
        j4.l v0_4 = kotlin.collections.CollectionsKt___CollectionsKt.F0(this.i);
        this.i.clear();
        java.util.Iterator v4_2 = v0_4.iterator();
        while (v4_2.hasNext()) {
            j4.l v0_3 = ((com.yunke.tts.InterruptRequest) v4_2.next()).c();
            if (v0_3 != null) {
                v0_3.invoke(com.yunke.tts.InterruptResult.Companion.failure(new java.util.concurrent.CancellationException("Interrupt cancelled")));
            }
        }
        return;
    }

    public final Object z(kotlin.coroutines.c p3)
    {
        if (!this.i.isEmpty()) {
            if ((((com.yunke.tts.c) this.g.getValue()) instanceof com.yunke.tts.c$f)) {
                this.C(this.c.getCurrentPosition());
                return kotlin.l.a;
            } else {
                return kotlin.l.a;
            }
        } else {
            return kotlin.l.a;
        }
    }
}
