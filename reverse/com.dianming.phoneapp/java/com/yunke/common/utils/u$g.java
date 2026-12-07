package com.yunke.common.utils;
 class u$g implements android.media.MediaPlayer$OnPreparedListener {
    final synthetic com.yunke.common.utils.u a;

    u$g(com.yunke.common.utils.u p1)
    {
        this.a = p1;
        return;
    }

    public void onPrepared(android.media.MediaPlayer p1)
    {
        if (com.yunke.common.utils.u.c(this.a) != null) {
            com.yunke.common.utils.u.c(this.a).start();
        }
        return;
    }
}
