package com.yunke.aioutbound.view.timbre;
public final class b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel this$0;

    public b(com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel.c(this.this$0, this);
    }
}
