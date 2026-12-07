package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$initTTSManagerAndStart$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$initTTSManagerAndStart$1$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$initTTSManagerAndStart$1$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$initTTSManagerAndStart$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            int v7_4 = new IllegalStateException;
            v7_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v7_4;
        } else {
            kotlin.e.b(p8);
            com.yunke.tts.LiveBroadcastTTSManager v0_1 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.S(this.this$0);
            if (v0_1 == null) {
                return 0;
            } else {
                com.yunke.tts.LiveBroadcastTTSManager.v(v0_1, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$initTTSManagerAndStart$1$1$1(this.this$0), 0, new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$initTTSManagerAndStart$1$1$2(this.this$0), 0, 10, 0);
                return kotlin.l.a;
            }
        }
    }
}
