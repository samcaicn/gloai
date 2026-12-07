package com.yunke.guitask.service;
final class GuiTaskService$processGuiTaskInternal$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    synthetic Object result;
    final synthetic com.yunke.guitask.service.GuiTaskService this$0;

    public GuiTaskService$processGuiTaskInternal$1(com.yunke.guitask.service.GuiTaskService p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.guitask.service.GuiTaskService.k(this.this$0, 0, this);
    }
}
