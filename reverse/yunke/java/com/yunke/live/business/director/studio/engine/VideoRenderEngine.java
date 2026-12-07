package com.yunke.live.business.director.studio.engine;
public final class VideoRenderEngine extends com.yunke.live.business.director.studio.engine.BaseRenderEngine {
    public static final com.yunke.live.business.director.studio.engine.VideoRenderEngine$Companion Companion;
    public final int f;
    public com.yunke.live.business.director.studio.player.StudioExoVideoPlayer g;
    public android.view.Surface h;
    public final android.os.Handler i;

    static VideoRenderEngine()
    {
        com.yunke.live.business.director.studio.engine.VideoRenderEngine.Companion = new com.yunke.live.business.director.studio.engine.VideoRenderEngine$Companion(0);
        return;
    }

    public VideoRenderEngine(com.yunke.live.business.director.studio.d p2, com.yunke.api.live.model.RenderFormat p3, com.lansosdk.box.LSOLayerRender p4, com.yunke.api.studio.model.VideoComponent p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programHost");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "layerRender");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "component");
        super(p2, p3, p4, p5);
        super.f = p6;
        super.i = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    private final void A(com.LanSongSDK.box.LSOCamLayer p9, int p10, int p11)
    {
        if (!this.z().isLandscapeOrientation()) {
            if (!com.yunke.live.business.director.studio.a.a.h(this.z())) {
                if (p10 >= p11) {
                    StringBuilder v2_7 = timber.log.Timber.a.v("VideoComponentEngine");
                    String v3_2 = new StringBuilder();
                    v3_2.append("横屏视频 - 宽度: ");
                    v3_2.append(p10);
                    v3_2.append(", 高度: ");
                    v3_2.append(p11);
                    Object[] v11_6 = new Object[0];
                    v2_7.a(v3_2.toString(), v11_6);
                    p9.setRotation(this.z().getRotation());
                } else {
                    StringBuilder v2_10 = timber.log.Timber.a.v("VideoComponentEngine");
                    String v3_4 = new StringBuilder();
                    v3_4.append("竖屏视频 - 宽度: ");
                    v3_4.append(p10);
                    v3_4.append(", 高度: ");
                    v3_4.append(p11);
                    v3_4.append(", 旋转: -90°");
                    Object[] v11_7 = new Object[0];
                    v2_10.a(v3_4.toString(), v11_7);
                    p9.setRotation((this.z().getRotation() - 1119092736));
                }
            } else {
                p9.setRotation((this.z().getRotation() - 1119092736));
                StringBuilder v2_16 = timber.log.Timber.a.v("VideoComponentEngine");
                float v5_0 = p9.getRotation();
                String v6_7 = new StringBuilder();
                v6_7.append("横屏画布视频 - ");
                v6_7.append(p10);
                v6_7.append("x");
                v6_7.append(p11);
                v6_7.append(", 旋转: ");
                v6_7.append(v5_0);
                v6_7.append("°");
                Object[] v11_8 = new Object[0];
                v2_16.a(v6_7.toString(), v11_8);
            }
            timber.log.Timber$b v10_14 = this.i();
            if (v10_14 != null) {
                v10_14.requestRender();
            }
            timber.log.Timber$b v10_16 = timber.log.Timber.a.v("VideoComponentEngine");
            Object[] v11_10 = this.z().getId();
            String v9_5 = p9.getRotation();
            StringBuilder v2_18 = new StringBuilder();
            v2_18.append("视频旋转处理完成: ");
            v2_18.append(v11_10);
            v2_18.append(", 旋转角度: ");
            v2_18.append(v9_5);
            v2_18.append("°");
            Object[] v11_2 = new Object[0];
            v10_16.a(v2_18.toString(), v11_2);
            return;
        } else {
            com.yunke.live.business.director.studio.a.a.a(this.l(), this.z(), p9);
            StringBuilder v2_2 = this.i();
            if (v2_2 != null) {
                v2_2.requestRender();
            }
            StringBuilder v2_4 = timber.log.Timber.a.v("VideoComponentEngine");
            String v9_2 = p9.getRotation();
            String v6_3 = new StringBuilder();
            v6_3.append("横屏拉伸模式 - 宽度: ");
            v6_3.append(p10);
            v6_3.append(", 高度: ");
            v6_3.append(p11);
            v6_3.append(", 旋转: ");
            v6_3.append(v9_2);
            v6_3.append("°");
            timber.log.Timber$b v10_1 = new Object[0];
            v2_4.a(v6_3.toString(), v10_1);
            return;
        }
    }

    private final void B()
    {
        this.i.post(new com.yunke.live.business.director.studio.engine.v(this));
        return;
    }

    public static final void C(com.yunke.live.business.director.studio.engine.VideoRenderEngine p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        timber.log.Timber$b v2_3 = p6.g;
        if (v2_3 != null) {
            v2_3.t();
        }
        p6.g = 0;
        p6.h = 0;
        timber.log.Timber$b v2_2 = timber.log.Timber.a.v("VideoComponentEngine");
        StringBuilder v3_3 = p6.z().getId();
        String v4_2 = new StringBuilder();
        v4_2.append("视频播放器已释放: ");
        v4_2.append(v3_3);
        String v4_3 = new Object[0];
        v2_2.a(v4_2.toString(), v4_3);
        return;
    }

    public static final void E(com.yunke.live.business.director.studio.engine.VideoRenderEngine p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.live.business.director.studio.player.StudioExoVideoPlayer v1_1 = p1.g;
        if (v1_1 != null) {
            v1_1.r0(p2);
        }
        return;
    }

    public static synthetic void p(com.yunke.live.business.director.studio.engine.VideoRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.VideoRenderEngine.C(p0);
        return;
    }

    public static synthetic void q(com.yunke.live.business.director.studio.engine.VideoRenderEngine p0, int p1)
    {
        com.yunke.live.business.director.studio.engine.VideoRenderEngine.E(p0, p1);
        return;
    }

    public static final synthetic android.os.Handler r(com.yunke.live.business.director.studio.engine.VideoRenderEngine p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.live.business.director.studio.player.StudioExoVideoPlayer s(com.yunke.live.business.director.studio.engine.VideoRenderEngine p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.api.studio.model.VideoComponent t(com.yunke.live.business.director.studio.engine.VideoRenderEngine p0)
    {
        return p0.z();
    }

    public static final synthetic void u(com.yunke.live.business.director.studio.engine.VideoRenderEngine p0, com.LanSongSDK.box.LSOCamLayer p1, int p2, int p3)
    {
        p0.A(p1, p2, p3);
        return;
    }

    public static final synthetic void v(com.yunke.live.business.director.studio.engine.VideoRenderEngine p0)
    {
        p0.B();
        return;
    }

    public static final synthetic void w(com.yunke.live.business.director.studio.engine.VideoRenderEngine p0, android.view.Surface p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void x(com.yunke.live.business.director.studio.engine.VideoRenderEngine p0, android.view.Surface p1)
    {
        p0.F(p1);
        return;
    }

    private final com.yunke.api.studio.model.VideoComponent z()
    {
        com.yunke.api.studio.model.VideoComponent v1_1 = this.g();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type com.yunke.api.studio.model.VideoComponent");
        return ((com.yunke.api.studio.model.VideoComponent) v1_1);
    }

    public final void D(int p3)
    {
        int v3_1 = kotlin.ranges.a.l(p3, 0, 1000);
        this.z().setSpeakerDelayMs(v3_1);
        this.i.post(new com.yunke.live.business.director.studio.engine.u(this, v3_1));
        return;
    }

    public final void F(android.view.Surface p19)
    {
        if (!this.z().getVideoList().isEmpty()) {
            timber.log.Timber$b v0_6;
            if (!this.z().isMuted()) {
                v0_6 = this.z().getVolume();
            } else {
                v0_6 = 0;
            }
            String v4_11 = new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer(this.z().getVideoList(), v0_6, (kotlin.jvm.internal.Intrinsics.areEqual(this.z().getId(), this.k().e().getDurationByComponentId()) ^ 1), this.z().getShuffleModeEnabled(), p19, 0, 0, new com.yunke.live.business.director.studio.engine.VideoRenderEngine$setupVideoPlayer$1(this), this.f, j3.b.a.d(this.k().e().getTaskInfo().getLivePlatform()), kotlin.ranges.a.l(this.z().getSpeakerDelayMs(), 0, 1000), 96, 0);
            v4_11.q0(this.k());
            timber.log.Timber$b v0_18 = this.h();
            if (v0_18 != null) {
                v4_11.p(v0_18);
            }
            v4_11.q(this.z().getPlaybackSpeed());
            v4_11.s();
            this.g = v4_11;
            timber.log.Timber$b v0_23 = timber.log.Timber.a.v("VideoComponentEngine");
            String v4_13 = this.z().getId();
            Object[] v5_8 = this.z().getVideoList().size();
            boolean v6_0 = this.z().getShuffleModeEnabled();
            StringBuilder v7_1 = new StringBuilder();
            v7_1.append("视频播放器设置成功: ");
            v7_1.append(v4_13);
            v7_1.append(", 视频数量: ");
            v7_1.append(v5_8);
            v7_1.append(", 随机播放: ");
            v7_1.append(v6_0);
            Object[] v5_0 = new Object[0];
            v0_23.a(v7_1.toString(), v5_0);
            return;
        } else {
            timber.log.Timber$b v0_2 = timber.log.Timber.a.v("VideoComponentEngine");
            String v4_4 = this.z().getId();
            Object[] v5_2 = new StringBuilder();
            v5_2.append("视频组件 ");
            v5_2.append(v4_4);
            v5_2.append(" 没有视频列表，跳过设置播放器");
            Object[] v5_3 = new Object[0];
            v0_2.r(v5_2.toString(), v5_3);
            return;
        }
    }

    public void e(j4.l p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "onLayerCreated");
        if (!this.z().getVideoList().isEmpty()) {
            com.yunke.live.business.director.studio.engine.VideoRenderEngine$a v6_1;
            timber.log.Timber$b v0_2 = timber.log.Timber.a;
            String v3_1 = v0_2.v("VideoComponentEngine");
            String v4_1 = this.z().getId();
            int v5_2 = this.z().getVideoList().size();
            com.yunke.live.business.director.studio.engine.VideoRenderEngine$a v6_0 = this.i();
            if (v6_0 == null) {
                v6_1 = 0;
            } else {
                v6_1 = Boolean.valueOf(v6_0.isRunning());
            }
            StringBuilder v7_1 = new StringBuilder();
            v7_1.append("添加视频图层: ");
            v7_1.append(v4_1);
            v7_1.append(", 视频数量: ");
            v7_1.append(v5_2);
            v7_1.append(", layerRender.isRunning: ");
            v7_1.append(v6_1);
            int v5_3 = new Object[0];
            v3_1.a(v7_1.toString(), v5_3);
            String v3_3 = com.yunke.live.business.director.studio.a.a.f(this.l(), this.z());
            String v4_6 = this.i();
            if (v4_6 != null) {
                v4_6.addSurfaceLayer(((Number) v3_3.getFirst()).intValue(), ((Number) v3_3.getSecond()).intValue(), new com.yunke.live.business.director.studio.engine.VideoRenderEngine$a(this, p10));
            }
            timber.log.Timber$b v10_4 = v0_2.v("VideoComponentEngine");
            timber.log.Timber$b v0_12 = this.z().getId();
            String v3_9 = new StringBuilder();
            v3_9.append("addSurfaceLayer 调用完成: ");
            v3_9.append(v0_12);
            String v3_0 = new Object[0];
            v10_4.a(v3_9.toString(), v3_0);
            return;
        } else {
            timber.log.Timber$b v10_2 = timber.log.Timber.a.v("VideoComponentEngine");
            String v9_2 = this.z().getId();
            timber.log.Timber$b v0_4 = new StringBuilder();
            v0_4.append("视频组件 ");
            v0_4.append(v9_2);
            v0_4.append(" 没有视频列表，跳过");
            timber.log.Timber$b v0_5 = new Object[0];
            v10_2.r(v0_4.toString(), v0_5);
            return;
        }
    }

    public void f(com.LanSongSDK.box.LSOCamLayer p3, com.yunke.api.studio.model.BaseComponent p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "layer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "component");
        super.f(p3, p4);
        if (this.z().isLandscapeOrientation()) {
            com.yunke.live.business.director.studio.a.a.a(this.l(), this.z(), p3);
        }
        if (!this.z().isFullScreen()) {
            p3.setMaskBitmapWithRecycle(android.graphics.BitmapFactory.decodeResource(com.yunke.base.YKAppContext.Companion.getContext().getResources(), com.yunke.base.R$drawable.mask_green_layer), 1);
        }
        return;
    }

    public void m()
    {
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("VideoComponentEngine");
        String v3_4 = this.z().getVideoList().size();
        Object[] v1_2 = new StringBuilder();
        v1_2.append("VideoComponentEngine init, 视频数量: ");
        v1_2.append(v3_4);
        Object[] v1_4 = new Object[0];
        v0_1.a(v1_2.toString(), v1_4);
        return;
    }

    public void n()
    {
        this.i.removeCallbacksAndMessages(0);
        this.B();
        this.o(0);
        timber.log.Timber$b v0_2 = timber.log.Timber.a.v("VideoComponentEngine");
        String v3_2 = this.z().getId();
        Object[] v1_2 = new StringBuilder();
        v1_2.append("VideoComponentEngine 已释放: ");
        v1_2.append(v3_2);
        Object[] v1_4 = new Object[0];
        v0_2.a(v1_2.toString(), v1_4);
        return;
    }

    public final int y()
    {
        com.yunke.live.business.director.studio.player.StudioExoVideoPlayer v0 = this.g;
        if (v0 == null) {
            return this.z().getSpeakerDelayMs();
        } else {
            return v0.W();
        }
    }
}
