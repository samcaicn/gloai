package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$schedulePrefetchForNextPolishSegment$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic kotlin.Pair $nextKey;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$schedulePrefetchForNextPolishSegment$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, kotlin.Pair p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$nextKey = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForNextPolishSegment$1(this.this$0, this.$nextKey, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForNextPolishSegment$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p9);
            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v1_1 = this.this$0;
            String v9_2 = ((Number) this.$nextKey.getFirst()).intValue();
            int v3_3 = ((Number) this.$nextKey.getSecond()).intValue();
            this.label = 1;
            if (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.h1(v1_1, v9_2, v3_3, 0, this, 4, 0) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v8_2 = new IllegalStateException;
                v8_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_2;
            } else {
                kotlin.e.b(p9);
            }
        }
        return kotlin.l.a;
    }
}
