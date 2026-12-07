package com.yunke.lib_call.window;
final class CallingWindow$startBleCpuMonitor$5$2 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic com.yunke.lib_call.window.CallingWindow this$0;

    public CallingWindow$startBleCpuMonitor$5$2(com.yunke.lib_call.window.CallingWindow p1)
    {
        this.this$0 = p1;
        return;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.emit(((kotlin.Pair) p1), p2);
    }

    public final Object emit(kotlin.Pair p1, kotlin.coroutines.Continuation p2)
    {
        com.yunke.lib_call.window.CallingWindow.access$updateEarphoneChip(this.this$0, ((ud1) p1.component1()), ((Boolean) p1.component2()).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
