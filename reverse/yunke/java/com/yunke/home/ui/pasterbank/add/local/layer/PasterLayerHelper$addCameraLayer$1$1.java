package com.yunke.home.ui.pasterbank.add.local.layer;
public final class PasterLayerHelper$addCameraLayer$1$1 implements com.LanSongSDK.box.OnAddSurfaceLayerEventListener {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper a;

    public PasterLayerHelper$addCameraLayer$1$1(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p1)
    {
        this.a = p1;
        return;
    }

    public void onSurfaceLayerCreated(com.LanSongSDK.box.LSOCamLayer p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "layer");
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.j(this.a, p11);
        p11.setTouchEnable(0);
        p11.setVisibility(0);
        p11.setScaleType(com.LanSongSDK.box.LSOScaleType.FILL_COMPOSITION);
        String v1_0 = com.yunke.home.ui.pasterbank.add.local.layer.LayerItem.Companion.fromLayer(p11, "摄像头图层", 0, 0);
        v1_0.h(0);
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.a)), 0, 0, new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$addCameraLayer$1$1$onSurfaceLayerCreated$1(this.a, v1_0, p11, 0), 3, 0);
        timber.log.Timber$b v11_2 = timber.log.Timber.a.v("PasterLayerHelper");
        String v1_3 = this.a.w();
        String v2_5 = this.a.u();
        int v3_3 = (this.a.w() / 2);
        String v10_3 = (this.a.u() / 2);
        StringBuilder v4_2 = new StringBuilder();
        v4_2.append("addCameraLayer success, size: (");
        v4_2.append(v1_3);
        v4_2.append(", ");
        v4_2.append(v2_5);
        v4_2.append("), position: (");
        v4_2.append(v3_3);
        v4_2.append(", ");
        v4_2.append(v10_3);
        v4_2.append(")");
        Object[] v0_3 = new Object[0];
        v11_2.a(v4_2.toString(), v0_3);
        return;
    }

    public void onSurfaceLayerError(String p3)
    {
        timber.log.Timber$b v2_1 = timber.log.Timber.a.v("PasterLayerHelper");
        Object[] v0_4 = new StringBuilder();
        v0_4.append("addCameraLayer error: ");
        v0_4.append(p3);
        Object[] v0_2 = new Object[0];
        v2_1.r(v0_4.toString(), v0_2);
        return;
    }

    public void onSurfaceLayerRelease()
    {
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.k(this.a, 0);
        return;
    }

    public void onSurfaceTextureAvailable()
    {
        return;
    }

    public void onSurfaceTextureCreated(android.graphics.SurfaceTexture p1, android.view.Surface p2)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.k(this.a, p1);
        com.lansosdk.box.LSOOutSideCamera v0_2 = com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.g(this.a);
        if (v0_2 != null) {
            v0_2.startCamera(p1);
        }
        return;
    }
}
