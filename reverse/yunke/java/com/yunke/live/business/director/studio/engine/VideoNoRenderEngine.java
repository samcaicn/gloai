package com.yunke.live.business.director.studio.engine;
public final class VideoNoRenderEngine extends com.yunke.live.business.director.studio.engine.BaseRenderEngine {
    public static final com.yunke.live.business.director.studio.engine.VideoNoRenderEngine$Companion Companion;
    public final int f;
    public com.yunke.live.business.director.studio.player.StudioExoVideoPlayer g;
    public final android.os.Handler h;

    static VideoNoRenderEngine()
    {
        com.yunke.live.business.director.studio.engine.VideoNoRenderEngine.Companion = new com.yunke.live.business.director.studio.engine.VideoNoRenderEngine$Companion(0);
        return;
    }

    public VideoNoRenderEngine(com.yunke.live.business.director.studio.d p2, com.yunke.api.live.model.RenderFormat p3, com.yunke.api.studio.model.VideoComponent p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programHost");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "component");
        super(p2, p3, 0, p4);
        super.f = p5;
        super.h = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static synthetic void p(com.yunke.live.business.director.studio.engine.VideoNoRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.VideoNoRenderEngine.s(p0);
        return;
    }

    public static synthetic void q(com.yunke.live.business.director.studio.engine.VideoNoRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.VideoNoRenderEngine.u(p0);
        return;
    }

    public static final void s(com.yunke.live.business.director.studio.engine.VideoNoRenderEngine p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        try {
            p4.v();
            return;
        } catch (Exception v0_1) {
            timber.log.Timber$b v1_1 = timber.log.Timber.a.v("VideoNoRenderEngine");
            String v4_2 = p4.r().getId();
            Object[] v2_1 = new StringBuilder();
            v2_1.append("VideoNoRenderEngine 初始化失败: ");
            v2_1.append(v4_2);
            Object[] v2_3 = new Object[0];
            v1_1.f(v0_1, v2_1.toString(), v2_3);
            return;
        }
    }

    public static final void u(com.yunke.live.business.director.studio.engine.VideoNoRenderEngine p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_1 = p4.g;
        if (v0_1 != 0) {
            v0_1.t();
        }
        p4.g = 0;
        return;
    }

    public void e(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onLayerCreated");
        timber.log.Timber$b v3_2 = timber.log.Timber.a.v("VideoNoRenderEngine");
        String v2_3 = this.r().getId();
        Object[] v0_2 = new StringBuilder();
        v0_2.append("无图层模式不添加视频图层: ");
        v0_2.append(v2_3);
        Object[] v0_4 = new Object[0];
        v3_2.a(v0_2.toString(), v0_4);
        return;
    }

    public void m()
    {
        android.os.Handler v0_0 = timber.log.Timber.a;
        String v2_3 = v0_0.v("VideoNoRenderEngine");
        String v3_3 = this.r().getVideoList().size();
        int v4_1 = new StringBuilder();
        v4_1.append("VideoNoRenderEngine init, 视频数量: ");
        v4_1.append(v3_3);
        Object[] v5_1 = new Object[0];
        v2_3.a(v4_1.toString(), v5_1);
        if (!this.r().getVideoList().isEmpty()) {
            this.h.post(new com.yunke.live.business.director.studio.engine.s(this));
            return;
        } else {
            android.os.Handler v0_2 = v0_0.v("VideoNoRenderEngine");
            String v6_2 = this.r().getId();
            com.yunke.live.business.director.studio.engine.s v1_4 = new StringBuilder();
            v1_4.append("视频组件 ");
            v1_4.append(v6_2);
            v1_4.append(" 没有视频列表，跳过");
            com.yunke.live.business.director.studio.engine.s v1_5 = new Object[0];
            v0_2.r(v1_4.toString(), v1_5);
            return;
        }
    }

    public void n()
    {
        this.t();
        this.o(0);
        timber.log.Timber$b v0_2 = timber.log.Timber.a.v("VideoNoRenderEngine");
        String v3_1 = this.r().getId();
        Object[] v1_1 = new StringBuilder();
        v1_1.append("VideoNoRenderEngine 已释放: ");
        v1_1.append(v3_1);
        Object[] v1_3 = new Object[0];
        v0_2.a(v1_1.toString(), v1_3);
        return;
    }

    public final com.yunke.api.studio.model.VideoComponent r()
    {
        com.yunke.api.studio.model.VideoComponent v1_1 = this.g();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type com.yunke.api.studio.model.VideoComponent");
        return ((com.yunke.api.studio.model.VideoComponent) v1_1);
    }

    public final void t()
    {
        this.h.post(new com.yunke.live.business.director.studio.engine.t(this));
        return;
    }

    public final void v()
    {
        try {
            if (!this.r().getVideoList().isEmpty()) {
                timber.log.Timber$b v0_3;
                if (!this.r().isMuted()) {
                    v0_3 = this.r().getVolume();
                } else {
                    v0_3 = 0;
                }
                String v4_2 = new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer(this.r().getVideoList(), v0_3, (kotlin.jvm.internal.Intrinsics.areEqual(this.r().getId(), this.k().e().getDurationByComponentId()) ^ 1), this.r().getShuffleModeEnabled(), 0, 0, 0, 0, this.f, j3.b.a.d(this.k().e().getTaskInfo().getLivePlatform()), 0, 1120, 0);
                v4_2.q0(this.k());
                v4_2.q(this.r().getPlaybackSpeed());
                v4_2.s();
                this.g = v4_2;
                timber.log.Timber$b v0_16 = timber.log.Timber.a.v("VideoNoRenderEngine");
                String v4_4 = this.r().getId();
                Object[] v5_3 = new StringBuilder();
                v5_3.append("VideoNoRenderEngine 播放器已启动: ");
                v5_3.append(v4_4);
                Object[] v5_4 = new Object[0];
                v0_16.a(v5_3.toString(), v5_4);
                return;
            } else {
                return;
            }
        } catch (timber.log.Timber$b v0_18) {
            timber.log.Timber$b v2_1 = timber.log.Timber.a.v("VideoNoRenderEngine");
            String v1_3 = this.r().getId();
            String v4_0 = new StringBuilder();
            v4_0.append("VideoNoRenderEngine 设置播放器失败: ");
            v4_0.append(v1_3);
            Object[] v3_0 = new Object[0];
            v2_1.f(v0_18, v4_0.toString(), v3_0);
            return;
        }
    }
}
