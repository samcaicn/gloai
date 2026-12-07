package com.yunke.rpa.util;
final class ByKt$sleep$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.rpa.util.ByKt this$0;

    public ByKt$sleep$1(com.yunke.rpa.util.ByKt p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.result = p3;
        this.label = (this.label | -2147483648);
        return this.this$0.i(0, this);
    }
}
