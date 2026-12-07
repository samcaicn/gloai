package com.yunke.home.ui.timbre;
public final synthetic class u implements android.media.MediaPlayer$OnErrorListener {
    public final synthetic com.yunke.home.ui.timbre.RecordSoundActivity a;

    public synthetic u(com.yunke.home.ui.timbre.RecordSoundActivity p1)
    {
        this.a = p1;
        return;
    }

    public final boolean onError(android.media.MediaPlayer p1, int p2, int p3)
    {
        return com.yunke.home.ui.timbre.RecordSoundActivity.r(this.a, p1, p2, p3);
    }
}
