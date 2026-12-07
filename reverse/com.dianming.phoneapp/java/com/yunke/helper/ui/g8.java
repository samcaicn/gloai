package com.yunke.helper.ui;
public final synthetic class g8 implements android.media.MediaPlayer$OnPreparedListener {
    public final synthetic com.yunke.helper.ui.VoicePlayView a;

    public synthetic g8(com.yunke.helper.ui.VoicePlayView p1)
    {
        this.a = p1;
        return;
    }

    public final void onPrepared(android.media.MediaPlayer p2)
    {
        com.yunke.helper.ui.VoicePlayView.a(this.a, p2);
        return;
    }
}
