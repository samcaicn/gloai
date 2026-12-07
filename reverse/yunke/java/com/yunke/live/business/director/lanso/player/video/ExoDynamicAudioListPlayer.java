package com.yunke.live.business.director.lanso.player.video;
public final class ExoDynamicAudioListPlayer implements com.yunke.live.business.director.lanso.player.video.b {
    public final java.util.List a;
    public final boolean b;
    public final boolean c;
    public final com.yunke.base.YKAppContext d;
    public androidx.media3.exoplayer.ExoPlayer e;
    public com.yunke.live.business.director.lanso.b f;
    public boolean g;
    public int h;
    public long i;
    public String j;
    public androidx.media3.exoplayer.source.ConcatenatingMediaSource k;
    public final androidx.media3.datasource.DefaultDataSource$Factory l;
    public final kotlin.c m;

    public ExoDynamicAudioListPlayer(java.util.List p3, boolean p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "audioInfos");
        this.a = p3;
        this.b = p4;
        this.c = p5;
        java.util.ArrayList v4_4 = com.yunke.base.YKAppContext.Companion.getContext();
        this.d = v4_4;
        String v0_2 = new androidx.media3.exoplayer.source.MediaSource[0];
        this.k = new androidx.media3.exoplayer.source.ConcatenatingMediaSource(v0_2);
        this.l = new androidx.media3.datasource.DefaultDataSource$Factory(v4_4);
        java.util.ArrayList v4_2 = new java.util.ArrayList();
        kotlin.c v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            androidx.media3.exoplayer.source.ProgressiveMediaSource v5_7 = ((com.yunke.api.live.model.AudioInfo) v3_1.next());
            androidx.media3.exoplayer.source.ProgressiveMediaSource v5_10 = new androidx.media3.common.MediaItem$Builder().setMediaId(v5_7.getId()).setTag(v5_7).setUri(v5_7.getRealSourceUrl()).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_10, "build(...)");
            androidx.media3.exoplayer.source.ProgressiveMediaSource v5_11 = new androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory(this.l).createMediaSource(v5_10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_11, "createMediaSource(...)");
            v4_2.add(v5_11);
        }
        this.k.addMediaSources(v4_2);
        this.m = kotlin.d.a(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$innerIoScope$2.INSTANCE);
        return;
    }

    public synthetic ExoDynamicAudioListPlayer(java.util.List p2, boolean p3, boolean p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static final synthetic void b(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p0)
    {
        p0.k();
        return;
    }

    public static final synthetic androidx.media3.exoplayer.source.ConcatenatingMediaSource c(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p0)
    {
        return p0.k;
    }

    public static final synthetic androidx.media3.exoplayer.ExoPlayer d(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p0)
    {
        return p0.e;
    }

    public static final synthetic boolean e(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p0)
    {
        return p0.c;
    }

    public static final synthetic void f(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p0)
    {
        p0.o();
        return;
    }

    public static final synthetic void g(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p0)
    {
        p0.p();
        return;
    }

    public static final synthetic void h(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p0)
    {
        p0.r();
        return;
    }

    public static final synthetic void i(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p0)
    {
        p0.s();
        return;
    }

    public static final synthetic void j(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p0, androidx.media3.exoplayer.ExoPlayer p1)
    {
        p0.e = p1;
        return;
    }

    private final void k()
    {
        com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$create$5$1 v1_12 = new Object[0];
        timber.log.Timber.a.v("AudioPlayer").k("创建播放器", v1_12);
        androidx.media3.exoplayer.ExoPlayer v0_1 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.d);
        if (com.yunke.base.utils.o.a.c()) {
            v0_1.setLoadControl(new androidx.media3.exoplayer.DefaultLoadControl$Builder().setAllocator(new androidx.media3.exoplayer.upstream.DefaultAllocator(1, 32768)).build());
        }
        if (!j3.b.a.c()) {
            com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$create$5$1 v1_10 = new androidx.media3.exoplayer.DefaultRenderersFactory(this.d);
            v1_10.setEnableDecoderFallback(1);
            v0_1.setRenderersFactory(v1_10);
        } else {
            long v3_5 = new com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory(this.d, new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$create$1(this), new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$create$2(this), 0, 0, 0, 0, 0, 248, 0);
            v3_5.setEnableDecoderFallback(1);
            v0_1.setRenderersFactory(v3_5);
        }
        androidx.media3.exoplayer.ExoPlayer v0_3 = v0_1.build();
        this.e = v0_3;
        if (v0_3 != null) {
            v0_3.setMediaSource(this.k);
            com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$create$5$1 v1_14 = this.h;
            if ((v1_14 > null) || (this.i > 0)) {
                v0_3.seekTo(v1_14, this.i);
            }
            v0_3.setPlayWhenReady(1);
            if (this.b) {
                v0_3.setRepeatMode(2);
            }
            com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$create$5$1 v1_19;
            if (!com.yunke.live.business.HeadsetDetectionManager.a.e()) {
                v1_19 = 0;
            } else {
                if (!this.c) {
                    v1_19 = 1065353216;
                } else {
                    v1_19 = com.yunke.api.live.LiveConfig.a.i();
                }
            }
            v0_3.setVolume(v1_19);
            v0_3.addListener(new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$create$5$1(this));
            v0_3.prepare();
        }
        return;
    }

    private final kotlinx.coroutines.m0 l()
    {
        return ((kotlinx.coroutines.m0) this.m.getValue());
    }

    private final void n()
    {
        if (!this.c) {
            kotlinx.coroutines.g.b(this.l(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$2(this, 0), 2, 0);
            kotlinx.coroutines.g.b(this.l(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$3(this, 0), 2, 0);
            return;
        } else {
            kotlinx.coroutines.g.b(this.l(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$1(this, 0), 2, 0);
            return;
        }
    }

    private final void o()
    {
        com.yunke.live.business.director.lanso.b v0 = this.f;
        if (v0 != null) {
            v0.a();
        }
        this.stopPlay();
        return;
    }

    private final void p()
    {
        String v0_0 = this.e;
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
                    this.q(((com.yunke.api.live.model.AudioInfo) v1_0));
                }
            }
        }
        return;
    }

    private final void q(com.yunke.api.live.model.AudioInfo p8)
    {
        StringBuilder v3_0;
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, p8.getId())) {
            v3_0 = p8;
        } else {
            String v1_4 = this.f;
            if (v1_4 == null) {
            } else {
                v3_0 = p8;
                com.yunke.live.business.director.lanso.b$a.a(v1_4, 0, p8, com.yunke.api.rpa.model.MaterialType.AUDIO, 1, 0);
            }
        }
        this.j = v3_0.getId();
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

    private final void s()
    {
        Object[] v0_0 = this.e;
        if (v0_0 != null) {
            Object[] v0_4 = v0_0.getCurrentMediaItemIndex();
            this.h = v0_4;
            timber.log.Timber$b v1_2 = this.e;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            this.i = v1_2.getCurrentPosition();
            timber.log.Timber$b v1_1 = timber.log.Timber.a.v("AudioPlayer");
            long v2_1 = this.i;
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

    public void a()
    {
        this.g = 1;
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$startPlay$1(this, 0), 3, 0);
        this.n();
        return;
    }

    public final void m(com.yunke.api.live.model.AudioInfo p6)
    {
        int v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "audioInfo");
        int v0_1 = this.e;
        if (v0_1 == 0) {
            v0_2 = -1;
        } else {
            v0_2 = v0_1.getCurrentMediaItemIndex();
        }
        int v0_3 = (v0_2 + 1);
        String v6_3 = new androidx.media3.common.MediaItem$Builder().setMediaId(p6.getId()).setTag(p6).setUri(p6.getRealSourceUrl()).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "build(...)");
        androidx.media3.exoplayer.source.ProgressiveMediaSource v1_5 = new androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory(this.l).createMediaSource(v6_3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "createMediaSource(...)");
        Object[] v3_1 = new StringBuilder();
        v3_1.append("addMediaItem:");
        v3_1.append(v0_3);
        v3_1.append(", ");
        v3_1.append(v6_3);
        Object[] v3_3 = new Object[0];
        timber.log.Timber.a.a(v3_1.toString(), v3_3);
        this.k.addMediaSource(v0_3, v1_5);
        return;
    }

    public final void r()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$resumePlayerFromError$1(this, 0), 3, 0);
        return;
    }

    public void stopPlay()
    {
        int v1_2 = new Object[0];
        timber.log.Timber.a.a("stopPlay", v1_2);
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$stopPlay$1(this, 0), 3, 0);
        kotlinx.coroutines.n0.c(this.l(), 0, 1, 0);
        return;
    }

    public void t(com.yunke.live.business.director.lanso.b p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.f = p2;
        return;
    }
}
