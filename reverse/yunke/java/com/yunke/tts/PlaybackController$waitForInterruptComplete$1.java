package com.yunke.tts;
final class PlaybackController$waitForInterruptComplete$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    long J$0;
    long J$1;
    long J$2;
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.tts.PlaybackController this$0;

    public PlaybackController$waitForInterruptComplete$1(com.yunke.tts.PlaybackController p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.tts.PlaybackController.v(this.this$0, this);
    }
}
