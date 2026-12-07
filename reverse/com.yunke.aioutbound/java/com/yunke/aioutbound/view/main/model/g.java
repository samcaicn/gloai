package com.yunke.aioutbound.view.main.model;
public final class g extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.aioutbound.view.main.model.ModelListViewModel this$0;

    public g(com.yunke.aioutbound.view.main.model.ModelListViewModel p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.l(this);
    }
}
