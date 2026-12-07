package com.yunke.auxiliary.speech;
 class RTASRClient$4 implements java.lang.Runnable {
    final synthetic com.yunke.auxiliary.speech.RTASRClient this$0;
    final synthetic byte[] val$data;

    RTASRClient$4(com.yunke.auxiliary.speech.RTASRClient p1, byte[] p2)
    {
        this.this$0 = p1;
        this.val$data = p2;
        return;
    }

    public void run()
    {
        this.this$0.sendAudio(this.val$data);
        return;
    }
}
