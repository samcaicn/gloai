package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final class BackgroundMusicEngine$createPlayer$1$1 implements androidx.media3.common.Player$Listener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine a;

    public BackgroundMusicEngine$createPlayer$1$1(com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine p1)
    {
        this.a = p1;
        return;
    }

    public void onIsPlayingChanged(boolean p3)
    {
        Object[] v0_1 = new StringBuilder();
        v0_1.append("AudioPlayer isPlaying: ");
        v0_1.append(p3);
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.a(v0_1.toString(), v0_3);
        return;
    }

    public void onMediaItemTransition(androidx.media3.common.MediaItem p4, int p5)
    {
        if (p4 != 0) {
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog v3_1 = this.a;
            int v4_3 = p4.mediaId;
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("AudioPlayer media item transition: ");
            v1_1.append(v4_3);
            v1_1.append(", reason: ");
            v1_1.append(p5);
            Object[] v5_2 = new Object[0];
            timber.log.Timber.a.a(v1_1.toString(), v5_2);
            int v4_2 = v3_1.l();
            if (v4_2 >= 0) {
                com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog v3_2 = com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine.a(v3_1);
                if (v3_2 != null) {
                    v3_2.j0(v4_2);
                }
            }
        }
        return;
    }

    public void onPlaybackStateChanged(int p3)
    {
        if (p3 == 1) {
            String v0_6 = new Object[0];
            timber.log.Timber.a.a("AudioPlayer state: IDLE", v0_6);
            return;
        } else {
            if (p3 == 2) {
                String v0_1 = new Object[0];
                timber.log.Timber.a.a("AudioPlayer state: BUFFERING", v0_1);
                return;
            } else {
                if (p3 == 3) {
                    String v0_3 = new Object[0];
                    timber.log.Timber.a.a("AudioPlayer state: READY", v0_3);
                    return;
                } else {
                    if (p3 == 4) {
                        Object[] v1_1 = new Object[0];
                        timber.log.Timber.a.a("AudioPlayer state: ENDED", v1_1);
                        com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine.c(this.a);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public void onPlayerError(androidx.media3.common.PlaybackException p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "error");
        String v1_1 = p5.getMessage();
        Object[] v2_3 = new StringBuilder();
        v2_3.append("AudioPlayer error: ");
        v2_3.append(v1_1);
        Object[] v2_1 = new Object[0];
        timber.log.Timber.a.f(p5, v2_3.toString(), v2_1);
        com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine.d(this.a);
        return;
    }
}
