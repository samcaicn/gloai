package com.yunke.rpa.business.interaction.dataengine;
final class DyRPAInteractionDataEngine$start$1$2$emit$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    synthetic Object result;
    final synthetic com.yunke.rpa.business.interaction.dataengine.e0 this$0;

    public DyRPAInteractionDataEngine$start$1$2$emit$1(com.yunke.rpa.business.interaction.dataengine.e0 p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.a(0, this);
    }
}
