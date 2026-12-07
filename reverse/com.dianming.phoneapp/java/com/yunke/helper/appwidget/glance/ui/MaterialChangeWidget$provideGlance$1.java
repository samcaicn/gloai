package com.yunke.helper.appwidget.glance.ui;
final class MaterialChangeWidget$provideGlance$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget this$0;

    MaterialChangeWidget$provideGlance$1(com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.provideGlance(0, 0, this);
    }
}
