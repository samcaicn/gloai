package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$requestPauseAfterSentence$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.tts.LiveBroadcastTTSManager $manager;
    final synthetic kotlinx.coroutines.v $prePausePhraseDeferred;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$requestPauseAfterSentence$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, com.yunke.tts.LiveBroadcastTTSManager p2, kotlinx.coroutines.v p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$manager = p2;
        this.$prePausePhraseDeferred = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$requestPauseAfterSentence$1(this.this$0, this.$manager, this.$prePausePhraseDeferred, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$requestPauseAfterSentence$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p4);
            boolean v4_8 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.s(this.this$0, this.$manager);
            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine v1_0 = this.this$0;
            this.label = 1;
            p4 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.v(v1_0, v4_8, this);
            if (p4 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        String v0_2 = ((String) ((kotlin.Pair) p4).component1());
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.j0(this.this$0, ((String) ((kotlin.Pair) p4).component2()));
        if (!this.$prePausePhraseDeferred.isCompleted()) {
            this.$prePausePhraseDeferred.complete(v0_2);
        }
        return kotlin.l.a;
    }
}
