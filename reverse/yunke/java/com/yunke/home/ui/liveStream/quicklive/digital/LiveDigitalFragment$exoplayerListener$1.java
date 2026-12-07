package com.yunke.home.ui.liveStream.quicklive.digital;
public final class LiveDigitalFragment$exoplayerListener$1 implements androidx.media3.common.Player$Listener {

    public LiveDigitalFragment$exoplayerListener$1()
    {
        return;
    }

    public void onPlaybackStateChanged(int p2)
    {
        if (p2 == 1) {
            Object[] v0_4 = new Object[0];
            timber.log.Timber.a.a("ExoPlayer: Idle", v0_4);
            return;
        } else {
            if (p2 == 2) {
                Object[] v0_1 = new Object[0];
                timber.log.Timber.a.a("ExoPlayer: Buffering", v0_1);
                return;
            } else {
                if (p2 == 3) {
                    Object[] v0_2 = new Object[0];
                    timber.log.Timber.a.a("ExoPlayer: Ready to play", v0_2);
                    return;
                } else {
                    if (p2 == 4) {
                        Object[] v0_3 = new Object[0];
                        timber.log.Timber.a.a("ExoPlayer: Playback ended", v0_3);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public void onPlayerError(androidx.media3.common.PlaybackException p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "error");
        String v3_2 = p3.getMessage();
        Object[] v0_3 = new StringBuilder();
        v0_3.append("ExoPlayer error: ");
        v0_3.append(v3_2);
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.r(v0_3.toString(), v0_1);
        return;
    }
}
