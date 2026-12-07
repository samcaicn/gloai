package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final class DigitalPersonComponentEngine extends com.yunke.home.ui.liveStream.quicklive.studio.view.a {
    public com.yunke.home.model.response.DigitalStreamInfoData e;
    public boolean f;
    public androidx.media3.exoplayer.ExoPlayer g;
    public android.view.Surface h;
    public final android.os.Handler i;
    public int j;
    public volatile boolean k;
    public com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog l;
    public j4.l m;
    public com.lxj.xpopup.core.CenterPopupView n;
    public final com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$playListener$1 o;

    public DigitalPersonComponentEngine(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p2, com.lansosdk.box.LSOLayerRender p3, com.yunke.home.model.response.DigitalStreamInfoData p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fragment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "layerRender");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "streamInfoData");
        super(p2, p3);
        super.e = p4;
        super.f = p5;
        super.i = new android.os.Handler(android.os.Looper.getMainLooper());
        super.o = new com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$playListener$1(super);
        return;
    }

    public synthetic DigitalPersonComponentEngine(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, com.lansosdk.box.LSOLayerRender p2, com.yunke.home.model.response.DigitalStreamInfoData p3, boolean p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            int v4_1 = p3.getPull_url();
            if ((v4_1 != 0) && (v4_1.length() != 0)) {
                p4 = 0;
            } else {
                p4 = 1;
            }
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$playListener$1 A(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0)
    {
        return p0.o;
    }

    public static final synthetic void B(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0)
    {
        p0.W();
        return;
    }

    public static final synthetic void C(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0)
    {
        p0.X();
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0, boolean p1)
    {
        p0.Y(p1);
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0)
    {
        p0.a0();
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0)
    {
        p0.e0();
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0)
    {
        p0.f0();
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0, int p1)
    {
        p0.j = p1;
        return;
    }

    public static final synthetic void I(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0, com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p1)
    {
        p0.l = p1;
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0, android.view.Surface p1)
    {
        p0.h = p1;
        return;
    }

    public static final void L(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p1, java.util.concurrent.CountDownLatch p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$latch");
        p1.a0();
        p2.countDown();
        return;
    }

    public static final void N(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$videoInfoList");
        Object[] v0_5 = p3.V();
        if (v0_5 != null) {
            v0_5.getPauseVideoList().addAll(p4);
            p3.g().a2().R(v0_5);
            p3.O();
            StringBuilder v1_2 = p3.l;
            if (v1_2 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
                if (v1_2.B()) {
                    com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog v3_1 = p3.l;
                    if (v3_1 != null) {
                        v3_1.t0();
                    }
                }
            }
            String v4_1 = p4.size();
            Object[] v0_2 = v0_5.getId();
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("Added ");
            v1_5.append(v4_1);
            v1_5.append(" pause replacement videos for digital person: ");
            v1_5.append(v0_2);
            Object[] v0_4 = new Object[0];
            timber.log.Timber.a.a(v1_5.toString(), v0_4);
            return;
        } else {
            return;
        }
    }

    public static final void R(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p4, com.yunke.api.studio.model.BaseComponent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$comp");
        try {
            p4.S();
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

    private final void X()
    {
        com.yunke.api.studio.model.DigitalPersonComponent v0 = this.V();
        if (v0 != null) {
            this.g().a2().R(v0);
            return;
        } else {
            return;
        }
    }

    private final void Y(boolean p6)
    {
        Object[] v0_0 = this.V();
        if (v0_0 != null) {
            if (p6 == null) {
                com.LanSongSDK.box.LSOCamLayer v2_0 = (((float) this.g().U1()) * 1061997773);
                float v4_3 = (((float) this.g().S1()) * 1061997773);
                v0_0.setWidth(v2_0);
                v0_0.setHeight(v4_3);
                v0_0.setX(((((float) this.g().U1()) - v2_0) / ((float) 2)));
                v0_0.setY(((((float) this.g().S1()) - v4_3) / ((float) 2)));
            } else {
                v0_0.setWidth(((float) this.g().U1()));
                v0_0.setHeight(((float) this.g().S1()));
                v0_0.setX(0);
                v0_0.setY(0);
            }
            com.LanSongSDK.box.LSOCamLayer v2_9 = this.h();
            if (v2_9 != null) {
                v2_9.setScaledValue(v0_0.getWidth(), v0_0.getHeight());
            }
            com.LanSongSDK.box.LSOCamLayer v2_11 = this.h();
            if (v2_11 != null) {
                v2_11.setPosition((v0_0.getX() + (v0_0.getWidth() / ((float) 2))), (v0_0.getY() + (v0_0.getHeight() / ((float) 2))));
            }
            this.i().requestRender();
            Object[] v0_4 = new StringBuilder();
            v0_4.append("Full screen toggled: ");
            v0_4.append(p6);
            Object[] v0_6 = new Object[0];
            timber.log.Timber.a.a(v0_4.toString(), v0_6);
            return;
        } else {
            return;
        }
    }

    public static final void d0(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.media3.exoplayer.ExoPlayer v1_1 = p1.g;
        if (v1_1 != null) {
            v1_1.pause();
        }
        return;
    }

    public static final void g0(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        String v1_2 = p4.g;
        if (v1_2 != null) {
            v1_2.removeListener(p4.o);
        }
        if (v1_2 != null) {
            v1_2.stop();
        }
        if (v1_2 != null) {
            v1_2.clearVideoSurface();
        }
        if (v1_2 != null) {
            v1_2.release();
        }
        p4.g = 0;
        p4.h = 0;
        if (v1_2 == null) {
            Object[] v2_1 = new Object[0];
            timber.log.Timber.a.a("releasePlayer: exoPlayer was null, skip", v2_1);
            return;
        } else {
            String v1_1 = System.identityHashCode(v1_2);
            Object[] v2_3 = new StringBuilder();
            v2_3.append("ExoPlayer released: ");
            v2_3.append(v1_1);
            Object[] v2_4 = new Object[0];
            timber.log.Timber.a.a(v2_3.toString(), v2_4);
            return;
        }
    }

    public static final void i0(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.media3.exoplayer.ExoPlayer v1_1 = p1.g;
        if (v1_1 != null) {
            v1_1.play();
        }
        return;
    }

    public static final void o0(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.media3.exoplayer.ExoPlayer v1_1 = p1.g;
        if (v1_1 != null) {
            v1_1.setVolume((((float) p2) / 1120403456));
            return;
        } else {
            return;
        }
    }

    public static synthetic void p(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.i0(p0);
        return;
    }

    public static synthetic void q(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0, com.yunke.api.studio.model.BaseComponent p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.R(p0, p1);
        return;
    }

    public static synthetic void r(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.g0(p0);
        return;
    }

    public static synthetic void s(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.d0(p0);
        return;
    }

    public static synthetic void t(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0, int p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.o0(p0, p1);
        return;
    }

    public static synthetic void u(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0, java.util.List p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.N(p0, p1);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0, java.util.concurrent.CountDownLatch p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.L(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog w(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0)
    {
        return p0.l;
    }

    public static final synthetic androidx.media3.exoplayer.ExoPlayer x(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0)
    {
        return p0.g;
    }

    public static final synthetic android.os.Handler y(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0)
    {
        return p0.i;
    }

    public static final synthetic j4.l z(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p0)
    {
        return p0.m;
    }

    public void K(com.yunke.api.studio.model.BaseComponent p7, j4.l p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "component");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "onLayerCreated");
        if (!this.k) {
            if ((p7 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
                if (this.g == null) {
                    Object[] v0_1 = timber.log.Timber.a;
                    java.util.concurrent.TimeUnit v3_0 = new Object[0];
                    v0_1.a("ExoPlayer not initialized yet, initializing synchronously", v3_0);
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
                        boolean v2_4 = new java.util.concurrent.CountDownLatch(1);
                        this.i.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.f(this, v2_4));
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
                        this.a0();
                    }
                }
                this.i().addSurfaceLayer(this.g().U1(), this.g().S1(), new com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$a(this, p7, p8));
                return;
            } else {
                String v8_2 = new Object[0];
                timber.log.Timber.a.r("Component is not DigitalPersonComponent", v8_2);
                return;
            }
        } else {
            return;
        }
    }

    public final void M(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "videoInfoList");
        this.i.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.d(this, p3));
        return;
    }

    public final void O()
    {
        String v0_1;
        String v0_0 = this.c();
        if (!(v0_0 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.api.studio.model.DigitalPersonComponent) v0_0);
        }
        if (v0_1 != null) {
            timber.log.Timber$a v5_2 = this.g().b2().K();
            if (v5_2 != null) {
                timber.log.Timber$a v1_1;
                timber.log.Timber$a v1_0 = v5_2.getProductComponent1();
                if (v1_0 == null) {
                    v1_1 = 0;
                } else {
                    v1_1 = v1_0.getComponentId();
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1, v0_1.getId())) {
                    timber.log.Timber$a v1_5;
                    timber.log.Timber$a v1_4 = v5_2.getProductComponent2();
                    if (v1_4 == null) {
                        v1_5 = 0;
                    } else {
                        v1_5 = v1_4.getComponentId();
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_5, v0_1.getId())) {
                        timber.log.Timber$a v1_8;
                        timber.log.Timber$a v1_7 = v5_2.getProductComponent3();
                        if (v1_7 == null) {
                            v1_8 = 0;
                        } else {
                            v1_8 = v1_7.getComponentId();
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_8, v0_1.getId())) {
                            v5_2.setProductComponent3(0);
                            String v0_2 = v0_1.getId();
                            Object[] v2_2 = new StringBuilder();
                            v2_2.append("已清空 productComponent3 的配置，componentId: ");
                            v2_2.append(v0_2);
                            Object[] v2_3 = new Object[0];
                            timber.log.Timber.a.a(v2_2.toString(), v2_3);
                        }
                    } else {
                        v5_2.setProductComponent2(0);
                        String v0_4 = v0_1.getId();
                        Object[] v2_5 = new StringBuilder();
                        v2_5.append("已清空 productComponent2 的配置，componentId: ");
                        v2_5.append(v0_4);
                        Object[] v2_6 = new Object[0];
                        timber.log.Timber.a.a(v2_5.toString(), v2_6);
                    }
                } else {
                    v5_2.setProductComponent1(0);
                    String v0_6 = v0_1.getId();
                    Object[] v2_8 = new StringBuilder();
                    v2_8.append("已清空 productComponent1 的配置，componentId: ");
                    v2_8.append(v0_6);
                    Object[] v2_9 = new Object[0];
                    timber.log.Timber.a.a(v2_8.toString(), v2_9);
                }
                v5_2.clearDigitalGoodsBindings();
                timber.log.Timber$a v1_13 = new Object[0];
                timber.log.Timber.a.a("已清空 digitalGoodsBindings（数字人变更）", v1_13);
                return;
            }
        }
        return;
    }

    public com.yunke.api.studio.model.BaseComponent P()
    {
        com.yunke.api.studio.model.DigitalPersonComponent v0_2 = this.g().a2().r(com.yunke.api.studio.model.ComponentType.DIGITAL_PERSON);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2, "null cannot be cast to non-null type com.yunke.api.studio.model.DigitalPersonComponent");
        com.yunke.api.studio.model.DigitalPersonComponent v0_3 = ((com.yunke.api.studio.model.DigitalPersonComponent) v0_2);
        int v1_1 = this.e.getPull_url();
        if (v1_1 == 0) {
            v1_1 = "";
        }
        v0_3.setUrl(v1_1);
        v0_3.setRoomId(this.e.getRoom_id());
        v0_3.setRoomName(this.e.getSelectScriptTitle());
        v0_3.setScriptId(this.e.getScript_id());
        v0_3.setDigitalPersonType(this.e.getDigitalPersonType());
        v0_3.setHbxUseInteractionType(this.e.getHbxUseInteractionType());
        v0_3.setWidth(((float) this.g().U1()));
        v0_3.setHeight(((float) this.g().S1()));
        v0_3.setLoop(1);
        v0_3.setMuted(0);
        v0_3.setVolume(100);
        v0_3.setPlaybackSpeed(1065353216);
        v0_3.setAutoPlay(1);
        this.l(v0_3);
        return v0_3;
    }

    public final void Q()
    {
        com.yunke.api.studio.model.BaseComponent v0 = this.c();
        if (v0 != null) {
            this.i.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.i(this, v0));
            return;
        } else {
            return;
        }
    }

    public void S()
    {
        Object[] v0_0 = this.l;
        if (v0_0 != null) {
            v0_0.p();
        }
        this.l = 0;
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.a("Video edit dialog dismissed", v0_3);
        return;
    }

    public final int T()
    {
        return this.j;
    }

    public final com.yunke.home.model.response.DigitalStreamInfoData U()
    {
        return this.e;
    }

    public final com.yunke.api.studio.model.DigitalPersonComponent V()
    {
        int v1_1 = this.e();
        if (!(v1_1 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
            return 0;
        } else {
            return ((com.yunke.api.studio.model.DigitalPersonComponent) v1_1);
        }
    }

    public final void W()
    {
        this.p0();
        return;
    }

    public void Z()
    {
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a("DigitalPersonComponentEngine init ", v1_1);
        if (this.f) {
            this.e0();
        }
        return;
    }

    public final void a0()
    {
        if ((!this.k) && (this.g == null)) {
            try {
                timber.log.Timber$a v1_1 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.g().requireContext().getApplicationContext()).build();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "build(...)");
                this.g = v1_1;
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

    public final boolean b0()
    {
        return this.f;
    }

    public final void c0()
    {
        this.i.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.h(this));
        return;
    }

    public final void e0()
    {
        y1.a$a v0_0 = this.n;
        if ((v0_0 == null) || (v0_0.B() != 1)) {
            y1.a$a v0_1 = new com.yunke.home.ui.dialog.DelDialog(this.f(), "数字人失效", "数字人加载失败，请重新添加！");
            v0_1.S(new com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$b(this));
            this.n = v0_1;
            new y1.a$a(this.f()).p(Boolean.FALSE).h(0).o(0).k(0).d(this.n).J();
            return;
        } else {
            return;
        }
    }

    public final void f0()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.g v0_1 = new com.yunke.home.ui.liveStream.quicklive.studio.view.g(this);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            this.i.post(v0_1);
            return;
        } else {
            v0_1.run();
            return;
        }
    }

    public final void h0()
    {
        this.i.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.c(this));
        return;
    }

    public void j()
    {
        this.k = 1;
        this.f0();
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.a("DigitalPersonComponentEngine released", v0_2);
        return;
    }

    public final void j0()
    {
        timber.log.Timber$a v0_0 = this.V();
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

    public final void k0(boolean p8)
    {
        String v1_0 = this.d();
        if (v1_0 != null) {
            Object[] v0_6;
            Object[] v0_5 = this.c();
            if (!(v0_5 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
                v0_6 = 0;
            } else {
                v0_6 = ((com.yunke.api.studio.model.DigitalPersonComponent) v0_5);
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

    public final void l0(j4.l p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.m = p2;
        return;
    }

    public final void m0(boolean p3)
    {
        Object[] v0_5;
        Object[] v0_0 = this.c();
        if (!(v0_0 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
            v0_5 = 0;
        } else {
            v0_5 = ((com.yunke.api.studio.model.DigitalPersonComponent) v0_0);
        }
        if (v0_5 != null) {
            v0_5.setPauseVideoGreenMattingEnabled(p3);
            this.g().a2().R(v0_5);
            this.g().a2().H();
        }
        Object[] v0_2 = new StringBuilder();
        v0_2.append("Pause video green matting set to: ");
        v0_2.append(p3);
        Object[] v0_4 = new Object[0];
        timber.log.Timber.a.a(v0_2.toString(), v0_4);
        return;
    }

    public com.yunke.home.ui.liveStream.quicklive.studio.dialog.BaseComponentEditDialog n()
    {
        Object[] v2_0 = this.V();
        if (v2_0 != null) {
            if (this.l == null) {
                this.l = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog(this.f(), v2_0, this, new com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$showEditDialog$1(this), new com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$showEditDialog$2(this), new com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$showEditDialog$3(this));
                com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog v8_1 = new com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$showEditDialog$4;
                v8_1(this);
                this.l0(v8_1);
                com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog v8_2 = this.T();
                String v0_1 = this.l;
                if (v0_1 != null) {
                    v0_1.v0(v8_2);
                }
                com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog v8_3 = new y1.a$a;
                v8_3(this.f());
                v8_3.p(Boolean.FALSE).k(1).n(1).s(new com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$c(this)).d(this.l).J();
                Object[] v1_0 = new Object[0];
                timber.log.Timber.a.a("Video edit dialog shown", v1_0);
                return this.l;
            } else {
                Object[] v2_1 = new Object[0];
                timber.log.Timber.a.a("Edit dialog is already showing", v2_1);
                return this.l;
            }
        } else {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.r("DigitalPersonComponent is null, cannot show edit dialog", v1_2);
            return 0;
        }
    }

    public final void n0(int p3, boolean p4)
    {
        this.i.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.e(this, p3));
        if (p4) {
            this.g().a2().H();
        }
        return;
    }

    public void o(boolean p1)
    {
        super.o(p1);
        if (!p1) {
            this.c0();
            return;
        } else {
            this.h0();
            return;
        }
    }

    public final void p0()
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

    public final void q0()
    {
        this.g().r1();
        return;
    }

    public final void r0(com.yunke.home.model.response.DigitalStreamInfoData p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "streamInfoData");
        this.e = p3;
        String v0_1 = this.e();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type com.yunke.api.studio.model.DigitalPersonComponent");
        String v0_3 = ((com.yunke.api.studio.model.DigitalPersonComponent) v0_1);
        int v1_0 = p3.getPull_url();
        if (v1_0 == 0) {
            v1_0 = "";
        }
        androidx.media3.common.MediaItem v3_3;
        v0_3.setUrl(v1_0);
        v0_3.setRoomName(p3.getSelectScriptTitle());
        v0_3.setRoomId(p3.getRoom_id());
        v0_3.setScriptId(p3.getScript_id());
        v0_3.setDigitalPersonType(p3.getDigitalPersonType());
        v0_3.setHbxUseInteractionType(p3.getHbxUseInteractionType());
        androidx.media3.common.MediaItem v3_1 = p3.getPull_url();
        if ((v3_1 != null) && (v3_1.length() != 0)) {
            v3_3 = 0;
        } else {
            v3_3 = 1;
        }
        this.f = v3_3;
        this.O();
        androidx.media3.common.MediaItem v3_4 = this.n;
        if (v3_4 != null) {
            v3_4.p();
        }
        this.n = 0;
        androidx.media3.exoplayer.ExoPlayer v2_1 = this.g;
        if (v2_1 != null) {
            v2_1.clearMediaItems();
            v2_1.addMediaItem(new androidx.media3.common.MediaItem$Builder().setUri(v0_3.getUrl()).build());
            v2_1.prepare();
        }
        return;
    }
}
