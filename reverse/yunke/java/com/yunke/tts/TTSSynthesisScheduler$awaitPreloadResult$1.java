package com.yunke.tts;
final class TTSSynthesisScheduler$awaitPreloadResult$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    synthetic Object result;
    final synthetic com.yunke.tts.TTSSynthesisScheduler this$0;

    public TTSSynthesisScheduler$awaitPreloadResult$1(com.yunke.tts.TTSSynthesisScheduler p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.h(0, this);
    }
}
