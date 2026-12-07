package com.yunke.home.ui.liveStream.quicklive.digital;
public final class LiveDigitalFragment$addVideoLayer$1 implements com.LanSongSDK.box.OnAddSurfaceLayerEventListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment a;

    public LiveDigitalFragment$addVideoLayer$1(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onSurfaceLayerCreated(com.LanSongSDK.box.LSOCamLayer p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "lsoCamLayer");
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.M0(this.a, p6);
        p6.setLooping(1);
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.j0(this.a, p6, com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING);
        android.graphics.Bitmap v1_0 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        android.graphics.Bitmap v1_1 = com.android.lib.base.utils.j.a(v1_0, 1121583104);
        int v3_2 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
        p6.setScaledValue(v1_1, com.android.lib.base.utils.j.a(v3_2, 1128464384));
        android.graphics.Bitmap v1_8 = (((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.a.getVb()).displayView.getViewWidth()) - (p6.getScaleWidth() / ((float) 2)));
        int v3_7 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "requireContext(...)");
        p6.setPosition((v1_8 - com.android.lib.base.utils.j.a(v3_7, 1108606976)), (((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.a.getVb()).displayView.getViewHeight()) / 1073741824));
        p6.setMaskBitmapWithRecycle(android.graphics.BitmapFactory.decodeResource(this.a.getResources(), com.yunke.base.R$drawable.mask_green_layer), 1);
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.Q0(this.a);
        return;
    }

    public void onSurfaceLayerError(String p3)
    {
        Object[] v0_1 = new StringBuilder();
        v0_1.append("error:");
        v0_1.append(p3);
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.r(v0_1.toString(), v0_3);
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
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$addVideoLayer$1$onSurfaceTextureCreated$1(this.a, p8, 0), 3, 0);
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.A0(this.a);
        return;
    }
}
