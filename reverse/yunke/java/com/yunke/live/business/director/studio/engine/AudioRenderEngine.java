package com.yunke.live.business.director.studio.engine;
public final class AudioRenderEngine extends com.yunke.live.business.director.studio.engine.BaseRenderEngine {
    public static final com.yunke.live.business.director.studio.engine.AudioRenderEngine$Companion Companion;
    public com.yunke.live.business.director.studio.player.StudioExoAudioPlayer f;
    public final android.os.Handler g;
    public final kotlinx.coroutines.m0 h;
    public boolean i;

    static AudioRenderEngine()
    {
        com.yunke.live.business.director.studio.engine.AudioRenderEngine.Companion = new com.yunke.live.business.director.studio.engine.AudioRenderEngine$Companion(0);
        return;
    }

    public AudioRenderEngine(com.yunke.live.business.director.studio.d p2, com.yunke.api.live.model.RenderFormat p3, com.lansosdk.box.LSOLayerRender p4, com.yunke.api.studio.model.AudioComponent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programHost");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "component");
        super(p2, p3, p4, p5);
        super.g = new android.os.Handler(android.os.Looper.getMainLooper());
        super.h = kotlinx.coroutines.n0.a(kotlinx.coroutines.m2.b(0, 1, 0).plus(kotlinx.coroutines.x0.a()));
        return;
    }

    public static final void A(com.yunke.live.business.director.studio.engine.AudioRenderEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.z();
        return;
    }

    public static final void C(com.yunke.live.business.director.studio.engine.AudioRenderEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.live.business.director.studio.player.StudioExoAudioPlayer v1_1 = p1.f;
        if (v1_1 != null) {
            v1_1.O();
        }
        return;
    }

    public static synthetic void p(com.yunke.live.business.director.studio.engine.AudioRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.AudioRenderEngine.A(p0);
        return;
    }

    public static synthetic void q(com.yunke.live.business.director.studio.engine.AudioRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.AudioRenderEngine.v(p0);
        return;
    }

    public static synthetic void r(com.yunke.live.business.director.studio.engine.AudioRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.AudioRenderEngine.y(p0);
        return;
    }

    public static synthetic void s(com.yunke.live.business.director.studio.engine.AudioRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.AudioRenderEngine.C(p0);
        return;
    }

    public static final void v(com.yunke.live.business.director.studio.engine.AudioRenderEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.w();
        return;
    }

    public static final void y(com.yunke.live.business.director.studio.engine.AudioRenderEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.live.business.director.studio.player.StudioExoAudioPlayer v1_1 = p1.f;
        if (v1_1 != null) {
            v1_1.M();
        }
        return;
    }

    public final void B()
    {
        this.i = 0;
        this.g.post(new com.yunke.live.business.director.studio.engine.c(this));
        return;
    }

    public void e(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onLayerCreated");
        timber.log.Timber$b v3_2 = timber.log.Timber.a.v("AudioRenderEngine");
        String v2_4 = this.t().getId();
        Object[] v0_2 = new StringBuilder();
        v0_2.append("音频组件 ");
        v0_2.append(v2_4);
        v0_2.append(" 不需要图层");
        Object[] v0_4 = new Object[0];
        v3_2.a(v0_2.toString(), v0_4);
        return;
    }

    public void m()
    {
        android.os.Handler v0_0 = timber.log.Timber.a;
        String v2_3 = v0_0.v("AudioRenderEngine");
        String v3_3 = this.t().getAudioLibraryList().size();
        int v4_1 = new StringBuilder();
        v4_1.append("AudioRenderEngine init, 音频数量: ");
        v4_1.append(v3_3);
        Object[] v5_1 = new Object[0];
        v2_3.a(v4_1.toString(), v5_1);
        if (!this.t().getAudioLibraryList().isEmpty()) {
            this.g.post(new com.yunke.live.business.director.studio.engine.a(this));
            return;
        } else {
            android.os.Handler v0_2 = v0_0.v("AudioRenderEngine");
            String v6_2 = this.t().getId();
            com.yunke.live.business.director.studio.engine.a v1_4 = new StringBuilder();
            v1_4.append("音频组件 ");
            v1_4.append(v6_2);
            v1_4.append(" 没有音频列表，跳过初始化");
            com.yunke.live.business.director.studio.engine.a v1_5 = new Object[0];
            v0_2.r(v1_4.toString(), v1_5);
            return;
        }
    }

    public void n()
    {
        kotlinx.coroutines.n0.c(this.h, 0, 1, 0);
        this.z();
        timber.log.Timber$b v0_2 = timber.log.Timber.a.v("AudioRenderEngine");
        String v3_2 = this.t().getId();
        Object[] v1_2 = new StringBuilder();
        v1_2.append("AudioRenderEngine 已释放: ");
        v1_2.append(v3_2);
        Object[] v1_4 = new Object[0];
        v0_2.a(v1_2.toString(), v1_4);
        return;
    }

    public final com.yunke.api.studio.model.AudioComponent t()
    {
        com.yunke.api.studio.model.AudioComponent v1_1 = this.g();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type com.yunke.api.studio.model.AudioComponent");
        return ((com.yunke.api.studio.model.AudioComponent) v1_1);
    }

    public final String u(String p3)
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

    public final void w()
    {
        timber.log.Timber$b v0_9 = this.t().getAudioLibraryList();
        Object[] v4_0 = new java.util.ArrayList(kotlin.collections.p.t(v0_9, 10));
        timber.log.Timber$b v0_1 = v0_9.iterator();
        while (v0_1.hasNext()) {
            String v3_14 = ((com.yunke.api.live.model.AudioInfo) v0_1.next());
            v4_0.add(new com.yunke.api.live.model.AudioInfo(v3_14.getId(), v3_14.getMaterialId(), v3_14.getName(), this.u(v3_14.getRealSourceUrl()), v3_14.getDuration()));
        }
        String v3_5 = new com.yunke.live.business.director.studio.player.StudioExoAudioPlayer(v4_0, this.t().getVolume(), (kotlin.jvm.internal.Intrinsics.areEqual(this.t().getId(), this.k().e().getDurationByComponentId()) ^ 1), 0, this.t().getShuffleModeEnabled(), j3.b.a.d(this.k().e().getTaskInfo().getLivePlatform()));
        v3_5.s();
        v3_5.R(this.k());
        if (this.i) {
            v3_5.M();
        }
        this.f = v3_5;
        timber.log.Timber$b v0_13 = timber.log.Timber.a.v("AudioRenderEngine");
        String v3_7 = this.t().getId();
        Object[] v4_5 = this.t().getAudioLibraryList().size();
        boolean v5_2 = this.t().getShuffleModeEnabled();
        StringBuilder v6_7 = new StringBuilder();
        v6_7.append("音频播放器初始化成功: ");
        v6_7.append(v3_7);
        v6_7.append(", 音频数量: ");
        v6_7.append(v4_5);
        v6_7.append(", 随机播放: ");
        v6_7.append(v5_2);
        Object[] v4_6 = new Object[0];
        v0_13.a(v6_7.toString(), v4_6);
        return;
    }

    public final void x()
    {
        this.i = 1;
        this.g.post(new com.yunke.live.business.director.studio.engine.b(this));
        return;
    }

    public final void z()
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(Thread.currentThread(), this.g.getLooper().getThread())) {
            timber.log.Timber$b v2_0 = this.f;
            if (v2_0 != null) {
                v2_0.t();
            }
            this.f = 0;
            timber.log.Timber$b v2_5 = timber.log.Timber.a.v("AudioRenderEngine");
            StringBuilder v3_4 = this.t().getId();
            String v4_2 = new StringBuilder();
            v4_2.append("音频播放器已释放: ");
            v4_2.append(v3_4);
            String v4_3 = new Object[0];
            v2_5.a(v4_2.toString(), v4_3);
            return;
        } else {
            this.g.post(new com.yunke.live.business.director.studio.engine.d(this));
            return;
        }
    }
}
