package com.yunke.tts;
final class ExoPlayerAudioPlayer$pauseWithFadeOut$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    float F$0;
    float F$1;
    int I$0;
    int I$1;
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.tts.ExoPlayerAudioPlayer this$0;

    public ExoPlayerAudioPlayer$pauseWithFadeOut$1(com.yunke.tts.ExoPlayerAudioPlayer p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.result = p3;
        this.label = (this.label | -2147483648);
        return this.this$0.a(0, this);
    }
}
