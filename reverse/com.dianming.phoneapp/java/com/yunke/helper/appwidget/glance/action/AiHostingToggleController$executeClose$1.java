package com.yunke.helper.appwidget.glance.action;
final class AiHostingToggleController$executeClose$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.appwidget.glance.action.AiHostingToggleController this$0;

    AiHostingToggleController$executeClose$1(com.yunke.helper.appwidget.glance.action.AiHostingToggleController p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.helper.appwidget.glance.action.AiHostingToggleController.access$executeClose(this.this$0, 0, 0, this);
    }
}
