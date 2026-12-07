package com.yunke.live.business.director.lanso.player.video;
public final class CustomExoAudioPlayer$create$5$1 implements androidx.media3.common.Player$Listener {
    public final synthetic com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer a;

    public CustomExoAudioPlayer$create$5$1(com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer p1)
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

    public void onMediaItemTransition(androidx.media3.common.MediaItem p4, int p5)
    {
        String v4_3;
        com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer.B(this.a);
        timber.log.Timber$b v0_2 = timber.log.Timber.a.v("AudioPlayer");
        if (p4 == null) {
            v4_3 = 0;
        } else {
            v4_3 = p4.mediaId;
        }
        StringBuilder v1_0 = new StringBuilder();
        v1_0.append("切换:");
        v1_0.append(v4_3);
        v1_0.append(", reason:");
        v1_0.append(p5);
        Object[] v5_2 = new Object[0];
        v0_2.k(v1_0.toString(), v5_2);
        com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer.z(this.a);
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
            com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer.B(this.a);
            return;
        } else {
            if (p7 == 3) {
                com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer.B(this.a);
                com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer.z(this.a);
                return;
            } else {
                if (p7 == 4) {
                    com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer.y(this.a);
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
        com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer.A(this.a);
        return;
    }

    public void onVolumeChanged(float p3)
    {
        super.onVolumeChanged(p3);
        timber.log.Timber$b v2_1 = timber.log.Timber.a.v("AudioPlayer");
        Object[] v0_4 = new StringBuilder();
        v0_4.append("onVolumeChanged:");
        v0_4.append(p3);
        Object[] v0_1 = new Object[0];
        v2_1.r(v0_4.toString(), v0_1);
        return;
    }
}
