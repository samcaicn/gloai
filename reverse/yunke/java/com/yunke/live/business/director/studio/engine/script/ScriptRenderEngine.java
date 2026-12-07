package com.yunke.live.business.director.studio.engine.script;
public final class ScriptRenderEngine extends com.yunke.live.business.director.studio.engine.BaseRenderEngine implements com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge$a {
    public static final com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$Companion Companion;
    public final kotlinx.coroutines.flow.y A;
    public volatile String B;
    public volatile long C;
    public volatile int D;
    public Integer E;
    public Integer F;
    public int G;
    public int H;
    public final com.yunke.live.business.director.studio.engine.script.InteractiveSpeechManager I;
    public com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase f;
    public kotlinx.coroutines.u1 g;
    public volatile long h;
    public volatile kotlin.Pair i;
    public volatile String j;
    public volatile kotlin.Pair k;
    public int l;
    public int m;
    public java.util.List n;
    public final android.os.Handler o;
    public final kotlinx.coroutines.m0 p;
    public final kotlin.c q;
    public com.yunke.tts.LiveBroadcastTTSManager r;
    public String s;
    public kotlinx.coroutines.u1 t;
    public kotlinx.coroutines.u1 u;
    public kotlinx.coroutines.u1 v;
    public kotlinx.coroutines.u1 w;
    public kotlinx.coroutines.u1 x;
    public final java.util.concurrent.atomic.AtomicBoolean y;
    public final kotlinx.coroutines.flow.q z;

    static ScriptRenderEngine()
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Companion = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$Companion(0);
        return;
    }

    public ScriptRenderEngine(com.yunke.live.business.director.studio.d p2, com.yunke.api.live.model.RenderFormat p3, com.lansosdk.box.LSOLayerRender p4, com.yunke.api.studio.model.ScriptComponent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programHost");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "component");
        super(p2, p3, p4, p5);
        super.f = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.NORMAL;
        super.n = kotlin.collections.o.j();
        super.o = new android.os.Handler(android.os.Looper.getMainLooper());
        super.p = kotlinx.coroutines.n0.a(kotlinx.coroutines.m2.b(0, 1, 0).plus(kotlinx.coroutines.x0.a()));
        super.q = kotlin.d.a(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$liveApi$2.INSTANCE);
        super.y = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.live.business.director.studio.engine.script.InteractiveSpeechManager v2_13 = kotlinx.coroutines.flow.z.a(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.UNAVAILABLE);
        super.z = v2_13;
        super.A = kotlinx.coroutines.flow.e.b(v2_13);
        super.I = new com.yunke.live.business.director.studio.engine.script.InteractiveSpeechManager();
        return;
    }

    public static final synthetic int A(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.G;
    }

    public static final synthetic com.yunke.live.business.director.studio.engine.script.InteractiveSpeechManager B(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.I;
    }

    public static final synthetic Integer C(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.F;
    }

    public static final synthetic Integer D(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.E;
    }

    public static final synthetic com.yunke.live.data.b E(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.H0();
    }

    public static final synthetic kotlinx.coroutines.u1 F(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.t;
    }

    public static final synthetic long G(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p2)
    {
        return p2.C;
    }

    public static final synthetic java.util.List H(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.n;
    }

    public static final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase I(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.f;
    }

    public static final synthetic long J(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p2)
    {
        return p2.h;
    }

    public static final synthetic kotlinx.coroutines.u1 K(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.g;
    }

    public static final synthetic int L(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.m;
    }

    public static final synthetic int M(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.l;
    }

    public static final synthetic com.yunke.api.studio.model.ScriptComponent N(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.J0();
    }

    public static final synthetic Object O(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, kotlin.coroutines.c p1)
    {
        return p0.K0(p1);
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean P(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.y;
    }

    public static final void P0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        kotlinx.coroutines.g.b(p7.p, 0, 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$init$1$1(p7, 0), 3, 0);
        return;
    }

    public static final synthetic String Q(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.L0();
    }

    public static final synthetic int R(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.H;
    }

    public static final synthetic com.yunke.tts.LiveBroadcastTTSManager S(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.r;
    }

    public static final synthetic kotlinx.coroutines.u1 T(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.x;
    }

    public static final synthetic kotlinx.coroutines.flow.q U(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.z;
    }

    public static final synthetic void V(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, com.yunke.tts.LiveBroadcastTTSManager p1, Throwable p2)
    {
        p0.M0(p1, p2);
        return;
    }

    public static final synthetic void W(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        p0.O0();
        return;
    }

    public static final synthetic void X(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, String p1, String p2, String p3, String p4, String p5)
    {
        p0.Q0(p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic Object Y(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, int p1, int p2, kotlin.coroutines.c p3)
    {
        return p0.T0(p1, p2, p3);
    }

    public static final synthetic Object Z(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, int p1, kotlin.coroutines.c p2)
    {
        return p0.U0(p1, p2);
    }

    public static final synthetic void a0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, int p1)
    {
        p0.V0(p1);
        return;
    }

    public static final synthetic void b0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, int p1, int p2)
    {
        p0.Z0(p1, p2);
        return;
    }

    public static final synthetic void c0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, int p1, int p2)
    {
        p0.f1(p1, p2);
        return;
    }

    public static final void c1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.d1();
        return;
    }

    public static final synthetic Object d0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, int p1, int p2, boolean p3, kotlin.coroutines.c p4)
    {
        return p0.g1(p1, p2, p3, p4);
    }

    public static final synthetic void e0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, int p1)
    {
        p0.D = p1;
        return;
    }

    public static final void e1(com.yunke.tts.LiveBroadcastTTSManager p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$manager");
        p1.s(p2);
        return;
    }

    public static final synthetic void f0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, String p1)
    {
        p0.s = p1;
        return;
    }

    public static final synthetic void g0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, Integer p1)
    {
        p0.F = p1;
        return;
    }

    public static final synthetic void h0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, Integer p1)
    {
        p0.E = p1;
        return;
    }

    public static synthetic Object h1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, int p1, int p2, boolean p3, kotlin.coroutines.c p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.g1(p1, p2, p3, p4);
    }

    public static final synthetic void i0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, kotlinx.coroutines.u1 p1)
    {
        p0.t = p1;
        return;
    }

    public static final synthetic void j0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, String p1)
    {
        p0.B = p1;
        return;
    }

    public static final void j1(StringBuilder p2, java.util.List p3)
    {
        if (p2.length() > 0) {
            String v0_1 = p2.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "toString(...)");
            p3.add(v0_1);
            kotlin.text.p.i(p2);
        }
        return;
    }

    public static final synthetic void k0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, java.util.List p1)
    {
        p0.n = p1;
        return;
    }

    public static final synthetic void l0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, kotlin.Pair p1)
    {
        p0.k = p1;
        return;
    }

    public static final synthetic void m0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, int p1)
    {
        p0.m = p1;
        return;
    }

    public static final synthetic void n0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, int p1)
    {
        p0.l = p1;
        return;
    }

    public static final synthetic void o0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, kotlin.Pair p1)
    {
        p0.i = p1;
        return;
    }

    public static synthetic void p(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.P0(p0);
        return;
    }

    public static final synthetic void p0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, String p1)
    {
        p0.j = p1;
        return;
    }

    public static synthetic void q(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.c1(p0);
        return;
    }

    public static final synthetic void q0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, int p1)
    {
        p0.H = p1;
        return;
    }

    public static synthetic void r(com.yunke.tts.LiveBroadcastTTSManager p0, String p1)
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.e1(p0, p1);
        return;
    }

    public static final synthetic void r0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, kotlinx.coroutines.u1 p1)
    {
        p0.x = p1;
        return;
    }

    public static final synthetic com.yunke.live.model.PausePhrasesRequest s(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, com.yunke.tts.LiveBroadcastTTSManager p1)
    {
        return p0.x0(p1);
    }

    public static final synthetic java.util.List s0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, String p1)
    {
        return p0.i1(p1);
    }

    public static final synthetic Object t(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, kotlin.coroutines.c p1)
    {
        return p0.z0(p1);
    }

    public static final synthetic Object t0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, boolean p1, String p2, kotlin.coroutines.c p3)
    {
        return p0.k1(p1, p2, p3);
    }

    public static final synthetic Object u(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, int p1, kotlin.coroutines.c p2)
    {
        return p0.C0(p1, p2);
    }

    public static final synthetic void u0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, String p1, int p2, String p3)
    {
        p0.l1(p1, p2, p3);
        return;
    }

    public static final synthetic Object v(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, com.yunke.live.model.PausePhrasesRequest p1, kotlin.coroutines.c p2)
    {
        return p0.D0(p1, p2);
    }

    public static final synthetic String v0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, int p1, int p2)
    {
        return p0.m1(p1, p2);
    }

    public static final synthetic Object w(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, String p1, kotlin.coroutines.c p2)
    {
        return p0.E0(p1, p2);
    }

    public static final synthetic void w0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, String p1)
    {
        p0.n1(p1);
        return;
    }

    public static final synthetic Object x(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, kotlin.coroutines.c p1)
    {
        return p0.F0(p1);
    }

    public static final synthetic Object y(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0, kotlin.coroutines.c p1)
    {
        return p0.G0(p1);
    }

    public static final synthetic int z(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p0)
    {
        return p0.D;
    }

    public final void A0()
    {
        this.i = 0;
        this.j = 0;
        this.k = 0;
        return;
    }

    public final void B0(int p8)
    {
        int v8_1;
        if (!this.J0().isLoop()) {
            v8_1 = (p8 + 1);
            if (v8_1 >= this.H) {
                v8_1 = -1;
            }
        } else {
            v8_1 = ((p8 + 1) % this.H);
        }
        if (v8_1 >= 0) {
            this.G = v8_1;
            kotlinx.coroutines.g.b(this.p, 0, 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$continueNormalScriptChainAfter$1(this, 0), 3, 0);
            return;
        } else {
            int v8_5 = new Object[0];
            timber.log.Timber.a.v("ScriptRenderEngine").a("所有剧本播放完成，非循环模式停止播放", v8_5);
            return;
        }
    }

    public final Object C0(int p5, kotlin.coroutines.c p6)
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$enterPolishSegmentsPhaseAfterRawRound$1 v0_2;
        if (!(p6 instanceof com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$enterPolishSegmentsPhaseAfterRawRound$1)) {
            v0_2 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$enterPolishSegmentsPhaseAfterRawRound$1(this, p6);
        } else {
            v0_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$enterPolishSegmentsPhaseAfterRawRound$1) p6);
            Object v1_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$enterPolishSegmentsPhaseAfterRawRound$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$enterPolishSegmentsPhaseAfterRawRound$1) p6).label = (v1_2 - -2147483648);
            }
        }
        boolean v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v6_1);
            v0_2.L$0 = this;
            v0_2.I$0 = p5;
            v0_2.label = 1;
            v6_1 = this.k1(1, "enter_polish_phase", v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                p5 = v0_2.I$0;
                this = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine) v0_2.L$0);
                kotlin.e.b(v6_1);
            }
        }
        if (!((Boolean) v6_1).booleanValue()) {
            this.B0(p5);
        }
        return kotlin.l.a;
    }

    public final Object D0(com.yunke.live.model.PausePhrasesRequest p6, kotlin.coroutines.c p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchPauseTransitionPhrases$1)) {
            v0_2 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchPauseTransitionPhrases$1(this, p7);
        } else {
            v0_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchPauseTransitionPhrases$1) p7);
            Object v1_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchPauseTransitionPhrases$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchPauseTransitionPhrases$1) p7).label = (v1_2 - -2147483648);
            }
        }
        int v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        try {
            if (v2_0 == 0) {
                kotlin.e.b(v7_1);
                if (p6 != null) {
                    int v7_3 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchPauseTransitionPhrases$response$1(this, p6, 0);
                    v0_2.L$0 = this;
                    v0_2.label = 1;
                    v7_1 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v7_3, v0_2, 1, 0);
                    if (v7_1 == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.f.a(0, 0);
                }
            } else {
                if (v2_0 != 1) {
                    kotlin.Pair v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    this = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine) v0_2.L$0);
                    kotlin.e.b(v7_1);
                }
            }
        } catch (kotlin.Pair v5_4) {
            int v7_8 = new Object[0];
            timber.log.Timber.a.v("ScriptRenderEngine").f(v5_4, "获取暂停剧本衔接词失败", v7_8);
            return kotlin.f.a(0, 0);
        }
        String v6_2;
        int v7_4 = ((com.yunke.live.model.PausePhrasesResponse) v7_1);
        if (v7_4 == 0) {
            v6_2 = 0;
        } else {
            v6_2 = v7_4.getPre_phrases();
        }
        int v7_5;
        String v6_3 = this.b1(v6_2);
        if (v7_4 == 0) {
            v7_5 = 0;
        } else {
            v7_5 = v7_4.getPost_phrases();
        }
        return kotlin.f.a(v6_3, this.b1(v7_5));
    }

    public final Object E0(String p6, kotlin.coroutines.c p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchPolishedText$1)) {
            v0_2 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchPolishedText$1(this, p7);
        } else {
            v0_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchPolishedText$1) p7);
            Object v1_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchPolishedText$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchPolishedText$1) p7).label = (v1_2 - -2147483648);
            }
        }
        Object[] v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        try {
            if (v2_0 == 0) {
                kotlin.e.b(v7_1);
                if (!kotlin.text.StringsKt__StringsKt.W(p6)) {
                    Object[] v7_4 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchPolishedText$2(this, p6, 0);
                    v0_2.label = 1;
                    v7_1 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v7_4, v0_2, 1, 0);
                    if (v7_1 == v1_1) {
                        return v1_1;
                    }
                } else {
                    return 0;
                }
            } else {
                if (v2_0 != 1) {
                    int v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(v7_1);
                }
            }
        } catch (int v5_4) {
            Object[] v7_8 = new Object[0];
            timber.log.Timber.a.v("ScriptRenderEngine").f(v5_4, "润色接口异常", v7_8);
            return 0;
        }
        int v5_2;
        Object[] v7_5 = ((String) v7_1);
        if (v7_5 == null) {
            v5_2 = 0;
        } else {
            v5_2 = kotlin.text.StringsKt__StringsKt.T0(v7_5).toString();
        }
        if ((v5_2 != 0) && (v5_2.length() != 0)) {
            return v5_2;
        } else {
            return 0;
        }
    }

    public final Object F0(kotlin.coroutines.c p22)
    {
        String v3_1;
        Object v0_0 = this;
        if (!(p22 instanceof com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$1)) {
            v3_1 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$1(this, p22);
        } else {
            v3_1 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$1) p22);
            String v4_3 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$1) p22).label;
            if ((v4_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$1) p22).label = (v4_3 - -2147483648);
            }
        }
        int v18;
        com.yunke.api.home.model.SpeakInfo v16;
        String v13_0;
        boolean v5_7;
        String v17;
        int v1_2 = v3_1.result;
        String v4_1 = kotlin.coroutines.intrinsics.a.e();
        boolean v5_3 = v3_1.label;
        if (!v5_3) {
            kotlin.e.b(v1_2);
            int v1_28 = this.J0().getScriptVoiceId();
            if (v1_28 != 0) {
                boolean v5_5 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$speakDetail$1(this, v1_28, 0);
                v3_1.L$0 = this;
                v3_1.L$1 = v1_28;
                v3_1.label = 1;
                boolean v5_6 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v5_5, v3_1, 1, 0);
                if (v5_6 != v4_1) {
                    v5_7 = v1_28;
                    v1_2 = v5_6;
                    int v1_36 = ((com.yunke.api.home.model.SpeakInfo) v1_2);
                    if (v1_36 != 0) {
                        v0_0.J0().setVoiceVersion(v1_36.getVersion());
                        v0_0.J0().setVoiceResourceId(v1_36.getResourceId());
                        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$7 v12_8 = timber.log.Timber.a.v("ScriptRenderEngine");
                        String v13_4 = v0_0.J0().getScriptId();
                        int v14_1 = v1_36.getVersion();
                        int v1_37 = v1_36.getResourceId();
                        int v15_2 = new StringBuilder();
                        v15_2.append("ScriptRenderEngine 已更新音色信息, scriptId=");
                        v15_2.append(v13_4);
                        v15_2.append(", voiceVersion=");
                        v15_2.append(v14_1);
                        v15_2.append(", voiceResourceId=");
                        v15_2.append(v1_37);
                        int v6_7 = new Object[0];
                        v12_8.a(v15_2.toString(), v6_7);
                    }
                    int v1_1 = v0_0.J0().getVoiceResourceId();
                    if (v1_1 != 0) {
                        int v6_1 = v0_0.J0().getVoiceVersion();
                        if (v6_1 == 0) {
                            v6_1 = "V1";
                        } else {
                            if (kotlin.text.StringsKt__StringsKt.W(v6_1)) {
                                v6_1 = 0;
                            }
                            if (v6_1 == 0) {
                            }
                        }
                        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$7 v12_2 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$ttsInfo$1(v0_0, 0);
                        v3_1.L$0 = v0_0;
                        v3_1.L$1 = v5_7;
                        v3_1.L$2 = v1_1;
                        v3_1.L$3 = v6_1;
                        v3_1.label = 2;
                        Object v7_0 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v12_2, v3_1, 1, 0);
                        if (v7_0 != v4_1) {
                            v13_0 = v0_0;
                            v17 = v1_1;
                            v16 = v5_7;
                            v18 = v6_1;
                            v1_2 = v7_0;
                            int v1_4 = ((com.yunke.live.model.info.TTSInfo) v1_2);
                            if (v1_4 != 0) {
                                Object v0_6 = v1_4.getData();
                                if ((v0_6 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_6))) {
                                    int v1_7 = com.yunke.base.data.d.a.i();
                                    if (v1_7 != 0) {
                                        Object v0_7 = com.yunke.base.utils.b.a(v0_6, v1_7);
                                        if (v0_7 != null) {
                                            int v14_0;
                                            int v1_9 = new org.json.JSONObject(v0_7);
                                            Object v0_9 = v1_9.optString("APP_ID", "");
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
                                            if (kotlin.text.StringsKt__StringsKt.W(v0_9)) {
                                                v14_0 = 0;
                                            } else {
                                                v14_0 = v0_9;
                                            }
                                            if (v14_0 != 0) {
                                                int v15_0;
                                                Object v0_11 = v1_9.optString("ACCESS_TOKEN", "");
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_11);
                                                if (kotlin.text.StringsKt__StringsKt.W(v0_11)) {
                                                    v15_0 = 0;
                                                } else {
                                                    v15_0 = v0_11;
                                                }
                                                if (v15_0 != 0) {
                                                    Object v0_12 = kotlinx.coroutines.x0.c();
                                                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$7 v12_4 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$7(v13_0, v14_0, v15_0, v16, v17, v18, 0);
                                                    v3_1.L$0 = 0;
                                                    v3_1.L$1 = 0;
                                                    v3_1.L$2 = 0;
                                                    v3_1.L$3 = 0;
                                                    v3_1.label = 3;
                                                    if (kotlinx.coroutines.g.e(v0_12, v12_4, v3_1) == v4_1) {
                                                        return v4_1;
                                                    }
                                                } else {
                                                    Object v0_15 = timber.log.Timber.a.v("ScriptRenderEngine");
                                                    int v1_13 = v13_0.J0().getScriptId();
                                                    Object[] v2_3 = new StringBuilder();
                                                    v2_3.append("ScriptRenderEngine 解密结果缺少 ACCESS_TOKEN, scriptId=");
                                                    v2_3.append(v1_13);
                                                    Object[] v2_4 = new Object[0];
                                                    v0_15.d(v2_3.toString(), v2_4);
                                                    return kotlin.l.a;
                                                }
                                            } else {
                                                Object v0_18 = timber.log.Timber.a.v("ScriptRenderEngine");
                                                int v1_16 = v13_0.J0().getScriptId();
                                                Object[] v2_6 = new StringBuilder();
                                                v2_6.append("ScriptRenderEngine 解密结果缺少 APP_ID, scriptId=");
                                                v2_6.append(v1_16);
                                                Object[] v2_7 = new Object[0];
                                                v0_18.d(v2_6.toString(), v2_7);
                                                return kotlin.l.a;
                                            }
                                        } else {
                                            Object v0_23 = timber.log.Timber.a.v("ScriptRenderEngine");
                                            int v1_21 = v13_0.J0().getScriptId();
                                            Object[] v2_12 = new StringBuilder();
                                            v2_12.append("ScriptRenderEngine 解密 TTS 配置失败, scriptId=");
                                            v2_12.append(v1_21);
                                            Object[] v2_13 = new Object[0];
                                            v0_23.d(v2_12.toString(), v2_13);
                                            return kotlin.l.a;
                                        }
                                    } else {
                                        Object v0_26 = timber.log.Timber.a.v("ScriptRenderEngine");
                                        int v1_25 = v13_0.J0().getScriptId();
                                        Object[] v2_15 = new StringBuilder();
                                        v2_15.append("ScriptRenderEngine token 为空，无法解密 TTS 配置, scriptId=");
                                        v2_15.append(v1_25);
                                        Object[] v2_16 = new Object[0];
                                        v0_26.d(v2_15.toString(), v2_16);
                                        return kotlin.l.a;
                                    }
                                } else {
                                    Object v0_29 = timber.log.Timber.a.v("ScriptRenderEngine");
                                    int v1_29 = v13_0.J0().getScriptId();
                                    Object[] v2_18 = new StringBuilder();
                                    v2_18.append("ScriptRenderEngine TTSInfo.data 为空, scriptId=");
                                    v2_18.append(v1_29);
                                    Object[] v2_19 = new Object[0];
                                    v0_29.d(v2_18.toString(), v2_19);
                                    return kotlin.l.a;
                                }
                            } else {
                                Object v0_32 = timber.log.Timber.a.v("ScriptRenderEngine");
                                int v1_32 = v13_0.J0().getScriptId();
                                Object[] v2_21 = new StringBuilder();
                                v2_21.append("ScriptRenderEngine 获取 TTS 配置失败, scriptId=");
                                v2_21.append(v1_32);
                                Object[] v2_22 = new Object[0];
                                v0_32.d(v2_21.toString(), v2_22);
                                return kotlin.l.a;
                            }
                        }
                    } else {
                        int v1_3 = new Object[0];
                        timber.log.Timber.a.v("ScriptRenderEngine").r("ScriptRenderEngine resourceId 为空，跳过实时 TTS", v1_3);
                        return kotlin.l.a;
                    }
                }
            } else {
                int v1_35 = new Object[0];
                timber.log.Timber.a.v("ScriptRenderEngine").r("ScriptRenderEngine speakerId 为空，跳过实时 TTS", v1_35);
                return kotlin.l.a;
            }
        } else {
            if (v5_3 == 1) {
                Object v0_41 = ((String) v3_1.L$1);
                boolean v5_9 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine) v3_1.L$0);
                kotlin.e.b(v1_2);
                v5_7 = v0_41;
                v0_0 = v5_9;
            } else {
                if (v5_3 == 2) {
                    Object v0_5 = ((String) v3_1.L$3);
                    boolean v5_1 = ((String) v3_1.L$2);
                    Object v7_2 = ((String) v3_1.L$1);
                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v8_1 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine) v3_1.L$0);
                    kotlin.e.b(v1_2);
                    v18 = v0_5;
                    v17 = v5_1;
                    v16 = v7_2;
                    v13_0 = v8_1;
                } else {
                    if (v5_3 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.e.b(v1_2);
                    }
                }
            }
        }
        return kotlin.l.a;
    }

    public final Object G0(kotlin.coroutines.c p10)
    {
        String v0_3;
        if (!(p10 instanceof com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$finishEntirePolishRoundAndMaybeLoop$1)) {
            v0_3 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$finishEntirePolishRoundAndMaybeLoop$1(this, p10);
        } else {
            v0_3 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$finishEntirePolishRoundAndMaybeLoop$1) p10);
            Object v1_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$finishEntirePolishRoundAndMaybeLoop$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$finishEntirePolishRoundAndMaybeLoop$1) p10).label = (v1_2 - -2147483648);
            }
        }
        Object v10_2 = v0_3.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.a2 v2_2 = v0_3.label;
        if (v2_2 == null) {
            kotlin.e.b(v10_2);
            this.f = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.NORMAL;
            this.A0();
            this.n = kotlin.collections.o.j();
            Object v10_6 = this.g;
            if (v10_6 != null) {
                kotlinx.coroutines.u1$a.b(v10_6, 0, 1, 0);
            }
            this.g = 0;
            if ((this.J0().isLoop()) || (this.J0().getAutoPolishScript())) {
                if ((!this.J0().getAutoPolishScript()) || (this.J0().getPlayOriginalScript())) {
                    this.G = 0;
                    v0_3.L$0 = this;
                    v0_3.label = 2;
                    v10_2 = this.U0(0, v0_3);
                    if (v10_2 != v1_1) {
                        Object v10_20 = ((String) v10_2);
                        if ((v10_20 != null) && (!kotlin.text.StringsKt__StringsKt.W(v10_20))) {
                            this.s = v10_20;
                            kotlinx.coroutines.a2 v2_1 = kotlinx.coroutines.x0.c();
                            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$finishEntirePolishRoundAndMaybeLoop$2 v4_1 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$finishEntirePolishRoundAndMaybeLoop$2(this, v10_20, 0);
                            v0_3.L$0 = 0;
                            v0_3.label = 3;
                            if (kotlinx.coroutines.g.e(v2_1, v4_1, v0_3) == v1_1) {
                                return v1_1;
                            }
                        } else {
                            Object v10_1 = new Object[0];
                            timber.log.Timber.a.v("ScriptRenderEngine").r("循环回到首个原始剧本失败", v10_1);
                            return kotlin.l.a;
                        }
                    }
                } else {
                    v0_3.label = 1;
                    v10_2 = this.k1(1, "restart_polish_round", v0_3);
                    if (v10_2 != v1_1) {
                        if (((Boolean) v10_2).booleanValue()) {
                            Object v10_18 = new Object[0];
                            timber.log.Timber.a.v("ScriptRenderEngine").a("润色整轮结束，继续下一轮润色（跳过原剧本）", v10_18);
                        } else {
                            Object v10_19 = new Object[0];
                            timber.log.Timber.a.v("ScriptRenderEngine").r("润色整轮结束，重启润色轮失败", v10_19);
                        }
                        return kotlin.l.a;
                    }
                }
            } else {
                Object v10_16 = new Object[0];
                timber.log.Timber.a.v("ScriptRenderEngine").a("全部剧本润色轮播完，非循环且无润色，结束播放", v10_16);
                return kotlin.l.a;
            }
        } else {
            if (v2_2 == 1) {
                kotlin.e.b(v10_2);
            } else {
                if (v2_2 == 2) {
                    this = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine) v0_3.L$0);
                    kotlin.e.b(v10_2);
                } else {
                    if (v2_2 != 3) {
                        Object v9_5 = new IllegalStateException;
                        v9_5("call to \'resume\' before \'invoke\' with coroutine");
                        throw v9_5;
                    } else {
                        kotlin.e.b(v10_2);
                    }
                }
            }
        }
        return kotlin.l.a;
    }

    public final com.yunke.live.data.b H0()
    {
        return ((com.yunke.live.data.b) this.q.getValue());
    }

    public final kotlin.Pair I0(int p2, int p3)
    {
        int v3_1 = (p3 + 1);
        if ((v3_1 >= this.n.size()) || (p2 != this.l)) {
            Integer v2_4 = (p2 + 1);
            if (v2_4 >= this.H) {
                return 0;
            } else {
                return kotlin.f.a(Integer.valueOf(v2_4), Integer.valueOf(0));
            }
        } else {
            return kotlin.f.a(Integer.valueOf(p2), Integer.valueOf(v3_1));
        }
    }

    public final com.yunke.api.studio.model.ScriptComponent J0()
    {
        com.yunke.api.studio.model.ScriptComponent v1_1 = this.g();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type com.yunke.api.studio.model.ScriptComponent");
        return ((com.yunke.api.studio.model.ScriptComponent) v1_1);
    }

    public final Object K0(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$getScriptCount$2(this, 0), p4);
    }

    public final String L0()
    {
        String v0_3 = this.k().e().getLiveTaskId();
        if (v0_3 == null) {
            v0_3 = "";
        }
        return v0_3;
    }

    public final void M0(com.yunke.tts.LiveBroadcastTTSManager p17, Throwable p18)
    {
        if (this.S0(p18)) {
            kotlinx.coroutines.u1 v0_0 = this.s;
            if (v0_0 != null) {
                if (kotlin.text.StringsKt__StringsKt.W(v0_0)) {
                    v0_0 = 0;
                }
                timber.log.Timber$b v9 = v0_0;
                if (v9 != null) {
                    kotlinx.coroutines.u1 v0_1 = this.x;
                    if ((v0_1 == null) || (v0_1.isActive() != 1)) {
                        kotlinx.coroutines.u1 v0_4 = (this.D + 1);
                        if (v0_4 <= 5) {
                            this.D = v0_4;
                            int v11_0 = this.p;
                            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePlaybackError$1 v13 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePlaybackError$1;
                            v13(p18, v0_4, this.y0(v0_4), kotlin.ranges.a.d(p17.k(), 0), com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v8.C, this, v9, 0);
                            this.x = kotlinx.coroutines.g.b(v11_0, 0, 0, v13, 3, 0);
                            return;
                        } else {
                            timber.log.Timber$b v2_3 = new Object[0];
                            timber.log.Timber.a.v("ScriptRenderEngine").f(p18, "TTS 自动恢复超过最大次数(5)，停止重试", v2_3);
                            return;
                        }
                    } else {
                        Object[] v1_1 = new Object[0];
                        timber.log.Timber.a.v("ScriptRenderEngine").a("已有 TTS 自动恢复任务在执行，忽略重复错误", v1_1);
                        return;
                    }
                }
            }
            timber.log.Timber$b v2_5 = new Object[0];
            timber.log.Timber.a.v("ScriptRenderEngine").t(p18, "当前剧本文本为空，无法自动恢复 TTS", v2_5);
            return;
        } else {
            timber.log.Timber$b v2_6 = new Object[0];
            timber.log.Timber.a.v("ScriptRenderEngine").t(p18, "TTS 播放错误非网络类，不触发自动恢复", v2_6);
            return;
        }
    }

    public final void N0()
    {
        kotlinx.coroutines.g.b(this.p, 0, 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePolishedSegmentPlaybackComplete$1(this, 0), 3, 0);
        return;
    }

    public final void O0()
    {
        if (this.f != com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.POLISHED_SEGMENTS) {
            int v0_1 = this.G;
            if ((v0_1 != (this.H - 1)) || (!this.J0().getAutoPolishScript())) {
                this.B0(v0_1);
                return;
            } else {
                kotlinx.coroutines.g.b(this.p, 0, 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handleScriptPlaybackComplete$1(this, v0_1, 0), 3, 0);
                return;
            }
        } else {
            this.N0();
            return;
        }
    }

    public final void Q0(String p20, String p21, String p22, String p23, String p24)
    {
        String v1_0 = this;
        int v16;
        kotlinx.coroutines.m0 v3_1 = com.yunke.base.YKAppContext.Companion.getContext();
        com.yunke.tts.TTSConfig.l(v3_1);
        String v0_1 = j3.b.a.d(this.k().e().getTaskInfo().getLivePlatform());
        if (v0_1 == null) {
            v16 = 0;
        } else {
            v16 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$a(this);
        }
        com.yunke.tts.LiveBroadcastTTSManager v2_6 = com.yunke.tts.TTSConfig.b(com.yunke.tts.TTSConfig.a, v3_1, p20, p21, p22, p23, p24, this.J0().getSpeechRate(), 0, 0, v1_0.J0().getSentencePauseMs(), v1_0.J0().getParagraphPauseMs(), v16, 384, 0);
        this.r = v2_6;
        this.R0(v2_6, v0_1);
        this.Y0(v2_6, v0_1);
        v2_6.n();
        this.I.a(v2_6);
        this.W0();
        this.X0(v2_6);
        com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.a.d(this);
        String v0_7 = this.J0().getScriptId();
        kotlinx.coroutines.m0 v3_7 = new StringBuilder();
        v3_7.append("script_");
        v3_7.append(v0_7);
        v2_6.t(v3_7.toString());
        kotlinx.coroutines.g.b(this.p, 0, 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$initTTSManagerAndStart$1(this, 0), 3, 0);
        return;
    }

    public final void R0(com.yunke.tts.LiveBroadcastTTSManager p5, boolean p6)
    {
        if ((com.yunke.live.business.HeadsetDetectionManager.a.e()) || ((!p6) || (!com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().isAudioHookStart()))) {
            com.yunke.live.business.hook.audio.AudioPCMHookManager v4_3 = 1065353216;
        } else {
            v4_3 = 0;
        }
        timber.log.Timber$b v1_1 = timber.log.Timber.a.v("ScriptRenderEngine");
        String v2_2 = new StringBuilder();
        v2_2.append("初始化TTS音量：");
        v2_2.append(v4_3);
        Object[] v3_2 = new Object[0];
        v1_1.a(v2_2.toString(), v3_2);
        p5.w(v4_3);
        if (p6) {
            com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().setPlayerAudioVolume(1065353216);
        }
        return;
    }

    public final boolean S0(Throwable p5)
    {
        int v4_2 = kotlin.sequences.SequencesKt__SequencesKt.h(p5, com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$isRecoverableTtsError$1.INSTANCE).iterator();
        while (v4_2.hasNext()) {
            boolean v5_2 = ((Throwable) v4_2.next());
            if ((!(v5_2 instanceof java.io.IOException)) && ((!(v5_2 instanceof java.net.SocketTimeoutException)) && ((!(v5_2 instanceof java.net.ConnectException)) && ((!(v5_2 instanceof java.net.UnknownHostException)) && (!(v5_2 instanceof java.net.SocketException)))))) {
                boolean v5_3 = v5_2.getMessage();
                if (v5_3) {
                    boolean v5_4 = v5_3.toLowerCase(java.util.Locale.ROOT);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "toLowerCase(...)");
                    if ((v5_4) && ((kotlin.text.StringsKt__StringsKt.K(v5_4, "network", 0, 2, 0)) || ((kotlin.text.StringsKt__StringsKt.K(v5_4, "socket", 0, 2, 0)) || ((kotlin.text.StringsKt__StringsKt.K(v5_4, "timeout", 0, 2, 0)) || ((kotlin.text.StringsKt__StringsKt.K(v5_4, "timed out", 0, 2, 0)) || ((kotlin.text.StringsKt__StringsKt.K(v5_4, "websocket", 0, 2, 0)) || ((kotlin.text.StringsKt__StringsKt.K(v5_4, "connection", 0, 2, 0)) || ((kotlin.text.StringsKt__StringsKt.K(v5_4, "broken pipe", 0, 2, 0)) || (kotlin.text.StringsKt__StringsKt.K(v5_4, "eof", 0, 2, 0)))))))))) {
                    }
                }
            }
            return 1;
        }
        return 0;
    }

    public final Object T0(int p6, int p7, kotlin.coroutines.c p8)
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadRawPolishChunk$1 v0_2;
        if (!(p8 instanceof com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadRawPolishChunk$1)) {
            v0_2 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadRawPolishChunk$1(this, p8);
        } else {
            v0_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadRawPolishChunk$1) p8);
            Object v1_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadRawPolishChunk$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadRawPolishChunk$1) p8).label = (v1_2 - -2147483648);
            }
        }
        java.util.List v5_1;
        String v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v8_1);
            if ((p6 != this.l) || (this.n.isEmpty())) {
                v0_2.L$0 = this;
                v0_2.I$0 = p7;
                v0_2.label = 1;
                v8_1 = this.U0(p6, v0_2);
                if (v8_1 != v1_1) {
                    boolean v6_2;
                    String v8_5 = ((String) v8_1);
                    if (v8_5 == null) {
                        v6_2 = 0;
                    } else {
                        v6_2 = kotlin.text.StringsKt__StringsKt.T0(v8_5).toString();
                    }
                    if (!v6_2) {
                        v6_2 = "";
                    }
                    v5_1 = this.i1(v6_2);
                } else {
                    return v1_1;
                }
            } else {
                v5_1 = this.n;
            }
        } else {
            if (v2_0 != 1) {
                java.util.List v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                p7 = v0_2.I$0;
                this = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine) v0_2.L$0);
                kotlin.e.b(v8_1);
            }
        }
        java.util.List v5_5 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.e0(v5_1, p7));
        if (v5_5 != null) {
            java.util.List v5_7 = kotlin.text.StringsKt__StringsKt.T0(v5_5).toString();
            if ((v5_7 != null) && (!kotlin.text.StringsKt__StringsKt.W(v5_7))) {
                return v5_7;
            }
        }
        return 0;
    }

    public final Object U0(int p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadScriptByIndex$2(this, p4, 0), p5);
    }

    public final void V0(int p8)
    {
        if ((this.J0().getAutoPolishScript()) && (this.J0().getPlayOriginalScript())) {
            int v0_1 = this.H;
            if ((v0_1 > 0) && (p8 == (v0_1 - 1))) {
                kotlinx.coroutines.g.b(this.p, 0, 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$maybePrefetchFirstPolishChunkWhilePlayingLastRaw$1(this, 0), 3, 0);
                return;
            }
        }
        return;
    }

    public final void W0()
    {
        this.u = kotlinx.coroutines.g.b(this.p, 0, 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeLiveStateForTTSBind$1(this, 0), 3, 0);
        return;
    }

    public final void X0(com.yunke.tts.LiveBroadcastTTSManager p10)
    {
        kotlinx.coroutines.u1 v0 = this.v;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        this.v = kotlinx.coroutines.g.b(this.p, 0, 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observePlaybackState$1(p10, this, 0), 3, 0);
        return;
    }

    public final void Y0(com.yunke.tts.LiveBroadcastTTSManager p10, boolean p11)
    {
        kotlinx.coroutines.u1 v0 = this.w;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        this.w = kotlinx.coroutines.g.b(this.p, kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeVolumeChange$1(p11, p10, 0), 2, 0);
        return;
    }

    public final void Z0(int p3, int p4)
    {
        if ((this.f == com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.POLISHED_SEGMENTS) && ((p4 > 0) && (p3 >= (p4 - 2)))) {
            this.f1(this.l, this.m);
            return;
        } else {
            return;
        }
    }

    public boolean a()
    {
        return this.y.get();
    }

    public final String a1(int p1, int p2)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, kotlin.f.a(Integer.valueOf(p1), Integer.valueOf(p2)))) {
            int v0_2;
            int v0_1 = this.j;
            if (v0_1 == 0) {
                v0_2 = 0;
            } else {
                v0_2 = kotlin.text.StringsKt__StringsKt.T0(v0_1).toString();
            }
            if ((v0_2 != 0) && (v0_2.length() != 0)) {
                return v0_2;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public kotlinx.coroutines.flow.y b()
    {
        return this.A;
    }

    public final String b1(java.util.List p5)
    {
        if (p5 == null) {
            p5 = kotlin.collections.o.j();
        }
        String v4_5 = new java.util.ArrayList;
        v4_5(kotlin.collections.p.t(p5, 10));
        java.util.ArrayList v5_3 = p5.iterator();
        while (v5_3.hasNext()) {
            v4_5.add(kotlin.text.StringsKt__StringsKt.T0(((String) v5_3.next())).toString());
        }
        java.util.ArrayList v5_2 = new java.util.ArrayList();
        int v0_1 = v4_5.size();
        int v1 = 0;
        while (v1 < v0_1) {
            Object v2 = v4_5.get(v1);
            v1++;
            if (!kotlin.text.StringsKt__StringsKt.W(((String) v2))) {
                v5_2.add(v2);
            }
        }
        if (!v5_2.isEmpty()) {
            return ((String) kotlin.collections.CollectionsKt___CollectionsKt.s0(v5_2, kotlin.random.Random.Default));
        } else {
            return 0;
        }
    }

    public void c()
    {
        com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState v0_0 = this.r;
        if (v0_0 != null) {
            com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState v2 = com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PAUSE_PENDING;
            if ((this.z.getValue() != v2) && ((this.z.getValue() != com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PAUSED) && (this.z.getValue() != com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.RESUMING))) {
                kotlinx.coroutines.v v4 = kotlinx.coroutines.x.c(0, 1, 0);
                this.B = 0;
                kotlinx.coroutines.u1 v5 = this.t;
                if (v5 != null) {
                    kotlinx.coroutines.u1$a.b(v5, 0, 1, 0);
                }
                this.t = kotlinx.coroutines.g.b(this.p, 0, 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$requestPauseAfterSentence$1(this, v0_0, v4, 0), 3, 0);
                this.y.set(1);
                this.z.setValue(v2);
                v0_0.r(v4);
            }
            return;
        } else {
            this.z.setValue(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.UNAVAILABLE);
            return;
        }
    }

    public void d()
    {
        com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState v0_0 = this.r;
        if (v0_0 != null) {
            if (this.z.getValue() == com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PAUSED) {
                String v1_3 = this.B;
                this.B = 0;
                this.z.setValue(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.RESUMING);
                this.o.post(new com.yunke.live.business.director.studio.engine.script.a(v0_0, v1_3));
                return;
            } else {
                return;
            }
        } else {
            this.y.set(0);
            this.z.setValue(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.UNAVAILABLE);
            return;
        }
    }

    public final void d1()
    {
        com.yunke.rpa.business.d.h = 0;
        this.I.i();
        com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.a.g(this);
        this.y.set(0);
        String v3_0 = this.x;
        if (v3_0 != null) {
            kotlinx.coroutines.u1$a.b(v3_0, 0, 1, 0);
        }
        this.x = 0;
        String v3_1 = this.t;
        if (v3_1 != null) {
            kotlinx.coroutines.u1$a.b(v3_1, 0, 1, 0);
        }
        this.t = 0;
        this.B = 0;
        this.z.setValue(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.UNAVAILABLE);
        this.D = 0;
        this.C = (this.C + 1);
        this.E = 0;
        this.F = 0;
        String v3_5 = this.r;
        if (v3_5 != null) {
            v3_5.q();
        }
        this.r = 0;
        timber.log.Timber$b v2_3 = timber.log.Timber.a.v("ScriptRenderEngine");
        String v3_11 = this.J0().getId();
        Object[] v4_4 = new StringBuilder();
        v4_4.append("ScriptRenderEngine TTS 管理器已释放: ");
        v4_4.append(v3_11);
        Object[] v4_5 = new Object[0];
        v2_3.a(v4_4.toString(), v4_5);
        return;
    }

    public void e(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onLayerCreated");
        timber.log.Timber$b v3_2 = timber.log.Timber.a.v("ScriptRenderEngine");
        String v2_4 = this.J0().getId();
        Object[] v0_2 = new StringBuilder();
        v0_2.append("剧本组件 ");
        v0_2.append(v2_4);
        v0_2.append(" 不需要图层");
        Object[] v0_4 = new Object[0];
        v3_2.a(v0_2.toString(), v0_4);
        return;
    }

    public final void f1(int p9, int p10)
    {
        if (this.J0().getAutoPolishScript()) {
            int v0_6 = this.I0(p9, p10);
            if (v0_6 == 0) {
                if ((!this.J0().getPlayOriginalScript()) && ((p9 == (this.H - 1)) && (p10 == kotlin.collections.o.l(this.n)))) {
                    kotlinx.coroutines.g.b(this.p, 0, 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForNextPolishSegment$2(this, 0), 3, 0);
                }
            } else {
                kotlinx.coroutines.g.b(this.p, 0, 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForNextPolishSegment$1(this, v0_6, 0), 3, 0);
                return;
            }
        }
        return;
    }

    public final Object g1(int p19, int p20, boolean p21, kotlin.coroutines.c p22)
    {
        long v4_1;
        String v1_0 = this;
        int v2 = p19;
        int v3_0 = p20;
        if (!(p22 instanceof com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForPolishSegment$1)) {
            v4_1 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForPolishSegment$1(this, p22);
        } else {
            v4_1 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForPolishSegment$1) p22);
            int v5_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForPolishSegment$1) p22).label;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForPolishSegment$1) p22).label = (v5_2 - -2147483648);
            }
        }
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForPolishSegment$1 v8 = v4_1;
        Object v0_4 = v8.result;
        Object v9 = kotlin.coroutines.intrinsics.a.e();
        long v4_2 = v8.label;
        if (v4_2 == 0) {
            kotlin.e.b(v0_4);
            if (this.J0().getAutoPolishScript()) {
                kotlin.Pair v6_1 = kotlin.f.a(d4.a.c(p19), d4.a.c(p20));
                Object v0_9 = this.a1(p19, p20);
                if (v0_9 == null) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.k, v6_1)) {
                        Object v0_14 = this.g;
                        if (v0_14 != null) {
                            kotlinx.coroutines.u1$a.b(v0_14, 0, 1, 0);
                        }
                        this.h = (this.h + 1);
                        long v4_7 = this.h;
                        this.k = v6_1;
                        kotlinx.coroutines.m0 v11_1 = this.p;
                        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForPolishSegment$job$1 v14 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForPolishSegment$job$1;
                        v14(this, p19, p20, v4_7, v6_1, 0);
                        Object v0_16 = kotlinx.coroutines.g.b(v11_1, 0, 0, v14, 3, 0);
                        this.g = v0_16;
                        if (!p21) {
                            return v1_0.m1(v2, v3_0);
                        } else {
                            v8.L$0 = this;
                            v8.I$0 = p19;
                            v8.I$1 = p20;
                            v8.label = 2;
                            if (v0_16.join(v8) != v9) {
                                return v1_0.m1(v2, v3_0);
                            }
                        }
                    } else {
                        Object v0_12 = this.g;
                        if ((v0_12 == null) || (v0_12.isActive() != 1)) {
                        } else {
                            if (!p21) {
                                return v1_0.m1(v2, v3_0);
                            } else {
                                Object v0_18 = this.g;
                                if (v0_18 == null) {
                                    return v1_0.m1(v2, v3_0);
                                } else {
                                    v8.L$0 = this;
                                    v8.I$0 = p19;
                                    v8.I$1 = p20;
                                    v8.label = 1;
                                    if (v0_18.join(v8) != v9) {
                                        return v1_0.m1(v2, v3_0);
                                    }
                                }
                            }
                        }
                    }
                    return v9;
                } else {
                    if (p21) {
                        v0_9 = this.m1(p19, p20);
                    }
                    return v0_9;
                }
            } else {
                return 0;
            }
        } else {
            if (v4_2 == 1) {
                String v1_3 = v8.I$1;
                v2 = v8.I$0;
                int v3_4 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine) v8.L$0);
                kotlin.e.b(v0_4);
                v3_0 = v1_3;
                v1_0 = v3_4;
                return v1_0.m1(v2, v3_0);
            } else {
                if (v4_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    String v1_2 = v8.I$1;
                    v2 = v8.I$0;
                    int v3_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine) v8.L$0);
                    kotlin.e.b(v0_4);
                    v3_0 = v1_2;
                    v1_0 = v3_2;
                }
            }
        }
        return v1_0.m1(v2, v3_0);
    }

    public final java.util.List i1(String p12)
    {
        String v0 = kotlin.text.StringsKt__StringsKt.T0(p12).toString();
        if (v0.length() != 0) {
            java.util.List v11_2 = kotlin.text.StringsKt__StringsKt.z0(v0, new String[] {"\r\n", "\n"}), 0, 0, 6, 0);
            java.util.ArrayList v1_2 = new java.util.ArrayList(kotlin.collections.p.t(v11_2, 10));
            java.util.List v11_3 = v11_2.iterator();
            while (v11_3.hasNext()) {
                v1_2.add(kotlin.text.StringsKt__StringsKt.T0(((String) v11_3.next())).toString());
            }
            java.util.List v11_4 = new java.util.ArrayList;
            v11_4();
            int v2_8 = v1_2.size();
            StringBuilder v4_0 = 0;
            while (v4_0 < v2_8) {
                int v5_0 = v1_2.get(v4_0);
                v4_0++;
                if (((String) v5_0).length() > 0) {
                    v11_4.add(v5_0);
                }
            }
            if (!v11_4.isEmpty()) {
                java.util.ArrayList v1_5 = new java.util.ArrayList();
                StringBuilder v4_3 = new StringBuilder();
                int v5_2 = v11_4.size();
                int v6_3 = 0;
                while (v6_3 < v5_2) {
                    int v8_1;
                    String v7_0 = v11_4.get(v6_3);
                    v6_3++;
                    String v7_1 = ((String) v7_0);
                    if (v4_3.length() != 0) {
                        v8_1 = "\n";
                    } else {
                        v8_1 = "";
                    }
                    if ((v7_1.length() + (v8_1.length() + v4_3.length())) > 500) {
                        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.j1(v4_3, v1_5);
                        if (v7_1.length() > 500) {
                            int v8_3 = 0;
                            while (v8_3 < v7_1.length()) {
                                int v9_5 = kotlin.ranges.a.h((v8_3 + 500), v7_1.length());
                                int v8_4 = v7_1.substring(v8_3, v9_5);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "substring(...)");
                                v1_5.add(v8_4);
                                v8_3 = v9_5;
                            }
                        } else {
                            v4_3.append(v7_1);
                        }
                    } else {
                        v4_3.append(v8_1);
                        v4_3.append(v7_1);
                    }
                }
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.j1(v4_3, v1_5);
                if (!v1_5.isEmpty()) {
                    return v1_5;
                } else {
                    return kotlin.collections.n.e(kotlin.text.v.d1(v0, 500));
                }
            } else {
                return kotlin.collections.n.e(kotlin.text.v.d1(v0, 500));
            }
        } else {
            return kotlin.collections.o.j();
        }
    }

    public final Object k1(boolean p12, String p13, kotlin.coroutines.c p14)
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$startPolishSegmentsPhase$1 v0_2;
        if (!(p14 instanceof com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$startPolishSegmentsPhase$1)) {
            v0_2 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$startPolishSegmentsPhase$1(this, p14);
        } else {
            v0_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$startPolishSegmentsPhase$1) p14);
            Object v1_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$startPolishSegmentsPhase$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$startPolishSegmentsPhase$1) p14).label = (v1_2 - -2147483648);
            }
        }
        Object v12_2;
        String v11_2;
        kotlinx.coroutines.a2 v13_2;
        String v14_1;
        String v14_2 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$startPolishSegmentsPhase$2 v2_3 = v0_2.label;
        if (v2_3 == null) {
            kotlin.e.b(v14_2);
            v0_2.L$0 = this;
            v0_2.L$1 = p13;
            v0_2.Z$0 = p12;
            v0_2.label = 1;
            v14_2 = this.U0(0, v0_2);
            if (v14_2 != v1_1) {
                String v14_7;
                String v14_6 = ((String) v14_2);
                if (v14_6 == null) {
                    v14_7 = 0;
                } else {
                    v14_7 = kotlin.text.StringsKt__StringsKt.T0(v14_6).toString();
                }
                if (v14_7 == null) {
                    v14_7 = "";
                }
                String v14_9 = this.i1(v14_7);
                this.n = v14_9;
                if (!v14_9.isEmpty()) {
                    this.l = 0;
                    this.m = 0;
                    String v14_13 = ((String) this.n.get(0));
                    if (p12 == null) {
                        v0_2.L$0 = this;
                        v0_2.L$1 = p13;
                        v0_2.L$2 = v14_13;
                        v0_2.label = 3;
                        Object v12_5 = this.g1(0, 0, 1, v0_2);
                        if (v12_5 != v1_1) {
                            v13_2 = this;
                            v11_2 = v14_13;
                            v14_2 = v12_5;
                            v12_2 = p13;
                            v14_1 = ((String) v14_2);
                            if (v14_1 != null) {
                                if (kotlin.text.StringsKt__StringsKt.W(v14_1)) {
                                    v14_1 = 0;
                                }
                                if (v14_1 != null) {
                                    v11_2 = v14_1;
                                }
                            }
                            if (!kotlin.text.StringsKt__StringsKt.W(v11_2)) {
                                v13_2.f = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.POLISHED_SEGMENTS;
                                v13_2.s = v11_2;
                                String v14_5 = kotlinx.coroutines.x0.c();
                                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$startPolishSegmentsPhase$2 v2_2 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$startPolishSegmentsPhase$2(v13_2, v11_2, v12_2, 0);
                                v0_2.L$0 = 0;
                                v0_2.L$1 = 0;
                                v0_2.L$2 = 0;
                                v0_2.label = 4;
                                if (kotlinx.coroutines.g.e(v14_5, v2_2, v0_2) == v1_1) {
                                    return v1_1;
                                }
                            } else {
                                Object v12_3 = new Object[0];
                                timber.log.Timber.a.v("ScriptRenderEngine").r("首块润色与原文皆空，跳过润色阶段", v12_3);
                                return d4.a.a(0);
                            }
                        }
                    } else {
                        Object v12_6 = this.g;
                        if (v12_6 != null) {
                            v0_2.L$0 = this;
                            v0_2.L$1 = p13;
                            v0_2.L$2 = v14_13;
                            v0_2.label = 2;
                            if (v12_6.join(v0_2) == v1_1) {
                                return v1_1;
                            }
                        }
                        v12_2 = p13;
                        v13_2 = this;
                        v11_2 = v14_13;
                        v14_1 = v13_2.m1(0, 0);
                    }
                } else {
                    Object v12_8 = new Object[0];
                    timber.log.Timber.a.v("ScriptRenderEngine").r("第 1 个剧本为空，跳过润色阶段", v12_8);
                    return d4.a.a(0);
                }
            }
        } else {
            if (v2_3 == 1) {
                p12 = v0_2.Z$0;
                p13 = ((String) v0_2.L$1);
                this = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine) v0_2.L$0);
                kotlin.e.b(v14_2);
            } else {
                if (v2_3 == 2) {
                    v11_2 = ((String) v0_2.L$2);
                    v12_2 = ((String) v0_2.L$1);
                    v13_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine) v0_2.L$0);
                    kotlin.e.b(v14_2);
                } else {
                    if (v2_3 == 3) {
                        v11_2 = ((String) v0_2.L$2);
                        v12_2 = ((String) v0_2.L$1);
                        v13_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine) v0_2.L$0);
                        kotlin.e.b(v14_2);
                    } else {
                        if (v2_3 != 4) {
                            String v11_7 = new IllegalStateException;
                            v11_7("call to \'resume\' before \'invoke\' with coroutine");
                            throw v11_7;
                        } else {
                            kotlin.e.b(v14_2);
                        }
                    }
                }
            }
        }
        return d4.a.a(1);
    }

    public final void l1(String p8, int p9, String p10)
    {
        String v0_0 = this.r;
        if (v0_0 != null) {
            this.C = (this.C + 1);
            v0_0.x(p8, p9);
            timber.log.Timber$b v8_1 = timber.log.Timber.a.v("ScriptRenderEngine");
            long v2_0 = this.C;
            String v7_1 = new StringBuilder;
            v7_1();
            v7_1.append("启动剧本 TTS, reason=");
            v7_1.append(p10);
            v7_1.append(", startFromIndex=");
            v7_1.append(p9);
            v7_1.append(", generation=");
            v7_1.append(v2_0);
            Object[] v9_2 = new Object[0];
            v8_1.a(v7_1.toString(), v9_2);
            return;
        } else {
            String v7_4 = timber.log.Timber.a.v("ScriptRenderEngine");
            timber.log.Timber$b v8_3 = new StringBuilder();
            v8_3.append("TTS 管理器为空，忽略启动请求: reason=");
            v8_3.append(p10);
            Object[] v9_4 = new Object[0];
            v7_4.r(v8_3.toString(), v9_4);
            return;
        }
    }

    public void m()
    {
        if (this.J0().hasScript()) {
            android.os.Handler v0_6 = timber.log.Timber.a.v("ScriptRenderEngine");
            String v2_1 = this.J0().getScriptId();
            String v3_1 = this.J0().getScriptVoiceName();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("ScriptRenderEngine init, scriptId=");
            v4_1.append(v2_1);
            v4_1.append(", scriptVoiceName=");
            v4_1.append(v3_1);
            com.yunke.live.business.director.studio.engine.script.b v1_0 = new Object[0];
            v0_6.a(v4_1.toString(), v1_0);
            this.o.post(new com.yunke.live.business.director.studio.engine.script.b(this));
            return;
        } else {
            android.os.Handler v0_4 = timber.log.Timber.a.v("ScriptRenderEngine");
            String v6_2 = this.J0().getId();
            String v2_5 = new StringBuilder();
            v2_5.append("剧本组件 ");
            v2_5.append(v6_2);
            v2_5.append(" 未选择剧本，跳过初始化");
            com.yunke.live.business.director.studio.engine.script.b v1_4 = new Object[0];
            v0_4.r(v2_5.toString(), v1_4);
            return;
        }
    }

    public final String m1(int p2, int p3)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, kotlin.f.a(Integer.valueOf(p2), Integer.valueOf(p3)))) {
            int v2_3;
            int v2_2 = this.j;
            if (v2_2 == 0) {
                v2_3 = 0;
            } else {
                v2_3 = kotlin.text.StringsKt__StringsKt.T0(v2_2).toString();
            }
            if ((v2_3 == 0) || (v2_3.length() == 0)) {
                v2_3 = 0;
            }
            this.i = 0;
            this.j = 0;
            return v2_3;
        } else {
            return 0;
        }
    }

    public void n()
    {
        timber.log.Timber$b v0_0 = this.u;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.u = 0;
        timber.log.Timber$b v0_13 = this.v;
        if (v0_13 != null) {
            kotlinx.coroutines.u1$a.b(v0_13, 0, 1, 0);
        }
        this.v = 0;
        timber.log.Timber$b v0_1 = this.w;
        if (v0_1 != null) {
            kotlinx.coroutines.u1$a.b(v0_1, 0, 1, 0);
        }
        this.w = 0;
        timber.log.Timber$b v0_2 = this.x;
        if (v0_2 != null) {
            kotlinx.coroutines.u1$a.b(v0_2, 0, 1, 0);
        }
        this.x = 0;
        timber.log.Timber$b v0_3 = this.t;
        if (v0_3 != null) {
            kotlinx.coroutines.u1$a.b(v0_3, 0, 1, 0);
        }
        this.t = 0;
        com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.a.g(this);
        this.y.set(0);
        this.B = 0;
        this.z.setValue(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.UNAVAILABLE);
        this.C = (this.C + 1);
        this.D = 0;
        this.E = 0;
        this.F = 0;
        kotlinx.coroutines.n0.c(this.p, 0, 1, 0);
        this.s = 0;
        this.G = 0;
        this.H = 0;
        this.f = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.NORMAL;
        timber.log.Timber$b v0_9 = this.g;
        if (v0_9 != null) {
            kotlinx.coroutines.u1$a.b(v0_9, 0, 1, 0);
        }
        this.g = 0;
        this.A0();
        this.h = (this.h + 1);
        this.l = 0;
        this.m = 0;
        this.n = kotlin.collections.o.j();
        kotlinx.coroutines.g.b(this.p, 0, 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$release$1(this, 0), 3, 0);
        if (kotlin.jvm.internal.Intrinsics.areEqual(Thread.currentThread(), this.o.getLooper().getThread())) {
            this.d1();
        } else {
            this.o.post(new com.yunke.live.business.director.studio.engine.script.c(this));
        }
        timber.log.Timber$b v0_18 = timber.log.Timber.a.v("ScriptRenderEngine");
        String v10_2 = this.J0().getId();
        Object[] v1_8 = new StringBuilder();
        v1_8.append("ScriptRenderEngine 已释放: ");
        v1_8.append(v10_2);
        Object[] v1_9 = new Object[0];
        v0_18.a(v1_8.toString(), v1_9);
        return;
    }

    public final void n1(String p12)
    {
        com.yunke.tts.LiveBroadcastTTSManager v1 = this.r;
        if (v1 != null) {
            String v3 = this.J0().getScriptVoiceId();
            if (v3 != null) {
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$warmupPolishChunkTts$1 v0_0 = this.J0().getVoiceVersion();
                if (v0_0 == null) {
                    v0_0 = "V1";
                } else {
                    if (kotlin.text.StringsKt__StringsKt.W(v0_0)) {
                        v0_0 = 0;
                    }
                    if (v0_0 == null) {
                    }
                }
                kotlinx.coroutines.g.b(this.p, 0, 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$warmupPolishChunkTts$1(v1, p12, v3, v0_0, 0), 3, 0);
                return;
            }
        }
        return;
    }

    public final com.yunke.live.model.PausePhrasesRequest x0(com.yunke.tts.LiveBroadcastTTSManager p6)
    {
        com.yunke.live.model.PausePhrasesRequest v5_2;
        com.yunke.live.model.PausePhrasesRequest v5_1 = this.s;
        if (v5_1 == null) {
            v5_2 = 0;
        } else {
            v5_2 = kotlin.text.StringsKt__StringsKt.T0(v5_1).toString();
        }
        String v1 = "";
        if (v5_2 == null) {
            v5_2 = "";
        }
        if (!kotlin.text.StringsKt__StringsKt.W(v5_2)) {
            com.yunke.live.model.PausePhrasesRequest v5_3 = com.yunke.tts.TextSegmenter.f(new com.yunke.tts.TextSegmenter(), v5_2, 0, 2, 0);
            if (!v5_3.isEmpty()) {
                String v2_8;
                int v6_2 = kotlin.ranges.a.l(p6.k(), 0, kotlin.collections.o.l(v5_3));
                String v2_6 = ((com.yunke.tts.TextSegmenter$b) kotlin.collections.CollectionsKt___CollectionsKt.e0(v5_3, v6_2));
                if (v2_6 == null) {
                    v2_8 = 0;
                } else {
                    String v2_7 = v2_6.e();
                    if (v2_7 == null) {
                    } else {
                        v2_8 = kotlin.text.StringsKt__StringsKt.T0(v2_7).toString();
                    }
                }
                if (v2_8 == null) {
                    v2_8 = "";
                }
                com.yunke.live.model.PausePhrasesRequest v5_8;
                com.yunke.live.model.PausePhrasesRequest v5_5 = ((com.yunke.tts.TextSegmenter$b) kotlin.collections.CollectionsKt___CollectionsKt.e0(v5_3, (v6_2 + 1)));
                if (v5_5 == null) {
                    v5_8 = 0;
                } else {
                    com.yunke.live.model.PausePhrasesRequest v5_6 = v5_5.e();
                    if (v5_6 == null) {
                    } else {
                        v5_8 = kotlin.text.StringsKt__StringsKt.T0(v5_6).toString();
                    }
                }
                if (v5_8 != null) {
                    v1 = v5_8;
                }
                if ((!kotlin.text.StringsKt__StringsKt.W(v2_8)) || (!kotlin.text.StringsKt__StringsKt.W(v1))) {
                    com.yunke.live.model.PausePhrasesRequest v5_12 = new com.yunke.live.model.PausePhrasesRequest;
                    v5_12(v2_8, v1);
                    return v5_12;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final long y0(int p3)
    {
        return kotlin.ranges.a.i(((1 << kotlin.ranges.a.h(kotlin.ranges.a.d((p3 - 1), 0), 10)) * 2000), 15000);
    }

    public final Object z0(kotlin.coroutines.c p4)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$clearLocalScripts$2(this, 0), p4);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }
}
