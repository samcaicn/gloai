package com.yunke.live.business.director.lanso.directplay;
public final class a extends com.yunke.live.business.b implements e3.a, com.yunke.live.business.director.lanso.b {
    public final com.yunke.api.live.model.LiveInfo b;
    public boolean c;
    public com.yunke.live.model.info.ProgramInfo d;
    public com.yunke.live.business.director.lanso.player.video.b e;
    public com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer f;

    public a(com.yunke.live.business.a p2, com.yunke.api.live.model.LiveInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "directorSystemManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveInfo");
        super(p2);
        super.b = p3;
        return;
    }

    private final void k()
    {
        int v0_11;
        int v0_10 = this.b.getTaskInfo().getLiveActionLayerConfig();
        com.yunke.api.live.model.DurationUseType v1_0 = 0;
        if (v0_10 == 0) {
            v0_11 = 0;
        } else {
            v0_11 = v0_10.getAudioInfoList();
        }
        if ((v0_11 != 0) && (!v0_11.isEmpty())) {
            int v0_4 = this.b.getTaskInfo().getLiveActionLayerConfig();
            if (v0_4 != 0) {
                v1_0 = v0_4.getAudioInfoList();
            }
            int v0_9;
            java.util.List v3 = v1_0;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3);
            if (this.b.getTaskInfo().getDurationUseType() == com.yunke.api.live.model.DurationUseType.USE_AUDIO_DURATION) {
                v0_9 = 0;
            } else {
                v0_9 = 1;
            }
            com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer v2_1 = new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer(v3, v0_9, 0, 4, 0);
            v2_1.t(this);
            this.e = v2_1;
            v2_1.a();
        }
        return;
    }

    private final void l()
    {
        java.util.List v0_2 = this.b.getTaskInfo().getLiveActionLayerConfig();
        if (v0_2 != null) {
            java.util.List v0_3 = v0_2.getBgAudioLibraries();
            if (v0_3 != null) {
                com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer v1_0 = new com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer(v0_3, 1, 1);
                this.f = v1_0;
                v1_0.s();
            }
        }
        return;
    }

    public void a()
    {
        this.h().e(this);
        return;
    }

    public void f(com.yunke.api.live.model.VideoInfo p1, com.yunke.api.live.model.AudioInfo p2, com.yunke.api.rpa.model.MaterialType p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "materialType");
        if (p2 != null) {
            com.yunke.live.model.info.ProgramInfo v1_2 = new com.yunke.live.model.info.ProgramInfo(p2, p3);
            this.d = v1_2;
            this.h().j(this, v1_2);
        }
        return;
    }

    public void i()
    {
        this.c = 1;
        this.k();
        this.l();
        com.yunke.live.business.director.lanso.directplay.YKDirectPlayManager.Companion.getInstance().c(this);
        com.yunke.rpa.YKRpaService.Companion.getInstance().startLive(this.b);
        return;
    }

    public void j()
    {
        this.c = 0;
        com.yunke.live.business.director.lanso.player.video.b v0_1 = com.yunke.live.business.director.lanso.directplay.YKDirectPlayManager.Companion;
        v0_1.getInstance().e();
        v0_1.getInstance().d();
        com.yunke.live.business.director.lanso.player.video.b v0_3 = this.e;
        if (v0_3 != null) {
            v0_3.stopPlay();
        }
        com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer v2_1 = this.f;
        if (v2_1 != null) {
            v2_1.t();
        }
        return;
    }

    public void onPlayChanged(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        com.yunke.api.live.model.VideoInfo v1_3 = new StringBuilder();
        v1_3.append("onPlayChanged:");
        v1_3.append(p4);
        boolean v2_1 = new Object[0];
        timber.log.Timber.a.a(v1_3.toString(), v2_1);
        com.yunke.live.business.a v0_3 = this.b.getTaskInfo().getLiveVideoLayerConfig();
        if (v0_3 != null) {
            com.yunke.live.business.a v0_5 = v0_3.getVideoLayerItemInfo();
            if (v0_5 != null) {
                com.yunke.live.business.a v0_6 = v0_5.getVideoInfos();
                if (v0_6 != null) {
                    com.yunke.live.business.a v0_7 = v0_6.iterator();
                    while (v0_7.hasNext()) {
                        com.yunke.api.live.model.VideoInfo v1_2 = v0_7.next();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.live.model.VideoInfo) v1_2).getRealSourceUrl(), p4)) {
                        }
                        com.yunke.api.live.model.VideoInfo v1_4 = ((com.yunke.api.live.model.VideoInfo) v1_2);
                        if (v1_4 != null) {
                            com.yunke.live.model.info.ProgramInfo v4_2 = new com.yunke.live.model.info.ProgramInfo(v1_4, com.yunke.api.rpa.model.MaterialType.BACK);
                            this.d = v4_2;
                            this.h().j(this, v4_2);
                        }
                    }
                    v1_2 = 0;
                }
            }
        }
        return;
    }
}
