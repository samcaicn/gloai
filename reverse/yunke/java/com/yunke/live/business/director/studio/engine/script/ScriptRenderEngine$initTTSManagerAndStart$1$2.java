package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$initTTSManagerAndStart$1$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $scriptText;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$initTTSManagerAndStart$1$2(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$scriptText = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$initTTSManagerAndStart$1$2(this.this$0, this.$scriptText, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$initTTSManagerAndStart$1$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v5_1 = new IllegalStateException;
            v5_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_1;
        } else {
            kotlin.e.b(p6);
            if (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.S(this.this$0) != null) {
                timber.log.Timber$b v6_2 = this.this$0;
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.a0(v6_2, com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.A(v6_2));
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.u0(this.this$0, this.$scriptText, 0, "initial_script");
                timber.log.Timber$b v6_5 = timber.log.Timber.a.v("ScriptRenderEngine");
                Object[] v0_6 = (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.A(this.this$0) + 1);
                int v1_2 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.R(this.this$0);
                kotlin.l v5_4 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.N(this.this$0).getScriptVoiceId();
                if (v5_4 == null) {
                    v5_4 = "default";
                }
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("ScriptRenderEngine 已启动剧本实时 TTS, index=");
                v3_1.append(v0_6);
                v3_1.append("/");
                v3_1.append(v1_2);
                v3_1.append(", speakerId=");
                v3_1.append(v5_4);
                Object[] v0_9 = new Object[0];
                v6_5.a(v3_1.toString(), v0_9);
                return kotlin.l.a;
            } else {
                return kotlin.l.a;
            }
        }
    }
}
