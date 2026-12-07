package com.yunke.home.ui.liveStream.quicklive.mix;
public final class LiveMixFragment$addCameraLayer$1 implements com.LanSongSDK.box.OnAddSurfaceLayerEventListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment a;

    public LiveMixFragment$addCameraLayer$1(com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onSurfaceLayerCreated(com.LanSongSDK.box.LSOCamLayer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "lsoCamLayer");
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a("addCameraLayer success", v1_1);
        com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment.E0(this.a, p4);
        com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment.O0(this.a);
        com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment.i0(this.a);
        return;
    }

    public void onSurfaceLayerError(String p7)
    {
        int v1_1 = new StringBuilder();
        v1_1.append("error:");
        v1_1.append(p7);
        int v1_4 = new Object[0];
        timber.log.Timber.a.r(v1_1.toString(), v1_4);
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment$addCameraLayer$1$onSurfaceLayerError$1(this.a, 0), 3, 0);
        return;
    }

    public void onSurfaceLayerRelease()
    {
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a("onSurfaceLayerRelease", v0_1);
        return;
    }

    public void onSurfaceTextureAvailable()
    {
        return;
    }

    public void onSurfaceTextureCreated(android.graphics.SurfaceTexture p3, android.view.Surface p4)
    {
        com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment.G0(this.a, p3);
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a("onSurfaceTextureCreated", v0_1);
        try {
            Exception v2_3 = com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment.v0(this.a);
        } catch (Exception v2_1) {
            timber.log.Timber.a.s(v2_1);
            return;
        }
        if (v2_3 != null) {
            v2_3.startCamera(p3);
        }
        return;
    }
}
