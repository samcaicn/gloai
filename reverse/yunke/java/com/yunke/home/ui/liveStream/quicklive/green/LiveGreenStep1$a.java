package com.yunke.home.ui.liveStream.quicklive.green;
public final class LiveGreenStep1$a implements com.LanSongSDK.box.OnAddLayerResultListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 a;
    public final synthetic String b;

    public LiveGreenStep1$a(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onError(String p1)
    {
        return;
    }

    public void onSuccess(com.LanSongSDK.box.LSOCamLayer p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "lsoCamLayer");
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.a).s0(p2);
        p2.setAudioVolume(0);
        p2.setLooping(1);
        p2.setTouchEnable(0);
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.h(this.a, p2, this.b);
        return;
    }
}
