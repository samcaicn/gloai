package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final class VideoComponentEngine extends com.yunke.home.ui.liveStream.quicklive.studio.view.a {
    public final java.util.List e;
    public androidx.media3.exoplayer.ExoPlayer f;
    public android.view.Surface g;
    public final android.os.Handler h;
    public int i;
    public volatile boolean j;
    public com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog k;
    public j4.l l;

    public VideoComponentEngine(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p2, com.lansosdk.box.LSOLayerRender p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fragment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "layerRender");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "videoInfoList");
        super(p2, p3);
        super.e = p4;
        super.h = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static final synthetic androidx.media3.exoplayer.ExoPlayer A(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0)
    {
        return p0.f;
    }

    public static final synthetic android.os.Handler B(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0)
    {
        return p0.h;
    }

    public static final synthetic j4.l C(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0)
    {
        return p0.l;
    }

    public static final synthetic void D(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0)
    {
        p0.Z();
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0)
    {
        p0.a0();
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0, boolean p1)
    {
        p0.b0(p1);
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0)
    {
        p0.d0();
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0)
    {
        p0.h0();
        return;
    }

    public static final synthetic void I(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0, int p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0, com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p1)
    {
        p0.k = p1;
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0, android.view.Surface p1)
    {
        p0.g = p1;
        return;
    }

    public static final void M(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p1, java.util.concurrent.CountDownLatch p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$latch");
        p1.d0();
        p2.countDown();
        return;
    }

    public static final void O(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p5, java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "$videoInfoList");
        timber.log.Timber$a v1_5 = p5.Y();
        if (v1_5 != null) {
            timber.log.Timber$a v1_7 = v1_5.getVideoList();
            if (v1_7 != null) {
                v1_7.addAll(p6);
            }
        }
        String v5_1 = p5.a0();
        timber.log.Timber$a v1_1 = new java.util.ArrayList(kotlin.collections.p.t(p6, 10));
        StringBuilder v2_2 = p6.iterator();
        while (v2_2.hasNext()) {
            v1_1.add(new androidx.media3.common.MediaItem$Builder().setUri(((com.yunke.api.live.model.VideoInfo) v2_2.next()).getSourceUrl()).build());
        }
        StringBuilder v2_3 = v5_1.f;
        if (v2_3 != null) {
            v2_3.addMediaItems(v1_1);
        }
        timber.log.Timber$a v1_2 = v5_1.k;
        if (v1_2 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            if (v1_2.B()) {
                v5_1.g0();
            }
        }
        String v5_5;
        String v5_2 = v5_1.Q();
        Object[] v6_1 = p6.size();
        String v5_3 = v5_2.Y();
        if (v5_3 == null) {
            v5_5 = 0;
        } else {
            String v5_4 = v5_3.getVideoList();
            if (v5_4 == null) {
            } else {
                v5_5 = Integer.valueOf(v5_4.size());
            }
        }
        StringBuilder v2_5 = new StringBuilder();
        v2_5.append("Added ");
        v2_5.append(v6_1);
        v2_5.append(" videos to playlist, total: ");
        v2_5.append(v5_5);
        Object[] v6_3 = new Object[0];
        timber.log.Timber.a.a(v2_5.toString(), v6_3);
        return;
    }

    private final void Q()
    {
        String v0_0 = this.Y();
        if (v0_0 != null) {
            timber.log.Timber$a v5_6 = this.g().b2().K();
            if (v5_6 != null) {
                Object[] v1_1;
                Object[] v1_0 = v5_6.getProductComponent1();
                if (v1_0 == null) {
                    v1_1 = 0;
                } else {
                    v1_1 = v1_0.getComponentId();
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1, v0_0.getId())) {
                    Object[] v1_4;
                    Object[] v1_3 = v5_6.getProductComponent2();
                    if (v1_3 == null) {
                        v1_4 = 0;
                    } else {
                        v1_4 = v1_3.getComponentId();
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_4, v0_0.getId())) {
                        Object[] v1_7;
                        Object[] v1_6 = v5_6.getProductComponent3();
                        if (v1_6 == null) {
                            v1_7 = 0;
                        } else {
                            v1_7 = v1_6.getComponentId();
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_7, v0_0.getId())) {
                            v5_6.setProductComponent3(0);
                            String v0_1 = v0_0.getId();
                            Object[] v1_10 = new StringBuilder();
                            v1_10.append("已清空 productComponent3 的配置，componentId: ");
                            v1_10.append(v0_1);
                            Object[] v1_11 = new Object[0];
                            timber.log.Timber.a.a(v1_10.toString(), v1_11);
                        }
                    } else {
                        v5_6.setProductComponent2(0);
                        String v0_3 = v0_0.getId();
                        Object[] v1_13 = new StringBuilder();
                        v1_13.append("已清空 productComponent2 的配置，componentId: ");
                        v1_13.append(v0_3);
                        Object[] v1_14 = new Object[0];
                        timber.log.Timber.a.a(v1_13.toString(), v1_14);
                        return;
                    }
                } else {
                    v5_6.setProductComponent1(0);
                    String v0_5 = v0_0.getId();
                    Object[] v1_16 = new StringBuilder();
                    v1_16.append("已清空 productComponent1 的配置，componentId: ");
                    v1_16.append(v0_5);
                    Object[] v1_17 = new Object[0];
                    timber.log.Timber.a.a(v1_16.toString(), v1_17);
                    return;
                }
            }
        }
        return;
    }

    public static final void V(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p4, com.yunke.api.studio.model.BaseComponent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$comp");
        try {
            p4.W();
            p4.j();
            p4.g().T1().k0(p4.d(), p5);
            timber.log.Timber$a v1_1 = p5.getId();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("Component deleted: ");
            v2_1.append(v1_1);
            StringBuilder v2_2 = new Object[0];
            timber.log.Timber.a.a(v2_1.toString(), v2_2);
            return;
        } catch (Exception v4_3) {
            String v5_1 = p5.getId();
            StringBuilder v2_4 = new StringBuilder();
            v2_4.append("Failed to delete component: ");
            v2_4.append(v5_1);
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.f(v4_3, v2_4.toString(), v0_2);
            return;
        }
    }

    private final void Z()
    {
        this.w0();
        return;
    }

    private final void a0()
    {
        com.yunke.api.studio.model.VideoComponent v0 = this.Y();
        if (v0 != null) {
            this.g().a2().R(v0);
            return;
        } else {
            return;
        }
    }

    private final void b0(boolean p11)
    {
        Object[] v0_0 = this.Y();
        if (v0_0 != null) {
            StringBuilder v1_2 = this.d();
            if (v1_2 != null) {
                float v2_0 = ((float) this.g().U1());
                float v3_6 = ((float) this.g().S1());
                float v4_2 = android.graphics.BitmapFactory.decodeResource(this.g().getResources(), com.yunke.base.R$drawable.mask_green_layer);
                v0_0.setFullScreen(p11);
                if (!v0_0.isLandscapeOrientation()) {
                    if (p11 == null) {
                        v0_0.setRotation(0);
                        float v5_4 = this.S(v2_0, v3_6);
                        float v8_3 = ((Number) v5_4.component1()).floatValue();
                        float v5_7 = ((Number) v5_4.component2()).floatValue();
                        v0_0.setWidth(v8_3);
                        v0_0.setHeight(v5_7);
                        v0_0.setX(((v2_0 - v8_3) / 1073741824));
                        v0_0.setY(((v3_6 - v5_7) / 1073741824));
                        v1_2.setMaskBitmapWithRecycle(v4_2, 1);
                    } else {
                        v0_0.setRotation(0);
                        v0_0.setWidth(v2_0);
                        v0_0.setHeight(v3_6);
                        v0_0.setX(0);
                        v0_0.setY(0);
                        v1_2.cancelMaskBitmap();
                    }
                    v1_2.setScaledValue(v0_0.getWidth(), v0_0.getHeight());
                    v1_2.setPosition((v0_0.getX() + (v0_0.getWidth() / 1073741824)), (v0_0.getY() + (v0_0.getHeight() / 1073741824)));
                    v1_2.setRotation(v0_0.getRotation());
                } else {
                    if (p11 == null) {
                        float v5_8 = this.R(v2_0, v3_6);
                        float v8_6 = ((Number) v5_8.component1()).floatValue();
                        float v5_11 = ((Number) v5_8.component2()).floatValue();
                        v0_0.setRotation(1119092736);
                        v0_0.setWidth(v8_6);
                        v0_0.setHeight(v5_11);
                        v0_0.setX(((v2_0 - v8_6) / 1073741824));
                        v0_0.setY(((v3_6 - v5_11) / 1073741824));
                        v1_2.setScaledValue(v8_6, v5_11);
                        v1_2.setPosition((v0_0.getX() + (v8_6 / 1073741824)), (v0_0.getY() + (v5_11 / 1073741824)));
                        v1_2.setRotation(v0_0.getRotation());
                        v1_2.setMaskBitmapWithRecycle(v4_2, 1);
                    } else {
                        this.P(v0_0, v1_2);
                        v1_2.cancelMaskBitmap();
                    }
                }
                this.i().requestRender();
                this.g().a2().R(v0_0);
                ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.g().getVb()).touchView.w(this.i(), v1_2);
                Object[] v0_1 = v0_0.isLandscapeOrientation();
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("Full screen toggled: isFullScreen=");
                v1_1.append(p11);
                v1_1.append(", isLandscape=");
                v1_1.append(v0_1);
                Object[] v0_3 = new Object[0];
                timber.log.Timber.a.a(v1_1.toString(), v0_3);
                return;
            }
        }
        return;
    }

    private final void d0()
    {
        if ((!this.j) && (this.f == null)) {
            try {
                timber.log.Timber$a v1_1 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.g().requireContext().getApplicationContext()).build();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "build(...)");
                this.f = v1_1;
                timber.log.Timber$a v1_2 = System.identityHashCode(v1_1);
                String v2_3 = new StringBuilder();
                v2_3.append("ExoPlayer initialized on main thread: ");
                v2_3.append(v1_2);
                String v2_4 = new Object[0];
                timber.log.Timber.a.a(v2_3.toString(), v2_4);
                return;
            } catch (Exception v4_2) {
                Object[] v0_2 = new Object[0];
                timber.log.Timber.a.f(v4_2, "Failed to initialize ExoPlayer", v0_2);
            }
        }
        return;
    }

    public static final void f0(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.media3.exoplayer.ExoPlayer v1_1 = p1.f;
        if (v1_1 != null) {
            v1_1.pause();
        }
        return;
    }

    private final void h0()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.n v0_1 = new com.yunke.home.ui.liveStream.quicklive.studio.view.n(this);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            this.h.post(v0_1);
            return;
        } else {
            v0_1.run();
            return;
        }
    }

    public static final void i0(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        int v1_3 = p5.f;
        if (v1_3 == 0) {
            Object[] v3_3 = new Object[0];
            timber.log.Timber.a.a("releasePlayer: exoPlayer was null, skip", v3_3);
        } else {
            v1_3.stop();
            v1_3.clearVideoSurface();
            v1_3.release();
            int v1_0 = System.identityHashCode(v1_3);
            Object[] v3_1 = new StringBuilder();
            v3_1.append("ExoPlayer released: ");
            v3_1.append(v1_0);
            Object[] v3_2 = new Object[0];
            timber.log.Timber.a.a(v3_1.toString(), v3_2);
        }
        p5.f = 0;
        p5.g = 0;
        return;
    }

    public static final void k0(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        com.yunke.api.live.model.VideoInfo v1_7;
        com.yunke.api.live.model.VideoInfo v1_3 = p4.f;
        if (v1_3 == null) {
            v1_7 = 0;
        } else {
            v1_7 = v1_3.getMediaItemCount();
        }
        if ((p5 < null) || (p5 >= v1_7)) {
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("Invalid index for removing video: ");
            v2_1.append(p5);
            v2_1.append(", mediaItemCount: ");
            v2_1.append(v1_7);
            com.yunke.api.live.model.VideoInfo v1_0 = new Object[0];
            timber.log.Timber.a.r(v2_1.toString(), v1_0);
            return;
        } else {
            com.yunke.api.live.model.VideoInfo v1_1 = p4.f;
            if (v1_1 != null) {
                v1_1.removeMediaItem(p5);
            }
            com.yunke.api.live.model.VideoInfo v1_2 = p4.Y();
            if (v1_2 != null) {
                com.yunke.api.live.model.VideoInfo v1_4 = v1_2.getVideoList();
                if (v1_4 != null) {
                    v1_4.remove(p5);
                }
            }
            String v4_4;
            String v4_3 = p4.Q().f;
            if (v4_3 == null) {
                v4_4 = 0;
            } else {
                v4_4 = Integer.valueOf(v4_3.getMediaItemCount());
            }
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append("Removed video at index ");
            v2_3.append(p5);
            v2_3.append(", remaining: ");
            v2_3.append(v4_4);
            Object[] v5_4 = new Object[0];
            timber.log.Timber.a.a(v2_3.toString(), v5_4);
            return;
        }
    }

    public static final void m0(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.media3.exoplayer.ExoPlayer v1_1 = p1.f;
        if (v1_1 != null) {
            v1_1.play();
        }
        return;
    }

    public static synthetic void p(int p0, com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.p0(p0, p1);
        return;
    }

    public static final void p0(int p4, com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        if (p4 >= null) {
            Object[] v0_1;
            Object[] v0_6 = p5.Y();
            if (v0_6 == null) {
                v0_1 = 0;
            } else {
                Object[] v0_7 = v0_6.getVideoList();
                if (v0_7 == null) {
                } else {
                    v0_1 = v0_7.size();
                }
            }
            if (p4 < v0_1) {
                Object[] v0_2 = p5.f;
                if (v0_2 != null) {
                    v0_2.seekTo(p4, 0);
                }
                p5.i = p4;
                Object[] v0_4 = new StringBuilder();
                v0_4.append("Seek to video index: ");
                v0_4.append(p4);
                Object[] v0_5 = new Object[0];
                timber.log.Timber.a.a(v0_4.toString(), v0_5);
            }
        }
        return;
    }

    public static synthetic void q(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0, java.util.List p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.O(p0, p1);
        return;
    }

    public static synthetic void r(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0, java.util.concurrent.CountDownLatch p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.M(p0, p1);
        return;
    }

    public static synthetic void s(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0, boolean p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.t0(p0, p1);
        return;
    }

    public static synthetic void t(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0, float p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.v0(p0, p1);
        return;
    }

    public static final void t0(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        Object[] v0_3 = p2.f;
        if (v0_3 != null) {
            v0_3.setShuffleModeEnabled(p3);
        }
        Object[] v0_1;
        Object[] v0_7 = p2.e();
        if (!(v0_7 instanceof com.yunke.api.studio.model.VideoComponent)) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.api.studio.model.VideoComponent) v0_7);
        }
        if (v0_1 != null) {
            v0_1.setShuffleModeEnabled(p3);
            p2.g().a2().R(v0_1);
        }
        Object[] v0_4 = new StringBuilder();
        v0_4.append("Shuffle mode enabled: ");
        v0_4.append(p3);
        Object[] v0_6 = new Object[0];
        timber.log.Timber.a.a(v0_4.toString(), v0_6);
        return;
    }

    public static synthetic void u(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.f0(p0);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0, int p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.k0(p0, p1);
        return;
    }

    public static final void v0(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p1, float p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.media3.exoplayer.ExoPlayer v1_1 = p1.f;
        if (v1_1 != null) {
            v1_1.setVolume(p2);
            return;
        } else {
            return;
        }
    }

    public static synthetic void w(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.i0(p0);
        return;
    }

    public static synthetic void x(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.m0(p0);
        return;
    }

    public static synthetic void y(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0, com.yunke.api.studio.model.BaseComponent p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.V(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog z(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p0)
    {
        return p0.k;
    }

    public void L(com.yunke.api.studio.model.BaseComponent p7, j4.l p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "component");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "onLayerCreated");
        if (!this.j) {
            if ((p7 instanceof com.yunke.api.studio.model.VideoComponent)) {
                if (this.f == null) {
                    Object[] v0_1 = timber.log.Timber.a;
                    java.util.concurrent.TimeUnit v3_0 = new Object[0];
                    v0_1.a("ExoPlayer not initialized yet, initializing synchronously", v3_0);
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
                        boolean v2_4 = new java.util.concurrent.CountDownLatch(1);
                        this.h.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.s(this, v2_4));
                        try {
                            if (!v2_4.await(500, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                                Object[] v7_2 = new Object[0];
                                v0_1.d("Failed to initialize ExoPlayer in time", v7_2);
                                return;
                            }
                        } catch (String v6_1) {
                            Object[] v0_3 = new Object[0];
                            timber.log.Timber.a.f(v6_1, "Interrupted while waiting for ExoPlayer initialization", v0_3);
                            return;
                        }
                    } else {
                        this.d0();
                    }
                }
                this.i().addSurfaceLayer(this.g().U1(), this.g().S1(), new com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine$addLayer$2(this, p7, p8));
                return;
            } else {
                String v8_2 = new Object[0];
                timber.log.Timber.a.r("Component is not VideoComponent", v8_2);
                return;
            }
        } else {
            return;
        }
    }

    public final void N(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "videoInfoList");
        this.h.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.p(this, p3));
        return;
    }

    public final void P(com.yunke.api.studio.model.VideoComponent p8, com.LanSongSDK.box.LSOCamLayer p9)
    {
        com.yunke.api.studio.model.VideoOrientationHelper.applyLandscapeOrientation$default(com.yunke.api.studio.model.VideoOrientationHelper.INSTANCE, p8, ((float) this.g().U1()), ((float) this.g().S1()), 0, 8, 0);
        p9.setScaledValue(p8.getWidth(), p8.getHeight());
        p9.setPosition((p8.getX() + (p8.getWidth() / 1073741824)), (p8.getY() + (p8.getHeight() / 1073741824)));
        p9.setRotation(p8.getRotation());
        return;
    }

    public final kotlin.Pair R(float p1, float p2)
    {
        kotlin.Pair v0_5 = com.yunke.api.studio.model.VideoOrientationHelper.INSTANCE.computeLandscapeRotatedSize(p1, p2);
        return kotlin.f.a(Float.valueOf((((Number) v0_5.component1()).floatValue() * 1061997773)), Float.valueOf((((Number) v0_5.component2()).floatValue() * 1061997773)));
    }

    public final kotlin.Pair S(float p4, float p5)
    {
        Float v4_1 = (p4 * 1061997773);
        Float v5_1 = (p5 * 1061997773);
        float v0_1 = ((v5_1 * 1091567616) / 1098907648);
        if (v0_1 <= v4_1) {
            v4_1 = v0_1;
        } else {
            v5_1 = ((1098907648 * v4_1) / 1091567616);
        }
        kotlin.Pair v3_1 = new kotlin.Pair;
        v3_1(Float.valueOf(v4_1), Float.valueOf(v5_1));
        return v3_1;
    }

    public com.yunke.api.studio.model.BaseComponent T()
    {
        com.yunke.api.studio.model.VideoComponent v0_2 = this.g().a2().r(com.yunke.api.studio.model.ComponentType.VIDEO);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2, "null cannot be cast to non-null type com.yunke.api.studio.model.VideoComponent");
        com.yunke.api.studio.model.VideoComponent v0_3 = ((com.yunke.api.studio.model.VideoComponent) v0_2);
        v0_3.getVideoList().clear();
        v0_3.getVideoList().addAll(this.e);
        v0_3.setWidth(((float) this.g().U1()));
        v0_3.setHeight(((float) this.g().S1()));
        v0_3.setLoop(1);
        v0_3.setMuted(0);
        v0_3.setVolume(1065353216);
        v0_3.setPlaybackSpeed(1065353216);
        v0_3.setAutoPlay(1);
        v0_3.setShuffleModeEnabled(0);
        this.l(v0_3);
        return v0_3;
    }

    public final void U()
    {
        com.yunke.api.studio.model.BaseComponent v0 = this.c();
        if (v0 != null) {
            this.h.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.v(this, v0));
            return;
        } else {
            return;
        }
    }

    public void W()
    {
        Object[] v0_0 = this.k;
        if (v0_0 != null) {
            v0_0.p();
        }
        this.k = 0;
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.a("Video edit dialog dismissed", v0_3);
        return;
    }

    public final int X()
    {
        return this.i;
    }

    public final com.yunke.api.studio.model.VideoComponent Y()
    {
        int v1_1 = this.e();
        if (!(v1_1 instanceof com.yunke.api.studio.model.VideoComponent)) {
            return 0;
        } else {
            return ((com.yunke.api.studio.model.VideoComponent) v1_1);
        }
    }

    public void c0()
    {
        String v3_3 = this.e.size();
        Object[] v1_3 = new StringBuilder();
        v1_3.append("VideoComponentEngine init with ");
        v1_3.append(v3_3);
        v1_3.append(" videos");
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a(v1_3.toString(), v1_1);
        return;
    }

    public final void e0()
    {
        this.h.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.t(this));
        return;
    }

    public final void g0()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog v0_1 = this.k;
        if (v0_1 != null) {
            v0_1.s0();
        }
        return;
    }

    public void j()
    {
        this.j = 1;
        this.h0();
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.a("VideoComponentEngine released", v0_2);
        return;
    }

    public final void j0(int p3)
    {
        this.h.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.u(this, p3));
        return;
    }

    public final void l0()
    {
        this.h.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.r(this));
        return;
    }

    public com.yunke.home.ui.liveStream.quicklive.studio.dialog.BaseComponentEditDialog n()
    {
        Object[] v2_0 = this.Y();
        if (v2_0 != null) {
            if (this.k == null) {
                this.k = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog(this.f(), v2_0, this, new com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine$showEditDialog$1(this), new com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine$showEditDialog$2(this), new com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine$showEditDialog$3(this));
                com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog v8_1 = new com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine$showEditDialog$4;
                v8_1(this);
                this.r0(v8_1);
                com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog v8_2 = this.X();
                String v0_1 = this.k;
                if (v0_1 != null) {
                    v0_1.w0(v8_2);
                }
                com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog v8_3 = new y1.a$a;
                v8_3(this.f());
                v8_3.p(Boolean.FALSE).k(0).j(Boolean.TRUE).n(1).s(new com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine$a(this)).d(this.k).J();
                Object[] v1_0 = new Object[0];
                timber.log.Timber.a.a("Video edit dialog shown", v1_0);
                return this.k;
            } else {
                Object[] v2_1 = new Object[0];
                timber.log.Timber.a.a("Edit dialog is already showing", v2_1);
                return this.k;
            }
        } else {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.r("VideoComponent is null, cannot show edit dialog", v1_2);
            return 0;
        }
    }

    public final void n0()
    {
        timber.log.Timber$a v0_0 = this.Y();
        if (v0_0 != null) {
            String v1_4 = this.d();
            if (v1_4 != null) {
                Object[] v2_2 = ((((v0_0.getRotation() - 1119092736) % int v3_0) + 1135869952) % 1135869952);
                v0_0.setRotation(v2_2);
                try {
                    v1_4.setRotation(v2_2);
                    this.i().requestRender();
                    this.g().a2().R(v0_0);
                    timber.log.Timber$a v0_2 = new StringBuilder();
                    v0_2.append("Rotated left 90°, new rotation=");
                    v0_2.append(v2_2);
                    String v1_2 = new Object[0];
                    timber.log.Timber.a.a(v0_2.toString(), v1_2);
                    return;
                } catch (Exception v4_4) {
                    Object[] v2_3 = new Object[0];
                    timber.log.Timber.a.t(v4_4, "Failed to rotate layer left 90°", v2_3);
                    return;
                }
            }
        }
        return;
    }

    public void o(boolean p1)
    {
        super.o(p1);
        if (!p1) {
            this.e0();
            return;
        } else {
            this.l0();
            return;
        }
    }

    public final void o0(int p3)
    {
        this.h.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.o(p3, this));
        return;
    }

    public final void q0(boolean p8)
    {
        String v1_0 = this.d();
        if (v1_0 != null) {
            Object[] v0_6;
            Object[] v0_5 = this.c();
            if (!(v0_5 instanceof com.yunke.api.studio.model.VideoComponent)) {
                v0_6 = 0;
            } else {
                v0_6 = ((com.yunke.api.studio.model.VideoComponent) v0_5);
            }
            if (v0_6 != null) {
                v0_6.setGreenMattingEnabled(p8);
                this.g().a2().R(v0_6);
            }
            com.yunke.home.ui.liveStream.quicklive.studio.view.a.b(this, v1_0, 0, Boolean.valueOf(p8), 0, 10, 0);
            Object[] v0_2 = new StringBuilder();
            v0_2.append("Green matting set to: ");
            v0_2.append(p8);
            Object[] v0_4 = new Object[0];
            timber.log.Timber.a.a(v0_2.toString(), v0_4);
            return;
        } else {
            return;
        }
    }

    public final void r0(j4.l p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.l = p2;
        return;
    }

    public final void s0(boolean p3)
    {
        this.h.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.q(this, p3));
        return;
    }

    public final void u0(float p3)
    {
        this.h.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.w(this, p3));
        return;
    }

    public final void w0()
    {
        String v0_0 = this.c();
        if (v0_0 != null) {
            String v0_1 = v0_0.getId();
            if (v0_1 != null) {
                this.g().u3(v0_1);
            }
        }
        return;
    }

    public final boolean x0()
    {
        Object[] v1_0 = this.Y();
        if (v1_0 != null) {
            com.LanSongSDK.box.LSOCamLayer v8 = this.d();
            if (v8 != null) {
                boolean v9 = v1_0.isLandscapeOrientation();
                int v10 = (v9 ^ 1);
                float v2_1 = ((float) this.g().U1());
                StringBuilder v3_2 = ((float) this.g().S1());
                if (v9) {
                    v1_0.setLandscapeOrientation(0);
                    v1_0.setRotation(0);
                    String v0_15 = this.S(v2_1, v3_2);
                    String v4_4 = ((Number) v0_15.component1()).floatValue();
                    String v0_18 = ((Number) v0_15.component2()).floatValue();
                    v1_0.setWidth(v4_4);
                    v1_0.setHeight(v0_18);
                    v1_0.setX(((v2_1 - v4_4) / 1073741824));
                    v1_0.setY(((v3_2 - v0_18) / 1073741824));
                    v1_0.setFullScreen(0);
                } else {
                    com.yunke.api.studio.model.VideoOrientationHelper.applyLandscapeOrientation$default(com.yunke.api.studio.model.VideoOrientationHelper.INSTANCE, v1_0, v2_1, v3_2, 0, 8, 0);
                }
                String v0_21 = (v1_0.getX() + (v1_0.getWidth() / ((float) 2)));
                float v2_7 = (v1_0.getY() + (v1_0.getHeight() / ((float) 2)));
                if (v9) {
                    v8.setScaledValue(v1_0.getWidth(), v1_0.getHeight());
                    v8.setPosition(v0_21, v2_7);
                    v8.setRotation(v1_0.getRotation());
                    v8.setMaskBitmapWithRecycle(android.graphics.BitmapFactory.decodeResource(this.g().getResources(), com.yunke.base.R$drawable.mask_green_layer), 1);
                } else {
                    this.P(v1_0, v8);
                }
                if (!v9) {
                    v8.cancelMaskBitmap();
                }
                this.i().requestRender();
                this.g().a2().R(v1_0);
                ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.g().getVb()).touchView.w(this.i(), v8);
                String v0_6 = v1_0.getRotation();
                float v2_0 = v1_0.getWidth();
                Object[] v1_1 = v1_0.getHeight();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("Orientation stretch toggled: isLandscape=");
                v3_1.append(v10);
                v3_1.append(", rotation=");
                v3_1.append(v0_6);
                v3_1.append(", size=(");
                v3_1.append(v2_0);
                v3_1.append("x");
                v3_1.append(v1_1);
                v3_1.append(")");
                Object[] v1_2 = new Object[0];
                timber.log.Timber.a.a(v3_1.toString(), v1_2);
                return v10;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
