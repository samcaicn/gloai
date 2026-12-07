package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$handlePolishedSegmentPlaybackComplete$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $toPlay;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$handlePolishedSegmentPlaybackComplete$1$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$toPlay = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePolishedSegmentPlaybackComplete$1$1(this.this$0, this.$toPlay, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handlePolishedSegmentPlaybackComplete$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v7_1 = new IllegalStateException;
            v7_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v7_1;
        } else {
            kotlin.e.b(p8);
            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.u0(this.this$0, this.$toPlay, 0, "continue_polish_phase");
            String v8_2 = timber.log.Timber.a.v("ScriptRenderEngine");
            int v0_4 = (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.M(this.this$0) + 1);
            Object[] v1_2 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.R(this.this$0);
            int v3_2 = (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.L(this.this$0) + 1);
            int v4_2 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.H(this.this$0).size();
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("继续润色轮：剧本 ");
            v5_1.append(v0_4);
            v5_1.append("/");
            v5_1.append(v1_2);
            v5_1.append("，块 ");
            v5_1.append(v3_2);
            v5_1.append("/");
            v5_1.append(v4_2);
            Object[] v1_4 = new Object[0];
            v8_2.a(v5_1.toString(), v1_4);
            String v8_4 = this.this$0;
            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.c0(v8_4, com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.M(v8_4), com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.L(this.this$0));
            return kotlin.l.a;
        }
    }
}
