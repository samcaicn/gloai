package com.yunke.common.utils;
 class u$f implements android.media.MediaPlayer$OnErrorListener {
    final synthetic android.graphics.drawable.AnimationDrawable a;
    final synthetic com.yunke.common.utils.u b;

    u$f(com.yunke.common.utils.u p1, android.graphics.drawable.AnimationDrawable p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public boolean onError(android.media.MediaPlayer p1, int p2, int p3)
    {
        this.b.r();
        int v1_3 = this.a;
        if (v1_3 != 0) {
            v1_3.stop();
        }
        if (com.yunke.common.utils.u.b(this.b) != null) {
            com.yunke.common.utils.u.b(this.b).setImageResource(com.yunke.enterprise.R$drawable.anim_record_play);
        }
        return 0;
    }
}
