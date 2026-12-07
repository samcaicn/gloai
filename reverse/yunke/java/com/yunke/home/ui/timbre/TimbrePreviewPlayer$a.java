package com.yunke.home.ui.timbre;
public final class TimbrePreviewPlayer$a implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.timbre.TimbrePreviewPlayer a;

    public TimbrePreviewPlayer$a(com.yunke.home.ui.timbre.TimbrePreviewPlayer p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        android.os.Handler v0_1 = com.yunke.home.ui.timbre.TimbrePreviewPlayer.c(this.a);
        if ((v0_1 != null) && (v0_1.isPlaying())) {
            com.yunke.home.ui.timbre.TimbrePreviewPlayer.f(this.a).invoke(Integer.valueOf(com.yunke.home.ui.timbre.TimbrePreviewPlayer.b(this.a)), Integer.valueOf(com.yunke.home.ui.timbre.TimbrePreviewPlayer.a(this.a)));
            com.yunke.home.ui.timbre.TimbrePreviewPlayer.g(this.a).postDelayed(this, 200);
        }
        return;
    }
}
