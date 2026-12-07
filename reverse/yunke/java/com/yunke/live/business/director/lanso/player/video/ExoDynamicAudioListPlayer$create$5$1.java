package com.yunke.live.business.director.lanso.player.video;
public final class ExoDynamicAudioListPlayer$create$5$1 implements androidx.media3.common.Player$Listener {
    public final synthetic com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer a;

    public ExoDynamicAudioListPlayer$create$5$1(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p1)
    {
        this.a = p1;
        return;
    }

    public void onEvents(androidx.media3.common.Player p1, androidx.media3.common.Player$Events p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "player");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "events");
        return;
    }

    public void onIsPlayingChanged(boolean p3)
    {
        timber.log.Timber$b v2_1 = timber.log.Timber.a.v("AudioPlayer");
        Object[] v0_4 = new StringBuilder();
        v0_4.append("isPlaying:");
        v0_4.append(p3);
        Object[] v0_2 = new Object[0];
        v2_1.k(v0_4.toString(), v0_2);
        return;
    }

    public void onMediaItemTransition(androidx.media3.common.MediaItem p9, int p10)
    {
        String v1_0 = 0;
        if (p10 == 1) {
            Object[] v3_7;
            if (p9 == null) {
                v3_7 = 0;
            } else {
                Object[] v3_5 = p9.localConfiguration;
                if (v3_5 == null) {
                } else {
                    v3_7 = v3_5.tag;
                }
            }
            if (((v3_7 instanceof com.yunke.api.live.model.AudioInfo)) && (com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer.d(this.a) != null)) {
                int v4_0;
                Object[] v3_3 = com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer.d(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3);
                Object[] v3_4 = v3_3.getCurrentMediaItemIndex();
                if (v3_4 != null) {
                    v4_0 = (v3_4 - 1);
                } else {
                    v4_0 = (com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer.c(this.a).getSize() - 1);
                }
                timber.log.Timber$a v5_3;
                androidx.media3.exoplayer.source.ConcatenatingMediaSource v2_3 = com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer.c(this.a).getMediaSource(v4_0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getMediaSource(...)");
                timber.log.Timber$a v5_2 = v2_3.getMediaItem().localConfiguration;
                if (v5_2 == null) {
                    v5_3 = 0;
                } else {
                    v5_3 = v5_2.tag;
                }
                if ((v5_3 instanceof com.yunke.api.live.model.AudioInfo)) {
                    androidx.media3.exoplayer.source.ConcatenatingMediaSource v2_6;
                    androidx.media3.exoplayer.source.ConcatenatingMediaSource v2_5 = v2_3.getMediaItem().localConfiguration;
                    if (v2_5 == null) {
                        v2_6 = 0;
                    } else {
                        v2_6 = v2_5.tag;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_6, "null cannot be cast to non-null type com.yunke.api.live.model.AudioInfo");
                    androidx.media3.exoplayer.source.ConcatenatingMediaSource v2_7 = ((com.yunke.api.live.model.AudioInfo) v2_6);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v2_7.getTag(), "interaction")) {
                        StringBuilder v6_2 = new StringBuilder();
                        v6_2.append("removeMediaItem:");
                        v6_2.append(v3_4);
                        v6_2.append(", audio:");
                        v6_2.append(v2_7);
                        Object[] v3_8 = new Object[0];
                        timber.log.Timber.a.a(v6_2.toString(), v3_8);
                        com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer.c(this.a).removeMediaSource(v4_0);
                    }
                }
            }
        }
        com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer.i(this.a);
        androidx.media3.exoplayer.source.ConcatenatingMediaSource v2_13 = timber.log.Timber.a.v("AudioPlayer");
        if (p9 != null) {
            v1_0 = p9.mediaId;
        }
        String v9_2 = new StringBuilder();
        v9_2.append("切换:");
        v9_2.append(v1_0);
        v9_2.append(", reason:");
        v9_2.append(p10);
        Object[] v10_1 = new Object[0];
        v2_13.k(v9_2.toString(), v10_1);
        com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer.g(this.a);
        return;
    }

    public void onPlaybackStateChanged(int p7)
    {
        int v0_0 = timber.log.Timber.a;
        Object[] v2_3 = v0_0.v("AudioPlayer");
        String v3_3 = new StringBuilder();
        v3_3.append("playbackState:");
        v3_3.append(p7);
        Object[] v5 = new Object[0];
        v2_3.k(v3_3.toString(), v5);
        int v0_1 = v0_0.v("AudioPlayer");
        String v1_2 = Thread.currentThread().getName();
        Object[] v2_1 = new StringBuilder();
        v2_1.append("currentThread:");
        v2_1.append(v1_2);
        Object[] v2_2 = new Object[0];
        v0_1.k(v2_1.toString(), v2_2);
        if (p7 == 2) {
            com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer.i(this.a);
            return;
        } else {
            if (p7 == 3) {
                com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer.i(this.a);
                com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer.g(this.a);
                return;
            } else {
                if (p7 == 4) {
                    com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer.f(this.a);
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public void onPlayerError(androidx.media3.common.PlaybackException p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "error");
        timber.log.Timber$b v0_2 = timber.log.Timber.a.v("AudioPlayer");
        String v1_3 = new StringBuilder();
        v1_3.append("error:");
        v1_3.append(p4);
        Object[] v2_1 = new Object[0];
        v0_2.t(p4, v1_3.toString(), v2_1);
        com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer.h(this.a);
        return;
    }
}
