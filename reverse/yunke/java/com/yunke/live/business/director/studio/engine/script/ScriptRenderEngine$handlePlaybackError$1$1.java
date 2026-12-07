package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$handlePlaybackError$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $expectedGeneration;
    final synthetic int $nextAttempt;
    final synthetic int $recoverFromSegmentIndex;
    final synthetic String $scriptText;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$handlePlaybackError$1$1(long p1, com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p3, String p4, int p5, int p6, kotlin.coroutines.c p7)
    {
        this.$expectedGeneration = p1;
        this.this$0 = p3;
        this.$scriptText = p4;
        this.$recoverFromSegmentIndex = p5;
        this.$nextAttempt = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePlaybackError$1$1(this.$expectedGeneration, this.this$0, this.$scriptText, this.$recoverFromSegmentIndex, this.$nextAttempt, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePlaybackError$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v4_5 = new IllegalStateException;
            v4_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_5;
        } else {
            kotlin.e.b(p5);
            if (this.$expectedGeneration == com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.G(this.this$0)) {
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v5_2 = this.this$0;
                String v0_1 = this.$scriptText;
                int v1 = this.$recoverFromSegmentIndex;
                kotlin.l v4_1 = this.$nextAttempt;
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("auto_recover_attempt_");
                v2_2.append(v4_1);
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.u0(v5_2, v0_1, v1, v2_2.toString());
                return kotlin.l.a;
            } else {
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v5_5 = new Object[0];
                timber.log.Timber.a.v("ScriptRenderEngine").a("TTS 自动恢复启动前检测到新的播放任务，取消本次重试", v5_5);
                return kotlin.l.a;
            }
        }
    }
}
