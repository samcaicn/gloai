package com.yunke.material.video;
 class MyVideoView$a implements android.media.MediaPlayer$OnCompletionListener {
    final synthetic com.yunke.material.video.MyVideoView a;

    MyVideoView$a(com.yunke.material.video.MyVideoView p1)
    {
        this.a = p1;
        return;
    }

    public void onCompletion(android.media.MediaPlayer p3)
    {
        com.yunke.material.video.MyVideoView.i(this.a, 5);
        if (com.yunke.material.video.MyVideoView.c(this.a) != null) {
            com.yunke.material.video.MyVideoView.c(this.a).onCompletion(p3);
        }
        return;
    }
}
