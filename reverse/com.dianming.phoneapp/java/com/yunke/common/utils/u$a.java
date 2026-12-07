package com.yunke.common.utils;
 class u$a implements android.media.MediaPlayer$OnPreparedListener {
    final synthetic android.graphics.drawable.AnimationDrawable a;
    final synthetic com.yunke.common.utils.u b;

    u$a(com.yunke.common.utils.u p1, android.graphics.drawable.AnimationDrawable p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onPrepared(android.media.MediaPlayer p1)
    {
        if (com.yunke.common.utils.u.c(this.b) != null) {
            com.yunke.common.utils.u.c(this.b).start();
            this.a.start();
        }
        return;
    }
}
