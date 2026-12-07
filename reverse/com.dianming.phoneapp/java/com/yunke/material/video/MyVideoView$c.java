package com.yunke.material.video;
 class MyVideoView$c implements android.media.MediaPlayer$OnSeekCompleteListener {
    final synthetic com.yunke.material.video.MyVideoView a;

    MyVideoView$c(com.yunke.material.video.MyVideoView p1)
    {
        this.a = p1;
        return;
    }

    public void onSeekComplete(android.media.MediaPlayer p2)
    {
        if (com.yunke.material.video.MyVideoView.f(this.a) != null) {
            com.yunke.material.video.MyVideoView.f(this.a).onSeekComplete(p2);
        }
        return;
    }
}
