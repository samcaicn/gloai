package com.yunke.tts;
final class TTSAudioPlayer$playPcmAudio$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    synthetic Object result;
    final synthetic com.yunke.tts.TTSAudioPlayer this$0;

    public TTSAudioPlayer$playPcmAudio$1(com.yunke.tts.TTSAudioPlayer p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.tts.TTSAudioPlayer.g(this.this$0, 0, 0, this);
    }
}
