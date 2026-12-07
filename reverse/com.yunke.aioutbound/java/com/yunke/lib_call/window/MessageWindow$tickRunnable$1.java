package com.yunke.lib_call.window;
public final class MessageWindow$tickRunnable$1 implements java.lang.Runnable {
    final synthetic com.yunke.lib_call.window.MessageWindow this$0;

    public MessageWindow$tickRunnable$1(com.yunke.lib_call.window.MessageWindow p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        com.yunke.lib_call.window.MessageWindow.access$setCount$p(this.this$0, (com.yunke.lib_call.window.MessageWindow.access$getCount$p(this.this$0) + 1));
        com.yunke.lib_call.window.MessageWindow.access$onCountDownTick(this.this$0);
        return;
    }
}
