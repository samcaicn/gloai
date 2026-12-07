package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$continueNormalScriptChainAfter$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $scriptText;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$continueNormalScriptChainAfter$1$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$scriptText = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$continueNormalScriptChainAfter$1$1(this.this$0, this.$scriptText, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$continueNormalScriptChainAfter$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v4_2 = new IllegalStateException;
            v4_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_2;
        } else {
            kotlin.e.b(p5);
            if (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.S(this.this$0) != null) {
                timber.log.Timber$b v5_2 = this.this$0;
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.a0(v5_2, com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.A(v5_2));
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.u0(this.this$0, this.$scriptText, 0, "continue_script_chain");
                timber.log.Timber$b v5_5 = timber.log.Timber.a.v("ScriptRenderEngine");
                Object[] v0_6 = (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.A(this.this$0) + 1);
                kotlin.l v4_3 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.R(this.this$0);
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("ScriptRenderEngine 继续播放下一个剧本, index=");
                v1_2.append(v0_6);
                v1_2.append("/");
                v1_2.append(v4_3);
                Object[] v0_8 = new Object[0];
                v5_5.a(v1_2.toString(), v0_8);
                return kotlin.l.a;
            } else {
                return kotlin.l.a;
            }
        }
    }
}
