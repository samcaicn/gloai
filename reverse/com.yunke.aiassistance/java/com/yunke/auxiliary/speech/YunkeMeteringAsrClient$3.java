package com.yunke.auxiliary.speech;
 class YunkeMeteringAsrClient$3 implements java.lang.Runnable {
    final synthetic com.yunke.auxiliary.speech.YunkeMeteringAsrClient this$0;
    final synthetic byte[] val$data;

    YunkeMeteringAsrClient$3(com.yunke.auxiliary.speech.YunkeMeteringAsrClient p1, byte[] p2)
    {
        this.this$0 = p1;
        this.val$data = p2;
        return;
    }

    public void run()
    {
        com.yunke.auxiliary.speech.YunkeMeteringAsrClient.-$$Nest$msendAudio(this.this$0, this.val$data);
        return;
    }
}
