package com.yunke.auxiliary.speech;
 class FunAsrClient$1 implements java.lang.Runnable {
    final synthetic com.yunke.auxiliary.speech.FunAsrClient this$0;

    FunAsrClient$1(com.yunke.auxiliary.speech.FunAsrClient p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        try {
            StringBuilder v2_4 = new java.io.File(android.os.Environment.getExternalStorageDirectory(), "yunke/funAsr/");
        } catch (com.yunke.auxiliary.speech.FunAsrClient v1_1) {
            com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", "startListening cause error: ", v1_1);
            return;
        }
        if (!v2_4.isDirectory()) {
            v2_4.mkdirs();
        }
        com.yunke.auxiliary.speech.FunAsrClient.-$$Nest$fputsFunAsrAudioFile(this.this$0, new java.io.File(v2_4, new StringBuilder().append(new java.text.SimpleDateFormat("yyyy-MM-dd-HH-mm-ss", java.util.Locale.CHINA).format(new java.util.Date(System.currentTimeMillis()))).append(".pcm").toString()));
        com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", new StringBuilder("create file: ").append(com.yunke.auxiliary.speech.FunAsrClient.-$$Nest$fgetsFunAsrAudioFile(this.this$0).getAbsolutePath()).toString());
        this.this$0.startListeningInner();
        return;
    }
}
