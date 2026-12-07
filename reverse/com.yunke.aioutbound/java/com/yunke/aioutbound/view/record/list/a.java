package com.yunke.aioutbound.view.record.list;
public final class a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.aioutbound.view.record.list.RecordListViewModel this$0;

    public a(com.yunke.aioutbound.view.record.list.RecordListViewModel p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.result = p3;
        this.label = (this.label | -2147483648);
        return com.yunke.aioutbound.view.record.list.RecordListViewModel.c(this.this$0, 0, 0, 0, this);
    }
}
