package com.yunke.live.business.director.studio.engine;
public final class VideoRenderEngine$a implements com.LanSongSDK.box.OnAddSurfaceLayerEventListener {
    public final synthetic com.yunke.live.business.director.studio.engine.VideoRenderEngine a;
    public final synthetic j4.l b;

    public VideoRenderEngine$a(com.yunke.live.business.director.studio.engine.VideoRenderEngine p1, j4.l p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public static synthetic void a(com.yunke.live.business.director.studio.engine.VideoRenderEngine p0, android.view.Surface p1)
    {
        com.yunke.live.business.director.studio.engine.VideoRenderEngine$a.d(p0, p1);
        return;
    }

    public static synthetic void b(com.yunke.live.business.director.studio.engine.VideoRenderEngine p0, j4.l p1)
    {
        com.yunke.live.business.director.studio.engine.VideoRenderEngine$a.c(p0, p1);
        return;
    }

    public static final void c(com.yunke.live.business.director.studio.engine.VideoRenderEngine p1, j4.l p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$onLayerCreated");
        p1.e(p2);
        return;
    }

    public static final void d(com.yunke.live.business.director.studio.engine.VideoRenderEngine p1, android.view.Surface p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$s");
        com.yunke.live.business.director.studio.engine.VideoRenderEngine.x(p1, p2);
        return;
    }

    public void onSurfaceLayerCreated(com.LanSongSDK.box.LSOCamLayer p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "lsoCamLayer");
        com.yunke.live.business.director.studio.player.StudioExoVideoPlayer v0_6 = timber.log.Timber.a.v("VideoComponentEngine");
        com.yunke.api.studio.model.VideoComponent v1_0 = com.yunke.live.business.director.studio.engine.VideoRenderEngine.t(this.a).getId();
        Object[] v2_1 = new StringBuilder();
        v2_1.append("视频图层创建成功: ");
        v2_1.append(v1_0);
        Object[] v2_3 = new Object[0];
        v0_6.a(v2_1.toString(), v2_3);
        this.a.o(p5);
        com.yunke.live.business.director.studio.player.StudioExoVideoPlayer v0_3 = this.a;
        v0_3.f(p5, com.yunke.live.business.director.studio.engine.VideoRenderEngine.t(v0_3));
        com.yunke.live.business.director.studio.player.StudioExoVideoPlayer v0_5 = com.yunke.live.business.director.studio.engine.VideoRenderEngine.s(this.a);
        if (v0_5 != null) {
            v0_5.p(p5);
        }
        this.b.invoke(p5);
        return;
    }

    public void onSurfaceLayerError(String p9)
    {
        int v4_1;
        com.yunke.live.business.director.studio.engine.VideoRenderEngine v0_0 = timber.log.Timber.a;
        long v2_0 = v0_0.v("VideoComponentEngine");
        int v3_6 = com.yunke.live.business.director.studio.engine.VideoRenderEngine.t(this.a).getId();
        int v4_0 = this.a.i();
        if (v4_0 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = Boolean.valueOf(v4_0.isRunning());
        }
        Object[] v6_1 = new StringBuilder();
        v6_1.append("视频图层错误: ");
        v6_1.append(v3_6);
        v6_1.append(", error: ");
        v6_1.append(p9);
        v6_1.append(", layerRender.isRunning: ");
        v6_1.append(v4_1);
        Object[] v6_2 = new Object[0];
        v2_0.d(v6_1.toString(), v6_2);
        if ((p9 != null) && (kotlin.text.StringsKt__StringsKt.K(p9, "先调用start()", 0, 2, 0) == 1)) {
            android.os.Handler v9_2 = v0_0.v("VideoComponentEngine");
            com.yunke.live.business.director.studio.engine.VideoRenderEngine v0_3 = com.yunke.live.business.director.studio.engine.VideoRenderEngine.t(this.a).getId();
            com.yunke.live.business.director.studio.engine.x v1_2 = new StringBuilder();
            v1_2.append("layerRender 未启动，500ms 后重试: ");
            v1_2.append(v0_3);
            com.yunke.live.business.director.studio.engine.x v1_3 = new Object[0];
            v9_2.r(v1_2.toString(), v1_3);
            com.yunke.live.business.director.studio.engine.VideoRenderEngine.r(this.a).postDelayed(new com.yunke.live.business.director.studio.engine.x(this.a, this.b), 500);
        }
        return;
    }

    public void onSurfaceLayerRelease()
    {
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("VideoComponentEngine");
        String v1_4 = com.yunke.live.business.director.studio.engine.VideoRenderEngine.t(this.a).getId();
        Object[] v2_0 = new StringBuilder();
        v2_0.append("视频图层释放: ");
        v2_0.append(v1_4);
        Object[] v2_2 = new Object[0];
        v0_1.a(v2_0.toString(), v2_2);
        com.yunke.live.business.director.studio.engine.VideoRenderEngine.v(this.a);
        return;
    }

    public void onSurfaceTextureAvailable()
    {
        return;
    }

    public void onSurfaceTextureCreated(android.graphics.SurfaceTexture p6, android.view.Surface p7)
    {
        timber.log.Timber$b v6_0 = timber.log.Timber.a;
        timber.log.Timber$b v1 = v6_0.v("VideoComponentEngine");
        String v2_3 = com.yunke.live.business.director.studio.engine.VideoRenderEngine.t(this.a).getId();
        int v3_0 = new StringBuilder();
        v3_0.append("视频 Surface 创建: ");
        v3_0.append(v2_3);
        Object[] v4_1 = new Object[0];
        v1.a(v3_0.toString(), v4_1);
        if (p7 == null) {
            String v5_1 = this.a;
            timber.log.Timber$b v6_1 = v6_0.v("VideoComponentEngine");
            String v5_3 = com.yunke.live.business.director.studio.engine.VideoRenderEngine.t(v5_1).getId();
            Object[] v7_2 = new StringBuilder();
            v7_2.append("Surface 为 null: ");
            v7_2.append(v5_3);
            Object[] v7_3 = new Object[0];
            v6_1.r(v7_2.toString(), v7_3);
            return;
        } else {
            String v5_5 = this.a;
            com.yunke.live.business.director.studio.engine.VideoRenderEngine.w(v5_5, p7);
            com.yunke.live.business.director.studio.engine.VideoRenderEngine.r(v5_5).post(new com.yunke.live.business.director.studio.engine.w(v5_5, p7));
            return;
        }
    }
}
