package com.yunke.module_auxiliary.speech;
 class FunAsrClient$1 implements java.lang.Runnable {
    final synthetic com.yunke.module_auxiliary.speech.FunAsrClient this$0;

    public FunAsrClient$1(com.yunke.module_auxiliary.speech.FunAsrClient p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        try {
            StringBuilder v2_4 = new java.io.File(android.os.Environment.getExternalStorageDirectory(), "yunke/funAsr/");
        } catch (com.yunke.module_auxiliary.speech.FunAsrClient v1_1) {
            com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", "startListening cause error: ", v1_1);
            return;
        }
        if (!v2_4.isDirectory()) {
            v2_4.mkdirs();
        }
        String v3_2 = new java.text.SimpleDateFormat("yyyy-MM-dd-HH-mm-ss", java.util.Locale.CHINA).format(new java.util.Date(System.currentTimeMillis()));
        com.yunke.module_auxiliary.speech.FunAsrClient v4_3 = this.this$0;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append(v3_2);
        v6_1.append(".pcm");
        com.yunke.module_auxiliary.speech.FunAsrClient.f(v4_3, new java.io.File(v2_4, v6_1.toString()));
        StringBuilder v2_3 = new StringBuilder("create file: ");
        v2_3.append(com.yunke.module_auxiliary.speech.FunAsrClient.d(this.this$0).getAbsolutePath());
        com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", v2_3.toString());
        this.this$0.startListeningInner();
        return;
    }
}
