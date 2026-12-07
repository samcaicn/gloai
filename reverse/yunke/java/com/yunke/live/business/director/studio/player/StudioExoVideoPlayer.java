package com.yunke.live.business.director.studio.player;
public final class StudioExoVideoPlayer extends com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer {
    public static final com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$Companion Companion;
    public com.yunke.live.business.director.lanso.b A;
    public com.LanSongSDK.box.LSOCamLayer B;
    public boolean C;
    public volatile int D;
    public volatile int E;
    public String F;
    public int G;
    public long H;
    public long I;
    public com.yunke.live.business.director.lanso.player.video.PlayerDaemon J;
    public final kotlin.c K;
    public final java.util.List n;
    public final float o;
    public final boolean p;
    public boolean q;
    public final android.view.Surface r;
    public final boolean s;
    public final boolean t;
    public final j4.q u;
    public final int v;
    public final boolean w;
    public final int x;
    public com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory y;
    public final com.yunke.base.YKAppContext z;

    static StudioExoVideoPlayer()
    {
        com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.Companion = new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$Companion(0);
        return;
    }

    public StudioExoVideoPlayer(java.util.List p2, float p3, boolean p4, boolean p5, android.view.Surface p6, boolean p7, boolean p8, j4.q p9, int p10, boolean p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "videoInfoList");
        this.n = p2;
        this.o = p3;
        this.p = p4;
        this.q = p5;
        this.r = p6;
        this.s = p7;
        this.t = p8;
        this.u = p9;
        this.v = p10;
        this.w = p11;
        this.x = p12;
        if ((1 > p10) || (p10 >= 4)) {
            String v1_1 = new StringBuilder;
            v1_1();
            v1_1.append("音频通道ID必须在1-3之间，当前值: ");
            v1_1.append(p10);
            throw new IllegalArgumentException(v1_1.toString().toString());
        } else {
            kotlin.c v2_7 = timber.log.Timber.a.v("VideoPlayer");
            String v3_3 = new StringBuilder();
            v3_3.append("初始化视频播放器，音频通道ID: ");
            v3_3.append(p10);
            Object[] v4_3 = new Object[0];
            v2_7.a(v3_3.toString(), v4_3);
            this.z = com.yunke.base.YKAppContext.Companion.getContext();
            this.K = kotlin.d.a(new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$isLiveStream$2(this));
            return;
        }
    }

    public synthetic StudioExoVideoPlayer(java.util.List p3, float p4, boolean p5, boolean p6, android.view.Surface p7, boolean p8, boolean p9, j4.q p10, int p11, boolean p12, int p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 4) != 0) {
            p5 = 0;
        }
        if ((p14 & 8) != 0) {
            p6 = 0;
        }
        if ((p14 & 32) != 0) {
            if (p4 <= 0) {
                p8 = 0;
            } else {
                p8 = 1;
            }
        }
        if ((p14 & 64) != 0) {
            p9 = 1;
        }
        if ((p14 & 128) != 0) {
            p10 = 0;
        }
        if ((p14 & 256) != 0) {
            p11 = 1;
        }
        if ((p14 & 1024) != 0) {
            p13 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static final synthetic com.yunke.live.business.director.lanso.b A(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0)
    {
        return p0.A;
    }

    public static final synthetic boolean B(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0)
    {
        return p0.q;
    }

    public static final synthetic androidx.media3.exoplayer.ExoPlayer C(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0)
    {
        return p0.k();
    }

    public static final synthetic boolean D(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0)
    {
        return p0.s;
    }

    public static final synthetic void E(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0)
    {
        p0.X();
        return;
    }

    public static final synthetic void F(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0)
    {
        p0.Z();
        return;
    }

    public static final synthetic void G(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0, int p1)
    {
        p0.b0(p1);
        return;
    }

    public static final synthetic void H(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0, androidx.media3.common.VideoSize p1)
    {
        p0.d0(p1);
        return;
    }

    public static final synthetic boolean I(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0)
    {
        return p0.C;
    }

    public static final synthetic void J(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0, String p1)
    {
        p0.g0(p1);
        return;
    }

    public static final synthetic void K(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0, androidx.media3.common.PlaybackException p1)
    {
        p0.j0(p1);
        return;
    }

    public static final synthetic void L(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0)
    {
        p0.l0();
        return;
    }

    public static final synthetic void M(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0, String p1)
    {
        p0.F = p1;
        return;
    }

    public static final synthetic void N(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0, float p1)
    {
        p0.w0(p1);
        return;
    }

    private final void O()
    {
        java.util.Iterator v0_1 = this.n.iterator();
        while (v0_1.hasNext()) {
            androidx.media3.common.MediaItem v1_11 = ((com.yunke.api.live.model.VideoInfo) v0_1.next());
            androidx.media3.exoplayer.ExoPlayer v2_4 = new androidx.media3.common.MediaItem$Builder().setMediaId(v1_11.getId()).setTag(v1_11).setUri(v1_11.getRealSourceUrl());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "setUri(...)");
            if (m3.d.a.b(v1_11.getRealSourceUrl())) {
                androidx.media3.common.MediaItem v1_8 = new androidx.media3.common.MediaItem$LiveConfiguration$Builder().setTargetOffsetMs(1000).setMaxPlaybackSpeed(1066192077).setMinPlaybackSpeed(1063675494).build();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "build(...)");
                v2_4.setLiveConfiguration(v1_8);
            }
            androidx.media3.common.MediaItem v1_9 = v2_4.build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "build(...)");
            androidx.media3.exoplayer.ExoPlayer v2_5 = this.k();
            if (v2_5 != null) {
                v2_5.addMediaItem(v1_9);
            }
        }
        return;
    }

    private final boolean P()
    {
        int v2_3 = this.n.iterator();
        while (v2_3.hasNext()) {
            if (m3.d.a.b(((com.yunke.api.live.model.VideoInfo) v2_3.next()).getRealSourceUrl())) {
                return 1;
            }
        }
        return 0;
    }

    private final void Q(androidx.media3.exoplayer.ExoPlayer$Builder p8)
    {
        if ((!this.f0()) && (!com.yunke.base.utils.o.a.c())) {
            androidx.media3.exoplayer.DefaultLoadControl$Builder v0_6 = 65536;
        } else {
            v0_6 = 32768;
        }
        androidx.media3.exoplayer.DefaultLoadControl$Builder v0_3 = new androidx.media3.exoplayer.DefaultLoadControl$Builder().setAllocator(new androidx.media3.exoplayer.upstream.DefaultAllocator(1, v0_6));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "setAllocator(...)");
        if (!this.f0()) {
            v0_3.setPrioritizeTimeOverSizeThresholds(0).setBufferDurationsMs(5000, 15000, 2500, 5000);
            String v1_3 = new Object[0];
            timber.log.Timber.a.v("VideoPlayer").k("配置点播视频缓冲策略 - 最小:5000ms, 最大:15000ms", v1_3);
        } else {
            v0_3.setPrioritizeTimeOverSizeThresholds(1).setBufferDurationsMs(1000, 2000, 1000, 1000);
            p8.setSeekBackIncrementMs(1000);
            p8.setSeekForwardIncrementMs(1000);
            String v1_4 = new Object[0];
            timber.log.Timber.a.v("VideoPlayer").k("配置直播流缓冲策略 - 最小:1000ms, 最大:2000ms", v1_4);
        }
        p8.setWakeMode(2);
        androidx.media3.exoplayer.DefaultLoadControl v7_9 = new androidx.media3.common.AudioAttributes$Builder;
        v7_9();
        androidx.media3.exoplayer.DefaultLoadControl v7_12 = v7_9.setContentType(3).setUsage(1).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_12, "build(...)");
        p8.setAudioAttributes(v7_12, 0);
        p8.setLoadControl(v0_3.build());
        return;
    }

    private final void R()
    {
        androidx.media3.exoplayer.ExoPlayer v0 = this.k();
        if (v0 != null) {
            int v4_0;
            android.view.Surface v1_10 = timber.log.Timber.a.v("VideoPlayer");
            int v3_4 = this.s;
            if (v3_4 != 0) {
                v4_0 = "启用";
            } else {
                v4_0 = "禁用";
            }
            int v5_1 = new StringBuilder();
            v5_1.append("配置播放器 - withAudio: ");
            v5_1.append(v3_4);
            v5_1.append(", 音频轨道");
            v5_1.append(v4_0);
            int v5_2 = new Object[0];
            v1_10.a(v5_1.toString(), v5_2);
            v0.setTrackSelectionParameters(v0.getTrackSelectionParameters().buildUpon().setTrackTypeDisabled(1, (this.s ^ 1)).build());
            this.O();
            this.m0();
            v0.setPlayWhenReady(this.t);
            if (this.p) {
                v0.setRepeatMode(2);
            }
            v0.setShuffleModeEnabled(this.q);
            this.p0();
            v0.setVideoSurface(this.r);
            v0.addListener(this.V());
            com.yunke.live.business.director.lanso.player.video.ExoPlayerAnalyticsListener v7_2 = new com.yunke.live.business.director.lanso.player.video.ExoPlayerAnalyticsListener;
            v7_2("VideoPlayer", 0);
            v0.addAnalyticsListener(v7_2);
            v0.prepare();
        }
        return;
    }

    private final void S(androidx.media3.exoplayer.ExoPlayer$Builder p14, boolean p15)
    {
        if ((!this.w) || (this.o <= 0)) {
            int v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory v2_0 = new com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory(this.z, new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$configureRenderersFactory$factory$1(v0_3, this), new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$configureRenderersFactory$factory$2(v0_3, this), 0, this.s, p15, this.x, 1, 8, 0);
        v2_0.setEnableDecoderFallback(1);
        v2_0.forceDisableMediaCodecAsynchronousQueueing();
        this.y = v2_0;
        p14.setRenderersFactory(v2_0);
        return;
    }

    private final void T(boolean p5)
    {
        androidx.media3.exoplayer.ExoPlayer$Builder v0_4 = timber.log.Timber.a.v("VideoPlayer");
        com.yunke.base.YKAppContext v1_3 = this.f0();
        Object[] v2_3 = new StringBuilder();
        v2_3.append("开始创建播放器，软解码: ");
        v2_3.append(p5);
        v2_3.append(", 直播流: ");
        v2_3.append(v1_3);
        Object[] v2_1 = new Object[0];
        v0_4.k(v2_3.toString(), v2_1);
        androidx.media3.exoplayer.ExoPlayer$Builder v0_1 = this.J;
        if (v0_1 != null) {
            v0_1.e();
        }
        this.l0();
        androidx.media3.exoplayer.ExoPlayer$Builder v0_3 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.z);
        this.Q(v0_3);
        this.S(v0_3, p5);
        this.r(v0_3.build());
        this.R();
        return;
    }

    public static synthetic void U(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.T(p1);
        return;
    }

    private final androidx.media3.common.Player$Listener V()
    {
        return new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$createPlayerListener$1(this);
    }

    private final void X()
    {
        if (this.f0()) {
            kotlinx.coroutines.g.b(this.i(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$handleAudioTrackNotFoundError$1(this, 0), 2, 0);
        }
        return;
    }

    private final void Y()
    {
        long v2_10;
        this.o0();
        androidx.media3.exoplayer.ExoPlayer v0_0 = System.currentTimeMillis();
        if (!this.f0()) {
            v2_10 = 550;
        } else {
            v2_10 = 500;
        }
        if ((this.H > 0) && ((v0_0 - this.I) < v2_10)) {
            long v2_1 = this.k();
            if ((v2_1 != 0) && (this.H == v2_1.getCurrentPosition())) {
                int v1_2;
                androidx.media3.exoplayer.ExoPlayer v0_2 = timber.log.Timber.a.v("VideoPlayer");
                if (!this.f0()) {
                    v1_2 = "点播";
                } else {
                    v1_2 = "直播流";
                }
                long v2_4 = new StringBuilder();
                v2_4.append("检测到重复缓冲（");
                v2_4.append(v1_2);
                v2_4.append("），尝试跳转 50ms");
                long v2_7 = new Object[0];
                v0_2.r(v2_4.toString(), v2_7);
                androidx.media3.exoplayer.ExoPlayer v0_3 = this.k();
                if (v0_3 != null) {
                    v0_3.seekTo(this.G, (this.H + 50));
                }
                return;
            }
        }
        this.I = v0_0;
        this.s0();
        return;
    }

    private final void Z()
    {
        com.yunke.api.live.model.VideoInfo v0_0 = this.k();
        if (v0_0 != null) {
            com.yunke.api.live.model.VideoInfo v0_2 = v0_0.getCurrentMediaItem();
            if (v0_2 != null) {
                com.yunke.api.live.model.VideoInfo v0_4;
                com.yunke.api.live.model.VideoInfo v0_3 = v0_2.localConfiguration;
                if (v0_3 == null) {
                    v0_4 = 0;
                } else {
                    v0_4 = v0_3.tag;
                }
                if ((v0_4 instanceof com.yunke.api.live.model.VideoInfo)) {
                    if (this.v == 1) {
                        com.yunke.api.live.c.a.a(((com.yunke.api.live.model.VideoInfo) v0_4));
                    }
                    this.t0(((com.yunke.api.live.model.VideoInfo) v0_4));
                }
            }
        }
        this.o0();
        return;
    }

    private final void a0()
    {
        this.h0();
        return;
    }

    private final void b0(int p14)
    {
        if (p14 == 1) {
            Object[] v0_3 = new Object[0];
            timber.log.Timber.a.v("VideoPlayer").k("播放器空闲", v0_3);
            this.v0();
        } else {
            if (p14 == 2) {
                Object[] v0_2 = new Object[0];
                timber.log.Timber.a.v("VideoPlayer").k("缓冲中...", v0_2);
                this.Y();
            } else {
                if (p14 == 3) {
                    String v5_2;
                    timber.log.Timber$a v3_2 = timber.log.Timber.a;
                    String v5_0 = new Object[0];
                    v3_2.v("VideoPlayer").k("准备就绪，开始播放", v5_0);
                    this.c0();
                    long v4_1 = v3_2.v("VideoPlayer");
                    String v5_1 = this.k();
                    if (v5_1 == null) {
                        v5_2 = 0;
                    } else {
                        v5_2 = Float.valueOf(v5_1.getVolume());
                    }
                    String v5_6;
                    kotlinx.coroutines.m0 v7_1 = new StringBuilder();
                    v7_1.append("STATE_READY : currentVolume:");
                    v7_1.append(v5_2);
                    kotlinx.coroutines.m0 v7_2 = new Object[0];
                    v4_1.a(v7_1.toString(), v7_2);
                    long v4_2 = v3_2.v("VideoPlayer");
                    String v5_5 = this.k();
                    if (v5_5 == null) {
                        v5_6 = 0;
                    } else {
                        v5_6 = Long.valueOf(v5_5.getCurrentLiveOffset());
                    }
                    kotlinx.coroutines.m0 v7_5 = new StringBuilder();
                    v7_5.append("STATE_READY : currentLiveOffset:");
                    v7_5.append(v5_6);
                    kotlinx.coroutines.m0 v7_6 = new Object[0];
                    v4_2.a(v7_5.toString(), v7_6);
                    long v4_3 = this.k();
                    if ((v4_3 != 0) && (v4_3.isCurrentMediaItemLive() == 1)) {
                        String v2_5 = this.k();
                        if ((v2_5 != null) && (v2_5.getCurrentLiveOffset() > 3000)) {
                            Object[] v0_4 = new Object[0];
                            v3_2.v("VideoPlayer").k("落后进度超过3秒，seekToDefaultPosition()", v0_4);
                            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$handlePlaybackStateChange$1$1(this, 0), 3, 0);
                        }
                    }
                } else {
                    if (p14 == 4) {
                        Object[] v0_1 = new Object[0];
                        timber.log.Timber.a.v("VideoPlayer").k("播放结束", v0_1);
                        this.a0();
                    }
                }
            }
        }
        h.a.b.setValue(Integer.valueOf(p14));
        return;
    }

    private final void c0()
    {
        this.v0();
        this.o0();
        this.Z();
        return;
    }

    private final void d0(androidx.media3.common.VideoSize p6)
    {
        timber.log.Timber$b v0_0 = p6.width;
        if (v0_0 != null) {
            Object[] v1_2 = p6.height;
            if (v1_2 != null) {
                int v2_1 = p6.unappliedRotationDegrees;
                if ((v2_1 != 90) && (v2_1 != 270)) {
                    this.D = v0_0;
                    this.E = p6.height;
                } else {
                    this.D = v1_2;
                    this.E = p6.width;
                }
                timber.log.Timber$b v0_4 = timber.log.Timber.a.v("VideoPlayer");
                Object[] v1_1 = p6.width;
                int v2_0 = p6.height;
                String v6_1 = p6.unappliedRotationDegrees;
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("视频尺寸变化 - 宽度: ");
                v3_1.append(v1_1);
                v3_1.append(", 高度: ");
                v3_1.append(v2_0);
                v3_1.append(", 旋转: ");
                v3_1.append(v6_1);
                v3_1.append("°");
                Object[] v1_6 = new Object[0];
                v0_4.k(v3_1.toString(), v1_6);
                this.x0();
            }
        }
        return;
    }

    private final void e0()
    {
        String v5_2;
        this.f0();
        this.J = new com.yunke.live.business.director.lanso.player.video.PlayerDaemon(new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$initializePlayerDaemon$1(this), 12000);
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("VideoPlayer");
        if (!this.f0()) {
            v5_2 = "点播视频";
        } else {
            v5_2 = "直播流";
        }
        Object[] v1_1 = new StringBuilder();
        v1_1.append("初始化播放器守护进程，超时时间: ");
        v1_1.append(12000);
        v1_1.append("ms (");
        v1_1.append(v5_2);
        v1_1.append(")");
        Object[] v1_4 = new Object[0];
        v0_1.a(v1_1.toString(), v1_4);
        return;
    }

    private final boolean f0()
    {
        return ((Boolean) this.K.getValue()).booleanValue();
    }

    private final void g0(String p5)
    {
        int v0_0 = this.k();
        if (v0_0 != 0) {
            int v0_1 = v0_0.getCurrentMediaItemIndex();
            timber.log.Timber$b v1_1 = timber.log.Timber.a.v("VideoPlayer");
            long v2_1 = this.H;
            String v4_1 = new StringBuilder;
            v4_1();
            v4_1.append(p5);
            v4_1.append(" - 播放位置: index=");
            v4_1.append(v0_1);
            v4_1.append(", position=");
            v4_1.append(v2_1);
            v4_1.append("ms");
            Object[] v5_5 = new Object[0];
            v1_1.k(v4_1.toString(), v5_5);
        }
        return;
    }

    private final void h0()
    {
        this.v0();
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$onPlaybackComplete$1(this, 0), 3, 0);
        return;
    }

    private final void j0(androidx.media3.common.PlaybackException p11)
    {
        String v2_1;
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("VideoPlayer");
        if (p11 == null) {
            v2_1 = 0;
        } else {
            v2_1 = Integer.valueOf(p11.errorCode);
        }
        Object[] v3_1 = new StringBuilder();
        v3_1.append("开始恢复播放，错误类型: ");
        v3_1.append(v2_1);
        Object[] v3_3 = new Object[0];
        v0_1.r(v3_1.toString(), v3_3);
        this.v0();
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$recoverFromPlaybackError$1(this, p11, 0), 3, 0);
        return;
    }

    public static synthetic void k0(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0, androidx.media3.common.PlaybackException p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.j0(p1);
        return;
    }

    private final void l0()
    {
        Throwable v0_0 = this.k();
        if (v0_0 != null) {
            String v4_4 = new Object[0];
            timber.log.Timber.a.v("VideoPlayer").a("释放旧的播放器实例，避免 WifiLock 泄漏", v4_4);
            try {
                v0_0.stop();
                try {
                    v0_0.release();
                } catch (Throwable v0_1) {
                    timber.log.Timber.a.s(v0_1);
                }
                this.r(0);
            } catch (String v4_0) {
                timber.log.Timber.a.s(v4_0);
            } catch (Throwable v0_2) {
                Object[] v3_0 = new Object[0];
                timber.log.Timber.a.v("VideoPlayer").f(v0_2, "释放旧播放器时发生异常", v3_0);
                this.r(0);
            } catch (Throwable v0_3) {
                this.r(0);
                throw v0_3;
            }
        }
        return;
    }

    private final void m0()
    {
        if ((this.G > 0) || (this.H > 0)) {
            androidx.media3.exoplayer.ExoPlayer v0_5 = timber.log.Timber.a.v("VideoPlayer");
            int v1_0 = this.G;
            long v2_0 = this.H;
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("恢复播放位置: index=");
            v4_1.append(v1_0);
            v4_1.append(", position=");
            v4_1.append(v2_0);
            v4_1.append("ms");
            long v2_2 = new Object[0];
            v0_5.a(v4_1.toString(), v2_2);
            androidx.media3.exoplayer.ExoPlayer v0_2 = this.k();
            if (v0_2 != null) {
                v0_2.seekTo(this.G, this.H);
            }
        }
        return;
    }

    private final void o0()
    {
        long v0_0 = this.k();
        if (v0_0 != 0) {
            long v0_1;
            this.G = v0_0.getCurrentMediaItemIndex();
            long v0_3 = this.k();
            if (v0_3 == 0) {
                v0_1 = 0;
            } else {
                v0_1 = v0_3.getCurrentPosition();
            }
            this.H = v0_1;
        }
        return;
    }

    private final void p0()
    {
        int v4_1;
        com.yunke.live.business.hook.audio.AudioPCMHookManager v0_8 = ((com.yunke.live.business.h) com.yunke.live.business.i.a.c().getValue()).a();
        int v1_0 = timber.log.Timber.a.v("VideoPlayer");
        String v2_0 = this.s;
        Object[] v3_1 = com.yunke.live.business.HeadsetDetectionManager.a.e();
        if (this.k() == null) {
            v4_1 = 0;
        } else {
            v4_1 = 1;
        }
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("设置音量: volume=");
        v6_1.append(v0_8);
        v6_1.append(", withAudio=");
        v6_1.append(v2_0);
        v6_1.append(", isPlugged=");
        v6_1.append(v3_1);
        v6_1.append(", videoPlayer not null=");
        v6_1.append(v4_1);
        Object[] v3_2 = new Object[0];
        v1_0.a(v6_1.toString(), v3_2);
        this.w0(v0_8);
        if (this.w) {
            com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().setVideoChannelVolume(this.v, this.o);
        }
        return;
    }

    private final void s0()
    {
        if (!com.yunke.api.live.LiveConfig.a.y()) {
            com.yunke.live.business.director.lanso.player.video.PlayerDaemon v1_1 = this.J;
            if (v1_1 != null) {
                v1_1.d();
            }
        } else {
            com.yunke.live.business.director.lanso.player.video.PlayerDaemon v1_2 = this.J;
            if (v1_2 != null) {
                v1_2.e();
                return;
            }
        }
        return;
    }

    private final void t0(com.yunke.api.live.model.VideoInfo p7)
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$startPlayingVideo$1(this, p7, 0), 3, 0);
        return;
    }

    private final void u0()
    {
        kotlinx.coroutines.g.b(this.i(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$startVolumeListener$1(this, 0), 2, 0);
        kotlinx.coroutines.g.b(this.i(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$startVolumeListener$2(this, 0), 2, 0);
        return;
    }

    private final void v0()
    {
        com.yunke.live.business.director.lanso.player.video.PlayerDaemon v0_1 = this.J;
        if (v0_1 != null) {
            v0_1.e();
        }
        return;
    }

    public static final synthetic boolean w(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0)
    {
        return p0.P();
    }

    private final void w0(float p8)
    {
        timber.log.Timber$b v3_3;
        Object[] v0_0 = timber.log.Timber.a;
        androidx.media3.exoplayer.ExoPlayer v2_4 = v0_0.v("VideoPlayer");
        if (this.k() == null) {
            v3_3 = 0;
        } else {
            v3_3 = 1;
        }
        boolean v5_1 = new StringBuilder();
        v5_1.append("updatePlayerVolume:");
        v5_1.append(p8);
        v5_1.append(", player not null = ");
        v5_1.append(v3_3);
        boolean v5_2 = new Object[0];
        v2_4.a(v5_1.toString(), v5_2);
        timber.log.Timber$b v3_1 = 0;
        if ((!this.w) || ((com.yunke.live.business.HeadsetDetectionManager.a.e()) || (!com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().isAudioHookStart()))) {
            if (p8 == 1065353216) {
                p8 = this.o;
            }
        } else {
            p8 = 0;
        }
        androidx.media3.exoplayer.ExoPlayer v2_10 = v0_0.v("VideoPlayer");
        boolean v5_4 = new StringBuilder();
        v5_4.append("finalVolume:");
        v5_4.append(p8);
        Object[] v6_3 = new Object[0];
        v2_10.a(v5_4.toString(), v6_3);
        androidx.media3.exoplayer.ExoPlayer v2_11 = this.k();
        if (v2_11 != null) {
            if ((p8 != 0) && (this.s)) {
                v3_1 = p8;
            }
            v2_11.setVolume(v3_1);
        }
        String v7_2;
        timber.log.Timber$b v8_1 = v0_0.v("VideoPlayer");
        String v7_1 = this.k();
        if (v7_1 == null) {
            v7_2 = 0;
        } else {
            v7_2 = Float.valueOf(v7_1.getVolume());
        }
        Object[] v0_2 = new StringBuilder();
        v0_2.append("currentVolume:");
        v0_2.append(v7_2);
        Object[] v0_3 = new Object[0];
        v8_1.a(v0_2.toString(), v0_3);
        return;
    }

    public static final synthetic void x(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0, boolean p1)
    {
        p0.T(p1);
        return;
    }

    private final declared_synchronized void x0()
    {
        timber.log.Timber$b v0_0 = this.D;
        Object[] v1_0 = this.E;
        if (v0_0 != null) {
            if (v1_0 != null) {
                timber.log.Timber$b v0_1;
                com.LanSongSDK.box.LSOCamLayer v3_2 = this.B;
                if (v3_2 == null) {
                    v0_1 = 0;
                } else {
                    j4.q v4_0 = timber.log.Timber.a.v("VideoPlayer");
                    String v5_1 = new StringBuilder();
                    v5_1.append("更新视频旋转 - 宽度: ");
                    v5_1.append(v0_0);
                    v5_1.append(", 高度: ");
                    v5_1.append(v1_0);
                    Object[] v6_2 = new Object[0];
                    v4_0.a(v5_1.toString(), v6_2);
                    j4.q v4_1 = this.u;
                    if (v4_1 == null) {
                    } else {
                        v4_1.invoke(v3_2, Integer.valueOf(v0_0), Integer.valueOf(v1_0));
                        v0_1 = kotlin.l.a;
                    }
                }
                if (v0_1 != null) {
                    return;
                } else {
                    Object[] v1_3 = new Object[0];
                    timber.log.Timber.a.v("VideoPlayer").r("视频图层为空，无法更新旋转", v1_3);
                    return;
                }
            } else {
            }
        }
        com.LanSongSDK.box.LSOCamLayer v3_1 = timber.log.Timber.a.v("VideoPlayer");
        j4.q v4_4 = new StringBuilder();
        v4_4.append("视频尺寸无效，跳过旋转更新: width=");
        v4_4.append(v0_0);
        v4_4.append(", height=");
        v4_4.append(v1_0);
        Object[] v1_4 = new Object[0];
        v3_1.r(v4_4.toString(), v1_4);
        return;
    }

    public static final synthetic int y(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0)
    {
        return p0.v;
    }

    public static final synthetic String z(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p0)
    {
        return p0.F;
    }

    public final int W()
    {
        com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory v0 = this.y;
        if (v0 == null) {
            return this.x;
        } else {
            return v0.h();
        }
    }

    public int e()
    {
        int v0_1 = this.k();
        if (v0_1 == 0) {
            return -1;
        } else {
            return v0_1.getCurrentMediaItemIndex();
        }
    }

    public int h()
    {
        androidx.media3.exoplayer.ExoPlayer v0 = this.k();
        if (v0 == null) {
            return this.n.size();
        } else {
            return v0.getMediaItemCount();
        }
    }

    public final void i0()
    {
        this.C = 0;
        this.v0();
        com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().clearVideoChannelPcm(this.v);
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$pausePlay$1(this, 0), 3, 0);
        return;
    }

    public com.yunke.api.live.model.VideoInfo j(int p2)
    {
        if ((p2 >= 0) && (p2 < this.n.size())) {
            return ((com.yunke.api.live.model.VideoInfo) this.n.get(p2));
        } else {
            return 0;
        }
    }

    public boolean l()
    {
        int v0_1 = this.k();
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1.isPlaying();
        }
    }

    public final void n0()
    {
        this.C = 1;
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$resumePlay$1(this, 0), 3, 0);
        this.s0();
        return;
    }

    public boolean o(int p11, long p12)
    {
        String v1_0 = this.k();
        if (v1_0 != null) {
            Object[] v4_6 = v1_0.getMediaItemCount();
            if ((p11 >= null) && (p11 < v4_6)) {
                Object[] v4_0 = v1_0.getCurrentMediaItemIndex();
                if ((v4_0 != p11) || (p12 != 0)) {
                    timber.log.Timber$b v10_7;
                    this.o0();
                    String v6_2 = timber.log.Timber.a;
                    timber.log.Timber$b v7 = v6_2.v("VideoPlayer");
                    Object[] v8_1 = new StringBuilder();
                    v8_1.append("切换视频：从索引 ");
                    v8_1.append(v4_0);
                    v8_1.append(" 切换到索引 ");
                    v8_1.append(p11);
                    v8_1.append("，起始位置：");
                    v8_1.append(p12);
                    v8_1.append("ms");
                    Object[] v8_2 = new Object[0];
                    v7.k(v8_1.toString(), v8_2);
                    this.v0();
                    v1_0.seekTo(p11, p12);
                    this.G = p11;
                    this.H = p12;
                    timber.log.Timber$b v10_5 = v1_0.getMediaItemAt(p11);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_5, "getMediaItemAt(...)");
                    timber.log.Timber$b v10_6 = v10_5.localConfiguration;
                    String v1_2 = 0;
                    if (v10_6 == null) {
                        v10_7 = 0;
                    } else {
                        v10_7 = v10_6.tag;
                    }
                    if ((v10_7 instanceof com.yunke.api.live.model.VideoInfo)) {
                        v1_2 = ((com.yunke.api.live.model.VideoInfo) v10_7);
                    }
                    String v1_4;
                    timber.log.Timber$b v10_8 = v6_2.v("VideoPlayer");
                    if (v1_2 == null) {
                        v1_4 = "未知";
                    } else {
                        v1_4 = v1_2.getName();
                        if (v1_4 == null) {
                        }
                    }
                    Object[] v4_8 = new StringBuilder();
                    v4_8.append("视频切换成功：\n目标索引：");
                    v4_8.append(p11);
                    v4_8.append("\n视频名称：");
                    v4_8.append(v1_4);
                    v4_8.append("\n起始位置：");
                    v4_8.append(p12);
                    v4_8.append("ms");
                    Object[] v4_9 = new Object[0];
                    v10_8.k(v4_8.toString(), v4_9);
                    return 1;
                } else {
                    timber.log.Timber$b v10_11 = timber.log.Timber.a.v("VideoPlayer");
                    Object[] v12_1 = new StringBuilder();
                    v12_1.append("目标索引与当前索引相同，无需切换 index=");
                    v12_1.append(p11);
                    Object[] v12_2 = new Object[0];
                    v10_11.a(v12_1.toString(), v12_2);
                    return 1;
                }
            } else {
                timber.log.Timber$b v10_2 = timber.log.Timber.a.v("VideoPlayer");
                Object[] v12_4 = new StringBuilder();
                v12_4.append("切换视频失败：索引超出范围 index=");
                v12_4.append(p11);
                v12_4.append(", 总数=");
                v12_4.append(v4_6);
                Object[] v12_5 = new Object[0];
                v10_2.r(v12_4.toString(), v12_5);
                return 0;
            }
        } else {
            String v11_4 = new Object[0];
            timber.log.Timber.a.v("VideoPlayer").r("切换视频失败：播放器未初始化", v11_4);
            return 0;
        }
    }

    public void p(com.LanSongSDK.box.LSOCamLayer p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "lsoCamLayer");
        this.B = p2;
        if ((this.D > 0) && (this.E > 0)) {
            this.x0();
        }
        return;
    }

    public void q0(com.yunke.live.business.director.lanso.b p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.A = p2;
        return;
    }

    public final void r0(int p1)
    {
        com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory v0_1 = this.y;
        if (v0_1 != null) {
            v0_1.i(p1);
        }
        return;
    }

    public void s()
    {
        this.C = 1;
        com.yunke.live.business.i.a.a(0);
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$startPlay$1(this, 0), 3, 0);
        this.u0();
        this.e0();
        return;
    }

    public void t()
    {
        this.C = 0;
        this.v0();
        timber.log.Timber$b v1_4 = this.J;
        if (v1_4 != null) {
            v1_4.b();
        }
        this.J = 0;
        com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().clearVideoChannelPcm(this.v);
        timber.log.Timber$b v1_3 = timber.log.Timber.a.v("VideoPlayer");
        String v2_2 = this.v;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("停止播放，清除音频通道 ");
        v3_1.append(v2_2);
        v3_1.append(" 的数据");
        Object[] v0_1 = new Object[0];
        v1_3.a(v3_1.toString(), v0_1);
        super.t();
        return;
    }
}
