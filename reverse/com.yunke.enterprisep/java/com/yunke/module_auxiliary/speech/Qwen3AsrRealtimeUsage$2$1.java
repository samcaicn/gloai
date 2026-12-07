package com.yunke.module_auxiliary.speech;
 class Qwen3AsrRealtimeUsage$2$1 implements java.lang.Runnable {
    final synthetic com.yunke.module_auxiliary.speech.Qwen3AsrRealtimeUsage$2 this$1;

    public Qwen3AsrRealtimeUsage$2$1(com.yunke.module_auxiliary.speech.Qwen3AsrRealtimeUsage$2 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void run()
    {
        try {
            com.yunke.module_auxiliary.speech.Qwen3AsrRealtimeUsage.g();
        } catch (Throwable) {
            com.elvishew.xlog.XLog$Log.e("CallingService:QwenASRRealtimeClient", "sendSessionUpdate to server.");
        }
        return;
    }
}
