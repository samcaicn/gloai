package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final class DigitalPersonComponentEngine$a implements com.LanSongSDK.box.OnAddSurfaceLayerEventListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine a;
    public final synthetic com.yunke.api.studio.model.BaseComponent b;
    public final synthetic j4.l c;

    public DigitalPersonComponentEngine$a(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p1, com.yunke.api.studio.model.BaseComponent p2, j4.l p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public static synthetic void a(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0, android.view.Surface p1, com.yunke.api.studio.model.BaseComponent p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$a.b(p0, p1, p2);
        return;
    }

    public static final void b(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p4, android.view.Surface p5, com.yunke.api.studio.model.BaseComponent p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "$component");
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$playListener$1 v1_9 = timber.log.Timber.a;
        Object[] v3_1 = new Object[0];
        v1_9.a("Configuring ExoPlayer on main thread", v3_1);
        if (com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.x(p4) == null) {
            Object[] v3_0 = new Object[0];
            v1_9.r("ExoPlayer is null, initializing now", v3_0);
            com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.E(p4);
        }
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$playListener$1 v1_0 = com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.x(p4);
        if (v1_0 != null) {
            v1_0.setVideoSurface(p5);
        }
        androidx.media3.exoplayer.ExoPlayer v5_4 = new androidx.media3.common.MediaItem$Builder().setUri(p4.U().getPull_url()).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "build(...)");
        androidx.media3.exoplayer.ExoPlayer v5_5 = kotlin.collections.n.e(v5_4);
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$playListener$1 v1_4 = com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.x(p4);
        if (v1_4 != null) {
            v1_4.setMediaItems(v5_5);
        }
        androidx.media3.exoplayer.ExoPlayer v5_6 = com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.x(p4);
        if (v5_6 != null) {
            com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$playListener$1 v1_8;
            if (!((com.yunke.api.studio.model.DigitalPersonComponent) p6).isLoop()) {
                v1_8 = 0;
            } else {
                v1_8 = 2;
            }
            v5_6.setRepeatMode(v1_8);
        } else {
        }
        androidx.media3.exoplayer.ExoPlayer v5_14;
        if (!((com.yunke.api.studio.model.DigitalPersonComponent) p6).isMuted()) {
            v5_14 = (((float) ((com.yunke.api.studio.model.DigitalPersonComponent) p6).getVolume()) / 1120403456);
        } else {
            v5_14 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$playListener$1 v1_11 = com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.x(p4);
        if (v1_11 != null) {
            v1_11.setVolume(v5_14);
        } else {
        }
        androidx.media3.exoplayer.ExoPlayer v5_15 = com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.x(p4);
        if (v5_15 != null) {
            v5_15.setPlaybackSpeed(((com.yunke.api.studio.model.DigitalPersonComponent) p6).getPlaybackSpeed());
        }
        androidx.media3.exoplayer.ExoPlayer v5_16 = com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.x(p4);
        if (v5_16 != null) {
            v5_16.addListener(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.A(p4));
        }
        androidx.media3.exoplayer.ExoPlayer v5_17 = com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.x(p4);
        if (v5_17 != null) {
            v5_17.prepare();
        }
        if (((com.yunke.api.studio.model.DigitalPersonComponent) p6).isAutoPlay()) {
            androidx.media3.exoplayer.ExoPlayer v5_19 = com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.x(p4);
            if (v5_19 != null) {
                v5_19.setPlayWhenReady(1);
            } else {
            }
            androidx.media3.exoplayer.ExoPlayer v4_1 = com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.x(p4);
            if (v4_1 != null) {
                v4_1.play();
            }
        }
        return;
    }

    public void onSurfaceLayerCreated(com.LanSongSDK.box.LSOCamLayer p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "lsoCamLayer");
        timber.log.Timber$a v0_1 = timber.log.Timber.a;
        String v2_7 = new Object[0];
        v0_1.a("Video layer created", v2_7);
        this.a.m(p11);
        p11.setVisibility(0);
        p11.setScaleType(com.LanSongSDK.box.LSOScaleType.FILL_COMPOSITION);
        p11.setScaledValue(this.b.getWidth(), this.b.getHeight());
        p11.setPosition((this.b.getX() + (this.b.getWidth() / ((float) 2))), (this.b.getY() + (this.b.getHeight() / ((float) 2))));
        p11.setRotation(this.b.getRotation());
        com.yunke.home.ui.liveStream.quicklive.studio.view.a.b(this.a, p11, this.b, 0, 0, 4, 0);
        this.c.invoke(p11);
        Object[] v11_3 = this.b.getX();
        String v2_10 = this.b.getY();
        float v3_11 = this.b.getWidth();
        String v10_2 = this.b.getHeight();
        StringBuilder v4_4 = new StringBuilder();
        v4_4.append("Video layer configured: position=(");
        v4_4.append(v11_3);
        v4_4.append(", ");
        v4_4.append(v2_10);
        v4_4.append("), size=(");
        v4_4.append(v3_11);
        v4_4.append(", ");
        v4_4.append(v10_2);
        v4_4.append(")");
        Object[] v11_5 = new Object[0];
        v0_1.a(v4_4.toString(), v11_5);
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
        timber.log.Timber.a.a("Video layer released", v1_1);
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.G(this.a);
        return;
    }

    public void onSurfaceTextureAvailable()
    {
        return;
    }

    public void onSurfaceTextureCreated(android.graphics.SurfaceTexture p4, android.view.Surface p5)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine v0_3 = Thread.currentThread().getName();
        com.yunke.home.ui.liveStream.quicklive.studio.view.j v1_5 = new StringBuilder();
        v1_5.append("Video surface texture created on thread: ");
        v1_5.append(v0_3);
        com.yunke.home.ui.liveStream.quicklive.studio.view.j v1_1 = new Object[0];
        timber.log.Timber.a.a(v1_5.toString(), v1_1);
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.J(this.a, p5);
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.y(this.a).post(new com.yunke.home.ui.liveStream.quicklive.studio.view.j(this.a, p5, this.b));
        return;
    }
}
