package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$fetchTtsCredentialsAndInit$speakDetail$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $speakerId;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$fetchTtsCredentialsAndInit$speakDetail$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$speakerId = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$speakDetail$1(this.this$0, this.$speakerId, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$speakDetail$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.model.SpeakDetailRequest v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p5);
            String v5_3 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.E(this.this$0);
            com.yunke.live.model.SpeakDetailRequest v1_0 = new com.yunke.live.model.SpeakDetailRequest(this.$speakerId);
            this.label = 1;
            IllegalStateException v4_1 = v5_3.d(v1_0, this);
            if (v4_1 != v0) {
                return v4_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
                return p5;
            }
        }
    }
}
