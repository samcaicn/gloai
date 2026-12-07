package com.yunke.tts;
final class ExoPlayerAudioPlayer$pauseWithFadeOut$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.tts.ExoPlayerAudioPlayer this$0;

    public ExoPlayerAudioPlayer$pauseWithFadeOut$3(com.yunke.tts.ExoPlayerAudioPlayer p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.tts.ExoPlayerAudioPlayer$pauseWithFadeOut$3(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.ExoPlayerAudioPlayer$pauseWithFadeOut$3) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            int v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            int v1_1 = com.yunke.tts.ExoPlayerAudioPlayer.h(this.this$0);
            if (v1_1 == 0) {
                return 0;
            } else {
                v1_1.pause();
                return kotlin.l.a;
            }
        }
    }
}
