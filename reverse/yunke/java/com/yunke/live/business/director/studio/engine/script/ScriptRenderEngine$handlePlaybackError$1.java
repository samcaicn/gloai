package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$handlePlaybackError$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic Throwable $error;
    final synthetic long $expectedGeneration;
    final synthetic int $nextAttempt;
    final synthetic int $recoverFromSegmentIndex;
    final synthetic long $retryDelayMs;
    final synthetic String $scriptText;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$handlePlaybackError$1(Throwable p1, int p2, long p3, int p5, long p6, com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p8, String p9, kotlin.coroutines.c p10)
    {
        this.$error = p1;
        this.$nextAttempt = p2;
        this.$retryDelayMs = p3;
        this.$recoverFromSegmentIndex = p5;
        this.$expectedGeneration = p6;
        this.this$0 = p8;
        this.$scriptText = p9;
        super(2, p10);
        return;
    }

    public final kotlin.coroutines.c create(Object p12, kotlin.coroutines.c p13)
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePlaybackError$1 v0_1 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePlaybackError$1(this.$error, this.$nextAttempt, this.$retryDelayMs, this.$recoverFromSegmentIndex, this.$expectedGeneration, this.this$0, this.$scriptText, p13);
        v0_1.L$0 = p12;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePlaybackError$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        int v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_2 = this.label;
        if (v1_2 == 0) {
            kotlin.e.b(p14);
            v1_1 = ((kotlinx.coroutines.m0) this.L$0);
            kotlinx.coroutines.a2 v14_2 = timber.log.Timber.a.v("ScriptRenderEngine");
            long v6_0 = this.$error;
            long v7_0 = this.$nextAttempt;
            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v8_0 = this.$retryDelayMs;
            int v10_0 = this.$recoverFromSegmentIndex;
            int v11_1 = new StringBuilder();
            v11_1.append("TTS 网络异常，准备第");
            v11_1.append(v7_0);
            v11_1.append("次自动恢复，delay=");
            v11_1.append(v8_0);
            v11_1.append("ms, segment=");
            v11_1.append(v10_0);
            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v8_1 = new Object[0];
            v14_2.t(v6_0, v11_1.toString(), v8_1);
            long v6_1 = this.$retryDelayMs;
            this.L$0 = v1_1;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(v6_1, this) != v0_0) {
                if (kotlinx.coroutines.n0.e(v1_1)) {
                    if (this.$expectedGeneration == com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.G(this.this$0)) {
                        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.r0(this.this$0, 0);
                        kotlinx.coroutines.a2 v14_8 = kotlinx.coroutines.x0.c();
                        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePlaybackError$1$1 v5_3 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePlaybackError$1$1(this.$expectedGeneration, this.this$0, this.$scriptText, this.$recoverFromSegmentIndex, this.$nextAttempt, 0);
                        this.L$0 = 0;
                        this.label = 2;
                        if (kotlinx.coroutines.g.e(v14_8, v5_3, this) == v0_0) {
                            return v0_0;
                        }
                    } else {
                        kotlinx.coroutines.a2 v14_9 = new Object[0];
                        timber.log.Timber.a.v("ScriptRenderEngine").a("TTS 自动恢复已过期，跳过本次重试", v14_9);
                        return kotlin.l.a;
                    }
                } else {
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_2 == 1) {
                v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                kotlin.e.b(p14);
            } else {
                if (v1_2 != 2) {
                    Object v13_6 = new IllegalStateException;
                    v13_6("call to \'resume\' before \'invoke\' with coroutine");
                    throw v13_6;
                } else {
                    kotlin.e.b(p14);
                }
            }
        }
        return kotlin.l.a;
    }
}
