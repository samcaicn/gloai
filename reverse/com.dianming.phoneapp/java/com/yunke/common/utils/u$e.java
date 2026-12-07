package com.yunke.common.utils;
 class u$e implements android.media.MediaPlayer$OnCompletionListener {
    final synthetic android.graphics.drawable.AnimationDrawable a;
    final synthetic com.yunke.common.utils.u b;

    u$e(com.yunke.common.utils.u p1, android.graphics.drawable.AnimationDrawable p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onCompletion(android.media.MediaPlayer p2)
    {
        this.b.r();
        android.widget.ImageView v2_2 = this.a;
        if (v2_2 != null) {
            v2_2.stop();
        }
        if (com.yunke.common.utils.u.b(this.b) != null) {
            com.yunke.common.utils.u.b(this.b).setImageResource(com.yunke.enterprise.R$drawable.anim_record_play);
        }
        return;
    }
}
