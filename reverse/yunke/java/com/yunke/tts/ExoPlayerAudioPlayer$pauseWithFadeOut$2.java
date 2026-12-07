package com.yunke.tts;
final class ExoPlayerAudioPlayer$pauseWithFadeOut$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic float $newVolume;
    int label;
    final synthetic com.yunke.tts.ExoPlayerAudioPlayer this$0;

    public ExoPlayerAudioPlayer$pauseWithFadeOut$2(com.yunke.tts.ExoPlayerAudioPlayer p1, float p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$newVolume = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.tts.ExoPlayerAudioPlayer$pauseWithFadeOut$2(this.this$0, this.$newVolume, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.ExoPlayerAudioPlayer$pauseWithFadeOut$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            String v2_1 = com.yunke.tts.ExoPlayerAudioPlayer.h(this.this$0);
            if (v2_1 != null) {
                v2_1.setVolume(this.$newVolume);
            }
            return kotlin.l.a;
        }
    }
}
