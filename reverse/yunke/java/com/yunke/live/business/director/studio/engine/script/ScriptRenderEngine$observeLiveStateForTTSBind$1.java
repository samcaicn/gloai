package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$observeLiveStateForTTSBind$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$observeLiveStateForTTSBind$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeLiveStateForTTSBind$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeLiveStateForTTSBind$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeLiveStateForTTSBind$1$1 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p6);
            String v6_1 = com.yunke.rpa.YKRpaService.Companion.getInstance().subscribeLiveState();
            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeLiveStateForTTSBind$1$1 v1_1 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeLiveStateForTTSBind$1$1(this.this$0, 0);
            this.label = 1;
            if (kotlinx.coroutines.flow.e.i(v6_1, v1_1, this) == v0) {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                kotlin.l v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
            }
        }
        return kotlin.l.a;
    }
}
