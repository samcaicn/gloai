package com.yunke.helper.utils;
public final synthetic class d implements android.media.MediaPlayer$OnPreparedListener {
    public final synthetic com.yunke.helper.utils.AudioPlayerHelper a;

    public synthetic d(com.yunke.helper.utils.AudioPlayerHelper p1)
    {
        this.a = p1;
        return;
    }

    public final void onPrepared(android.media.MediaPlayer p2)
    {
        com.yunke.helper.utils.AudioPlayerHelper.b(this.a, p2);
        return;
    }
}
