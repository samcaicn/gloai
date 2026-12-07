package com.yunke.common.utils;
 class u$h implements android.media.MediaPlayer$OnCompletionListener {
    final synthetic com.yunke.common.utils.u a;

    u$h(com.yunke.common.utils.u p1)
    {
        this.a = p1;
        return;
    }

    public void onCompletion(android.media.MediaPlayer p1)
    {
        this.a.r();
        if (com.yunke.common.utils.u.a(this.a) != null) {
            com.yunke.common.utils.u.a(this.a).a();
        }
        return;
    }
}
