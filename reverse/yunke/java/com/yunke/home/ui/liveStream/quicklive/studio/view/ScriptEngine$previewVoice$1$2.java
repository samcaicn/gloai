package com.yunke.home.ui.liveStream.quicklive.studio.view;
final class ScriptEngine$previewVoice$1$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.tts.LiveBroadcastTTSManager $manager;
    int label;

    public ScriptEngine$previewVoice$1$2(com.yunke.tts.LiveBroadcastTTSManager p1, kotlin.coroutines.c p2)
    {
        this.$manager = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$2(this.$manager, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        long v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p4);
            String v4_2 = this.$manager;
            this.label = 1;
            if (v4_2.o(10000, this) == v0) {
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
