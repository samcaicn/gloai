package com.yunke.helper.service;
public final synthetic class c implements android.media.MediaPlayer$OnCompletionListener {
    public final synthetic com.yunke.helper.service.PlayAudioService a;

    public synthetic c(com.yunke.helper.service.PlayAudioService p1)
    {
        this.a = p1;
        return;
    }

    public final void onCompletion(android.media.MediaPlayer p2)
    {
        com.yunke.helper.service.PlayAudioService.a(this.a, p2);
        return;
    }
}
