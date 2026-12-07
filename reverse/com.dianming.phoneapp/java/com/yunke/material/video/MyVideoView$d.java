package com.yunke.material.video;
 class MyVideoView$d implements android.media.MediaPlayer$OnErrorListener {
    final synthetic com.yunke.material.video.MyVideoView a;

    MyVideoView$d(com.yunke.material.video.MyVideoView p1)
    {
        this.a = p1;
        return;
    }

    public boolean onError(android.media.MediaPlayer p3, int p4, int p5)
    {
        com.yunke.material.video.MyVideoView.i(this.a, -1);
        if (com.yunke.material.video.MyVideoView.d(this.a) != null) {
            com.yunke.material.video.MyVideoView.d(this.a).onError(p3, p4, p5);
        }
        return 1;
    }
}
