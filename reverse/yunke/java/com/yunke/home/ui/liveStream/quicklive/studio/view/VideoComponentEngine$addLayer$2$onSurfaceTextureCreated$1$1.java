package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final class VideoComponentEngine$addLayer$2$onSurfaceTextureCreated$1$1 implements androidx.media3.common.Player$Listener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine a;
    public final synthetic com.yunke.api.studio.model.BaseComponent b;

    public VideoComponentEngine$addLayer$2$onSurfaceTextureCreated$1$1(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p1, com.yunke.api.studio.model.BaseComponent p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onMediaItemTransition(androidx.media3.common.MediaItem p5, int p6)
    {
        Integer v5_2;
        Integer v5_1 = com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.A(this.a);
        if (v5_1 == null) {
            v5_2 = 0;
        } else {
            v5_2 = v5_1.getCurrentMediaItemIndex();
        }
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.I(this.a, v5_2);
        timber.log.Timber$a v1_0 = timber.log.Timber.a;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("Media item transition: index=");
        v2_1.append(v5_2);
        v2_1.append(", reason=");
        v2_1.append(p6);
        StringBuilder v2_2 = new Object[0];
        v1_0.p(v2_1.toString(), v2_2);
        if (v5_2 < ((com.yunke.api.studio.model.VideoComponent) this.b).getVideoList().size()) {
            String v6_11 = ((com.yunke.api.live.model.VideoInfo) ((com.yunke.api.studio.model.VideoComponent) this.b).getVideoList().get(v5_2)).getName();
            StringBuilder v2_4 = new StringBuilder();
            v2_4.append("Now playing: ");
            v2_4.append(v6_11);
            Object[] v0_1 = new Object[0];
            v1_0.p(v2_4.toString(), v0_1);
        }
        j4.l v4_2 = com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.C(this.a);
        if (v4_2 != null) {
            v4_2.invoke(Integer.valueOf(v5_2));
        }
        return;
    }

    public void onPlaybackStateChanged(int p2)
    {
        if (p2 == 1) {
            Object[] v0_4 = new Object[0];
            timber.log.Timber.a.p("Player state: IDLE", v0_4);
            return;
        } else {
            if (p2 == 2) {
                Object[] v0_1 = new Object[0];
                timber.log.Timber.a.p("Player state: BUFFERING", v0_1);
                return;
            } else {
                if (p2 == 3) {
                    Object[] v0_2 = new Object[0];
                    timber.log.Timber.a.p("Player state: READY", v0_2);
                    return;
                } else {
                    if (p2 == 4) {
                        Object[] v0_3 = new Object[0];
                        timber.log.Timber.a.p("Player state: ENDED", v0_3);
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
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.t(p3, "Player error occurred", v0_1);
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
        timber.log.Timber.a.p(v1_1.toString(), v0_2);
        return;
    }
}
