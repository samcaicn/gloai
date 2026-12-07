package com.yunke.live.business.director.studio.engine;
public final class BGMusicRenderEngine extends com.yunke.live.business.director.studio.engine.BaseRenderEngine {
    public static final com.yunke.live.business.director.studio.engine.BGMusicRenderEngine$Companion Companion;
    public com.yunke.live.business.director.studio.player.StudioExoAudioPlayer f;
    public final android.os.Handler g;
    public final kotlinx.coroutines.m0 h;

    static BGMusicRenderEngine()
    {
        com.yunke.live.business.director.studio.engine.BGMusicRenderEngine.Companion = new com.yunke.live.business.director.studio.engine.BGMusicRenderEngine$Companion(0);
        return;
    }

    public BGMusicRenderEngine(com.yunke.live.business.director.studio.d p2, com.yunke.api.live.model.RenderFormat p3, com.lansosdk.box.LSOLayerRender p4, com.yunke.api.studio.model.BGMusicComponent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programHost");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "component");
        super(p2, p3, p4, p5);
        super.g = new android.os.Handler(android.os.Looper.getMainLooper());
        super.h = kotlinx.coroutines.n0.a(kotlinx.coroutines.m2.b(0, 1, 0).plus(kotlinx.coroutines.x0.a()));
        return;
    }

    public static synthetic void p(com.yunke.live.business.director.studio.engine.BGMusicRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.BGMusicRenderEngine.w(p0);
        return;
    }

    public static synthetic void q(com.yunke.live.business.director.studio.engine.BGMusicRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.BGMusicRenderEngine.t(p0);
        return;
    }

    private final String s(String p3)
    {
        if (com.yunke.base.utils.u.a.a(p3)) {
            java.io.File v2_2 = new java.io.File;
            v2_2(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), p3));
            if (v2_2.exists()) {
                p3 = v2_2.getAbsolutePath();
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
        }
        return p3;
    }

    public static final void t(com.yunke.live.business.director.studio.engine.BGMusicRenderEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.u();
        return;
    }

    private final void u()
    {
        timber.log.Timber$b v0_8 = this.r().getAudioLibraryList();
        Object[] v4_0 = new java.util.ArrayList(kotlin.collections.p.t(v0_8, 10));
        timber.log.Timber$b v0_0 = v0_8.iterator();
        while (v0_0.hasNext()) {
            String v3_12 = ((com.yunke.api.live.model.AudioInfo) v0_0.next());
            v4_0.add(new com.yunke.api.live.model.AudioInfo(v3_12.getId(), v3_12.getMaterialId(), v3_12.getName(), this.s(v3_12.getRealSourceUrl()), v3_12.getDuration()));
        }
        String v3_4 = new com.yunke.live.business.director.studio.player.StudioExoAudioPlayer(v4_0, this.r().getVolume(), 1, 1, this.r().getShuffleModeEnabled(), j3.b.a.d(this.k().e().getTaskInfo().getLivePlatform()));
        v3_4.s();
        v3_4.R(this.k());
        this.f = v3_4;
        timber.log.Timber$b v0_7 = timber.log.Timber.a.v("BGMusicRenderEngine");
        String v3_6 = this.r().getId();
        Object[] v4_4 = this.r().getAudioLibraryList().size();
        boolean v5_2 = this.r().getShuffleModeEnabled();
        StringBuilder v6_6 = new StringBuilder();
        v6_6.append("背景音乐播放器初始化成功: ");
        v6_6.append(v3_6);
        v6_6.append(", 音频数量: ");
        v6_6.append(v4_4);
        v6_6.append(", 随机播放: ");
        v6_6.append(v5_2);
        Object[] v4_6 = new Object[0];
        v0_7.a(v6_6.toString(), v4_6);
        return;
    }

    private final void v()
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(Thread.currentThread(), this.g.getLooper().getThread())) {
            timber.log.Timber$b v2_0 = this.f;
            if (v2_0 != null) {
                v2_0.t();
            }
            this.f = 0;
            timber.log.Timber$b v2_5 = timber.log.Timber.a.v("BGMusicRenderEngine");
            StringBuilder v3_4 = this.r().getId();
            String v4_2 = new StringBuilder();
            v4_2.append("背景音乐播放器已释放: ");
            v4_2.append(v3_4);
            String v4_3 = new Object[0];
            v2_5.a(v4_2.toString(), v4_3);
            return;
        } else {
            this.g.post(new com.yunke.live.business.director.studio.engine.f(this));
            return;
        }
    }

    public static final void w(com.yunke.live.business.director.studio.engine.BGMusicRenderEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.v();
        return;
    }

    public void e(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onLayerCreated");
        timber.log.Timber$b v3_2 = timber.log.Timber.a.v("BGMusicRenderEngine");
        String v2_4 = this.r().getId();
        Object[] v0_2 = new StringBuilder();
        v0_2.append("背景音乐组件 ");
        v0_2.append(v2_4);
        v0_2.append(" 不需要图层");
        Object[] v0_4 = new Object[0];
        v3_2.a(v0_2.toString(), v0_4);
        return;
    }

    public void m()
    {
        android.os.Handler v0_0 = timber.log.Timber.a;
        String v2_3 = v0_0.v("BGMusicRenderEngine");
        String v3_3 = this.r().getAudioLibraryList().size();
        int v4_1 = new StringBuilder();
        v4_1.append("BGMusicRenderEngine init, 音频数量: ");
        v4_1.append(v3_3);
        Object[] v5_1 = new Object[0];
        v2_3.a(v4_1.toString(), v5_1);
        if (!this.r().getAudioLibraryList().isEmpty()) {
            this.g.post(new com.yunke.live.business.director.studio.engine.e(this));
            return;
        } else {
            android.os.Handler v0_2 = v0_0.v("BGMusicRenderEngine");
            String v6_2 = this.r().getId();
            com.yunke.live.business.director.studio.engine.e v1_4 = new StringBuilder();
            v1_4.append("背景音乐组件 ");
            v1_4.append(v6_2);
            v1_4.append(" 没有音频列表，跳过初始化");
            com.yunke.live.business.director.studio.engine.e v1_5 = new Object[0];
            v0_2.r(v1_4.toString(), v1_5);
            return;
        }
    }

    public void n()
    {
        kotlinx.coroutines.n0.c(this.h, 0, 1, 0);
        this.v();
        timber.log.Timber$b v0_2 = timber.log.Timber.a.v("BGMusicRenderEngine");
        String v3_2 = this.r().getId();
        Object[] v1_2 = new StringBuilder();
        v1_2.append("BGMusicRenderEngine 已释放: ");
        v1_2.append(v3_2);
        Object[] v1_4 = new Object[0];
        v0_2.a(v1_2.toString(), v1_4);
        return;
    }

    public final com.yunke.api.studio.model.BGMusicComponent r()
    {
        com.yunke.api.studio.model.BGMusicComponent v1_1 = this.g();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type com.yunke.api.studio.model.BGMusicComponent");
        return ((com.yunke.api.studio.model.BGMusicComponent) v1_1);
    }
}
