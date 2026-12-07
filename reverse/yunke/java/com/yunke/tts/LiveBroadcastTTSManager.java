package com.yunke.tts;
public final class LiveBroadcastTTSManager {
    public static final com.yunke.tts.LiveBroadcastTTSManager$Companion Companion;
    public final android.content.Context a;
    public final String b;
    public final String c;
    public final String d;
    public String e;
    public String f;
    public com.yunke.tts.ITTSClient$TTSConfig g;
    public final com.yunke.tts.ITTSClient$TransportType h;
    public final com.yunke.tts.ITTSAudioPlayer$a i;
    public final long j;
    public final long k;
    public final kotlinx.coroutines.m0 l;
    public final com.yunke.tts.ITTSClient m;
    public final com.yunke.tts.TTSCacheManager n;
    public final com.yunke.tts.TTSSynthesisScheduler o;
    public final com.yunke.tts.ITTSClient p;
    public final com.yunke.tts.TTSSynthesisScheduler q;
    public final kotlin.Pair r;
    public final com.yunke.tts.ITTSAudioPlayer s;
    public final com.yunke.tts.ITTSAudioPlayer t;
    public final com.yunke.tts.PlaybackController u;
    public final com.yunke.tts.InterruptPhraseManager v;
    public final kotlinx.coroutines.flow.y w;

    static LiveBroadcastTTSManager()
    {
        com.yunke.tts.LiveBroadcastTTSManager.Companion = new com.yunke.tts.LiveBroadcastTTSManager$Companion(0);
        return;
    }

    public LiveBroadcastTTSManager(android.content.Context p20, String p21, String p22, String p23, String p24, String p25, com.yunke.tts.ITTSClient$TTSConfig p26, com.yunke.tts.ITTSClient$TransportType p27, com.yunke.tts.ITTSAudioPlayer$a p28, long p29, long p31)
    {
        com.yunke.tts.LiveBroadcastTTSManager v0_1 = ;
v0_1.a = p20;
        v0_1.b = p21;
        v0_1.c = p22;
        v0_1.d = p23;
        v0_1.e = p24;
        v0_1.f = p25;
        v0_1.g = p26;
        v0_1.h = p27;
        v0_1.i = p28;
        v0_1.j = p29;
        v0_1.k = p31;
        kotlinx.coroutines.flow.y v1_7 = kotlinx.coroutines.n0.a(kotlinx.coroutines.m2.b(0, 1, 0).plus(kotlinx.coroutines.x0.c()));
        v0_1.l = v1_7;
        com.yunke.tts.InterruptPhraseManager v3_4 = com.yunke.tts.g.a;
        com.yunke.tts.TTSSynthesisScheduler v4_0 = v3_4.a(p27, p21, p22, p23);
        v0_1.m = v4_0;
        kotlinx.coroutines.m0 v15_1 = v1_7;
        long v13_1 = v3_4;
        com.yunke.tts.ITTSClient v14 = v4_0;
        kotlinx.coroutines.flow.y v1_9 = new com.yunke.tts.TTSCacheManager(p20, 0, 0, 6, 0);
        v0_1.n = v1_9;
        com.yunke.tts.PlaybackController v2_3 = new com.yunke.tts.TTSSynthesisScheduler(v14, v1_9, v15_1);
        v0_1.o = v2_3;
        com.yunke.tts.InterruptPhraseManager v3_6 = v13_1.a(p27, p21, p22, p23);
        v0_1.p = v3_6;
        com.yunke.tts.TTSSynthesisScheduler v4_3 = new com.yunke.tts.TTSSynthesisScheduler(v3_6, v1_9, v15_1);
        v0_1.q = v4_3;
        com.yunke.tts.InterruptPhraseManager v3_8 = com.yunke.tts.TTSAudioPlayerFactory.a.a(p20, v0_1.g.getFormat(), v0_1.g.getFormat(), v0_1.g.getSampleRate(), 1, p28);
        v0_1.r = v3_8;
        kotlinx.coroutines.m0 v6_6 = ((com.yunke.tts.ITTSAudioPlayer) v3_8.getFirst());
        v0_1.s = v6_6;
        com.yunke.tts.InterruptPhraseManager v3_10 = ((com.yunke.tts.ITTSAudioPlayer) v3_8.getSecond());
        v0_1.t = v3_10;
        kotlinx.coroutines.m0 v26_1 = v15_1;
        com.yunke.tts.PlaybackController v2_1 = new com.yunke.tts.PlaybackController(v2_3, v4_3, v6_6, v3_10, v26_1, v0_1.g.getFormat());
        kotlinx.coroutines.m0 v6_0 = v26_1;
        v0_1.u = v2_1;
        v0_1.v = new com.yunke.tts.InterruptPhraseManager(p20, v1_9, v6_0);
        v2_1.b0(p29);
        v2_1.Z(p31);
        v0_1.w = v2_1.G();
        return;
    }

    public synthetic LiveBroadcastTTSManager(android.content.Context p1, String p2, String p3, String p4, String p5, String p6, com.yunke.tts.ITTSClient$TTSConfig p7, com.yunke.tts.ITTSClient$TransportType p8, com.yunke.tts.ITTSAudioPlayer$a p9, long p10, long p12, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        this(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p12);
        return;
    }

    public static final synthetic com.yunke.tts.ITTSClient$TTSConfig a(com.yunke.tts.LiveBroadcastTTSManager p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.tts.InterruptPhraseManager b(com.yunke.tts.LiveBroadcastTTSManager p0)
    {
        return p0.v;
    }

    public static final synthetic com.yunke.tts.PlaybackController c(com.yunke.tts.LiveBroadcastTTSManager p0)
    {
        return p0.u;
    }

    public static final synthetic String d(com.yunke.tts.LiveBroadcastTTSManager p0)
    {
        return p0.e;
    }

    public static final synthetic String e(com.yunke.tts.LiveBroadcastTTSManager p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.tts.ITTSClient f(com.yunke.tts.LiveBroadcastTTSManager p0)
    {
        return p0.m;
    }

    public static synthetic void h(com.yunke.tts.LiveBroadcastTTSManager p1, String p2, String p3, boolean p4, boolean p5, j4.l p6, int p7, Object p8)
    {
        if ((p7 & 4) != 0) {
            p4 = 1;
        }
        if ((p7 & 8) != 0) {
            p5 = 1;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        p1.g(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic void j(com.yunke.tts.LiveBroadcastTTSManager p6, String p7, com.yunke.tts.InterruptPriority p8, String p9, String p10, j4.l p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = com.yunke.tts.InterruptPriority.IMMEDIATE;
        }
        String v3;
        if ((p12 & 4) == 0) {
            v3 = p9;
        } else {
            v3 = 0;
        }
        String v4;
        if ((p12 & 8) == 0) {
            v4 = p10;
        } else {
            v4 = 0;
        }
        j4.l v5;
        if ((p12 & 16) == 0) {
            v5 = p11;
        } else {
            v5 = 0;
        }
        p6.i(p7, p8, v3, v4, v5);
        return;
    }

    public static synthetic void v(com.yunke.tts.LiveBroadcastTTSManager p1, j4.p p2, j4.p p3, j4.a p4, j4.l p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        p1.u(p2, p3, p4, p5);
        return;
    }

    public static synthetic void y(com.yunke.tts.LiveBroadcastTTSManager p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.x(p1, p2);
        return;
    }

    public final Object A(String p22, String p23, String p24, kotlin.coroutines.c p25)
    {
        Object v1_4 = com.yunke.tts.TextSegmenter.f(new com.yunke.tts.TextSegmenter(), p22, 0, 2, 0);
        java.util.ArrayList v3_0 = new java.util.ArrayList(kotlin.collections.p.t(v1_4, 10));
        Object v1_1 = v1_4.iterator();
        while (v1_1.hasNext()) {
            v3_0.add(((com.yunke.tts.TextSegmenter$b) v1_1.next()).e());
        }
        kotlin.l v0_2 = com.yunke.tts.TTSCacheManager.x(this.n, v3_0, p23, p24, this.m, 0, com.yunke.tts.ITTSClient$TTSConfig.copy$default(this.g, p23, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2046, 0), p25, 16, 0);
        if (v0_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v0_2;
        }
    }

    public final void g(String p17, String p18, boolean p19, boolean p20, j4.l p21)
    {
        int v7_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "userName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "answer");
        com.yunke.tts.f v3_0 = 0;
        if (!p19) {
            v7_1 = 0;
        } else {
            v7_1 = com.yunke.tts.InterruptPhraseManager.j(this.v, com.yunke.tts.PrefixType.ANSWER_QUESTION, 0, kotlin.collections.d0.f(kotlin.f.a("userName", p17)), 200, 2, 0);
        }
        if (p20) {
            v3_0 = com.yunke.tts.InterruptPhraseManager.m(this.v, com.yunke.tts.SuffixType.CONTINUE_SCRIPT, 0, 0, 300, 6, 0);
        }
        this.u.T(com.yunke.tts.InterruptRequest$Companion.afterSentence$default(com.yunke.tts.InterruptRequest.Companion, p18, this.e, v7_1, v3_0, 0, 0, p21, 48, 0));
        return;
    }

    public final void i(String p15, com.yunke.tts.InterruptPriority p16, String p17, String p18, j4.l p19)
    {
        int v6_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "priority");
        if (p17 == null) {
            v6_1 = 0;
        } else {
            v6_1 = new com.yunke.tts.e(p17, com.yunke.tts.PrefixType.CUSTOM, 0, 4, 0);
        }
        int v7_0;
        if (p18 == null) {
            v7_0 = 0;
        } else {
            v7_0 = new com.yunke.tts.f(p18, com.yunke.tts.SuffixType.CUSTOM, 0, 4, 0);
        }
        int v8_2 = System.currentTimeMillis();
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("custom_");
        v0_3.append(v8_2);
        this.u.T(new com.yunke.tts.InterruptRequest(v0_3.toString(), p15, p16, this.e, v6_1, v7_0, 0, 0, 0, p19, 448, 0));
        return;
    }

    public final int k()
    {
        return this.u.E();
    }

    public final kotlinx.coroutines.flow.y l()
    {
        return this.w;
    }

    public final int m()
    {
        return this.u.H();
    }

    public final kotlinx.coroutines.u1 n()
    {
        return kotlinx.coroutines.g.b(this.l, 0, 0, new com.yunke.tts.LiveBroadcastTTSManager$initialize$1(this, 0), 3, 0);
    }

    public final Object o(long p2, kotlin.coroutines.c p4)
    {
        kotlin.l v1_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.tts.LiveBroadcastTTSManager$initializeAndWait$2(this, 0), p4);
        if (v1_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v1_2;
        }
    }

    public final Object p(String p23, Long p24, Long p25, java.util.Map p26, com.yunke.tts.InterruptPriority p27, j4.l p28, kotlin.coroutines.c p29)
    {
        com.yunke.tts.e v3_3;
        j4.l v1_0 = p26;
        if (!(p29 instanceof com.yunke.tts.LiveBroadcastTTSManager$interruptWithPhraseIds$1)) {
            v3_3 = new com.yunke.tts.LiveBroadcastTTSManager$interruptWithPhraseIds$1(this, p29);
        } else {
            v3_3 = ((com.yunke.tts.LiveBroadcastTTSManager$interruptWithPhraseIds$1) p29);
            String v4_5 = ((com.yunke.tts.LiveBroadcastTTSManager$interruptWithPhraseIds$1) p29).label;
            if ((v4_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.LiveBroadcastTTSManager$interruptWithPhraseIds$1) p29).label = (v4_5 - -2147483648);
            }
        }
        String v11_0;
        String v11_1;
        String v5_1;
        com.yunke.tts.InterruptPriority v12;
        String v13_1;
        j4.l v1_2;
        String v10_1;
        com.yunke.tts.e v3_1;
        kotlin.l v0_4;
        com.yunke.tts.InterruptRequest v9_2;
        j4.l v19;
        String v4_1;
        StringBuilder v2_2 = v3_3.result;
        String v4_4 = kotlin.coroutines.intrinsics.a.e();
        String v5_2 = v3_3.label;
        com.yunke.tts.f v8_1 = 0;
        if (v5_2 == null) {
            kotlin.e.b(v2_2);
            if (p24 == null) {
                v11_1 = p25;
                v12 = p27;
                v13_1 = p28;
                v10_1 = this;
                v9_2 = p23;
                v0_4 = 0;
                if (v11_1 == null) {
                    v11_0 = v9_2;
                    v3_1 = v10_1;
                    v19 = v13_1;
                } else {
                    com.yunke.tts.e v14_1 = v11_1.longValue();
                    StringBuilder v2_6 = v10_1.v;
                    v3_3.L$0 = v10_1;
                    v3_3.L$1 = v9_2;
                    v3_3.L$2 = v12;
                    v3_3.L$3 = v13_1;
                    v3_3.L$4 = v0_4;
                    v3_3.L$5 = 0;
                    v3_3.label = 2;
                    v2_2 = v2_6.n(v14_1, v1_0, v3_3);
                    if (v2_2 != v4_4) {
                        v5_1 = v9_2;
                        v3_1 = v10_1;
                        v4_1 = v12;
                        v1_2 = v13_1;
                        v8_1 = ((com.yunke.tts.f) v2_2);
                        v19 = v1_2;
                        v12 = v4_1;
                        v11_0 = v5_1;
                    } else {
                        return v4_4;
                    }
                }
            } else {
                com.yunke.tts.InterruptRequest v9_3 = p24.longValue();
                StringBuilder v2_4 = this.v;
                v3_3.L$0 = this;
                v3_3.L$1 = p23;
                v11_1 = p25;
                v3_3.L$2 = p25;
                v3_3.L$3 = p26;
                v12 = p27;
                v3_3.L$4 = p27;
                v13_1 = p28;
                v3_3.L$5 = p28;
                v3_3.label = 1;
                v2_2 = v2_4.k(v9_3, p26, v3_3);
                if (v2_2 != v4_4) {
                    v10_1 = this;
                    v9_2 = p23;
                    v0_4 = ((com.yunke.tts.e) v2_2);
                }
            }
        } else {
            if (v5_2 == 1) {
                kotlin.l v0_6 = ((j4.l) v3_3.L$5);
                j4.l v1_4 = ((com.yunke.tts.InterruptPriority) v3_3.L$4);
                String v5_6 = ((java.util.Map) v3_3.L$3);
                Long v7_2 = ((Long) v3_3.L$2);
                v9_2 = ((String) v3_3.L$1);
                v10_1 = ((com.yunke.tts.LiveBroadcastTTSManager) v3_3.L$0);
                kotlin.e.b(v2_2);
                v13_1 = v0_6;
                v12 = v1_4;
                v1_0 = v5_6;
                v11_1 = v7_2;
            } else {
                if (v5_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = ((com.yunke.tts.e) v3_3.L$4);
                    v1_2 = ((j4.l) v3_3.L$3);
                    v4_1 = ((com.yunke.tts.InterruptPriority) v3_3.L$2);
                    v5_1 = ((String) v3_3.L$1);
                    v3_1 = ((com.yunke.tts.LiveBroadcastTTSManager) v3_3.L$0);
                    kotlin.e.b(v2_2);
                }
            }
        }
        com.yunke.tts.e v14_0 = v0_4;
        com.yunke.tts.f v15 = v8_1;
        kotlin.l v0_1 = System.currentTimeMillis();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("phrase_");
        v2_1.append(v0_1);
        v3_1.u.T(new com.yunke.tts.InterruptRequest(v2_1.toString(), v11_0, v12, v3_1.e, v14_0, v15, 0, 0, 0, v19, 448, 0));
        return kotlin.l.a;
    }

    public final void q()
    {
        this.u.S();
        this.o.i();
        this.q.i();
        this.p.release();
        this.s.release();
        this.t.release();
        return;
    }

    public final void r(kotlinx.coroutines.r0 p2)
    {
        this.u.y();
        this.u.x();
        this.u.U(p2);
        return;
    }

    public final void s(String p7)
    {
        kotlinx.coroutines.g.b(this.l, 0, 0, new com.yunke.tts.LiveBroadcastTTSManager$resumeWithContinueSuffix$1(this, p7, 0), 3, 0);
        return;
    }

    public final void t(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        this.u.Y(p2);
        return;
    }

    public final void u(j4.p p1, j4.p p2, j4.a p3, j4.l p4)
    {
        this.u.a0(p1, p2, p3, p4);
        return;
    }

    public final void w(float p3)
    {
        float v3_1 = kotlin.ranges.a.k(p3, 0, 1065353216);
        this.s.setVolume(v3_1);
        this.t.setVolume(v3_1);
        return;
    }

    public final void x(String p19, int p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "script");
        String v5_0 = this.e;
        this.u.d0(p19, v5_0, this.f, p20, com.yunke.tts.ITTSClient$TTSConfig.copy$default(this.g, v5_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2046, 0));
        return;
    }

    public final void z()
    {
        this.u.f0();
        return;
    }
}
