package com.yunke.material.video;
 class MyVideoView$b implements android.media.MediaPlayer$OnPreparedListener {
    final synthetic com.yunke.material.video.MyVideoView a;

    MyVideoView$b(com.yunke.material.video.MyVideoView p1)
    {
        this.a = p1;
        return;
    }

    public void onPrepared(android.media.MediaPlayer p4)
    {
        if (com.yunke.material.video.MyVideoView.a(this.a) == 1) {
            com.yunke.material.video.MyVideoView.i(this.a, 2);
            com.yunke.material.video.MyVideoView.j(this.a, p4.getDuration());
            com.yunke.material.video.MyVideoView.l(this.a, p4.getVideoWidth());
            com.yunke.material.video.MyVideoView.k(this.a, p4.getVideoHeight());
            android.media.MediaPlayer$OnPreparedListener v4_3 = com.yunke.material.video.MyVideoView.g(this.a);
            if (v4_3 == 2) {
                if (com.yunke.material.video.MyVideoView.e(this.a) != null) {
                    com.yunke.material.video.MyVideoView.e(this.a).onPrepared(com.yunke.material.video.MyVideoView.b(this.a));
                }
            } else {
                if (v4_3 == 3) {
                    this.a.x();
                }
            }
        }
        return;
    }
}
