package com.yunke.auxiliary.speech;
 class FunAsrClient$2$1 implements java.lang.Runnable {
    final synthetic com.yunke.auxiliary.speech.FunAsrClient$2 this$1;

    FunAsrClient$2$1(com.yunke.auxiliary.speech.FunAsrClient$2 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void run()
    {
        try {
            com.yunke.auxiliary.speech.FunAsrClient.-$$Nest$msendRunTask(this.this$1.this$0);
            return;
        } catch (Throwable v0_2) {
            com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", "sendRunTask failed", v0_2);
            return;
        }
    }
}
