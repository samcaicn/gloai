package com.yunke.helper.appwidget.glance.data;
final class WidgetAggregator$refreshAll$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    long J$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetAggregator this$0;

    WidgetAggregator$refreshAll$1(com.yunke.helper.appwidget.glance.data.WidgetAggregator p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.refreshAll(this);
    }
}
