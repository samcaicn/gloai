package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$handlePolishedSegmentPlaybackComplete$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$handlePolishedSegmentPlaybackComplete$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePolishedSegmentPlaybackComplete$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePolishedSegmentPlaybackComplete$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.a2 v1_11 = this.label;
        if (v1_11 == null) {
            kotlin.e.b(p12);
            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v12_6 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.M(this.this$0);
            kotlinx.coroutines.a2 v1_10 = (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.L(this.this$0) + 1);
            if (v1_10 >= com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.H(this.this$0).size()) {
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v12_11 = (v12_6 + 1);
                if (v12_11 < com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.R(this.this$0)) {
                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.n0(this.this$0, v12_11);
                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v12_12 = this.this$0;
                    kotlinx.coroutines.a2 v1_15 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.M(v12_12);
                    this.label = 2;
                    p12 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Z(v12_12, v1_15, this);
                    if (p12 != v0) {
                        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v12_16;
                        if (((String) p12) == null) {
                            v12_16 = 0;
                        } else {
                            v12_16 = kotlin.text.StringsKt__StringsKt.T0(((String) p12)).toString();
                        }
                        if (v12_16 == null) {
                            v12_16 = "";
                        }
                        kotlinx.coroutines.a2 v1_16 = this.this$0;
                        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.k0(v1_16, com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.s0(v1_16, v12_16));
                        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.m0(this.this$0, 0);
                        if (!com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.H(this.this$0).isEmpty()) {
                            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v12_1 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.e0(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.H(this.this$0), com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.L(this.this$0)));
                            if ((v12_1 != null) && (!kotlin.text.StringsKt__StringsKt.W(v12_1))) {
                                kotlinx.coroutines.a2 v1_20 = this.this$0;
                                kotlinx.coroutines.a2 v1_21 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.v0(v1_20, com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.M(v1_20), com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.L(this.this$0));
                                if (v1_21 == null) {
                                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePolishedSegmentPlaybackComplete$1$1 v4_8 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.K(this.this$0);
                                    if ((v4_8 != null) && (v4_8.isActive() == 1)) {
                                        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePolishedSegmentPlaybackComplete$1$1 v4_2 = timber.log.Timber.a.v("ScriptRenderEngine");
                                        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v5_2 = (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.M(this.this$0) + 1);
                                        Object[] v6_2 = (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.L(this.this$0) + 1);
                                        StringBuilder v7_1 = new StringBuilder();
                                        v7_1.append("下一块润色尚未就绪（剧本 ");
                                        v7_1.append(v5_2);
                                        v7_1.append(" 块 ");
                                        v7_1.append(v6_2);
                                        v7_1.append("），使用原文兜底以保持连贯");
                                        Object[] v6_3 = new Object[0];
                                        v4_2.r(v7_1.toString(), v6_3);
                                    }
                                }
                                if (v1_21 != null) {
                                    v12_1 = v1_21;
                                }
                                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.f0(this.this$0, v12_1);
                                kotlinx.coroutines.a2 v1_1 = kotlinx.coroutines.x0.c();
                                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePolishedSegmentPlaybackComplete$1$1 v4_4 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePolishedSegmentPlaybackComplete$1$1(this.this$0, v12_1, 0);
                                this.label = 5;
                                if (kotlinx.coroutines.g.e(v1_1, v4_4, this) == v0) {
                                    return v0;
                                }
                            } else {
                                kotlinx.coroutines.a2 v1_2 = new Object[0];
                                timber.log.Timber.a.v("ScriptRenderEngine").r("润色块原文为空，结束润色轮", v1_2);
                                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v12_5 = this.this$0;
                                this.label = 4;
                                if (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.y(v12_5, this) != v0) {
                                    return kotlin.l.a;
                                }
                            }
                        } else {
                            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v12_8 = timber.log.Timber.a.v("ScriptRenderEngine");
                            kotlinx.coroutines.a2 v1_5 = (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.M(this.this$0) + 1);
                            Object[] v2_2 = new StringBuilder();
                            v2_2.append("剧本 ");
                            v2_2.append(v1_5);
                            v2_2.append(" 切分为空，结束润色轮");
                            Object[] v2_3 = new Object[0];
                            v12_8.r(v2_2.toString(), v2_3);
                            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v12_9 = this.this$0;
                            this.label = 3;
                            if (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.y(v12_9, this) != v0) {
                                return kotlin.l.a;
                            }
                        }
                    }
                } else {
                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v12_13 = this.this$0;
                    this.label = 1;
                    if (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.y(v12_13, this) != v0) {
                        return kotlin.l.a;
                    }
                }
            } else {
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.m0(this.this$0, v1_10);
            }
        } else {
            if (v1_11 == 1) {
                kotlin.e.b(p12);
                return kotlin.l.a;
            } else {
                if (v1_11 == 2) {
                    kotlin.e.b(p12);
                } else {
                    if (v1_11 == 3) {
                        kotlin.e.b(p12);
                        return kotlin.l.a;
                    } else {
                        if (v1_11 == 4) {
                            kotlin.e.b(p12);
                            return kotlin.l.a;
                        } else {
                            if (v1_11 != 5) {
                                Object v11_6 = new IllegalStateException;
                                v11_6("call to \'resume\' before \'invoke\' with coroutine");
                                throw v11_6;
                            } else {
                                kotlin.e.b(p12);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.l.a;
    }
}
