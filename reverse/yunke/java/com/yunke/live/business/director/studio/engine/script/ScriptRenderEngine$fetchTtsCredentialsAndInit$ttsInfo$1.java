package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$fetchTtsCredentialsAndInit$ttsInfo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$fetchTtsCredentialsAndInit$ttsInfo$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$ttsInfo$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$ttsInfo$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p4);
            String v4_3 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.E(this.this$0);
            this.label = 1;
            IllegalStateException v3_1 = com.yunke.live.data.b$a.a(v4_3, 0, this, 1, 0);
            if (v3_1 != v0) {
                return v3_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
                return p4;
            }
        }
    }
}
