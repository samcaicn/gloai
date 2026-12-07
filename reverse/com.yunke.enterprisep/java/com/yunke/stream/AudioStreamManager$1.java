package com.yunke.stream;
 class AudioStreamManager$1 implements java.lang.Runnable {
    final synthetic com.yunke.stream.AudioStreamManager this$0;

    public AudioStreamManager$1(com.yunke.stream.AudioStreamManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        android.os.Handler v0_0 = this.this$0;
        com.yunke.stream.AudioStreamManager.g(v0_0, com.yunke.stream.AudioStreamManager.d(v0_0));
        if (com.yunke.stream.AudioStreamManager.e(this.this$0)) {
            com.yunke.stream.AudioStreamManager.f(this.this$0).postDelayed(this, 100);
        }
        return;
    }
}
