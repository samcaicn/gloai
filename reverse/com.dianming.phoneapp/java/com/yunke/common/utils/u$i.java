package com.yunke.common.utils;
 class u$i implements android.media.MediaPlayer$OnErrorListener {
    final synthetic com.yunke.common.utils.u a;

    u$i(com.yunke.common.utils.u p1)
    {
        this.a = p1;
        return;
    }

    public boolean onError(android.media.MediaPlayer p1, int p2, int p3)
    {
        this.a.r();
        if (com.yunke.common.utils.u.a(this.a) != null) {
            com.yunke.common.utils.u.a(this.a).b();
        }
        return 0;
    }
}
