package com.yunke.aioutbound.view.timbre;
public final class c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    synthetic Object result;
    final synthetic com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel this$0;

    public c(com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel.d(this.this$0, 0, 0, this);
    }
}
