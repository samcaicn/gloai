package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$fetchTtsCredentialsAndInit$7 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $accessToken;
    final synthetic String $appId;
    final synthetic String $resourceId;
    final synthetic String $speakerId;
    final synthetic String $speakerVersion;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$fetchTtsCredentialsAndInit$7(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, String p2, String p3, String p4, String p5, String p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$appId = p2;
        this.$accessToken = p3;
        this.$speakerId = p4;
        this.$resourceId = p5;
        this.$speakerVersion = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$7(this.this$0, this.$appId, this.$accessToken, this.$speakerId, this.$resourceId, this.$speakerVersion, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$fetchTtsCredentialsAndInit$7) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v7_2 = new IllegalStateException;
            v7_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v7_2;
        } else {
            kotlin.e.b(p8);
            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.X(this.this$0, this.$appId, this.$accessToken, this.$speakerId, this.$resourceId, this.$speakerVersion);
            return kotlin.l.a;
        }
    }
}
