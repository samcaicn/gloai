package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final class VideoComponentEngine$addLayer$2 implements com.LanSongSDK.box.OnAddSurfaceLayerEventListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine a;
    public final synthetic com.yunke.api.studio.model.BaseComponent b;
    public final synthetic j4.l c;

    public VideoComponentEngine$addLayer$2(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p1, com.yunke.api.studio.model.BaseComponent p2, j4.l p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public static synthetic void a(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0, android.view.Surface p1, com.yunke.api.studio.model.BaseComponent p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine$addLayer$2.b(p0, p1, p2);
        return;
    }

    public static final void b(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p4, android.view.Surface p5, com.yunke.api.studio.model.BaseComponent p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "$component");
        if (com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.A(p4) == null) {
            androidx.media3.common.MediaItem$Builder v3_0 = new Object[0];
            timber.log.Timber.a.r("ExoPlayer is null, initializing now", v3_0);
            com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.G(p4);
        }
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine$addLayer$2$onSurfaceTextureCreated$1$1 v1_0 = com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.A(p4);
        if (v1_0 != null) {
            v1_0.setVideoSurface(p5);
        }
        androidx.media3.exoplayer.ExoPlayer v5_4 = ((com.yunke.api.studio.model.VideoComponent) p6).getVideoList();
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine$addLayer$2$onSurfaceTextureCreated$1$1 v1_2 = new java.util.ArrayList(kotlin.collections.p.t(v5_4, 10));
        androidx.media3.exoplayer.ExoPlayer v5_5 = v5_4.iterator();
        while (v5_5.hasNext()) {
            v1_2.add(new androidx.media3.common.MediaItem$Builder().setUri(((com.yunke.api.live.model.VideoInfo) v5_5.next()).getSourceUrl()).build());
        }
        androidx.media3.exoplayer.ExoPlayer v5_6 = com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.A(p4);
        if (v5_6 != null) {
            v5_6.setMediaItems(v1_2);
        }
        androidx.media3.exoplayer.ExoPlayer v5_7 = com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.A(p4);
        if (v5_7 != null) {
            com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine$addLayer$2$onSurfaceTextureCreated$1$1 v1_6;
            if (!((com.yunke.api.studio.model.VideoComponent) p6).isLoop()) {
                v1_6 = 0;
            } else {
                v1_6 = 2;
            }
            v5_7.setRepeatMode(v1_6);
        } else {
        }
        androidx.media3.exoplayer.ExoPlayer v5_13;
        if (!((com.yunke.api.studio.model.VideoComponent) p6).isMuted()) {
            v5_13 = ((com.yunke.api.studio.model.VideoComponent) p6).getVolume();
        } else {
            v5_13 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine$addLayer$2$onSurfaceTextureCreated$1$1 v1_7 = com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.A(p4);
        if (v1_7 != null) {
            v1_7.setVolume(v5_13);
        } else {
        }
        androidx.media3.exoplayer.ExoPlayer v5_14 = com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.A(p4);
        if (v5_14 != null) {
            v5_14.setPlaybackSpeed(((com.yunke.api.studio.model.VideoComponent) p6).getPlaybackSpeed());
        }
        androidx.media3.exoplayer.ExoPlayer v5_15 = com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.A(p4);
        if (v5_15 != null) {
            v5_15.setShuffleModeEnabled(((com.yunke.api.studio.model.VideoComponent) p6).getShuffleModeEnabled());
        } else {
        }
        androidx.media3.exoplayer.ExoPlayer v5_16 = com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.A(p4);
        if (v5_16 != null) {
            v5_16.addListener(new com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine$addLayer$2$onSurfaceTextureCreated$1$1(p4, p6));
        }
        androidx.media3.exoplayer.ExoPlayer v5_17 = com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.A(p4);
        if (v5_17 != null) {
            v5_17.prepare();
        }
        if (((com.yunke.api.studio.model.VideoComponent) p6).isAutoPlay()) {
            androidx.media3.exoplayer.ExoPlayer v5_19 = com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.A(p4);
            if (v5_19 != null) {
                v5_19.setPlayWhenReady(1);
            } else {
            }
            androidx.media3.exoplayer.ExoPlayer v4_2 = com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.A(p4);
            if (v4_2 != null) {
                v4_2.play();
            }
        }
        return;
    }

    public void onSurfaceLayerCreated(com.LanSongSDK.box.LSOCamLayer p12)
    {
        float v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "lsoCamLayer");
        timber.log.Timber$a v0_1 = timber.log.Timber.a;
        String v2_6 = new Object[0];
        v0_1.p("Video layer created", v2_6);
        this.a.m(p12);
        p12.setVisibility(0);
        p12.setScaleType(com.LanSongSDK.box.LSOScaleType.FILL_COMPOSITION);
        String v2_1 = this.b;
        if (!(v2_1 instanceof com.yunke.api.studio.model.VideoComponent)) {
            v3_1 = 0;
        } else {
            v3_1 = ((com.yunke.api.studio.model.VideoComponent) v2_1);
        }
        p12.setScaledValue(v2_1.getWidth(), this.b.getHeight());
        p12.setPosition((this.b.getX() + (this.b.getWidth() / ((float) 2))), (this.b.getY() + (this.b.getHeight() / ((float) 2))));
        p12.setRotation(this.b.getRotation());
        if ((v3_1 != 0) && (v3_1.isLandscapeOrientation() == 1)) {
            p12.cancelMaskBitmap();
        }
        com.yunke.home.ui.liveStream.quicklive.studio.view.a.b(this.a, p12, this.b, 0, 0, 4, 0);
        if (!this.b.isFullScreen()) {
            p12.setMaskBitmapWithRecycle(android.graphics.BitmapFactory.decodeResource(this.a.g().getResources(), com.yunke.base.R$drawable.mask_green_layer), 1);
        }
        this.c.invoke(p12);
        Object[] v12_10 = this.b.getX();
        String v2_12 = this.b.getY();
        float v3_7 = this.b.getWidth();
        String v11_4 = this.b.getHeight();
        StringBuilder v4_10 = new StringBuilder();
        v4_10.append("Video layer configured: position=(");
        v4_10.append(v12_10);
        v4_10.append(", ");
        v4_10.append(v2_12);
        v4_10.append("), size=(");
        v4_10.append(v3_7);
        v4_10.append(", ");
        v4_10.append(v11_4);
        v4_10.append(")");
        Object[] v12_1 = new Object[0];
        v0_1.p(v4_10.toString(), v12_1);
        return;
    }

    public void onSurfaceLayerError(String p3)
    {
        Object[] v0_1 = new StringBuilder();
        v0_1.append("Video layer error: ");
        v0_1.append(p3);
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.r(v0_1.toString(), v0_3);
        return;
    }

    public void onSurfaceLayerRelease()
    {
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.p("Video layer released", v1_1);
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.H(this.a);
        return;
    }

    public void onSurfaceTextureAvailable()
    {
        return;
    }

    public void onSurfaceTextureCreated(android.graphics.SurfaceTexture p4, android.view.Surface p5)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine v0_3 = Thread.currentThread().getName();
        com.yunke.home.ui.liveStream.quicklive.studio.view.x v1_5 = new StringBuilder();
        v1_5.append("Video surface texture created on thread: ");
        v1_5.append(v0_3);
        com.yunke.home.ui.liveStream.quicklive.studio.view.x v1_1 = new Object[0];
        timber.log.Timber.a.p(v1_5.toString(), v1_1);
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.K(this.a, p5);
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.B(this.a).post(new com.yunke.home.ui.liveStream.quicklive.studio.view.x(this.a, p5, this.b));
        return;
    }
}
