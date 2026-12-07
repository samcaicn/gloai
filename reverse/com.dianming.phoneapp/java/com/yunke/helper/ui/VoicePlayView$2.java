package com.yunke.helper.ui;
 class VoicePlayView$2 implements java.lang.Runnable {
    final synthetic com.yunke.helper.ui.VoicePlayView a;

    VoicePlayView$2(com.yunke.helper.ui.VoicePlayView p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        android.os.Handler v0_0 = android.os.Message.obtain();
        if ((com.yunke.helper.ui.VoicePlayView.e(this.a) == null) || (!com.yunke.helper.ui.VoicePlayView.e(this.a).isPlaying())) {
            v0_0.what = 2;
            com.yunke.helper.ui.VoicePlayView.c(this.a).sendMessage(v0_0);
            return;
        } else {
            v0_0.what = 1;
            com.yunke.helper.ui.VoicePlayView.c(this.a).sendMessage(v0_0);
            com.yunke.helper.ui.VoicePlayView.c(this.a).postDelayed(this, 300);
            return;
        }
    }
}
