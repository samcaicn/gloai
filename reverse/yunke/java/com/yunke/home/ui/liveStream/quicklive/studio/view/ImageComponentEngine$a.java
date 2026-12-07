package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final class ImageComponentEngine$a implements com.LanSongSDK.box.OnAddLayerResultListener {
    public final synthetic int a;
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine b;
    public final synthetic com.yunke.api.studio.model.ImageComponent c;
    public final synthetic boolean d;
    public final synthetic j4.l e;
    public final synthetic String f;

    public ImageComponentEngine$a(int p1, com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine p2, com.yunke.api.studio.model.ImageComponent p3, boolean p4, j4.l p5, String p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        return;
    }

    public void onError(String p4)
    {
        String v3_1 = this.a;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("Failed to create image layer[");
        v1_1.append(v3_1);
        v1_1.append("]: ");
        v1_1.append(p4);
        Object[] v4_2 = new Object[0];
        timber.log.Timber.a.d(v1_1.toString(), v4_2);
        return;
    }

    public void onSuccess(com.LanSongSDK.box.LSOCamLayer p13)
    {
        if (p13 != null) {
            timber.log.Timber$a v1 = timber.log.Timber.a;
            int v2_6 = this.a;
            float v3_10 = new StringBuilder();
            v3_10.append("Image layer[");
            v3_10.append(v2_6);
            v3_10.append("] created successfully");
            float v3_0 = new Object[0];
            v1.a(v3_10.toString(), v3_0);
            this.b.m(p13);
            p13.setVisibility(0);
            p13.setScaledValue(this.c.getWidth(), this.c.getHeight());
            p13.setPosition((this.c.getX() + (this.c.getWidth() / ((float) 2))), (this.c.getY() + (this.c.getHeight() / ((float) 2))));
            p13.setRotation(this.c.getRotation());
            if ((this.d) && (this.c.isLoop())) {
                p13.setLooping(1);
            }
            com.yunke.home.ui.liveStream.quicklive.studio.view.a.b(this.b, p13, this.c, 0, 0, 4, 0);
            this.e.invoke(p13);
            Object[] v13_4 = this.a;
            int v2_14 = this.f;
            float v3_12 = this.c.getWidth();
            float v5_4 = this.c.getHeight();
            float v6_5 = this.c.getX();
            String v12_4 = this.c.getY();
            StringBuilder v7_2 = new StringBuilder();
            v7_2.append("Image layer[");
            v7_2.append(v13_4);
            v7_2.append("] configured: path=");
            v7_2.append(v2_14);
            v7_2.append(", size=(");
            v7_2.append(v3_12);
            v7_2.append("x");
            v7_2.append(v5_4);
            v7_2.append("), position=(");
            v7_2.append(v6_5);
            v7_2.append(", ");
            v7_2.append(v12_4);
            v7_2.append(")");
            Object[] v13_1 = new Object[0];
            v1.a(v7_2.toString(), v13_1);
            return;
        } else {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.d("Failed to create image layer: layer is null", v0_1);
            return;
        }
    }
}
