package com.yunke.helper.utils;
public final synthetic class c implements android.media.AudioManager$OnAudioFocusChangeListener {
    public final synthetic com.yunke.helper.utils.AudioPlayerHelper a;

    public synthetic c(com.yunke.helper.utils.AudioPlayerHelper p1)
    {
        this.a = p1;
        return;
    }

    public final void onAudioFocusChange(int p2)
    {
        com.yunke.helper.utils.AudioPlayerHelper.a(this.a, p2);
        return;
    }
}
