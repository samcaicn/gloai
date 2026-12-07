package com.yunke.repository.net.base;
final class CallRequest$callRequest$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.repository.net.base.CallRequest this$0;

    CallRequest$callRequest$1(com.yunke.repository.net.base.CallRequest p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.callRequest(0, this);
    }
}
