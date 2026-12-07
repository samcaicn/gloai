package com.yunke.helper.appwidget.glance.data;
final class WidgetAggregator$fetchMaterialChanges$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetAggregator this$0;

    WidgetAggregator$fetchMaterialChanges$1(com.yunke.helper.appwidget.glance.data.WidgetAggregator p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.helper.appwidget.glance.data.WidgetAggregator.access$fetchMaterialChanges(this.this$0, this);
    }
}
