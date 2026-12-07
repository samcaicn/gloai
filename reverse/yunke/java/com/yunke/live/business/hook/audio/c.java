package com.yunke.live.business.hook.audio;
public final synthetic class c implements java.lang.Runnable {
    public final synthetic com.yunke.live.business.hook.audio.WavFileRecorder a;
    public final synthetic android.os.HandlerThread b;

    public synthetic c(com.yunke.live.business.hook.audio.WavFileRecorder p1, android.os.HandlerThread p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.live.business.hook.audio.WavFileRecorder.b(this.a, this.b);
        return;
    }
}
