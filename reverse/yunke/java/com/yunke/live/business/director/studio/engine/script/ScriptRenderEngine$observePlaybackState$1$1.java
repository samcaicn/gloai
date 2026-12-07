package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$observePlaybackState$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.tts.LiveBroadcastTTSManager $manager;
    synthetic Object L$0;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$observePlaybackState$1$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, com.yunke.tts.LiveBroadcastTTSManager p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$manager = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observePlaybackState$1$1 v0_1 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observePlaybackState$1$1(this.this$0, this.$manager, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public final Object invoke(com.yunke.tts.c p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observePlaybackState$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((com.yunke.tts.c) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlinx.coroutines.flow.q v5_8 = new IllegalStateException;
            v5_8("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_8;
        } else {
            kotlin.e.b(p6);
            com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState v6_41 = ((com.yunke.tts.c) this.L$0);
            if (!(v6_41 instanceof com.yunke.tts.c$f)) {
                if (!(v6_41 instanceof com.yunke.tts.c$e)) {
                    if (!(v6_41 instanceof com.yunke.tts.c$d)) {
                        if (!(v6_41 instanceof com.yunke.tts.c$b)) {
                            if (!(v6_41 instanceof com.yunke.tts.c$a)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(v6_41, com.yunke.tts.c$c.a)) {
                                    com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState v6_22 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.F(this.this$0);
                                    if (v6_22 != null) {
                                        kotlinx.coroutines.u1$a.b(v6_22, 0, 1, 0);
                                    }
                                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.i0(this.this$0, 0);
                                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.j0(this.this$0, 0);
                                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.P(this.this$0).set(0);
                                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.U(this.this$0).setValue(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.UNAVAILABLE);
                                }
                            } else {
                                com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState v6_30 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.F(this.this$0);
                                if (v6_30 != null) {
                                    kotlinx.coroutines.u1$a.b(v6_30, 0, 1, 0);
                                }
                                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.i0(this.this$0, 0);
                                com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState v6_33 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.T(this.this$0);
                                if (v6_33 != null) {
                                    kotlinx.coroutines.u1$a.b(v6_33, 0, 1, 0);
                                }
                                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.r0(this.this$0, 0);
                                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.j0(this.this$0, 0);
                                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.P(this.this$0).set(0);
                                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.e0(this.this$0, 0);
                                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.U(this.this$0).setValue(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.UNAVAILABLE);
                            }
                        } else {
                            com.yunke.tts.c$c v0_13 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.F(this.this$0);
                            if (v0_13 != null) {
                                kotlinx.coroutines.u1$a.b(v0_13, 0, 1, 0);
                            }
                            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.i0(this.this$0, 0);
                            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.j0(this.this$0, 0);
                            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.P(this.this$0).set(0);
                            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.U(this.this$0).setValue(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.UNAVAILABLE);
                            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.V(this.this$0, this.$manager, ((com.yunke.tts.c$b) v6_41).a());
                        }
                    } else {
                        com.yunke.tts.c$c v0_2 = com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.RESUMING;
                        if (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.U(this.this$0).getValue() == v0_2) {
                            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.U(this.this$0).setValue(v0_2);
                        }
                    }
                } else {
                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.U(this.this$0).setValue(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PAUSED);
                }
            } else {
                if (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.z(this.this$0) > 0) {
                    com.yunke.tts.c$c v0_4 = new Object[0];
                    timber.log.Timber.a.v("ScriptRenderEngine").a("TTS 自动恢复成功，重置重试计数", v0_4);
                }
                com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState v6_8 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.T(this.this$0);
                if (v6_8 != null) {
                    kotlinx.coroutines.u1$a.b(v6_8, 0, 1, 0);
                }
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.r0(this.this$0, 0);
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.e0(this.this$0, 0);
                if (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.U(this.this$0).getValue() == com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.RESUMING) {
                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.P(this.this$0).set(0);
                }
                if (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.U(this.this$0).getValue() != com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PAUSE_PENDING) {
                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.U(this.this$0).setValue(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PLAYING);
                }
            }
            return kotlin.l.a;
        }
    }
}
