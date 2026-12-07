package com.yunke.live.business.director.studio.engine;
public final class DigitalPersonRenderEngine extends com.yunke.live.business.director.studio.engine.BaseRenderEngine {
    public static final com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine$Companion Companion;
    public final int f;
    public com.yunke.live.business.director.studio.player.StudioExoVideoPlayer g;
    public com.yunke.live.business.director.studio.player.StudioExoVideoPlayer h;
    public android.view.Surface i;
    public android.view.Surface j;
    public com.LanSongSDK.box.LSOCamLayer k;
    public boolean l;
    public boolean m;
    public boolean n;
    public j4.l o;
    public final android.os.Handler p;

    static DigitalPersonRenderEngine()
    {
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.Companion = new com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine$Companion(0);
        return;
    }

    public DigitalPersonRenderEngine(com.yunke.live.business.director.studio.d p2, com.yunke.api.live.model.RenderFormat p3, com.lansosdk.box.LSOLayerRender p4, com.yunke.api.studio.model.DigitalPersonComponent p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programHost");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "layerRender");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "component");
        super(p2, p3, p4, p5);
        super.f = p6;
        super.p = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static final synthetic void A(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0, com.LanSongSDK.box.LSOCamLayer p1, int p2, int p3)
    {
        p0.S(p1, p2, p3);
        return;
    }

    public static final synthetic boolean B(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        return p0.l;
    }

    public static final synthetic void C(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        p0.V();
        return;
    }

    public static final synthetic void D(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        p0.X();
        return;
    }

    public static final synthetic void E(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0, com.LanSongSDK.box.LSOCamLayer p1)
    {
        p0.k = p1;
        return;
    }

    public static final synthetic void F(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0, boolean p1)
    {
        p0.n = p1;
        return;
    }

    public static final synthetic void G(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0, android.view.Surface p1)
    {
        p0.j = p1;
        return;
    }

    public static final synthetic void H(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0, boolean p1)
    {
        p0.m = p1;
        return;
    }

    public static final synthetic void I(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0, android.view.Surface p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void J(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0, android.view.Surface p1)
    {
        p0.c0(p1);
        return;
    }

    private final com.yunke.api.studio.model.DigitalPersonComponent P()
    {
        com.yunke.api.studio.model.DigitalPersonComponent v1_1 = this.g();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type com.yunke.api.studio.model.DigitalPersonComponent");
        return ((com.yunke.api.studio.model.DigitalPersonComponent) v1_1);
    }

    public static final void U(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.m = 1;
        if (!p1.Q().isEmpty()) {
            p1.O();
        }
        p1.M();
        return;
    }

    private final void V()
    {
        this.p.post(new com.yunke.live.business.director.studio.engine.l(this));
        return;
    }

    public static final void W(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        timber.log.Timber$b v2_3 = p6.g;
        if (v2_3 != null) {
            v2_3.t();
        }
        p6.g = 0;
        p6.i = 0;
        timber.log.Timber$b v2_2 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
        StringBuilder v3_3 = p6.P().getId();
        String v4_2 = new StringBuilder();
        v4_2.append("数字人播放器已释放: ");
        v4_2.append(v3_3);
        String v4_3 = new Object[0];
        v2_2.a(v4_2.toString(), v4_3);
        return;
    }

    public static final void Z(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        p4.m = 0;
        if (p4.l) {
            p4.X();
            timber.log.Timber$b v1_6 = p4.k;
            if (v1_6 != null) {
                v1_6.setVisibility(8);
            }
            timber.log.Timber$b v1_0 = p4.h();
            if (v1_0 != null) {
                v1_0.setVisibility(0);
            }
            timber.log.Timber$b v1_1 = p4.g;
            if (v1_1 != null) {
                v1_1.n0();
            }
            p4.l = 0;
            timber.log.Timber$b v1_2 = p4.i();
            if (v1_2 != null) {
                v1_2.requestRender();
            }
            timber.log.Timber$b v1_4 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
            String v4_2 = p4.P().getId();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("数字人已恢复播放: ");
            v2_2.append(v4_2);
            Object[] v0_2 = new Object[0];
            v1_4.a(v2_2.toString(), v0_2);
            return;
        } else {
            return;
        }
    }

    public static final void b0(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.live.business.director.studio.player.StudioExoVideoPlayer v1_1 = p1.g;
        if (v1_1 != null) {
            v1_1.r0(p2);
        }
        return;
    }

    public static synthetic void p(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.W(p0);
        return;
    }

    public static synthetic void q(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.U(p0);
        return;
    }

    public static synthetic void r(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0, int p1)
    {
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.b0(p0, p1);
        return;
    }

    public static synthetic void s(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.Z(p0);
        return;
    }

    public static final synthetic void t(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0, com.LanSongSDK.box.LSOCamLayer p1)
    {
        p0.L(p1);
        return;
    }

    public static final synthetic void u(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        p0.M();
        return;
    }

    public static final synthetic com.yunke.api.studio.model.DigitalPersonComponent v(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        return p0.P();
    }

    public static final synthetic android.os.Handler w(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        return p0.p;
    }

    public static final synthetic java.util.List x(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        return p0.Q();
    }

    public static final synthetic com.yunke.live.business.director.studio.player.StudioExoVideoPlayer y(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        return p0.h;
    }

    public static final synthetic com.yunke.live.business.director.studio.player.StudioExoVideoPlayer z(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p0)
    {
        return p0.g;
    }

    public final void K()
    {
        timber.log.Timber$b v0_0 = this.g;
        Object[] v1_0 = this.h();
        if ((v0_0 != null) || (v1_0 != null)) {
            if (v0_0 != null) {
                v0_0.i0();
            }
            if (v1_0 != null) {
                v1_0.setVisibility(8);
            }
            this.l = 1;
            this.m = 0;
            timber.log.Timber$b v0_3 = this.i();
            if (v0_3 != null) {
                v0_3.requestRender();
            }
            timber.log.Timber$b v0_5 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
            String v4_2 = this.P().getId();
            Object[] v1_2 = new StringBuilder();
            v1_2.append("数字人已暂停并隐藏（无替换视频）: ");
            v1_2.append(v4_2);
            Object[] v1_3 = new Object[0];
            v0_5.a(v1_2.toString(), v1_3);
            return;
        } else {
            timber.log.Timber$b v0_7 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
            String v4_5 = this.P().getId();
            Object[] v1_5 = new StringBuilder();
            v1_5.append("数字人暂停请求等待图层就绪: ");
            v1_5.append(v4_5);
            Object[] v1_6 = new Object[0];
            v0_7.a(v1_5.toString(), v1_6);
            return;
        }
    }

    public final void L(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (!this.P().isPauseVideoGreenMattingEnabled()) {
            p2.setGreenMattingType(com.LanSongSDK.box.LSOGreenMattingType.NONE);
            return;
        } else {
            p2.setGreenMattingType(com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING);
            p2.setGreenMattingLevel(this.P().getGreenMattingLevel());
            p2.setMattingGreenMinThreshold(((float) this.P().getMattingGreenMinThreshold()));
            p2.setMattingGreenMaxThreshold(((float) this.P().getMattingGreenMaxThreshold()));
            return;
        }
    }

    public final void M()
    {
        if ((this.m) && (!this.l)) {
            if (!this.Q().isEmpty()) {
                timber.log.Timber$b v0_14 = this.j;
                if (v0_14 != null) {
                    this.d0(v0_14);
                    timber.log.Timber$b v0_1 = this.h;
                    if (v0_1 != null) {
                        v0_1.n0();
                    }
                    timber.log.Timber$b v0_2 = this.k;
                    if (v0_2 != null) {
                        String v3_0 = this.g;
                        if (v3_0 != null) {
                            v3_0.i0();
                        }
                        String v3_1 = this.h();
                        if (v3_1 != null) {
                            v3_1.setVisibility(8);
                        }
                        v0_2.setVisibility(0);
                        this.l = 1;
                        this.m = 0;
                        timber.log.Timber$b v0_5 = this.i();
                        if (v0_5 != null) {
                            v0_5.requestRender();
                        }
                        timber.log.Timber$b v0_7 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
                        String v5_2 = this.P().getId();
                        Object[] v1_2 = new StringBuilder();
                        v1_2.append("数字人已暂停并切换到替换视频: ");
                        v1_2.append(v5_2);
                        Object[] v1_3 = new Object[0];
                        v0_7.a(v1_2.toString(), v1_3);
                    } else {
                        timber.log.Timber$b v0_10 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
                        String v5_5 = this.P().getId();
                        Object[] v1_5 = new StringBuilder();
                        v1_5.append("数字人暂停替换视频已开始播放，等待图层创建回调: ");
                        v1_5.append(v5_5);
                        Object[] v1_6 = new Object[0];
                        v0_10.a(v1_5.toString(), v1_6);
                        return;
                    }
                } else {
                    this.O();
                    timber.log.Timber$b v0_13 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
                    String v5_8 = this.P().getId();
                    Object[] v1_8 = new StringBuilder();
                    v1_8.append("数字人暂停请求等待替换视频 Surface 就绪: ");
                    v1_8.append(v5_8);
                    Object[] v1_9 = new Object[0];
                    v0_13.a(v1_8.toString(), v1_9);
                    return;
                }
            } else {
                this.K();
                return;
            }
        }
        return;
    }

    public final boolean N()
    {
        if (this.P().getUrl().length() <= 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void O()
    {
        if ((this.k == null) && ((!this.n) && (!this.Q().isEmpty()))) {
            int v0_7 = this.o;
            if (v0_7 != 0) {
                this.n = 1;
                com.lansosdk.box.LSOLayerRender v1_1 = this.i();
                if (v1_1 != null) {
                    v1_1.addSurfaceLayer(1080, 1920, new com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine$b(this, v0_7));
                }
            } else {
                int v0_4 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
                int v3_3 = this.P().getId();
                com.lansosdk.box.LSOLayerRender v1_4 = new StringBuilder();
                v1_4.append("数字人暂停替换视频缺少图层创建回调: ");
                v1_4.append(v3_3);
                com.lansosdk.box.LSOLayerRender v1_6 = new Object[0];
                v0_4.r(v1_4.toString(), v1_6);
                return;
            }
        }
        return;
    }

    public final java.util.List Q()
    {
        java.util.ArrayList v0_1 = this.P().getPauseVideoList();
        if (v0_1 == null) {
            java.util.ArrayList v0_3 = new java.util.ArrayList();
            this.P().setPauseVideoList(v0_3);
            return v0_3;
        } else {
            return v0_1;
        }
    }

    public final int R()
    {
        com.yunke.live.business.director.studio.player.StudioExoVideoPlayer v0 = this.g;
        if (v0 == null) {
            return this.P().getSpeakerDelayMs();
        } else {
            return v0.W();
        }
    }

    public final void S(com.LanSongSDK.box.LSOCamLayer p9, int p10, int p11)
    {
        try {
            StringBuilder v2_2 = com.yunke.live.business.director.studio.a.a;
            String v3_5 = v2_2.c(this.l(), this.P());
            ((Number) v3_5.getFirst()).intValue();
            ((Number) v3_5.getSecond()).intValue();
        } catch (String v9_3) {
            timber.log.Timber$b v10_1 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
            String v8_2 = this.P().getId();
            Object[] v11_2 = new StringBuilder();
            v11_2.append("处理数字人视频旋转失败: ");
            v11_2.append(v8_2);
            Object[] v11_3 = new Object[0];
            v10_1.f(v9_3, v11_2.toString(), v11_3);
            return;
        }
        if (!v2_2.h(this.P())) {
            if (p10 >= p11) {
                String v4_5 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
                StringBuilder v5_1 = new StringBuilder();
                v5_1.append("横屏视频 - 宽度: ");
                v5_1.append(p10);
                v5_1.append(", 高度: ");
                v5_1.append(p11);
                Object[] v11_8 = new Object[0];
                v4_5.a(v5_1.toString(), v11_8);
                p9.setRotation(this.P().getRotation());
            } else {
                StringBuilder v5_3 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
                String v6_2 = new StringBuilder();
                v6_2.append("竖屏视频 - 宽度: ");
                v6_2.append(p10);
                v6_2.append(", 高度: ");
                v6_2.append(p11);
                v6_2.append(", 旋转: -90°");
                Object[] v11_9 = new Object[0];
                v5_3.a(v6_2.toString(), v11_9);
                p9.setRotation((this.P().getRotation() - 1119092736));
            }
        } else {
            p9.setRotation((this.P().getRotation() - 1119092736));
            StringBuilder v2_9 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
            String v4_7 = p9.getRotation();
            StringBuilder v5_5 = new StringBuilder();
            v5_5.append("横屏画布数字人 - ");
            v5_5.append(p10);
            v5_5.append("x");
            v5_5.append(p11);
            v5_5.append(", 旋转: ");
            v5_5.append(v4_7);
            v5_5.append("°");
            Object[] v11_10 = new Object[0];
            v2_9.a(v5_5.toString(), v11_10);
        }
        timber.log.Timber$b v10_15 = this.i();
        if (v10_15 != null) {
            v10_15.requestRender();
        }
        timber.log.Timber$b v10_3 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
        Object[] v11_5 = this.P().getId();
        String v9_1 = p9.getRotation();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("数字人视频旋转处理完成: ");
        v2_1.append(v11_5);
        v2_1.append(", 旋转角度: ");
        v2_1.append(v9_1);
        v2_1.append("°");
        Object[] v11_7 = new Object[0];
        v10_3.a(v2_1.toString(), v11_7);
        return;
    }

    public final boolean T()
    {
        if (this.N()) {
            this.p.post(new com.yunke.live.business.director.studio.engine.j(this));
            return 1;
        } else {
            return 0;
        }
    }

    public final void X()
    {
        timber.log.Timber$b v2_0 = this.h;
        if (v2_0 != null) {
            v2_0.t();
        }
        this.h = 0;
        timber.log.Timber$b v2_3 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
        StringBuilder v3_3 = this.P().getId();
        String v4_2 = new StringBuilder();
        v4_2.append("数字人暂停替换视频播放器已释放: ");
        v4_2.append(v3_3);
        String v4_3 = new Object[0];
        v2_3.a(v4_2.toString(), v4_3);
        return;
    }

    public final void Y()
    {
        this.p.post(new com.yunke.live.business.director.studio.engine.i(this));
        return;
    }

    public final void a0(int p3)
    {
        int v3_1 = kotlin.ranges.a.l(p3, 0, 1000);
        this.P().setSpeakerDelayMs(v3_1);
        this.p.post(new com.yunke.live.business.director.studio.engine.k(this, v3_1));
        return;
    }

    public final void c0(android.view.Surface p20)
    {
        String v1_0 = this;
        if (this.P().getUrl().length() != 0) {
            timber.log.Timber$b v0_13;
            String v4_12 = new com.yunke.api.live.model.VideoInfo(this.P().getId(), v1_0.P().getName(), 0, v1_0.P().getUrl(), 0, 1080, 1920, 4, 0);
            if (!this.P().isMuted()) {
                v0_13 = (((float) this.P().getVolume()) / 1120403456);
            } else {
                v0_13 = 0;
            }
            Object[] v5_10 = new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer(kotlin.collections.n.e(v4_12), v0_13, this.P().isLoop(), 0, p20, 0, 0, new com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine$setupDigitalPersonPlayer$1(this), this.f, j3.b.a.d(this.k().e().getTaskInfo().getLivePlatform()), kotlin.ranges.a.l(this.P().getSpeakerDelayMs(), 0, 1000), 96, 0);
            v5_10.q0(this.k());
            timber.log.Timber$b v0_21 = this.h();
            if (v0_21 != null) {
                v5_10.p(v0_21);
            }
            v5_10.s();
            if (((this.m) || (this.l)) && (this.Q().isEmpty())) {
                v5_10.i0();
            }
            this.g = v5_10;
            timber.log.Timber$b v0_0 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
            String v4_2 = this.P().getId();
            Object[] v5_1 = this.P().getUrl();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("数字人播放器设置成功: ");
            v6_1.append(v4_2);
            v6_1.append(", URL: ");
            v6_1.append(v5_1);
            Object[] v5_2 = new Object[0];
            v0_0.a(v6_1.toString(), v5_2);
            return;
        } else {
            timber.log.Timber$b v0_3 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
            String v4_6 = this.P().getId();
            Object[] v5_4 = new StringBuilder();
            v5_4.append("数字人组件 ");
            v5_4.append(v4_6);
            v5_4.append(" URL为空，跳过设置播放器");
            Object[] v5_5 = new Object[0];
            v0_3.r(v5_4.toString(), v5_5);
            return;
        }
    }

    public final void d0(android.view.Surface p19)
    {
        if ((!this.Q().isEmpty()) && (this.h == null)) {
            StringBuilder v4_1 = new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer(this.Q(), 0, 1, 0, p19, 0, 0, new com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine$setupPauseVideoPlayer$1(this), this.f, 0, 0, 1120, 0);
            timber.log.Timber$b v0_0 = this.k;
            if (v0_0 != null) {
                v4_1.p(v0_0);
            }
            v4_1.s();
            this.h = v4_1;
            timber.log.Timber$b v0_5 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
            StringBuilder v4_6 = this.P().getId();
            String v5_3 = this.Q().size();
            StringBuilder v6_2 = new StringBuilder();
            v6_2.append("数字人暂停替换视频播放器设置成功: ");
            v6_2.append(v4_6);
            v6_2.append(", 视频数量: ");
            v6_2.append(v5_3);
            String v5_4 = new Object[0];
            v0_5.a(v6_2.toString(), v5_4);
            return;
        }
        return;
    }

    public void e(j4.l p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "onLayerCreated");
        if (this.P().getUrl().length() != 0) {
            int v6_1;
            this.o = p10;
            String v0_4 = timber.log.Timber.a;
            Object[] v3_0 = v0_4.v("DigitalPersonComponentEngine");
            String v4_1 = this.P().getId();
            int v5_1 = this.P().getUrl();
            int v6_0 = this.i();
            if (v6_0 == 0) {
                v6_1 = 0;
            } else {
                v6_1 = Boolean.valueOf(v6_0.isRunning());
            }
            StringBuilder v7_1 = new StringBuilder();
            v7_1.append("添加数字人图层: ");
            v7_1.append(v4_1);
            v7_1.append(", URL: ");
            v7_1.append(v5_1);
            v7_1.append(", layerRender.isRunning: ");
            v7_1.append(v6_1);
            int v5_2 = new Object[0];
            v3_0.a(v7_1.toString(), v5_2);
            Object[] v3_1 = this.i();
            if (v3_1 != null) {
                v3_1.addSurfaceLayer(1080, 1920, new com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine$a(this, p10));
            }
            if (!this.Q().isEmpty()) {
                this.O();
            }
            timber.log.Timber$b v10_5 = v0_4.v("DigitalPersonComponentEngine");
            String v0_11 = this.P().getId();
            Object[] v3_4 = new StringBuilder();
            v3_4.append("addSurfaceLayer 调用完成: ");
            v3_4.append(v0_11);
            Object[] v3_5 = new Object[0];
            v10_5.a(v3_4.toString(), v3_5);
            return;
        } else {
            timber.log.Timber$b v10_7 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
            String v9_1 = this.P().getId();
            String v0_2 = new StringBuilder();
            v0_2.append("数字人组件 ");
            v0_2.append(v9_1);
            v0_2.append(" 没有URL，跳过");
            String v0_3 = new Object[0];
            v10_7.r(v0_2.toString(), v0_3);
            return;
        }
    }

    public java.util.List j()
    {
        return kotlin.collections.o.n(new com.LanSongSDK.box.LSOCamLayer[] {this.h(), this.k}));
    }

    public void m()
    {
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
        String v3_3 = this.P().getUrl();
        Object[] v1_4 = new StringBuilder();
        v1_4.append("DigitalPersonComponentEngine init, URL: ");
        v1_4.append(v3_3);
        Object[] v1_2 = new Object[0];
        v0_1.a(v1_4.toString(), v1_2);
        return;
    }

    public void n()
    {
        this.p.removeCallbacksAndMessages(0);
        this.X();
        this.V();
        this.k = 0;
        this.j = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.o(0);
        timber.log.Timber$b v1_2 = timber.log.Timber.a.v("DigitalPersonComponentEngine");
        String v4_2 = this.P().getId();
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append("DigitalPersonComponentEngine 已释放: ");
        v2_2.append(v4_2);
        Object[] v0_1 = new Object[0];
        v1_2.a(v2_2.toString(), v0_1);
        return;
    }
}
