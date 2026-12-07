package com.yunke.material.video;
 class MyVideoView$e extends android.os.Handler {
    final synthetic com.yunke.material.video.MyVideoView a;

    MyVideoView$e(com.yunke.material.video.MyVideoView p1)
    {
        this.a = p1;
        return;
    }

    public void handleMessage(android.os.Message p5)
    {
        android.os.Message v0_0 = p5.what;
        if (v0_0 == null) {
            this.a.r();
        } else {
            if ((v0_0 == 1) && (this.a.n())) {
                this.a.w(p5.arg1);
                this.sendMessageDelayed(com.yunke.material.video.MyVideoView.h(this.a).obtainMessage(1, p5.arg1, p5.arg2), ((long) p5.arg2));
            }
        }
        super.handleMessage(p5);
        return;
    }
}
