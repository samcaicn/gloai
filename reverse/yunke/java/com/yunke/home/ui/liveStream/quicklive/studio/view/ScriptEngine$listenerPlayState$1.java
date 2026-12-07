package com.yunke.home.ui.liveStream.quicklive.studio.view;
final class ScriptEngine$listenerPlayState$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.tts.LiveBroadcastTTSManager $manager;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine this$0;

    public ScriptEngine$listenerPlayState$1(com.yunke.tts.LiveBroadcastTTSManager p1, com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p2, kotlin.coroutines.c p3)
    {
        this.$manager = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$listenerPlayState$1(this.$manager, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$listenerPlayState$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$listenerPlayState$1$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            String v6_3 = this.$manager.l();
            com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$listenerPlayState$1$1 v1_0 = new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$listenerPlayState$1$1(this.this$0, 0);
            this.label = 1;
            if (kotlinx.coroutines.flow.e.i(v6_3, v1_0, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
            }
        }
        return kotlin.l.a;
    }
}
