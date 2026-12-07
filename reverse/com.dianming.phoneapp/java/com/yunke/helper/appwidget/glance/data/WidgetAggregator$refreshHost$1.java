package com.yunke.helper.appwidget.glance.data;
final class WidgetAggregator$refreshHost$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetAggregator this$0;

    WidgetAggregator$refreshHost$1(com.yunke.helper.appwidget.glance.data.WidgetAggregator p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.result = p3;
        this.label = (this.label | -2147483648);
        return this.this$0.refreshHost(0, this);
    }
}
