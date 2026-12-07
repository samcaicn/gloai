package com.yunke.live;
final class LiveServiceBridge$restartLiveProcess$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.live.LiveServiceBridge this$0;

    public LiveServiceBridge$restartLiveProcess$1(com.yunke.live.LiveServiceBridge p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.restartLiveProcess(this);
    }
}
