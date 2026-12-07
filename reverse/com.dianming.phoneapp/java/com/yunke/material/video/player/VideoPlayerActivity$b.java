package com.yunke.material.video.player;
 class VideoPlayerActivity$b implements java.lang.Runnable {
    final synthetic com.yunke.material.video.player.VideoPlayerActivity a;

    VideoPlayerActivity$b(com.yunke.material.video.player.VideoPlayerActivity p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        com.yunke.material.video.player.VideoPlayerActivity.M(this.a, ((int) ((((float) this.a.e.getWidth()) * 1137344512) / 1144258560)));
        com.universalvideoview.UniversalVideoView v0_5 = this.a.e.getLayoutParams();
        v0_5.width = -1;
        v0_5.height = com.yunke.material.video.player.VideoPlayerActivity.L(this.a);
        this.a.e.setLayoutParams(v0_5);
        com.universalvideoview.UniversalVideoView v0_6 = this.a;
        v0_6.c.setVideoPath(com.yunke.material.video.player.VideoPlayerActivity.K(v0_6));
        this.a.c.requestFocus();
        return;
    }
}
