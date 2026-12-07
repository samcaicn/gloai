package com.yunke.module_auxiliary.speech;
 class Qwen3AsrRealtimeUsage$1 implements java.lang.Runnable {
    final synthetic com.yunke.module_auxiliary.speech.Qwen3AsrRealtimeUsage this$0;

    public Qwen3AsrRealtimeUsage$1(com.yunke.module_auxiliary.speech.Qwen3AsrRealtimeUsage p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        try {
            StringBuilder v2_4 = new java.io.File(android.os.Environment.getExternalStorageDirectory(), "yunke/qwem3/");
        } catch (com.yunke.module_auxiliary.speech.Qwen3AsrRealtimeUsage v1_1) {
            com.elvishew.xlog.XLog$Log.e("CallingService:QwenASRRealtimeClient", "startListening cause error: ", v1_1);
            return;
        }
        if (!v2_4.isDirectory()) {
            v2_4.mkdirs();
        }
        String v3_2 = new java.text.SimpleDateFormat("yyyy-MM-dd-HH-mm-ss", java.util.Locale.CHINA).format(new java.util.Date(System.currentTimeMillis()));
        com.yunke.module_auxiliary.speech.Qwen3AsrRealtimeUsage v4_3 = this.this$0;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append(v3_2);
        v6_1.append(".pcm");
        com.yunke.module_auxiliary.speech.Qwen3AsrRealtimeUsage.e(v4_3, new java.io.File(v2_4, v6_1.toString()));
        StringBuilder v2_3 = new StringBuilder("create file: ");
        v2_3.append(com.yunke.module_auxiliary.speech.Qwen3AsrRealtimeUsage.c(this.this$0).getAbsolutePath());
        com.elvishew.xlog.XLog$Log.d("CallingService:QwenASRRealtimeClient", v2_3.toString());
        this.this$0.startListeningInner();
        return;
    }
}
