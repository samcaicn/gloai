package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final class DigitalPersonComponentEngine$playListener$1 implements androidx.media3.common.Player$Listener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine a;

    public DigitalPersonComponentEngine$playListener$1(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p1)
    {
        this.a = p1;
        return;
    }

    public void onMediaItemTransition(androidx.media3.common.MediaItem p5, int p6)
    {
        Integer v5_3;
        Integer v5_1 = com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.x(this.a);
        if (v5_1 == null) {
            v5_3 = 0;
        } else {
            v5_3 = v5_1.getCurrentMediaItemIndex();
        }
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.H(this.a, v5_3);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("Media item transition: index=");
        v2_1.append(v5_3);
        v2_1.append(", reason=");
        v2_1.append(p6);
        Object[] v0_0 = new Object[0];
        timber.log.Timber.a.a(v2_1.toString(), v0_0);
        j4.l v4_2 = com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.z(this.a);
        if (v4_2 != null) {
            v4_2.invoke(Integer.valueOf(v5_3));
        }
        return;
    }

    public void onPlaybackStateChanged(int p2)
    {
        if (p2 == 1) {
            Object[] v0_4 = new Object[0];
            timber.log.Timber.a.a("Player state: IDLE", v0_4);
            return;
        } else {
            if (p2 == 2) {
                Object[] v0_1 = new Object[0];
                timber.log.Timber.a.a("Player state: BUFFERING", v0_1);
                return;
            } else {
                if (p2 == 3) {
                    Object[] v0_2 = new Object[0];
                    timber.log.Timber.a.a("Player state: READY", v0_2);
                    return;
                } else {
                    if (p2 == 4) {
                        Object[] v0_3 = new Object[0];
                        timber.log.Timber.a.a("Player state: ENDED", v0_3);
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
        int v2_1 = new Object[0];
        timber.log.Timber.a.t(p5, "Player error occurred", v2_1);
        if ((p5 instanceof androidx.media3.exoplayer.ExoPlaybackException)) {
            boolean v5_1 = p5.getMessage();
            if ((v5_1) && (kotlin.text.StringsKt__StringsKt.K(v5_1, "Source error", 0, 2, 0) == 1)) {
                com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.F(this.a);
                return;
            }
        }
        com.android.lib.base.utils.l.a.b(this.a.f(), "数字人拉流失败");
        return;
    }

    public void onVideoSizeChanged(androidx.media3.common.VideoSize p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "videoSize");
        Object[] v0_3 = p4.width;
        String v4_2 = p4.height;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("Video size changed: ");
        v1_1.append(v0_3);
        v1_1.append("x");
        v1_1.append(v4_2);
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.a(v1_1.toString(), v0_2);
        return;
    }
}
