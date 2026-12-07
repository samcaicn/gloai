package com.yunke.live.business.hook.audio;
public final synthetic class d implements java.lang.Runnable {
    public final synthetic com.yunke.live.business.hook.audio.WavFileRecorder a;
    public final synthetic byte[] b;

    public synthetic d(com.yunke.live.business.hook.audio.WavFileRecorder p1, byte[] p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.live.business.hook.audio.WavFileRecorder.c(this.a, this.b);
        return;
    }
}
