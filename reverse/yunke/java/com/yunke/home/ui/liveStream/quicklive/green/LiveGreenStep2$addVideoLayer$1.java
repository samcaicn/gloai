package com.yunke.home.ui.liveStream.quicklive.green;
public final class LiveGreenStep2$addVideoLayer$1 implements com.LanSongSDK.box.OnAddSurfaceLayerEventListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 a;

    public LiveGreenStep2$addVideoLayer$1(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p1)
    {
        this.a = p1;
        return;
    }

    public void onSurfaceLayerCreated(com.LanSongSDK.box.LSOCamLayer p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "lsoCamLayer");
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.a).t0(p5);
        p5.setGreenMattingType(com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING);
        p5.setGreenMattingLevel(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.a).T().S());
        p5.setMattingGreenMinThreshold(((float) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.a).T().R()));
        p5.setMattingGreenMaxThreshold(((float) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.a).T().Q()));
        ((com.yunke.home.databinding.FragmentLiveGreenBinding) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.a).getVb()).touchView.setMattingOn(1);
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.L(this.a, p5, 0, 2, 0);
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.m(this.a);
        return;
    }

    public void onSurfaceLayerError(String p1)
    {
        return;
    }

    public void onSurfaceLayerRelease()
    {
        return;
    }

    public void onSurfaceTextureAvailable()
    {
        return;
    }

    public void onSurfaceTextureCreated(android.graphics.SurfaceTexture p7, android.view.Surface p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "surface");
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.l(this.a, p8);
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.j(this.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.a)), 0, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$addVideoLayer$1$onSurfaceTextureCreated$1(this.a, p8, 0), 3, 0);
        return;
    }
}
