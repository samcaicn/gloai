package com.yunke.home.ui.liveStream.quicklive.green;
public final class LiveGreenStep2 {
    public final com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment a;
    public final kotlin.c b;
    public androidx.media3.exoplayer.ExoPlayer c;
    public android.view.Surface d;
    public float e;
    public boolean f;
    public com.LanSongSDK.box.LSOCamLayer g;
    public boolean h;
    public final int i;
    public final com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$exoplayerListener$1 j;

    public LiveGreenStep2(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fragment");
        this.a = p2;
        this.b = kotlin.d.a(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$binding$2(this));
        this.f = 1;
        this.i = 37;
        this.j = new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$exoplayerListener$1();
        return;
    }

    public static synthetic void L(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0, com.LanSongSDK.box.LSOCamLayer p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        p0.K(p1, p2);
        return;
    }

    public static synthetic void a(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.y(p0, p1);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.z(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.t(p0);
        return;
    }

    public static final synthetic com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding d(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0)
    {
        return p0.q();
    }

    public static final synthetic com.LanSongSDK.box.LSOCamLayer e(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0)
    {
        return p0.g;
    }

    public static final synthetic androidx.media3.exoplayer.ExoPlayer f(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment g(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0)
    {
        return p0.a;
    }

    public static final synthetic int h(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0)
    {
        return p0.i;
    }

    public static final synthetic void i(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0)
    {
        p0.s();
        return;
    }

    public static final synthetic void j(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0)
    {
        p0.v();
        return;
    }

    public static final synthetic void k(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0, String p1, boolean p2)
    {
        p0.B(p1, p2);
        return;
    }

    public static final synthetic void l(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0, android.view.Surface p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void m(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0)
    {
        p0.F();
        return;
    }

    public static final synthetic void n(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0)
    {
        p0.M();
        return;
    }

    public static final void t(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        int v0_2 = p2.q().clLayerToolbar;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "clLayerToolbar");
        x.c.e(v0_2);
        p2.g = 0;
        return;
    }

    public static final void y(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.a.L(1);
        return;
    }

    public static final void z(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p8, android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$Companion v8_4 = p8.a.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "requireActivity(...)");
        androidx.fragment.app.FragmentTransaction v9_1 = v8_4.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "beginTransaction(...)");
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$Companion v8_1 = v8_4.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v8_1, v9_1), 0, com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.Companion.chooseFrontGroundVideo(), 0, 0, 13, 0);
        v9_1.commit();
        return;
    }

    public final void A(com.LanSongSDK.box.LSOCamLayer p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "layer");
        int v0_10 = ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.a.getVb()).llDragTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "llDragTips");
        x.c.e(v0_10);
        this.g = p3;
        if ((p3.getScaleWidth() != ((float) this.a.j0())) || (p3.getScaleHeight() != ((float) this.a.h0()))) {
            this.s();
            p3.setMaskBitmapWithRecycle(android.graphics.BitmapFactory.decodeResource(this.a.getResources(), com.yunke.base.R$drawable.mask_green_layer), 1);
            return;
        } else {
            this.E();
            p3.cancelMaskBitmap();
            return;
        }
    }

    public final void B(String p3, boolean p4)
    {
        timber.log.Timber$a v2_1 = this.c;
        if (v2_1 != null) {
            String v0_4 = new androidx.media3.common.MediaItem$Builder().setUri(p3).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "build(...)");
            v2_1.clearMediaItems();
            v2_1.addMediaItem(v0_4);
            v2_1.setRepeatMode(p4);
            v2_1.prepare();
            v2_1.play();
            Object[] v4_2 = new StringBuilder();
            v4_2.append("Playing video: ");
            v4_2.append(p3);
            Object[] v4_4 = new Object[0];
            timber.log.Timber.a.a(v4_2.toString(), v4_4);
        }
        return;
    }

    public final void C(float p1)
    {
        this.e = p1;
        return;
    }

    public final void D()
    {
        android.widget.TextView v1_1 = this.q().btnToggleMatting;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "btnToggleMatting");
        x.c.n(v1_1, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$setupToolbarClickListeners$1(this), 1, 0);
        android.widget.TextView v1_0 = this.q().btnExitFullScreen;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "btnExitFullScreen");
        x.c.n(v1_0, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$setupToolbarClickListeners$2(this), 1, 0);
        return;
    }

    public final void E()
    {
        if (!this.h) {
            this.h = 1;
            android.view.ViewPropertyAnimator v0_8 = this.q().clLayerToolbar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "clLayerToolbar");
            x.c.r(v0_8);
            android.view.ViewPropertyAnimator v0_3 = this.q().clLayerToolbar.animate();
            long v1_1 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
            v0_3.translationX((- ((float) com.android.lib.base.utils.j.b(v1_1, 80)))).setDuration(300).start();
            this.M();
            this.D();
            return;
        } else {
            return;
        }
    }

    public final void F()
    {
        if (this.f) {
            this.f = 0;
        }
        return;
    }

    public final void G()
    {
        int v0_0 = this.c;
        if (v0_0 != 0) {
            v0_0.removeListener(this.j);
        }
        int v0_1 = this.c;
        if (v0_1 != 0) {
            v0_1.release();
        }
        this.c = 0;
        return;
    }

    public final void H()
    {
        androidx.lifecycle.LiveData v0_2 = this.a.T().i0();
        androidx.lifecycle.LifecycleOwner v1_1 = this.a.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$b v3_1 = new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$b;
        v3_1(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$subscribe$1(this));
        v0_2.observe(v1_1, v3_1);
        return;
    }

    public final com.yunke.api.live.model.GreenMattingType I(com.LanSongSDK.box.LSOGreenMattingType p1)
    {
        kotlin.NoWhenBranchMatchedException v0_5 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$a.a[p1.ordinal()];
        if (v0_5 == 1) {
            return com.yunke.api.live.model.GreenMattingType.NONE;
        } else {
            if (v0_5 == 2) {
                return com.yunke.api.live.model.GreenMattingType.GREEN_MATTING;
            } else {
                if (v0_5 == 3) {
                    return com.yunke.api.live.model.GreenMattingType.BLUE_MATTING;
                } else {
                    if (v0_5 != 4) {
                        kotlin.NoWhenBranchMatchedException v0_3 = new kotlin.NoWhenBranchMatchedException;
                        v0_3();
                        throw v0_3;
                    } else {
                        return com.yunke.api.live.model.GreenMattingType.RED_MATTING;
                    }
                }
            }
        }
    }

    public final void J()
    {
        android.view.Surface v0_1 = this.q().getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getRoot(...)");
        x.c.r(v0_1);
        if (this.d == null) {
            this.o();
        }
        return;
    }

    public final void K(com.LanSongSDK.box.LSOCamLayer p8, boolean p9)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$updateLayer$1(p8, this, p9, 0), 3, 0);
        return;
    }

    public final void M()
    {
        String v0_0 = this.g;
        if (v0_0 != null) {
            String v0_3;
            if (v0_0.getGreenMattingType() == com.LanSongSDK.box.LSOGreenMattingType.NONE) {
                v0_3 = 0;
            } else {
                v0_3 = 1;
            }
            int v1_0;
            if (v0_3 == null) {
                v1_0 = com.yunke.lansong.R$drawable.icon_layer_matting_off;
            } else {
                v1_0 = com.yunke.lansong.R$drawable.icon_layer_matting_on;
            }
            String v0_1;
            this.q().btnToggleMatting.setCompoundDrawablesWithIntrinsicBounds(0, v1_0, 0, 0);
            android.widget.TextView v4_1 = this.q();
            if (v0_3 == null) {
                v0_1 = "抠绿关闭";
            } else {
                v0_1 = "抠绿开启";
            }
            v4_1.btnToggleMatting.setText(v0_1);
        }
        return;
    }

    public final void o()
    {
        com.lansosdk.box.LSOLayerRender v0_1 = this.a.i0();
        if (v0_1 != null) {
            v0_1.addSurfaceLayer(this.a.j0(), this.a.h0(), new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$addVideoLayer$1(this));
        }
        return;
    }

    public final com.yunke.api.live.model.MixWindowParam p()
    {
        if (this.a.g0() != null) {
            String v0_7 = this.a.g0();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
            Object[] v1_11 = v0_7.getScaleWidth();
            float v2_0 = v0_7.getScaleHeight();
            if (this.e == 1119092736) {
                v1_11 = v0_7.getScaleHeight();
                v2_0 = v0_7.getScaleWidth();
            }
            com.yunke.api.live.model.MixWindowParam v3_0;
            float v4_1 = v1_11;
            float v5 = v2_0;
            if (this.a.T().e0() != com.yunke.api.live.model.RatioType.RATIO_4_3) {
                float v7_7;
                Object[] v1_17 = v0_7.getPositionY();
                com.yunke.api.live.model.MixWindowParam v3_6 = this.a.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "requireContext(...)");
                Object[] v1_18 = (v1_17 + ((float) com.android.lib.base.utils.j.b(v3_6, 15)));
                com.yunke.api.live.model.MixWindowParam v3_12 = (((float) this.a.j0()) - v0_7.getPositionX());
                if (com.yunke.base.utils.o.a.c()) {
                    v7_7 = v3_12;
                } else {
                    Object[] v1_22 = (((float) this.a.j0()) / 1149698048);
                    v7_7 = ((((float) this.a.j0()) - v0_7.getPositionX()) / v1_22);
                    v1_18 = (v0_7.getPositionY() / v1_22);
                }
                float v11_0;
                float v8_14 = (v0_7.getRotation() - this.e);
                com.yunke.api.live.model.GreenMattingType v9_5 = v0_7.getGreenMattingType();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "getGreenMattingType(...)");
                com.yunke.api.live.model.GreenMattingType v9_6 = this.I(v9_5);
                if ((v0_7.getScaleWidth() < ((float) this.a.j0())) || (v0_7.getScaleHeight() < ((float) this.a.h0()))) {
                    v11_0 = 0;
                } else {
                    v11_0 = 1;
                }
                v3_0 = new com.yunke.api.live.model.MixWindowParam(v4_1, v5, v1_18, v7_7, v8_14, v9_6, 0, v11_0, 64, 0);
            } else {
                float v7_0;
                Object[] v1_4 = (((float) (this.a.j0() - this.a.h0())) + v0_7.getPositionY());
                float v2_5 = this.a.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "requireContext(...)");
                Object[] v1_5 = (v1_4 + ((float) com.android.lib.base.utils.j.b(v2_5, 15)));
                float v2_11 = (((float) this.a.j0()) - v0_7.getPositionX());
                if (com.yunke.base.utils.o.a.c()) {
                    v7_0 = v2_11;
                } else {
                    v7_0 = ((((float) this.a.j0()) - v0_7.getPositionX()) / (((float) this.a.j0()) / 1152647168));
                    v1_5 = ((v0_7.getPositionY() * (1149698048 / ((float) this.a.h0()))) + (1146224640 / ((float) 2)));
                }
                float v11_1;
                float v8_7 = (v0_7.getRotation() - this.e);
                com.yunke.api.live.model.GreenMattingType v9_1 = v0_7.getGreenMattingType();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "getGreenMattingType(...)");
                com.yunke.api.live.model.GreenMattingType v9_2 = this.I(v9_1);
                if ((v0_7.getScaleWidth() < ((float) this.a.j0())) || (v0_7.getScaleHeight() < ((float) this.a.h0()))) {
                    v11_1 = 0;
                } else {
                    v11_1 = 1;
                }
                v3_0 = new com.yunke.api.live.model.MixWindowParam(v4_1, v5, v1_5, v7_0, v8_7, v9_2, 0, v11_1, 64, 0);
            }
            String v0_4 = new StringBuilder();
            v0_4.append("buildMixWindowLayerItemInfo: ");
            v0_4.append(v3_0);
            Object[] v1_13 = new Object[0];
            timber.log.Timber.a.a(v0_4.toString(), v1_13);
            return v3_0;
        } else {
            return 0;
        }
    }

    public final com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding q()
    {
        return ((com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding) this.b.getValue());
    }

    public final float r()
    {
        return this.e;
    }

    public final void s()
    {
        if (this.h) {
            this.h = 0;
            this.q().clLayerToolbar.animate().translationX(0).setDuration(300).withEndAction(new com.yunke.home.ui.liveStream.quicklive.green.e(this)).start();
            return;
        } else {
            return;
        }
    }

    public final void u()
    {
        this.w();
        this.x();
        this.H();
        return;
    }

    public final void v()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$initDefaultVideo$1(this, 0), 3, 0);
        return;
    }

    public final void w()
    {
        androidx.media3.exoplayer.ExoPlayer v0_3 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.a.requireContext()).build();
        this.c = v0_3;
        if (v0_3 != null) {
            v0_3.setPlayWhenReady(1);
        }
        androidx.media3.exoplayer.ExoPlayer v0_1 = this.c;
        if (v0_1 != null) {
            v0_1.addListener(this.j);
        }
        return;
    }

    public final void x()
    {
        this.q().cmvRemoteGreenVideo.a(com.yunke.home.R$drawable.icon_choose_local_video, "添加前景视频/数字人");
        this.q().cmvLocalGreenVideo.a(com.yunke.home.R$drawable.icon_choose_local_material, "本地绿幕视频");
        this.q().cmvRemoteGreenVideo.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.green.f(this));
        this.q().cmvLocalGreenVideo.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.green.g(this));
        android.widget.TextView v1_4 = this.q().btnNext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "btnNext");
        x.c.n(v1_4, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$initViews$3(this), 1, 0);
        android.widget.TextView v1_6 = this.q().btnPre;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "btnPre");
        x.c.n(v1_6, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$initViews$4(this), 1, 0);
        this.o();
        return;
    }
}
