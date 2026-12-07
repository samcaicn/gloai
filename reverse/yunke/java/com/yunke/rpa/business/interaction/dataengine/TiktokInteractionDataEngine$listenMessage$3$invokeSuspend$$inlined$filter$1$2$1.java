package com.yunke.rpa.business.interaction.dataengine;
public final class TiktokInteractionDataEngine$listenMessage$3$invokeSuspend$$inlined$filter$1$2$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    synthetic Object result;
    final synthetic com.yunke.rpa.business.interaction.dataengine.m this$0;

    public TiktokInteractionDataEngine$listenMessage$3$invokeSuspend$$inlined$filter$1$2$1(com.yunke.rpa.business.interaction.dataengine.m p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.emit(0, this);
    }
}
