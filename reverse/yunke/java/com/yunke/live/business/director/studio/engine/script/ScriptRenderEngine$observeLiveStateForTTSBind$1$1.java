package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$observeLiveStateForTTSBind$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    synthetic boolean Z$0;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$observeLiveStateForTTSBind$1$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeLiveStateForTTSBind$1$1 v0_1 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeLiveStateForTTSBind$1$1(this.this$0, p3);
        v0_1.Z$0 = ((Boolean) p2).booleanValue();
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((Boolean) p1).booleanValue(), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(boolean p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeLiveStateForTTSBind$1$1) this.create(Boolean.valueOf(p1), p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.a2 v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p7);
            String v7_2 = this.Z$0;
            kotlinx.coroutines.a2 v1_1 = kotlinx.coroutines.x0.c();
            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeLiveStateForTTSBind$1$1$1 v3_0 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeLiveStateForTTSBind$1$1$1(v7_2, this.this$0, 0);
            this.label = 1;
            if (kotlinx.coroutines.g.e(v1_1, v3_0, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                kotlin.e.b(p7);
            }
        }
        return kotlin.l.a;
    }
}
