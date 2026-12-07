package com.yunke.live.business.director.studio.player;
public final class StudioExoAudioPlayer extends com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer {
    public final java.util.List n;
    public final float o;
    public final boolean p;
    public final boolean q;
    public boolean r;
    public final boolean s;
    public final com.yunke.base.YKAppContext t;
    public com.yunke.live.business.director.lanso.b u;
    public boolean v;
    public boolean w;
    public int x;
    public long y;
    public String z;

    public StudioExoAudioPlayer(java.util.List p2, float p3, boolean p4, boolean p5, boolean p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "audioInfos");
        this.n = p2;
        this.o = p3;
        this.p = p4;
        this.q = p5;
        this.r = p6;
        this.s = p7;
        this.t = com.yunke.base.YKAppContext.Companion.getContext();
        return;
    }

    public static final synthetic boolean A(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p0)
    {
        return p0.s;
    }

    public static final synthetic boolean B(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p0)
    {
        return p0.q;
    }

    public static final synthetic void C(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p0)
    {
        p0.K();
        return;
    }

    public static final synthetic void D(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p0)
    {
        p0.L();
        return;
    }

    public static final synthetic void E(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p0)
    {
        p0.P();
        return;
    }

    public static final synthetic void F(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p0)
    {
        p0.Q();
        return;
    }

    public static final synthetic void G(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p0, androidx.media3.exoplayer.ExoPlayer p1)
    {
        p0.r(p1);
        return;
    }

    private final void H()
    {
        com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$create$5$1 v1_13 = new Object[0];
        timber.log.Timber.a.v("AudioPlayer").k("创建播放器", v1_13);
        androidx.media3.exoplayer.ExoPlayer v0_1 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.t);
        if (com.yunke.base.utils.o.a.c()) {
            v0_1.setLoadControl(new androidx.media3.exoplayer.DefaultLoadControl$Builder().setAllocator(new androidx.media3.exoplayer.upstream.DefaultAllocator(1, 32768)).build());
        }
        if ((!this.s) || (this.o <= 0)) {
            com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$create$5$1 v1_11 = new androidx.media3.exoplayer.DefaultRenderersFactory(this.t);
            v1_11.setEnableDecoderFallback(1);
            v1_11.forceDisableMediaCodecAsynchronousQueueing();
            v0_1.setRenderersFactory(v1_11);
        } else {
            long v3_9 = new com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory(this.t, new com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$create$1(this), new com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$create$2(this), 0, 0, 0, 0, 0, 248, 0);
            v3_9.setEnableDecoderFallback(1);
            v3_9.forceDisableMediaCodecAsynchronousQueueing();
            v0_1.setRenderersFactory(v3_9);
        }
        this.r(v0_1.build());
        androidx.media3.exoplayer.ExoPlayer v0_4 = this.k();
        if (v0_4 != null) {
            com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$create$5$1 v1_15 = this.n.iterator();
            while (v1_15.hasNext()) {
                long v3_15 = ((com.yunke.api.live.model.AudioInfo) v1_15.next());
                long v3_2 = new androidx.media3.common.MediaItem$Builder().setMediaId(v3_15.getId()).setTag(v3_15).setUri(v3_15.getRealSourceUrl()).build();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "build(...)");
                v0_4.addMediaItem(v3_2);
            }
            com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$create$5$1 v1_16 = this.x;
            if ((v1_16 > null) || (this.y > 0)) {
                v0_4.seekTo(v1_16, this.y);
            }
            v0_4.setPlayWhenReady((this.w ^ 1));
            if (this.p) {
                v0_4.setRepeatMode(2);
            }
            v0_4.setShuffleModeEnabled(this.r);
            this.I();
            v0_4.addListener(new com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$create$5$1(this));
            v0_4.prepare();
        }
        return;
    }

    private final void J()
    {
        if (!this.q) {
            kotlinx.coroutines.g.b(this.i(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$listenHookState$2(this, 0), 2, 0);
            return;
        } else {
            kotlinx.coroutines.g.b(this.i(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$listenHookState$1(this, 0), 2, 0);
            return;
        }
    }

    private final void K()
    {
        com.yunke.live.business.director.lanso.b v0 = this.u;
        if (v0 != null) {
            v0.a();
        }
        this.t();
        return;
    }

    private final void L()
    {
        String v0_0 = this.k();
        if (v0_0 != null) {
            String v0_2 = v0_0.getCurrentMediaItem();
            if (v0_2 != null) {
                boolean v2_0;
                String v0_3 = v0_2.localConfiguration;
                com.yunke.api.live.model.AudioInfo v1_0 = 0;
                if (v0_3 == null) {
                    v2_0 = 0;
                } else {
                    v2_0 = v0_3.tag;
                }
                if ((v2_0 instanceof com.yunke.api.live.model.AudioInfo)) {
                    if (v0_3 != null) {
                        v1_0 = v0_3.tag;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0, "null cannot be cast to non-null type com.yunke.api.live.model.AudioInfo");
                    this.N(((com.yunke.api.live.model.AudioInfo) v1_0));
                }
            }
        }
        return;
    }

    private final void N(com.yunke.api.live.model.AudioInfo p8)
    {
        StringBuilder v3_0;
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.z, p8.getId())) {
            v3_0 = p8;
        } else {
            String v1_4 = this.u;
            if (v1_4 == null) {
            } else {
                v3_0 = p8;
                com.yunke.live.business.director.lanso.b$a.a(v1_4, 0, p8, com.yunke.api.rpa.model.MaterialType.AUDIO, 1, 0);
            }
        }
        this.z = v3_0.getId();
        timber.log.Timber$b v7_1 = timber.log.Timber.a;
        Object[] v0_1 = v7_1.v("AudioPlayer");
        String v1_1 = v3_0.getRealSourceUrl();
        int v2_2 = com.yunke.live.business.HeadsetDetectionManager.a.e();
        String v4_1 = new StringBuilder();
        v4_1.append("播放：");
        v4_1.append(v1_1);
        v4_1.append(", withAudio=");
        v4_1.append(v2_2);
        String v4_2 = new Object[0];
        v0_1.a(v4_1.toString(), v4_2);
        timber.log.Timber$b v7_2 = v7_1.v("AudioPlayer");
        String v8_3 = v3_0.getName();
        Object[] v0_3 = v3_0.getDuration();
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append("start=");
        v3_2.append(v8_3);
        v3_2.append(", duration=");
        v3_2.append(v0_3);
        Object[] v0_4 = new Object[0];
        v7_2.a(v3_2.toString(), v0_4);
        return;
    }

    private final void P()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$resumePlayerFromError$1(this, 0), 3, 0);
        return;
    }

    private final void Q()
    {
        Object[] v0_0 = this.k();
        if (v0_0 != null) {
            Object[] v0_4 = v0_0.getCurrentMediaItemIndex();
            this.x = v0_4;
            timber.log.Timber$b v1_3 = this.k();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
            this.y = v1_3.getCurrentPosition();
            timber.log.Timber$b v1_2 = timber.log.Timber.a.v("AudioPlayer");
            long v2_1 = this.y;
            String v5_1 = new StringBuilder;
            v5_1();
            v5_1.append("当前播放列表位置:");
            v5_1.append(v0_4);
            v5_1.append(" - ");
            v5_1.append(v2_1);
            Object[] v0_3 = new Object[0];
            v1_2.k(v5_1.toString(), v0_3);
        }
        return;
    }

    public static final synthetic void w(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p0)
    {
        p0.H();
        return;
    }

    public static final synthetic float x(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p0)
    {
        return p0.o;
    }

    public static final synthetic boolean y(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p0)
    {
        return p0.r;
    }

    public static final synthetic androidx.media3.exoplayer.ExoPlayer z(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p0)
    {
        return p0.k();
    }

    public final void I()
    {
        com.yunke.live.business.hook.audio.AudioPCMHookManager v0_3;
        if (!com.yunke.live.business.HeadsetDetectionManager.a.e()) {
            if ((!this.s) || (!com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().isAudioHookStart())) {
                v0_3 = this.o;
            } else {
                v0_3 = 0;
            }
        } else {
            v0_3 = this.o;
        }
        androidx.media3.exoplayer.ExoPlayer v1_1 = timber.log.Timber.a.v("AudioPlayer");
        String v2_2 = new StringBuilder();
        v2_2.append("初始化音量：");
        v2_2.append(v0_3);
        Object[] v3_2 = new Object[0];
        v1_1.a(v2_2.toString(), v3_2);
        androidx.media3.exoplayer.ExoPlayer v1_2 = this.k();
        if (v1_2 != null) {
            v1_2.setVolume(v0_3);
        }
        if (this.s) {
            if (!this.q) {
                com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().setPlayerAudioVolume(this.o);
            } else {
                com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().setBgChannelVolume(this.o);
                return;
            }
        }
        return;
    }

    public final void M()
    {
        kotlinx.coroutines.m0 v1_3 = new Object[0];
        timber.log.Timber.a.v("AudioPlayer").a("pausePlay", v1_3);
        this.w = 1;
        if (!this.q) {
            com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().clearPlayerAudioChannelPcm();
        }
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$pausePlay$1(this, 0), 3, 0);
        return;
    }

    public final void O()
    {
        Object[] v2 = new Object[0];
        timber.log.Timber.a.v("AudioPlayer").a("resumePlay", v2);
        this.w = 0;
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$resumePlay$1(this, 0), 3, 0);
        return;
    }

    public void R(com.yunke.live.business.director.lanso.b p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.u = p2;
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

    public int h()
    {
        androidx.media3.exoplayer.ExoPlayer v0 = this.k();
        if (v0 == null) {
            return this.n.size();
        } else {
            return v0.getMediaItemCount();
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

    public boolean o(int p1, long p2)
    {
        return 0;
    }

    public void p(com.LanSongSDK.box.LSOCamLayer p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "lsoCamLayer");
        return;
    }

    public void s()
    {
        this.v = 1;
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$startPlay$1(this, 0), 3, 0);
        this.J();
        return;
    }

    public void t()
    {
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a("stopPlay", v1_1);
        if (!this.q) {
            com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().clearPlayerAudioChannelPcm();
        }
        super.t();
        return;
    }
}
