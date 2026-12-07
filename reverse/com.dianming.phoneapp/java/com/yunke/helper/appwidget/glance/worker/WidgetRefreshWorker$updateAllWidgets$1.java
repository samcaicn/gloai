package com.yunke.helper.appwidget.glance.worker;
final class WidgetRefreshWorker$updateAllWidgets$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker this$0;

    WidgetRefreshWorker$updateAllWidgets$1(com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker.access$updateAllWidgets(this.this$0, this);
    }
}
