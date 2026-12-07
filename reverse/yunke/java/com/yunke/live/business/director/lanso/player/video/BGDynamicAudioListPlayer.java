package com.yunke.live.business.director.lanso.player.video;
public final class BGDynamicAudioListPlayer implements com.yunke.live.business.director.lanso.player.video.b {
    public static final com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$Companion Companion;
    public final java.util.List a;
    public final boolean b;
    public final com.yunke.base.YKAppContext c;
    public androidx.media3.exoplayer.ExoPlayer d;
    public com.yunke.live.business.director.lanso.b e;
    public boolean f;
    public int g;
    public long h;
    public String i;
    public androidx.media3.exoplayer.source.ConcatenatingMediaSource j;
    public final androidx.media3.datasource.DefaultDataSource$Factory k;
    public final kotlin.c l;

    static BGDynamicAudioListPlayer()
    {
        com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer.Companion = new com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$Companion(0);
        return;
    }

    public BGDynamicAudioListPlayer(java.util.List p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "audioInfos");
        this.a = p4;
        this.b = p5;
        java.util.ArrayList v5_4 = com.yunke.base.YKAppContext.Companion.getContext();
        this.c = v5_4;
        String v1_1 = new androidx.media3.exoplayer.source.MediaSource[0];
        this.j = new androidx.media3.exoplayer.source.ConcatenatingMediaSource(v1_1);
        this.k = new androidx.media3.datasource.DefaultDataSource$Factory(v5_4);
        java.util.ArrayList v5_2 = new java.util.ArrayList();
        kotlin.c v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            androidx.media3.exoplayer.source.ProgressiveMediaSource v0_6 = ((String) v4_1.next());
            androidx.media3.exoplayer.source.ProgressiveMediaSource v0_8 = new androidx.media3.common.MediaItem$Builder().setMediaId(v0_6).setTag(v0_6).setUri(v0_6).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "build(...)");
            androidx.media3.exoplayer.source.ProgressiveMediaSource v0_9 = new androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory(this.k).createMediaSource(v0_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "createMediaSource(...)");
            v5_2.add(v0_9);
        }
        this.j.addMediaSources(v5_2);
        this.l = kotlin.d.a(com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$innerIoScope$2.INSTANCE);
        return;
    }

    public synthetic BGDynamicAudioListPlayer(java.util.List p1, boolean p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static final synthetic void b(com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer p0)
    {
        p0.i();
        return;
    }

    public static final synthetic androidx.media3.exoplayer.source.ConcatenatingMediaSource c(com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer p0)
    {
        return p0.j;
    }

    public static final synthetic androidx.media3.exoplayer.ExoPlayer d(com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer p0)
    {
        return p0.d;
    }

    public static final synthetic void e(com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer p0)
    {
        p0.l();
        return;
    }

    public static final synthetic void f(com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer p0)
    {
        p0.m();
        return;
    }

    public static final synthetic void g(com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer p0)
    {
        p0.o();
        return;
    }

    public static final synthetic void h(com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer p0, androidx.media3.exoplayer.ExoPlayer p1)
    {
        p0.d = p1;
        return;
    }

    public void a()
    {
        this.f = 1;
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$startPlay$1(this, 0), 3, 0);
        this.k();
        return;
    }

    public final void i()
    {
        com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$create$5$1 v1_12 = new Object[0];
        timber.log.Timber.a.v("BGEnvAudioPlayer").k("创建播放器", v1_12);
        androidx.media3.exoplayer.ExoPlayer v0_1 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.c);
        if (com.yunke.base.utils.o.a.c()) {
            v0_1.setLoadControl(new androidx.media3.exoplayer.DefaultLoadControl$Builder().setAllocator(new androidx.media3.exoplayer.upstream.DefaultAllocator(1, 32768)).build());
        }
        if (!j3.b.a.c()) {
            com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$create$5$1 v1_10 = new androidx.media3.exoplayer.DefaultRenderersFactory(this.c);
            v1_10.setEnableDecoderFallback(1);
            v0_1.setRenderersFactory(v1_10);
        } else {
            long v3_5 = new com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory(this.c, com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$create$1.INSTANCE, com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$create$2.INSTANCE, 0, 0, 0, 0, 0, 248, 0);
            v3_5.setEnableDecoderFallback(1);
            v0_1.setRenderersFactory(v3_5);
        }
        androidx.media3.exoplayer.ExoPlayer v0_3 = v0_1.build();
        this.d = v0_3;
        if (v0_3 != null) {
            v0_3.setMediaSource(this.j);
            com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$create$5$1 v1_14 = this.g;
            if ((v1_14 > null) || (this.h > 0)) {
                v0_3.seekTo(v1_14, this.h);
            }
            v0_3.setPlayWhenReady(1);
            if (this.b) {
                v0_3.setRepeatMode(2);
            }
            com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$create$5$1 v1_19;
            if (!com.yunke.live.business.HeadsetDetectionManager.a.e()) {
                v1_19 = 0;
            } else {
                v1_19 = com.yunke.api.live.LiveConfig.a.i();
            }
            v0_3.setVolume(v1_19);
            v0_3.addListener(new com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$create$5$1(this));
            v0_3.prepare();
        }
        return;
    }

    public final kotlinx.coroutines.m0 j()
    {
        return ((kotlinx.coroutines.m0) this.l.getValue());
    }

    public final void k()
    {
        kotlinx.coroutines.g.b(this.j(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$listenHookState$1(this, 0), 2, 0);
        return;
    }

    public final void l()
    {
        com.yunke.live.business.director.lanso.b v0 = this.e;
        if (v0 != null) {
            v0.a();
        }
        this.stopPlay();
        return;
    }

    public final void m()
    {
        String v0_0 = this.d;
        if (v0_0 != null) {
            String v0_2 = v0_0.getCurrentMediaItem();
            if (v0_2 != null) {
                boolean v2_1;
                String v0_3 = v0_2.localConfiguration;
                com.yunke.api.live.model.AudioInfo v1_0 = 0;
                if (v0_3 == null) {
                    v2_1 = 0;
                } else {
                    v2_1 = v0_3.tag;
                }
                if ((v2_1 instanceof com.yunke.api.live.model.AudioInfo)) {
                    if (v0_3 != null) {
                        v1_0 = v0_3.tag;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0, "null cannot be cast to non-null type com.yunke.api.live.model.AudioInfo");
                    this.n(((com.yunke.api.live.model.AudioInfo) v1_0));
                }
            }
        }
        return;
    }

    public final void n(com.yunke.api.live.model.AudioInfo p8)
    {
        StringBuilder v3_0;
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, p8.getId())) {
            v3_0 = p8;
        } else {
            String v1_4 = this.e;
            if (v1_4 == null) {
            } else {
                v3_0 = p8;
                com.yunke.live.business.director.lanso.b$a.a(v1_4, 0, p8, com.yunke.api.rpa.model.MaterialType.AUDIO, 1, 0);
            }
        }
        this.i = v3_0.getId();
        timber.log.Timber$b v7_1 = timber.log.Timber.a;
        Object[] v0_1 = v7_1.v("BGEnvAudio");
        String v1_1 = v3_0.getRealSourceUrl();
        int v2_2 = com.yunke.live.business.HeadsetDetectionManager.a.e();
        String v4_1 = new StringBuilder();
        v4_1.append("播放：");
        v4_1.append(v1_1);
        v4_1.append(", isHeadsetPlugged=");
        v4_1.append(v2_2);
        String v4_2 = new Object[0];
        v0_1.a(v4_1.toString(), v4_2);
        timber.log.Timber$b v7_2 = v7_1.v("BGEnvAudio");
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

    public final void o()
    {
        Object[] v0_0 = this.d;
        if (v0_0 != null) {
            Object[] v0_4 = v0_0.getCurrentMediaItemIndex();
            this.g = v0_4;
            timber.log.Timber$b v1_2 = this.d;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            this.h = v1_2.getCurrentPosition();
            timber.log.Timber$b v1_1 = timber.log.Timber.a.v("BGEnvAudio");
            long v2_1 = this.h;
            String v5_1 = new StringBuilder;
            v5_1();
            v5_1.append("当前播放列表位置:");
            v5_1.append(v0_4);
            v5_1.append(" - ");
            v5_1.append(v2_1);
            Object[] v0_3 = new Object[0];
            v1_1.k(v5_1.toString(), v0_3);
        }
        return;
    }

    public void stopPlay()
    {
        int v1_2 = new Object[0];
        timber.log.Timber.a.a("stopPlay", v1_2);
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$stopPlay$1(this, 0), 3, 0);
        kotlinx.coroutines.n0.c(this.j(), 0, 1, 0);
        return;
    }
}
