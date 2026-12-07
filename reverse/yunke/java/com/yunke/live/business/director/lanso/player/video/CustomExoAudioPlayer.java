package com.yunke.live.business.director.lanso.player.video;
public final class CustomExoAudioPlayer extends com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer {
    public static final com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer$Companion Companion;
    public final java.util.List n;
    public final boolean o;
    public final boolean p;
    public final com.yunke.base.YKAppContext q;
    public com.yunke.live.business.director.lanso.b r;
    public boolean s;
    public int t;
    public long u;
    public String v;

    static CustomExoAudioPlayer()
    {
        com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer.Companion = new com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer$Companion(0);
        return;
    }

    public CustomExoAudioPlayer(java.util.List p2, boolean p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "audioInfos");
        this.n = p2;
        this.o = p3;
        this.p = p4;
        this.q = com.yunke.base.YKAppContext.Companion.getContext();
        return;
    }

    public static final synthetic void A(com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer p0)
    {
        p0.H();
        return;
    }

    public static final synthetic void B(com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer p0)
    {
        p0.I();
        return;
    }

    public static final synthetic void w(com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer p0)
    {
        p0.C();
        return;
    }

    public static final synthetic boolean x(com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer p0)
    {
        return p0.p;
    }

    public static final synthetic void y(com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer p0)
    {
        p0.E();
        return;
    }

    public static final synthetic void z(com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer p0)
    {
        p0.F();
        return;
    }

    public final void C()
    {
        long v2_15 = new Object[0];
        timber.log.Timber.a.v("AudioPlayer").k("创建播放器", v2_15);
        androidx.media3.exoplayer.ExoPlayer v0_1 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.q);
        if (com.yunke.base.utils.o.a.c()) {
            v0_1.setLoadControl(new androidx.media3.exoplayer.DefaultLoadControl$Builder().setAllocator(new androidx.media3.exoplayer.upstream.DefaultAllocator(1, 32768)).build());
        }
        if (!j3.b.a.c()) {
            long v2_14 = new androidx.media3.exoplayer.DefaultRenderersFactory(this.q);
            v2_14.setEnableDecoderFallback(1);
            v0_1.setRenderersFactory(v2_14);
        } else {
            int v4_5 = new com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory(this.q, new com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer$create$1(this), new com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer$create$2(this), 0, 0, 0, 0, 0, 248, 0);
            v4_5.setEnableDecoderFallback(1);
            v0_1.setRenderersFactory(v4_5);
        }
        long v5_2;
        androidx.media3.common.AudioAttributes$Builder vtmp11 = new androidx.media3.common.AudioAttributes$Builder().setContentType(2);
        if (!this.p) {
            v5_2 = 1;
        } else {
            v5_2 = 14;
        }
        long v2_20 = vtmp11.setUsage(v5_2).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_20, "build(...)");
        v0_1.setAudioAttributes(v2_20, 0);
        this.r(v0_1.build());
        androidx.media3.exoplayer.ExoPlayer v0_4 = this.k();
        if (v0_4 != null) {
            float v1_9 = this.n.iterator();
            while (v1_9.hasNext()) {
                long v2_2 = ((com.yunke.api.live.model.AudioInfo) v1_9.next());
                long v2_6 = new androidx.media3.common.MediaItem$Builder().setMediaId(v2_2.getId()).setTag(v2_2).setUri(v2_2.getRealSourceUrl()).build();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "build(...)");
                v0_4.addMediaItem(v2_6);
            }
            float v1_10 = this.t;
            if ((v1_10 > 0) || (this.u > 0)) {
                v0_4.seekTo(v1_10, this.u);
            }
            v0_4.setPlayWhenReady(1);
            if (this.o) {
                v0_4.setRepeatMode(2);
            }
            float v1_2;
            if (!com.yunke.live.business.HeadsetDetectionManager.a.e()) {
                if (!j3.b.a.c()) {
                    if (!this.p) {
                        v1_2 = 1065353216;
                    } else {
                        v1_2 = com.yunke.api.live.LiveConfig.a.i();
                    }
                } else {
                    v1_2 = 0;
                }
            } else {
                if (!this.p) {
                } else {
                    v1_2 = com.yunke.api.live.LiveConfig.a.i();
                }
            }
            v0_4.setVolume(v1_2);
            v0_4.addListener(new com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer$create$5$1(this));
            v0_4.prepare();
        }
        return;
    }

    public final void D()
    {
        if (!this.p) {
            kotlinx.coroutines.g.b(this.i(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer$listenHookState$2(this, 0), 2, 0);
            return;
        } else {
            kotlinx.coroutines.g.b(this.i(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer$listenHookState$1(this, 0), 2, 0);
            return;
        }
    }

    public final void E()
    {
        com.yunke.live.business.director.lanso.b v0 = this.r;
        if (v0 != null) {
            v0.a();
        }
        this.t();
        return;
    }

    public final void F()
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
                    this.G(((com.yunke.api.live.model.AudioInfo) v1_0));
                }
            }
        }
        return;
    }

    public final void G(com.yunke.api.live.model.AudioInfo p8)
    {
        StringBuilder v3_0;
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.v, p8.getId())) {
            v3_0 = p8;
        } else {
            String v1_4 = this.r;
            if (v1_4 == null) {
            } else {
                v3_0 = p8;
                com.yunke.live.business.director.lanso.b$a.a(v1_4, 0, p8, com.yunke.api.rpa.model.MaterialType.AUDIO, 1, 0);
            }
        }
        this.v = v3_0.getId();
        timber.log.Timber$b v7_1 = timber.log.Timber.a;
        Object[] v0_1 = v7_1.v("AudioPlayer");
        String v1_1 = v3_0.getRealSourceUrl();
        int v2_2 = com.yunke.live.business.HeadsetDetectionManager.a.e();
        String v4_1 = new StringBuilder();
        v4_1.append("播放：");
        v4_1.append(v1_1);
        v4_1.append(", isHeadsetPlugged=");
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

    public final void H()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer$resumePlayerFromError$1(this, 0), 3, 0);
        return;
    }

    public final void I()
    {
        Object[] v0_0 = this.k();
        if (v0_0 != null) {
            Object[] v0_4 = v0_0.getCurrentMediaItemIndex();
            this.t = v0_4;
            timber.log.Timber$b v1_3 = this.k();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
            this.u = v1_3.getCurrentPosition();
            timber.log.Timber$b v1_2 = timber.log.Timber.a.v("AudioPlayer");
            long v2_1 = this.u;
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
        this.s = 1;
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer$startPlay$1(this, 0), 3, 0);
        this.D();
        return;
    }

    public void t()
    {
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a("stopPlay", v1_1);
        super.t();
        return;
    }
}
