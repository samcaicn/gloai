package com.yunke.lib_call.window;
final class CallingWindow$countDown$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.lib_call.window.CallingWindow this$0;

    public CallingWindow$countDown$1(com.yunke.lib_call.window.CallingWindow p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.lib_call.window.CallingWindow.access$countDown(this.this$0, this);
    }
}
