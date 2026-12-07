package com.yunke.lib_call.window.idle;
final class IdleViewModel$syncCustomerCrmFromIdle$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    synthetic Object result;
    final synthetic com.yunke.lib_call.window.idle.IdleViewModel this$0;

    public IdleViewModel$syncCustomerCrmFromIdle$1(com.yunke.lib_call.window.idle.IdleViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p9)
    {
        this.result = p9;
        this.label = (this.label | -2147483648);
        return com.yunke.lib_call.window.idle.IdleViewModel.access$syncCustomerCrmFromIdle(this.this$0, 0, 0, 0, 0, 0, this);
    }
}
