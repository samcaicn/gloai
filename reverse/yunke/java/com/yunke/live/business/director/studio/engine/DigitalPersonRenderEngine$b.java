package com.yunke.live.business.director.studio.engine;
public final class DigitalPersonRenderEngine$b implements com.LanSongSDK.box.OnAddSurfaceLayerEventListener {
    public final synthetic com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine a;
    public final synthetic j4.l b;

    public DigitalPersonRenderEngine$b(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p1, j4.l p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public static synthetic void a(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine$b.c(p0);
        return;
    }

    public static synthetic void b(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine$b.d(p0);
        return;
    }

    public static final void c(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.u(p1);
        return;
    }

    public static final void d(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.u(p1);
        return;
    }

    public void onSurfaceLayerCreated(com.LanSongSDK.box.LSOCamLayer p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "lsoCamLayer");
        com.yunke.live.business.director.studio.engine.p v0_12 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
        com.yunke.api.studio.model.DigitalPersonComponent v1_0 = com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.v(this.a).getId();
        int v2_1 = new StringBuilder();
        v2_1.append("数字人暂停替换视频图层创建成功: ");
        v2_1.append(v1_0);
        Object[] v3_1 = new Object[0];
        v0_12.a(v2_1.toString(), v3_1);
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.F(this.a, 0);
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.E(this.a, p5);
        com.yunke.live.business.director.studio.engine.p v0_4 = this.a;
        v0_4.f(p5, com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.v(v0_4));
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.t(this.a, p5);
        p5.setVisibility(8);
        com.yunke.live.business.director.studio.engine.p v0_8 = com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.y(this.a);
        if (v0_8 != null) {
            v0_8.p(p5);
        }
        this.b.invoke(p5);
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.w(this.a).post(new com.yunke.live.business.director.studio.engine.p(this.a));
        return;
    }

    public void onSurfaceLayerError(String p5)
    {
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
        int v1_5 = com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.v(this.a).getId();
        Object[] v2_0 = new StringBuilder();
        v2_0.append("数字人暂停替换视频图层错误: ");
        v2_0.append(v1_5);
        v2_0.append(", error: ");
        v2_0.append(p5);
        Object[] v2_1 = new Object[0];
        v0_1.d(v2_0.toString(), v2_1);
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.F(this.a, 0);
        return;
    }

    public void onSurfaceLayerRelease()
    {
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine v0_5 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
        int v1_5 = com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.v(this.a).getId();
        int v2_0 = new StringBuilder();
        v2_0.append("数字人暂停替换视频图层释放: ");
        v2_0.append(v1_5);
        Object[] v3_1 = new Object[0];
        v0_5.a(v2_0.toString(), v3_1);
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.D(this.a);
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.G(this.a, 0);
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.E(this.a, 0);
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.H(this.a, 0);
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.F(this.a, 0);
        return;
    }

    public void onSurfaceTextureAvailable()
    {
        return;
    }

    public void onSurfaceTextureCreated(android.graphics.SurfaceTexture p4, android.view.Surface p5)
    {
        android.os.Handler v4_4 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
        String v0_4 = com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.v(this.a).getId();
        Object[] v1_0 = new StringBuilder();
        v1_0.append("数字人暂停替换视频 Surface 创建: ");
        v1_0.append(v0_4);
        Object[] v1_2 = new Object[0];
        v4_4.a(v1_0.toString(), v1_2);
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.G(this.a, p5);
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.w(this.a).post(new com.yunke.live.business.director.studio.engine.q(this.a));
        return;
    }
}
