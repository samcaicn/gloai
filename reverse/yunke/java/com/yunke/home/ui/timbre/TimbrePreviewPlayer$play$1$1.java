package com.yunke.home.ui.timbre;
public final class TimbrePreviewPlayer$play$1$1 implements androidx.media3.common.Player$Listener {
    public final synthetic androidx.media3.exoplayer.ExoPlayer a;
    public final synthetic com.yunke.home.ui.timbre.TimbrePreviewPlayer b;

    public TimbrePreviewPlayer$play$1$1(androidx.media3.exoplayer.ExoPlayer p1, com.yunke.home.ui.timbre.TimbrePreviewPlayer p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onIsPlayingChanged(boolean p3)
    {
        com.yunke.home.ui.timbre.TimbrePreviewPlayer.e(this.b).invoke(Boolean.valueOf(p3));
        if (!p3) {
            com.yunke.home.ui.timbre.TimbrePreviewPlayer.i(this.b);
            return;
        } else {
            com.yunke.home.ui.timbre.TimbrePreviewPlayer.h(this.b);
            return;
        }
    }

    public void onPlaybackStateChanged(int p5)
    {
        if (p5 == 3) {
            Integer v5_1 = ((int) (kotlin.ranges.a.e(this.a.getDuration(), 0) / ((long) 1000)));
            if (v5_1 > null) {
                com.yunke.home.ui.timbre.TimbrePreviewPlayer.f(this.b).invoke(Integer.valueOf(com.yunke.home.ui.timbre.TimbrePreviewPlayer.b(this.b)), Integer.valueOf(v5_1));
            }
        } else {
            if (p5 == 4) {
                this.a.stop();
                com.yunke.home.ui.timbre.TimbrePreviewPlayer.d(this.b).invoke();
                return;
            }
        }
        return;
    }

    public void onPlayerError(androidx.media3.common.PlaybackException p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "error");
        timber.log.Timber.a.s(p2);
        this.a.stop();
        com.yunke.home.ui.timbre.TimbrePreviewPlayer.d(this.b).invoke();
        return;
    }
}
