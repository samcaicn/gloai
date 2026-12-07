package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$handleScriptPlaybackComplete$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $justCompletedIndex;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$handleScriptPlaybackComplete$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$justCompletedIndex = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handleScriptPlaybackComplete$1(this.this$0, this.$justCompletedIndex, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$handleScriptPlaybackComplete$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p4);
            String v4_2 = this.this$0;
            int v1_1 = this.$justCompletedIndex;
            this.label = 1;
            if (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.u(v4_2, v1_1, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
            }
        }
        return kotlin.l.a;
    }
}
