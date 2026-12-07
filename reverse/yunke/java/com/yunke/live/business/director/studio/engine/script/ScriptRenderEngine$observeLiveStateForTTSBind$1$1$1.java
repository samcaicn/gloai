package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$observeLiveStateForTTSBind$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $isLiving;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$observeLiveStateForTTSBind$1$1$1(boolean p1, com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p2, kotlin.coroutines.c p3)
    {
        this.$isLiving = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeLiveStateForTTSBind$1$1$1(this.$isLiving, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeLiveStateForTTSBind$1$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_8 = new IllegalStateException;
            v2_8("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_8;
        } else {
            kotlin.e.b(p3);
            if (!this.$isLiving) {
                com.yunke.rpa.business.d.h = 0;
                Object[] v3_1 = new Object[0];
                timber.log.Timber.a.v("ScriptRenderEngine").a("直播未开始/已停止，解绑 TTS", v3_1);
            } else {
                com.yunke.rpa.business.d.h = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.B(this.this$0);
                Object[] v3_2 = new Object[0];
                timber.log.Timber.a.v("ScriptRenderEngine").a("直播已开始，绑定 TTS 到互动口播管理器", v3_2);
            }
            return kotlin.l.a;
        }
    }
}
