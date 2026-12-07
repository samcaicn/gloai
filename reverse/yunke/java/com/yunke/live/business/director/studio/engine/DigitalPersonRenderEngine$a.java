package com.yunke.live.business.director.studio.engine;
public final class DigitalPersonRenderEngine$a implements com.LanSongSDK.box.OnAddSurfaceLayerEventListener {
    public final synthetic com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine a;
    public final synthetic j4.l b;

    public DigitalPersonRenderEngine$a(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p1, j4.l p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public static synthetic void a(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0, j4.l p1)
    {
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine$a.e(p0, p1);
        return;
    }

    public static synthetic void b(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine$a.d(p0);
        return;
    }

    public static synthetic void c(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0, android.view.Surface p1)
    {
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine$a.f(p0, p1);
        return;
    }

    public static final void d(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.u(p1);
        return;
    }

    public static final void e(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p1, j4.l p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$onLayerCreated");
        p1.e(p2);
        return;
    }

    public static final void f(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p1, android.view.Surface p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$s");
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.J(p1, p2);
        return;
    }

    public void onSurfaceLayerCreated(com.LanSongSDK.box.LSOCamLayer p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "lsoCamLayer");
        int v0_13 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
        com.yunke.api.studio.model.DigitalPersonComponent v1_0 = com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.v(this.a).getId();
        Object[] v2_1 = new StringBuilder();
        v2_1.append("数字人图层创建成功: ");
        v2_1.append(v1_0);
        Object[] v2_3 = new Object[0];
        v0_13.a(v2_1.toString(), v2_3);
        this.a.o(p5);
        int v0_3 = this.a;
        v0_3.f(p5, com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.v(v0_3));
        int v0_5 = com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.z(this.a);
        if (v0_5 != 0) {
            v0_5.p(p5);
        }
        if ((com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.B(this.a)) && (com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.x(this.a).isEmpty())) {
            p5.setVisibility(8);
        }
        this.b.invoke(p5);
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.w(this.a).post(new com.yunke.live.business.director.studio.engine.o(this.a));
        return;
    }

    public void onSurfaceLayerError(String p8)
    {
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine v0_0 = timber.log.Timber.a;
        long v2_0 = v0_0.v("DigitalPersonComponentEngine");
        int v3_6 = com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.v(this.a).getId();
        int v4_1 = this.a.i().isRunning();
        String v5_1 = new StringBuilder();
        v5_1.append("数字人图层错误: ");
        v5_1.append(v3_6);
        v5_1.append(", error: ");
        v5_1.append(p8);
        v5_1.append(", layerRender.isRunning: ");
        v5_1.append(v4_1);
        String v5_2 = new Object[0];
        v2_0.d(v5_1.toString(), v5_2);
        if ((p8 != null) && (kotlin.text.StringsKt__StringsKt.K(p8, "先调用start()", 0, 2, 0) == 1)) {
            android.os.Handler v8_2 = v0_0.v("DigitalPersonComponentEngine");
            com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine v0_3 = com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.v(this.a).getId();
            com.yunke.live.business.director.studio.engine.n v1_2 = new StringBuilder();
            v1_2.append("layerRender 未启动，500ms 后重试: ");
            v1_2.append(v0_3);
            com.yunke.live.business.director.studio.engine.n v1_3 = new Object[0];
            v8_2.r(v1_2.toString(), v1_3);
            com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.w(this.a).postDelayed(new com.yunke.live.business.director.studio.engine.n(this.a, this.b), 500);
        }
        return;
    }

    public void onSurfaceLayerRelease()
    {
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
        String v1_4 = com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.v(this.a).getId();
        Object[] v2_0 = new StringBuilder();
        v2_0.append("数字人图层释放: ");
        v2_0.append(v1_4);
        Object[] v2_2 = new Object[0];
        v0_1.a(v2_0.toString(), v2_2);
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.C(this.a);
        return;
    }

    public void onSurfaceTextureAvailable()
    {
        return;
    }

    public void onSurfaceTextureCreated(android.graphics.SurfaceTexture p6, android.view.Surface p7)
    {
        timber.log.Timber$b v6_0 = timber.log.Timber.a;
        timber.log.Timber$b v1 = v6_0.v("DigitalPersonComponentEngine");
        String v2_3 = com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.v(this.a).getId();
        int v3_0 = new StringBuilder();
        v3_0.append("数字人 Surface 创建: ");
        v3_0.append(v2_3);
        Object[] v4_1 = new Object[0];
        v1.a(v3_0.toString(), v4_1);
        if (p7 == null) {
            String v5_1 = this.a;
            timber.log.Timber$b v6_1 = v6_0.v("DigitalPersonComponentEngine");
            String v5_3 = com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.v(v5_1).getId();
            Object[] v7_2 = new StringBuilder();
            v7_2.append("Surface 为 null: ");
            v7_2.append(v5_3);
            Object[] v7_3 = new Object[0];
            v6_1.r(v7_2.toString(), v7_3);
            return;
        } else {
            String v5_5 = this.a;
            com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.I(v5_5, p7);
            com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.w(v5_5).post(new com.yunke.live.business.director.studio.engine.m(v5_5, p7));
            return;
        }
    }
}
