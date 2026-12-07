package com.yunke.common.utils;
 class u$b implements android.media.MediaPlayer$OnCompletionListener {
    final synthetic android.widget.TextView a;
    final synthetic String b;
    final synthetic android.graphics.drawable.AnimationDrawable c;
    final synthetic com.yunke.common.utils.u d;

    u$b(com.yunke.common.utils.u p1, android.widget.TextView p2, String p3, android.graphics.drawable.AnimationDrawable p4)
    {
        this.d = p1;
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public void onCompletion(android.media.MediaPlayer p2)
    {
        this.d.r();
        com.yunke.common.utils.u.d(this.a, this.b);
        this.c.stop();
        if (com.yunke.common.utils.u.b(this.d) != null) {
            com.yunke.common.utils.u.b(this.d).setBackgroundResource(com.yunke.enterprise.R$drawable.anim_voice_play);
        }
        return;
    }
}
