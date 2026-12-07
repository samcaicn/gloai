package com.yunke.aioutbound.view.task.create;
public final class d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    synthetic Object result;
    final synthetic com.yunke.aioutbound.view.task.create.CreateTaskViewModel this$0;

    public d(com.yunke.aioutbound.view.task.create.CreateTaskViewModel p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.aioutbound.view.task.create.CreateTaskViewModel.c(this.this$0, 0, this);
    }
}
