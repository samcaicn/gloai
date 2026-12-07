package com.yunke.home.ui.voicebank.player;
public final synthetic class a implements android.media.MediaPlayer$OnPreparedListener {
    public final synthetic com.yunke.home.ui.voicebank.player.SimpleAudioPlayer a;
    public final synthetic Integer b;
    public final synthetic String c;

    public synthetic a(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p1, Integer p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onPrepared(android.media.MediaPlayer p3)
    {
        com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$play$1.a(this.a, this.b, this.c, p3);
        return;
    }
}
