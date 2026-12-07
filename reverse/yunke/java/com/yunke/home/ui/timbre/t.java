package com.yunke.home.ui.timbre;
public final synthetic class t implements android.media.MediaPlayer$OnCompletionListener {
    public final synthetic com.yunke.home.ui.timbre.RecordSoundActivity a;

    public synthetic t(com.yunke.home.ui.timbre.RecordSoundActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void onCompletion(android.media.MediaPlayer p1)
    {
        com.yunke.home.ui.timbre.RecordSoundActivity.t(this.a, p1);
        return;
    }
}
