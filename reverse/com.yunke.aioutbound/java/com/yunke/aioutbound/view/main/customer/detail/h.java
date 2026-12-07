package com.yunke.aioutbound.view.main.customer.detail;
public final class h extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel this$0;

    public h(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.i(this.this$0, this);
    }
}
