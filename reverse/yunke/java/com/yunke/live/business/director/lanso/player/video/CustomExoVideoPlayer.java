package com.yunke.live.business.director.lanso.player.video;
public final class CustomExoVideoPlayer extends com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer {
    public static final com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$Companion Companion;
    public volatile int A;
    public String B;
    public int C;
    public long D;
    public long E;
    public com.yunke.live.business.director.lanso.player.video.PlayerDaemon F;
    public final kotlin.c G;
    public final com.yunke.live.business.director.lanso.YKLayerRenderWrapper n;
    public final com.yunke.api.live.model.LayerItemInfo o;
    public final android.view.Surface p;
    public final boolean q;
    public final boolean r;
    public com.yunke.api.live.model.TaskInfo s;
    public final boolean t;
    public final com.yunke.base.YKAppContext u;
    public com.yunke.live.business.director.lanso.b v;
    public com.LanSongSDK.box.LSOCamLayer w;
    public boolean x;
    public final java.util.List y;
    public volatile int z;

    static CustomExoVideoPlayer()
    {
        com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer.Companion = new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$Companion(0);
        return;
    }

    public CustomExoVideoPlayer(com.yunke.live.business.director.lanso.YKLayerRenderWrapper p2, com.yunke.api.live.model.LayerItemInfo p3, android.view.Surface p4, boolean p5, boolean p6, com.yunke.api.live.model.TaskInfo p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "layerRender");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "itemInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskInfo");
        this.n = p2;
        this.o = p3;
        this.p = p4;
        this.q = p5;
        this.r = p6;
        this.s = p7;
        this.t = p8;
        this.u = com.yunke.base.YKAppContext.Companion.getContext();
        kotlin.c v2_3 = p3.getVideoInfos();
        if (v2_3 == null) {
            v2_3 = kotlin.collections.o.j();
        }
        this.y = v2_3;
        this.z = p3.getOriginalWidth();
        this.A = p3.getOriginalHeight();
        this.G = kotlin.d.a(new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$isLiveStream$2(this));
        return;
    }

    public static final synthetic boolean A(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0)
    {
        return p0.r;
    }

    public static final synthetic void B(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0)
    {
        p0.T();
        return;
    }

    public static final synthetic void C(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0)
    {
        p0.V();
        return;
    }

    public static final synthetic void D(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0, int p1)
    {
        p0.X(p1);
        return;
    }

    public static final synthetic void E(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0, androidx.media3.common.VideoSize p1)
    {
        p0.Z(p1);
        return;
    }

    public static final synthetic boolean F(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0)
    {
        return p0.x;
    }

    public static final synthetic void G(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0, String p1)
    {
        p0.c0(p1);
        return;
    }

    public static final synthetic void H(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0, androidx.media3.common.PlaybackException p1)
    {
        p0.e0(p1);
        return;
    }

    public static final synthetic void I(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0)
    {
        p0.g0();
        return;
    }

    public static final synthetic void J(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0, String p1)
    {
        p0.B = p1;
        return;
    }

    public static final synthetic void K(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0, float p1)
    {
        p0.p0(p1);
        return;
    }

    public static synthetic void R(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.Q(p1);
        return;
    }

    public static synthetic void f0(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0, androidx.media3.common.PlaybackException p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.e0(p1);
        return;
    }

    public static final synthetic boolean w(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0)
    {
        return p0.M();
    }

    public static final synthetic void x(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0, boolean p1)
    {
        p0.Q(p1);
        return;
    }

    public static final synthetic String y(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0)
    {
        return p0.B;
    }

    public static final synthetic com.yunke.live.business.director.lanso.b z(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p0)
    {
        return p0.v;
    }

    public final void L()
    {
        java.util.Iterator v0_1 = this.y.iterator();
        while (v0_1.hasNext()) {
            androidx.media3.common.MediaItem v1_5 = ((com.yunke.api.live.model.VideoInfo) v0_1.next());
            androidx.media3.common.MediaItem v1_2 = new androidx.media3.common.MediaItem$Builder().setMediaId(v1_5.getId()).setTag(v1_5).setUri(v1_5.getRealSourceUrl()).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "build(...)");
            androidx.media3.exoplayer.ExoPlayer v2_5 = this.k();
            if (v2_5 != null) {
                v2_5.addMediaItem(v1_2);
            }
        }
        return;
    }

    public final boolean M()
    {
        java.util.Iterator v6_2 = this.y.iterator();
        while (v6_2.hasNext()) {
            boolean v0_1 = ((com.yunke.api.live.model.VideoInfo) v6_2.next()).getRealSourceUrl();
            int v2_0 = m3.d.a;
            if (!v2_0.c(v0_1)) {
                if (!v2_0.a(v0_1)) {
                    if (!kotlin.text.t.t(v0_1, "flv", 0, 2, 0)) {
                        if ((kotlin.text.t.D(v0_1, "rtmp://", 1)) || ((kotlin.text.t.D(v0_1, "rtmps://", 1)) || (kotlin.text.t.D(v0_1, "rtsp://", 1)))) {
                            return 1;
                        }
                    } else {
                        return 1;
                    }
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        }
        return 0;
    }

    public final void N(androidx.media3.exoplayer.ExoPlayer$Builder p8)
    {
        androidx.media3.exoplayer.DefaultLoadControl$Builder v0_4;
        if (!com.yunke.base.utils.o.a.c()) {
            v0_4 = 65536;
        } else {
            v0_4 = 32768;
        }
        androidx.media3.exoplayer.DefaultLoadControl$Builder v0_2 = new androidx.media3.exoplayer.DefaultLoadControl$Builder().setAllocator(new androidx.media3.exoplayer.upstream.DefaultAllocator(1, v0_4));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "setAllocator(...)");
        if (!this.b0()) {
            v0_2.setPrioritizeTimeOverSizeThresholds(0).setBufferDurationsMs(5000, 15000, 2500, 5000);
            String v1_2 = new Object[0];
            timber.log.Timber.a.v("VideoPlayer").k("配置点播视频缓冲策略 - 最小:5000ms, 最大:15000ms", v1_2);
        } else {
            v0_2.setPrioritizeTimeOverSizeThresholds(1).setBufferDurationsMs(3000, 15000, 3000, 3000);
            String v1_3 = new Object[0];
            timber.log.Timber.a.v("VideoPlayer").k("配置直播流缓冲策略 - 最小:3000ms, 最大:15000ms", v1_3);
        }
        p8.setWakeMode(2);
        androidx.media3.exoplayer.DefaultLoadControl v7_9 = new androidx.media3.common.AudioAttributes$Builder;
        v7_9();
        androidx.media3.exoplayer.DefaultLoadControl v7_12 = v7_9.setContentType(3).setUsage(1).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_12, "build(...)");
        p8.setAudioAttributes(v7_12, 0);
        p8.setLoadControl(v0_2.build());
        return;
    }

    public final void O()
    {
        androidx.media3.exoplayer.ExoPlayer v0 = this.k();
        if (v0 != null) {
            int v4_0;
            android.view.Surface v1_8 = timber.log.Timber.a.v("VideoPlayer");
            int v3_4 = this.r;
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
            v1_8.a(v5_1.toString(), v5_2);
            v0.setTrackSelectionParameters(v0.getTrackSelectionParameters().buildUpon().setTrackTypeDisabled(1, (this.r ^ 1)).build());
            this.L();
            this.h0();
            v0.setPlayWhenReady(1);
            if (this.q) {
                v0.setRepeatMode(2);
            }
            this.j0();
            v0.setVideoSurface(this.p);
            v0.addListener(this.S());
            com.yunke.live.business.director.lanso.player.video.ExoPlayerAnalyticsListener v7_2 = new com.yunke.live.business.director.lanso.player.video.ExoPlayerAnalyticsListener;
            v7_2("VideoPlayer", 0);
            v0.addAnalyticsListener(v7_2);
            v0.prepare();
        }
        return;
    }

    public final void P(androidx.media3.exoplayer.ExoPlayer$Builder p17, boolean p18)
    {
        boolean v1_1 = j3.b.a.c();
        timber.log.Timber$b v2_1 = timber.log.Timber.a.v("VideoPlayer");
        String v3_5 = this.r;
        Object[] v4_0 = new StringBuilder();
        v4_0.append("配置渲染器工厂 - withAudio: ");
        v4_0.append(v3_5);
        v4_0.append(", 允许Hook音频: ");
        v4_0.append(v1_1);
        v4_0.append(", 使用软解: ");
        v4_0.append(p18);
        v4_0.append(", speakerDelayMs: 0");
        Object[] v4_2 = new Object[0];
        v2_1.a(v4_0.toString(), v4_2);
        com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory v5_2 = new com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory(this.u, new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$configureRenderersFactory$1(v1_1), new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$configureRenderersFactory$2(v1_1), 0, this.r, p18, 0, 0, 136, 0);
        v5_2.setExtensionRendererMode(2);
        v5_2.setEnableDecoderFallback(1);
        p17.setRenderersFactory(v5_2);
        return;
    }

    public final void Q(boolean p5)
    {
        androidx.media3.exoplayer.ExoPlayer$Builder v0_4 = timber.log.Timber.a.v("VideoPlayer");
        com.yunke.base.YKAppContext v1_3 = this.b0();
        Object[] v2_3 = new StringBuilder();
        v2_3.append("开始创建播放器，软解码: ");
        v2_3.append(p5);
        v2_3.append(", 直播流: ");
        v2_3.append(v1_3);
        Object[] v2_1 = new Object[0];
        v0_4.k(v2_3.toString(), v2_1);
        androidx.media3.exoplayer.ExoPlayer$Builder v0_1 = this.F;
        if (v0_1 != null) {
            v0_1.e();
        }
        this.g0();
        androidx.media3.exoplayer.ExoPlayer$Builder v0_3 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.u);
        this.N(v0_3);
        this.P(v0_3, p5);
        this.r(v0_3.build());
        this.O();
        return;
    }

    public final androidx.media3.common.Player$Listener S()
    {
        return new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$createPlayerListener$1(this);
    }

    public final void T()
    {
        if (this.b0()) {
            kotlinx.coroutines.g.b(this.i(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$handleAudioTrackNotFoundError$1(this, 0), 2, 0);
        }
        return;
    }

    public final void U()
    {
        long v2_10;
        this.i0();
        androidx.media3.exoplayer.ExoPlayer v0_0 = System.currentTimeMillis();
        if (!this.b0()) {
            v2_10 = 550;
        } else {
            v2_10 = 500;
        }
        if ((this.D > 0) && ((v0_0 - this.E) < v2_10)) {
            long v2_1 = this.k();
            if ((v2_1 != 0) && (this.D == v2_1.getCurrentPosition())) {
                int v1_2;
                androidx.media3.exoplayer.ExoPlayer v0_2 = timber.log.Timber.a.v("VideoPlayer");
                if (!this.b0()) {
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
                    v0_3.seekTo(this.C, (this.D + 50));
                }
                return;
            }
        }
        this.E = v0_0;
        this.l0();
        return;
    }

    public final void V()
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
                    com.yunke.api.live.model.VideoInfo v0_1 = ((com.yunke.api.live.model.VideoInfo) v0_4);
                    com.yunke.api.live.c.a.a(v0_1);
                    this.m0(v0_1);
                }
            }
        }
        this.i0();
        return;
    }

    public final void W()
    {
        this.d0();
        return;
    }

    public final void X(int p4)
    {
        if (p4 == 1) {
            Object[] v1_4 = new Object[0];
            timber.log.Timber.a.v("VideoPlayer").k("播放器空闲", v1_4);
            this.o0();
        } else {
            if (p4 == 2) {
                Object[] v1_1 = new Object[0];
                timber.log.Timber.a.v("VideoPlayer").k("缓冲中...", v1_1);
                this.U();
            } else {
                if (p4 == 3) {
                    Object[] v1_2 = new Object[0];
                    timber.log.Timber.a.v("VideoPlayer").k("准备就绪，开始播放", v1_2);
                    this.Y();
                } else {
                    if (p4 == 4) {
                        Object[] v1_3 = new Object[0];
                        timber.log.Timber.a.v("VideoPlayer").k("播放结束", v1_3);
                        this.W();
                    }
                }
            }
        }
        h.a.b.setValue(Integer.valueOf(p4));
        return;
    }

    public final void Y()
    {
        this.o0();
        this.i0();
        this.V();
        return;
    }

    public final void Z(androidx.media3.common.VideoSize p6)
    {
        timber.log.Timber$b v0_0 = p6.width;
        if (v0_0 != null) {
            Object[] v1_2 = p6.height;
            if (v1_2 != null) {
                int v2_1 = p6.unappliedRotationDegrees;
                if ((v2_1 != 90) && (v2_1 != 270)) {
                    this.z = v0_0;
                    this.A = p6.height;
                } else {
                    this.z = v1_2;
                    this.A = p6.width;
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
                this.q0();
            }
        }
        return;
    }

    public final void a0()
    {
        String v5_2;
        this.b0();
        this.F = new com.yunke.live.business.director.lanso.player.video.PlayerDaemon(new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$initializePlayerDaemon$1(this), 12000);
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("VideoPlayer");
        if (!this.b0()) {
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

    public final boolean b0()
    {
        return ((Boolean) this.G.getValue()).booleanValue();
    }

    public final void c0(String p5)
    {
        int v0_0 = this.k();
        if (v0_0 != 0) {
            int v0_1 = v0_0.getCurrentMediaItemIndex();
            timber.log.Timber$b v1_1 = timber.log.Timber.a.v("VideoPlayer");
            long v2_1 = this.D;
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

    public final void d0()
    {
        this.o0();
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$onPlaybackComplete$1(this, 0), 3, 0);
        return;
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

    public final void e0(androidx.media3.common.PlaybackException p11)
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
        this.o0();
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$recoverFromPlaybackError$1(this, p11, 0), 3, 0);
        return;
    }

    public final void g0()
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

    public int h()
    {
        androidx.media3.exoplayer.ExoPlayer v0 = this.k();
        if (v0 == null) {
            return this.y.size();
        } else {
            return v0.getMediaItemCount();
        }
    }

    public final void h0()
    {
        if ((this.C > 0) || (this.D > 0)) {
            androidx.media3.exoplayer.ExoPlayer v0_5 = timber.log.Timber.a.v("VideoPlayer");
            int v1_0 = this.C;
            long v2_0 = this.D;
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
                v0_2.seekTo(this.C, this.D);
            }
        }
        return;
    }

    public final void i0()
    {
        long v0_0 = this.k();
        if (v0_0 != 0) {
            long v0_1;
            this.C = v0_0.getCurrentMediaItemIndex();
            long v0_3 = this.k();
            if (v0_3 == 0) {
                v0_1 = 0;
            } else {
                v0_1 = v0_3.getCurrentPosition();
            }
            this.D = v0_1;
        }
        return;
    }

    public com.yunke.api.live.model.VideoInfo j(int p2)
    {
        if ((p2 >= 0) && (p2 < this.y.size())) {
            return ((com.yunke.api.live.model.VideoInfo) this.y.get(p2));
        } else {
            return 0;
        }
    }

    public final void j0()
    {
        int v4_1;
        float v0_1 = j3.b.b(j3.b.a, this.r, 0, 2, 0);
        timber.log.Timber$b v1_1 = timber.log.Timber.a.v("VideoPlayer");
        String v2_0 = this.r;
        Object[] v3_1 = com.yunke.live.business.HeadsetDetectionManager.a.e();
        if (this.k() == null) {
            v4_1 = 0;
        } else {
            v4_1 = 1;
        }
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("设置音量:");
        v6_1.append(v0_1);
        v6_1.append(", withAudio=");
        v6_1.append(v2_0);
        v6_1.append(", isPlugged = ");
        v6_1.append(v3_1);
        v6_1.append(", videoPlayer is not null = ");
        v6_1.append(v4_1);
        Object[] v3_3 = new Object[0];
        v1_1.a(v6_1.toString(), v3_3);
        androidx.media3.exoplayer.ExoPlayer v8_1 = this.k();
        if (v8_1 != null) {
            v8_1.setVolume(v0_1);
            return;
        } else {
            return;
        }
    }

    public void k0(com.yunke.live.business.director.lanso.b p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.v = p2;
        return;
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

    public final void l0()
    {
        if (!com.yunke.api.live.LiveConfig.a.y()) {
            com.yunke.live.business.director.lanso.player.video.PlayerDaemon v1_1 = this.F;
            if (v1_1 != null) {
                v1_1.d();
            }
        } else {
            com.yunke.live.business.director.lanso.player.video.PlayerDaemon v1_2 = this.F;
            if (v1_2 != null) {
                v1_2.e();
                return;
            }
        }
        return;
    }

    public final void m0(com.yunke.api.live.model.VideoInfo p7)
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$startPlayingVideo$1(this, p7, 0), 3, 0);
        return;
    }

    public final void n0()
    {
        kotlinx.coroutines.g.b(this.i(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$startVolumeListener$1(this, 0), 2, 0);
        kotlinx.coroutines.g.b(this.i(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$startVolumeListener$2(this, 0), 2, 0);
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
                    this.i0();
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
                    this.o0();
                    v1_0.seekTo(p11, p12);
                    this.C = p11;
                    this.D = p12;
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

    public final void o0()
    {
        com.yunke.live.business.director.lanso.player.video.PlayerDaemon v0_1 = this.F;
        if (v0_1 != null) {
            v0_1.e();
        }
        return;
    }

    public void p(com.LanSongSDK.box.LSOCamLayer p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "lsoCamLayer");
        this.w = p2;
        this.q0();
        return;
    }

    public final void p0(float p8)
    {
        int v3_3;
        Object[] v0_0 = timber.log.Timber.a;
        androidx.media3.exoplayer.ExoPlayer v2_1 = v0_0.v("VideoPlayer");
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
        v2_1.a(v5_1.toString(), v5_2);
        androidx.media3.exoplayer.ExoPlayer v2_0 = this.k();
        if (v2_0 != null) {
            if ((p8 == 0) || (!this.r)) {
                p8 = 0;
            }
            v2_0.setVolume(p8);
        }
        String v7_2;
        int v8_1 = v0_0.v("VideoPlayer");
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

    public final declared_synchronized void q0()
    {
        float v0_0 = this.z;
        float v1_0 = this.A;
        com.LanSongSDK.box.LSOCamLayer v2 = this.w;
        if (v2 == null) {
            return;
        } else {
            if (v0_0 >= v1_0) {
                float v4_4;
                if (this.s.getRatioType() == com.yunke.api.live.model.RatioType.RATIO_SOURCE) {
                    v4_4 = (this.o.getRotation() + 0);
                } else {
                    if (!this.t) {
                        v4_4 = ((this.o.getRotation() + 0) - 1119092736);
                    } else {
                    }
                }
                timber.log.Timber$b v5_3 = timber.log.Timber.a.v("VideoPlayer");
                StringBuilder v6_3 = new StringBuilder();
                v6_3.append("横屏视频 - 宽度: ");
                v6_3.append(v0_0);
                v6_3.append(", 高度: ");
                v6_3.append(v1_0);
                v6_3.append(", 旋转: ");
                v6_3.append(v4_4);
                v6_3.append("°");
                float v1_1 = new Object[0];
                v5_3.a(v6_3.toString(), v1_1);
                v2.setRotation(v4_4);
                v2.setScaledValue(this.o.getScaleWidth(), this.o.getScaleHeight());
            } else {
                float v4_8 = timber.log.Timber.a.v("VideoPlayer");
                timber.log.Timber$b v5_6 = new StringBuilder();
                v5_6.append("竖屏视频 - 宽度: ");
                v5_6.append(v0_0);
                v5_6.append(", 高度: ");
                v5_6.append(v1_0);
                v5_6.append(", 旋转: -90°");
                float v1_4 = new Object[0];
                v4_8.a(v5_6.toString(), v1_4);
                v2.setRotation((this.o.getRotation() + -1028390912));
                v2.setScaledValue(this.o.getScaleHeight(), this.o.getScaleWidth());
            }
            this.n.g();
            return;
        }
    }

    public void s()
    {
        this.x = 1;
        com.yunke.live.business.i.a.a(0);
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$startPlay$1(this, 0), 3, 0);
        this.n0();
        this.a0();
        return;
    }

    public void t()
    {
        this.x = 0;
        this.o0();
        timber.log.Timber$b v1_4 = this.F;
        if (v1_4 != null) {
            v1_4.b();
        }
        this.F = 0;
        com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().clearVideoChannelPcm(1);
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.v("VideoPlayer").a("停止播放，清除视频通道1的数据", v0_1);
        super.t();
        return;
    }
}
