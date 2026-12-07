package com.yunke.lib_call.window;
final class CallingWindow$startBleCpuMonitor$3$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic com.yunke.lib_call.window.CallingWindow this$0;

    public CallingWindow$startBleCpuMonitor$3$1(com.yunke.lib_call.window.CallingWindow p1)
    {
        this.this$0 = p1;
        return;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.emit(((ur1) p1), p2);
    }

    public final Object emit(ur1 p1, kotlin.coroutines.Continuation p2)
    {
        if ((p1 instanceof sr1)) {
            android.widget.TextView v1_4 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.this$0.getMViewBinding());
            if (v1_4 != null) {
                android.widget.TextView v1_5 = v1_4.tvBleCpu;
                if (v1_5 != null) {
                    v1_5.setVisibility(8);
                }
            }
            android.widget.TextView v0_3 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.this$0.getMViewBinding());
            if (v0_3 != null) {
                android.widget.TextView v0_4 = v0_3.tvMicTx;
                if (v0_4 != null) {
                    v0_4.setVisibility(8);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
