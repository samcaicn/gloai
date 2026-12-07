package com.yunke.home.ui.voicebank.player;
public final synthetic class b implements android.media.MediaPlayer$OnCompletionListener {
    public final synthetic com.yunke.home.ui.voicebank.player.SimpleAudioPlayer a;

    public synthetic b(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p1)
    {
        this.a = p1;
        return;
    }

    public final void onCompletion(android.media.MediaPlayer p1)
    {
        com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$play$1.b(this.a, p1);
        return;
    }
}
