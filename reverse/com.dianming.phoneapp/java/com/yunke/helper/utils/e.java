package com.yunke.helper.utils;
public final synthetic class e implements android.media.MediaPlayer$OnCompletionListener {
    public final synthetic com.yunke.helper.utils.AudioPlayerHelper a;
    public final synthetic kotlin.jvm.functions.Function0 b;
    public final synthetic android.media.MediaPlayer c;

    public synthetic e(com.yunke.helper.utils.AudioPlayerHelper p1, kotlin.jvm.functions.Function0 p2, android.media.MediaPlayer p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onCompletion(android.media.MediaPlayer p4)
    {
        com.yunke.helper.utils.AudioPlayerHelper.c(this.a, this.b, this.c, p4);
        return;
    }
}
