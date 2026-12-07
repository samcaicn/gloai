package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$initTTSManagerAndStart$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$initTTSManagerAndStart$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$initTTSManagerAndStart$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$initTTSManagerAndStart$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p15)
    {
        kotlinx.coroutines.a2 v1_2;
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.a2 v1_7 = this.label;
        if (v1_7 == null) {
            kotlin.e.b(p15);
            v1_2 = this.this$0;
            this.L$0 = v1_2;
            this.label = 1;
            p15 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.O(v1_2, this);
            if (p15 != v0_0) {
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.q0(v1_2, ((Number) p15).intValue());
                timber.log.Timber$b v15_12 = timber.log.Timber.a;
                kotlinx.coroutines.a2 v1_9 = v15_12.v("ScriptRenderEngine");
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v10_1 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.R(this.this$0);
                Object[] v11_1 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Q(this.this$0);
                StringBuilder v12_1 = new StringBuilder();
                v12_1.append("剧本总数: ");
                v12_1.append(v10_1);
                v12_1.append(", taskId=");
                v12_1.append(v11_1);
                Object[] v11_2 = new Object[0];
                v1_9.a(v12_1.toString(), v11_2);
                if (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.R(this.this$0) != 0) {
                    timber.log.Timber$b v15_13 = kotlinx.coroutines.x0.c();
                    kotlinx.coroutines.a2 v1_13 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$initTTSManagerAndStart$1$1(this.this$0, 0);
                    this.L$0 = 0;
                    this.label = 2;
                    if (kotlinx.coroutines.g.e(v15_13, v1_13, this) != v0_0) {
                        if ((!com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.N(this.this$0).getAutoPolishScript()) || (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.N(this.this$0).getPlayOriginalScript())) {
                            timber.log.Timber$b v15_22 = this.this$0;
                            kotlinx.coroutines.a2 v1_15 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.A(v15_22);
                            this.label = 4;
                            p15 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Z(v15_22, v1_15, this);
                            if (p15 != v0_0) {
                                if ((((String) p15) != null) && (!kotlin.text.StringsKt__StringsKt.W(((String) p15)))) {
                                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.f0(this.this$0, ((String) p15));
                                    kotlinx.coroutines.a2 v1_5 = kotlinx.coroutines.x0.c();
                                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$initTTSManagerAndStart$1$2 v3_1 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$initTTSManagerAndStart$1$2(this.this$0, ((String) p15), 0);
                                    this.label = 5;
                                    if (kotlinx.coroutines.g.e(v1_5, v3_1, this) == v0_0) {
                                        return v0_0;
                                    }
                                } else {
                                    timber.log.Timber$b v15_8 = timber.log.Timber.a.v("ScriptRenderEngine");
                                    Object v14_11 = (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.A(this.this$0) + 1);
                                    Object[] v0_6 = new StringBuilder();
                                    v0_6.append("ScriptRenderEngine 加载第");
                                    v0_6.append(v14_11);
                                    v0_6.append("个剧本失败");
                                    Object[] v0_7 = new Object[0];
                                    v15_8.r(v0_6.toString(), v0_7);
                                    return kotlin.l.a;
                                }
                            }
                        } else {
                            timber.log.Timber$b v15_23 = this.this$0;
                            this.label = 3;
                            p15 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.t0(v15_23, 0, "initial_polish_only", this);
                            if (p15 != v0_0) {
                                if (((Boolean) p15).booleanValue()) {
                                    timber.log.Timber$b v15_4 = timber.log.Timber.a.v("ScriptRenderEngine");
                                    Object v14_3 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.N(this.this$0).getScriptVoiceId();
                                    if (v14_3 == null) {
                                        v14_3 = "default";
                                    }
                                    Object[] v0_2 = new StringBuilder();
                                    v0_2.append("ScriptRenderEngine 已启动润色 TTS（跳过原剧本）, speakerId=");
                                    v0_2.append(v14_3);
                                    Object[] v0_3 = new Object[0];
                                    v15_4.a(v0_2.toString(), v0_3);
                                } else {
                                    timber.log.Timber$b v15_5 = new Object[0];
                                    timber.log.Timber.a.v("ScriptRenderEngine").r("跳过原剧本后直接润色失败，结束播放", v15_5);
                                }
                                return kotlin.l.a;
                            }
                        }
                    }
                } else {
                    timber.log.Timber$b v15_15 = v15_12.v("ScriptRenderEngine");
                    Object v14_18 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Q(this.this$0);
                    Object[] v0_9 = new StringBuilder();
                    v0_9.append("ScriptRenderEngine 未从本地找到剧本, taskId=");
                    v0_9.append(v14_18);
                    Object[] v0_10 = new Object[0];
                    v15_15.r(v0_9.toString(), v0_10);
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_7 == 1) {
                v1_2 = ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine) this.L$0);
                kotlin.e.b(p15);
            } else {
                if (v1_7 == 2) {
                    kotlin.e.b(p15);
                } else {
                    if (v1_7 == 3) {
                        kotlin.e.b(p15);
                    } else {
                        if (v1_7 == 4) {
                            kotlin.e.b(p15);
                        } else {
                            if (v1_7 != 5) {
                                Object v14_15 = new IllegalStateException;
                                v14_15("call to \'resume\' before \'invoke\' with coroutine");
                                throw v14_15;
                            } else {
                                kotlin.e.b(p15);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.l.a;
    }
}
