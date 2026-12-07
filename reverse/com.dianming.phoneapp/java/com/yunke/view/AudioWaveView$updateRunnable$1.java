package com.yunke.view;
public final class AudioWaveView$updateRunnable$1 implements java.lang.Runnable {
    final synthetic com.yunke.view.AudioWaveView a;

    AudioWaveView$updateRunnable$1(com.yunke.view.AudioWaveView p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        if (com.yunke.view.AudioWaveView.b(this.a)) {
            com.yunke.view.AudioWaveView.c(this.a);
            this.a.invalidate();
            com.yunke.view.AudioWaveView v0_4 = this.a;
            v0_4.postDelayed(this, com.yunke.view.AudioWaveView.a(v0_4));
            return;
        } else {
            return;
        }
    }
}
