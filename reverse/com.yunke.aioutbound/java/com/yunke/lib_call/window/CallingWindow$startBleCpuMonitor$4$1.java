package com.yunke.lib_call.window;
final class CallingWindow$startBleCpuMonitor$4$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic com.yunke.lib_call.window.CallingWindow this$0;

    public CallingWindow$startBleCpuMonitor$4$1(com.yunke.lib_call.window.CallingWindow p1)
    {
        this.this$0 = p1;
        return;
    }

    public final Object emit(bt p1, kotlin.coroutines.Continuation p2)
    {
        com.yunke.lib_call.window.CallingWindow.access$updateMicTxUI(this.this$0, p1);
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.emit(((bt) p1), p2);
    }
}
