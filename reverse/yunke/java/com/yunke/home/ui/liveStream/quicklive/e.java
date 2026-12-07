package com.yunke.home.ui.liveStream.quicklive;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.CameraUIHelper a;
    public final synthetic androidx.camera.view.PreviewView b;

    public synthetic e(com.yunke.home.ui.liveStream.quicklive.CameraUIHelper p1, androidx.camera.view.PreviewView p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.home.ui.liveStream.quicklive.CameraUIHelper.a(this.a, this.b);
        return;
    }
}
