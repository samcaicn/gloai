package com.yunke.wrapper;
public final class VoiceWaveView$start$2 implements java.lang.Runnable {
    final synthetic com.yunke.wrapper.VoiceWaveView a;

    VoiceWaveView$start$2(com.yunke.wrapper.VoiceWaveView p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        this.a.getBodyWaveList().addFirst(((Integer) this.a.getBodyWaveList().pollLast()));
        this.a.invalidate();
        com.yunke.wrapper.VoiceWaveView.b(this.a).postDelayed(this, this.a.getDuration());
        return;
    }
}
