package com.yunke.aioutbound.view.task.call;
public final class b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    synthetic Object result;
    final synthetic com.yunke.aioutbound.view.task.call.CallRecordViewModel this$0;

    public b(com.yunke.aioutbound.view.task.call.CallRecordViewModel p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.aioutbound.view.task.call.CallRecordViewModel.c(this.this$0, 0, 0, 0, this);
    }
}
