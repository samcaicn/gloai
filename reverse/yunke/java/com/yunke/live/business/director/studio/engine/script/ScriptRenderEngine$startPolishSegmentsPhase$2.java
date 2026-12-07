package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$startPolishSegmentsPhase$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $reason;
    final synthetic String $toPlay;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$startPolishSegmentsPhase$2(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$toPlay = p2;
        this.$reason = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$startPolishSegmentsPhase$2(this.this$0, this.$toPlay, this.$reason, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$startPolishSegmentsPhase$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v8_1 = new IllegalStateException;
            v8_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v8_1;
        } else {
            kotlin.e.b(p9);
            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.u0(this.this$0, this.$toPlay, 0, this.$reason);
            String v9_2 = timber.log.Timber.a.v("ScriptRenderEngine");
            int v0_4 = (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.M(this.this$0) + 1);
            Object[] v1_2 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.R(this.this$0);
            int v3_2 = (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.L(this.this$0) + 1);
            int v4_2 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.H(this.this$0).size();
            int v5_1 = this.$toPlay.length();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("开始润色轮：剧本 ");
            v6_1.append(v0_4);
            v6_1.append("/");
            v6_1.append(v1_2);
            v6_1.append("，块 ");
            v6_1.append(v3_2);
            v6_1.append("/");
            v6_1.append(v4_2);
            v6_1.append("，播放长度=");
            v6_1.append(v5_1);
            Object[] v1_4 = new Object[0];
            v9_2.a(v6_1.toString(), v1_4);
            String v9_4 = this.this$0;
            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.c0(v9_4, com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.M(v9_4), com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.L(this.this$0));
            return kotlin.l.a;
        }
    }
}
