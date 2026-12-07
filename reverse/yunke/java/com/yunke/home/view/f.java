package com.yunke.home.view;
public final synthetic class f implements android.media.MediaPlayer$OnPreparedListener {
    public final synthetic boolean a;

    public synthetic f(boolean p1)
    {
        this.a = p1;
        return;
    }

    public final void onPrepared(android.media.MediaPlayer p1)
    {
        com.yunke.home.view.CustomVideoView.a(this.a, p1);
        return;
    }
}
