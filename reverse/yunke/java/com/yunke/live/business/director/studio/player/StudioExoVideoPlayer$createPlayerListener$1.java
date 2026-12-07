package com.yunke.live.business.director.studio.player;
public final class StudioExoVideoPlayer$createPlayerListener$1 implements androidx.media3.common.Player$Listener {
    public final synthetic com.yunke.live.business.director.studio.player.StudioExoVideoPlayer a;

    public StudioExoVideoPlayer$createPlayerListener$1(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p1)
    {
        this.a = p1;
        return;
    }

    public void onEvents(androidx.media3.common.Player p2, androidx.media3.common.Player$Events p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "player");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "events");
        if (p3.contains(25)) {
            com.yunke.live.business.director.studio.player.StudioExoVideoPlayer v1_1 = this.a;
            androidx.media3.common.VideoSize v2_1 = p2.getVideoSize();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getVideoSize(...)");
            com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.H(v1_1, v2_1);
        }
        return;
    }

    public void onIsPlayingChanged(boolean p3)
    {
        timber.log.Timber$b v2_1 = timber.log.Timber.a.v("VideoPlayer");
        Object[] v0_4 = new StringBuilder();
        v0_4.append("播放状态变化: ");
        v0_4.append(p3);
        Object[] v0_2 = new Object[0];
        v2_1.k(v0_4.toString(), v0_2);
        return;
    }

    public void onMediaItemTransition(androidx.media3.common.MediaItem p4, int p5)
    {
        String v4_3;
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("VideoPlayer");
        if (p4 == null) {
            v4_3 = 0;
        } else {
            v4_3 = p4.mediaId;
        }
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("媒体切换: ");
        v1_2.append(v4_3);
        v1_2.append(", 原因: ");
        v1_2.append(p5);
        Object[] v5_2 = new Object[0];
        v0_1.k(v1_2.toString(), v5_2);
        com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.F(this.a);
        return;
    }

    public void onPlaybackStateChanged(int p1)
    {
        com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.G(this.a, p1);
        return;
    }

    public void onPlayerError(androidx.media3.common.PlaybackException p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "error");
        com.yunke.live.business.director.studio.player.StudioExoVideoPlayer v0_3 = timber.log.Timber.a.v("VideoPlayer");
        String v1_4 = new StringBuilder();
        v1_4.append("播放错误: ");
        v1_4.append(p4);
        Object[] v2_1 = new Object[0];
        v0_3.t(p4, v1_4.toString(), v2_1);
        com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.J(this.a, "播放错误时");
        com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.K(this.a, p4);
        return;
    }

    public void onTracksChanged(androidx.media3.common.Tracks p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "tracks");
        super.onTracksChanged(p14);
        timber.log.Timber$b v14_9 = p14.getGroups().iterator();
        int v1_4 = 0;
        int v2_2 = 0;
        while (v14_9.hasNext()) {
            Object[] v3_6 = ((androidx.media3.common.Tracks$Group) v14_9.next());
            int v5_2 = v3_6.getType();
            if (v5_2 == 1) {
                int v1_2 = timber.log.Timber.a.v("VideoPlayer");
                int v5_3 = v3_6.length;
                String v7_1 = new StringBuilder();
                v7_1.append("【检测到音频轨道】格式数量: ");
                v7_1.append(v5_3);
                String v7_2 = new Object[0];
                v1_2.k(v7_1.toString(), v7_2);
                int v1_3 = v3_6.length;
                int v5_5 = 0;
                while (v5_5 < v1_3) {
                    String v7_3 = v3_6.getTrackFormat(v5_5);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "getTrackFormat(...)");
                    timber.log.Timber$b v8_3 = timber.log.Timber.a.v("VideoPlayer");
                    Object[] v9_0 = v7_3.sampleMimeType;
                    int v10 = v7_3.sampleRate;
                    String v7_4 = v7_3.channelCount;
                    StringBuilder v11_1 = new StringBuilder();
                    v11_1.append("音频格式 ");
                    v11_1.append(v5_5);
                    v11_1.append(": ");
                    v11_1.append(v9_0);
                    v11_1.append(", ");
                    v11_1.append(v10);
                    v11_1.append("Hz, ");
                    v11_1.append(v7_4);
                    v11_1.append("声道");
                    Object[] v9_3 = new Object[0];
                    v8_3.k(v11_1.toString(), v9_3);
                    v5_5++;
                }
                v1_4 = 1;
            } else {
                if (v5_2 == 2) {
                    int v2_1 = timber.log.Timber.a.v("VideoPlayer");
                    Object[] v3_0 = v3_6.length;
                    Object[] v4_1 = new StringBuilder();
                    v4_1.append("【检测到视频轨道】格式数量: ");
                    v4_1.append(v3_0);
                    Object[] v4_2 = new Object[0];
                    v2_1.k(v4_1.toString(), v4_2);
                    v2_2 = 1;
                } else {
                }
            }
        }
        if ((v1_4 == 0) && (com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.D(this.a))) {
            Object[] v3_3 = new Object[0];
            timber.log.Timber.a.v("VideoPlayer").r("【警告】期望有音频但媒体源不包含音频轨道", v3_3);
            com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.E(this.a);
        }
        com.yunke.live.business.director.studio.player.StudioExoVideoPlayer v13_3 = timber.log.Timber.a.v("VideoPlayer");
        timber.log.Timber$b v14_6 = new StringBuilder();
        v14_6.append("hasAudio:");
        v14_6.append(v1_4);
        v14_6.append(", hasVideo:");
        v14_6.append(v2_2);
        Object[] v0_1 = new Object[0];
        v13_3.a(v14_6.toString(), v0_1);
        return;
    }
}
