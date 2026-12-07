package com.yunke.aioutbound.view.task.create;
public final class a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.aioutbound.view.task.create.CreatePhoneViewModel this$0;

    public a(com.yunke.aioutbound.view.task.create.CreatePhoneViewModel p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.b(0, this);
    }
}
