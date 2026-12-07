package com.yunke.auxiliary.speech;
 class Qwen3AsrRealtimeUsage$2$1 implements java.lang.Runnable {
    final synthetic com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage$2 this$1;

    Qwen3AsrRealtimeUsage$2$1(com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage$2 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void run()
    {
        try {
            com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.-$$Nest$smsendSessionUpdate();
            return;
        } catch (Throwable) {
            com.elvishew.xlog.XLog$Log.e("CallingService:QwenASRRealtimeClient", "sendSessionUpdate to server.");
            return;
        }
    }
}
