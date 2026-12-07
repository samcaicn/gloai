package com.yunke.aioutbound.view.skb;
public final class a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.aioutbound.view.skb.SkbListViewModel this$0;

    public a(com.yunke.aioutbound.view.skb.SkbListViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.result = p3;
        this.label = (this.label | -2147483648);
        return this.this$0.requestComplete(0, 0, this);
    }
}
