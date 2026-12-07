package com.yunke.home.data;
final class HomeLiveRepository$uploadEndTask$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.home.data.HomeLiveRepository this$0;

    public HomeLiveRepository$uploadEndTask$1(com.yunke.home.data.HomeLiveRepository p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.result = p3;
        this.label = (this.label | -2147483648);
        return this.this$0.z(0, 0, this);
    }
}
