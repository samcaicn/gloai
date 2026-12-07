package com.yunke.lib_call.window;
final class CallingWindow$startBleCpuMonitor$1$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic com.yunke.lib_call.window.CallingWindow this$0;

    public CallingWindow$startBleCpuMonitor$1$1(com.yunke.lib_call.window.CallingWindow p1)
    {
        this.this$0 = p1;
        return;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.emit(((jt) p1), p2);
    }

    public final Object emit(jt p1, kotlin.coroutines.Continuation p2)
    {
        com.yunke.lib_call.window.CallingWindow.access$updateBleCpuUI(this.this$0, p1);
        return kotlin.Unit.INSTANCE;
    }
}
