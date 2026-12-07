package com.yunke.live.data;
final class LiveRepository$uploadEndTask$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.live.data.LiveRepository this$0;

    public LiveRepository$uploadEndTask$1(com.yunke.live.data.LiveRepository p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.result = p3;
        this.label = (this.label | -2147483648);
        return this.this$0.g(0, 0, this);
    }
}
