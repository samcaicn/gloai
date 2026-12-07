package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$finishEntirePolishRoundAndMaybeLoop$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $scriptText;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$finishEntirePolishRoundAndMaybeLoop$2(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$scriptText = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$finishEntirePolishRoundAndMaybeLoop$2(this.this$0, this.$scriptText, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$finishEntirePolishRoundAndMaybeLoop$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_5 = new IllegalStateException;
            v2_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_5;
        } else {
            kotlin.e.b(p3);
            if (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.S(this.this$0) != null) {
                Object[] v3_2 = this.this$0;
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.a0(v3_2, com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.A(v3_2));
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.u0(this.this$0, this.$scriptText, 0, "restart_raw_round");
                Object[] v3_5 = new Object[0];
                timber.log.Timber.a.v("ScriptRenderEngine").a("润色整轮结束，回到首个原始剧本", v3_5);
                return kotlin.l.a;
            } else {
                return kotlin.l.a;
            }
        }
    }
}
