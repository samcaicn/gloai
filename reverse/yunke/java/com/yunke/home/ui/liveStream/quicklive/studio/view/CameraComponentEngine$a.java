package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final class CameraComponentEngine$a implements com.LanSongSDK.box.OnAddSurfaceLayerEventListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine a;
    public final synthetic com.yunke.api.studio.model.BaseComponent b;
    public final synthetic j4.l c;

    public CameraComponentEngine$a(com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine p1, com.yunke.api.studio.model.BaseComponent p2, j4.l p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void onSurfaceLayerCreated(com.LanSongSDK.box.LSOCamLayer p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "lsoCamLayer");
        timber.log.Timber$a v0_1 = timber.log.Timber.a;
        String v2_7 = new Object[0];
        v0_1.a("addCameraLayer success", v2_7);
        this.a.m(p11);
        p11.setVisibility(0);
        p11.setScaleType(com.LanSongSDK.box.LSOScaleType.FILL_COMPOSITION);
        p11.setScaledValue(this.b.getWidth(), this.b.getHeight());
        p11.setPosition((this.b.getX() + (this.b.getWidth() / ((float) 2))), (this.b.getY() + (this.b.getHeight() / ((float) 2))));
        p11.setRotation(this.b.getRotation());
        com.yunke.home.ui.liveStream.quicklive.studio.view.a.b(this.a, p11, this.b, 0, 0, 4, 0);
        this.c.invoke(p11);
        Object[] v11_3 = this.b.getX();
        String v2_10 = this.b.getY();
        float v3_11 = this.b.getWidth();
        String v10_2 = this.b.getHeight();
        StringBuilder v4_4 = new StringBuilder();
        v4_4.append("Camera layer configured: position=(");
        v4_4.append(v11_3);
        v4_4.append(", ");
        v4_4.append(v2_10);
        v4_4.append("), size=(");
        v4_4.append(v3_11);
        v4_4.append(", ");
        v4_4.append(v10_2);
        v4_4.append(")");
        Object[] v11_5 = new Object[0];
        v0_1.a(v4_4.toString(), v11_5);
        return;
    }

    public void onSurfaceLayerError(String p3)
    {
        Object[] v0_1 = new StringBuilder();
        v0_1.append("Camera layer error: ");
        v0_1.append(p3);
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.r(v0_1.toString(), v0_3);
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

    public void onSurfaceTextureCreated(android.graphics.SurfaceTexture p4, android.view.Surface p5)
    {
        Object[] v1 = new Object[0];
        timber.log.Timber.a.a("onSurfaceTextureCreated", v1);
        try {
            Exception v3_2 = com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine.q(this.a);
        } catch (Exception v3_3) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.t(v3_3, "Failed to start camera", v0_1);
            return;
        }
        if (v3_2 == null) {
            return;
        } else {
            v3_2.startCamera(p4);
            return;
        }
    }
}
