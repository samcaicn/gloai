package com.yunke.home.ui.liveStream.quicklive.digital;
public final class LiveDigitalFragment extends com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment implements android.view.View$OnClickListener {
    public com.lansosdk.box.LSOLayerRender d;
    public com.LanSongSDK.box.LSOCamLayer e;
    public com.LanSongSDK.box.LSOCamLayer f;
    public android.graphics.SurfaceTexture g;
    public kotlinx.coroutines.u1 h;
    public com.lansosdk.box.LSOOutSideCamera i;
    public androidx.media3.exoplayer.ExoPlayer j;
    public String k;
    public final java.util.List l;
    public final java.util.concurrent.atomic.AtomicBoolean m;
    public boolean n;
    public com.yunke.api.live.model.LiveType o;
    public com.lxj.xpopup.core.BasePopupView p;
    public com.LanSongSDK.box.LSOGreenMattingType q;
    public com.LanSongSDK.box.LSOCamLayer r;
    public boolean s;
    public int t;
    public int u;
    public final com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$exoplayerListener$1 v;
    public com.luck.picture.lib.entity.LocalMedia w;
    public String x;

    public LiveDigitalFragment()
    {
        this.l = new java.util.ArrayList();
        this.m = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.n = 1;
        this.o = com.yunke.api.live.model.LiveType.LIVE_MIX;
        this.q = com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING;
        this.t = 1080;
        this.u = 1920;
        this.v = new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$exoplayerListener$1();
        return;
    }

    public static final synthetic void A0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        p0.i1();
        return;
    }

    public static final synthetic void B0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        p0.l1();
        return;
    }

    public static final synthetic boolean C0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        return p0.n;
    }

    public static final synthetic void D0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0, String p1, boolean p2)
    {
        p0.p1(p1, p2);
        return;
    }

    public static final synthetic void E0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0, String p1)
    {
        p0.x = p1;
        return;
    }

    public static final synthetic void F0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0, com.LanSongSDK.box.LSOCamLayer p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void G0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0, boolean p1)
    {
        p0.n = p1;
        return;
    }

    public static final synthetic void H0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0, android.graphics.SurfaceTexture p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void I0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0, com.LanSongSDK.box.LSOCamLayer p1)
    {
        p0.r = p1;
        return;
    }

    public static final synthetic void J0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0, androidx.media3.exoplayer.ExoPlayer p1)
    {
        p0.j = p1;
        return;
    }

    public static final synthetic void K0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0, com.LanSongSDK.box.LSOGreenMattingType p1)
    {
        p0.q = p1;
        return;
    }

    public static final synthetic void L0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0, com.lansosdk.box.LSOLayerRender p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void M0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0, com.LanSongSDK.box.LSOCamLayer p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void N0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        p0.u1();
        return;
    }

    public static final synthetic void O0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        p0.v1();
        return;
    }

    public static final synthetic void P0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        p0.w1();
        return;
    }

    public static final synthetic void Q0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        p0.y1();
        return;
    }

    public static final synthetic void R0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        p0.z1();
        return;
    }

    private final void T0()
    {
        com.android.lib.base.utils.l v0_4;
        String v1_3 = 0;
        if (!((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnCoverSwitch.isChecked()) {
            v0_4 = 0;
        } else {
            com.android.lib.base.utils.l v0_3 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).etLiveTitle.getText();
            if (v0_3 == null) {
            } else {
                v0_4 = v0_3.toString();
            }
        }
        if (((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnCoverSwitch.isChecked()) {
            if (android.text.TextUtils.isEmpty(this.x)) {
                v1_3 = String.valueOf(this.a1());
            } else {
                v1_3 = this.x;
            }
        }
        com.yunke.api.live.model.MixWindowParam v2_4 = this.X0();
        if (v2_4 != null) {
            this.P(v0_4, v1_3, v2_4);
            return;
        } else {
            android.content.Context v3_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v3_1, "图层创建失败，请重试");
            return;
        }
    }

    private final void W0()
    {
        j1.f.c(this).e(k1.d.c()).h(1).l(1).c(0).a(0).g(l2.a.g()).forResult(new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$b(this));
        return;
    }

    private final boolean Z0()
    {
        if ((this.R() == com.yunke.api.live.model.LivePlatform.DY) || ((this.R() == com.yunke.api.live.model.LivePlatform.XHS) || ((this.R() == com.yunke.api.live.model.LivePlatform.TB) || (this.R() == com.yunke.api.live.model.LivePlatform.MT)))) {
            com.lxj.xpopup.core.BasePopupView v0_6 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).etLiveTitle.getText();
            if ((v0_6 == null) || (v0_6.length() == 0)) {
                com.lxj.xpopup.core.BasePopupView v0_20 = new Object[0];
                com.blankj.utilcode.util.ToastUtils.s(this.getString(com.yunke.home.R$string.hint_text_live_name), v0_20);
                return 0;
            }
        }
        com.lxj.xpopup.core.BasePopupView v0_11 = ((Integer) this.T().j0().getValue());
        if (v0_11 == null) {
            v0_11 = Integer.valueOf(0);
        }
        if (v0_11.intValue() > 0) {
            return 1;
        } else {
            com.lxj.xpopup.core.BasePopupView v0_15 = new y1.a$a(this.requireContext()).n(1);
            android.content.Context v3_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
            this.p = v0_15.d(new com.yunke.home.ui.dialog.LiveBroadcastDialog(v3_1, "还未选择直播视频\n请选择后开启直播", new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$c(this))).J();
            return 0;
        }
    }

    private final void a0()
    {
        this.T().j0().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$g(new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$subscribe$1(this)));
        this.T().g0().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$g(new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$subscribe$2(this)));
        this.T().N().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$g(new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$subscribe$3(this)));
        this.T().h().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$g(new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$subscribe$4(this)));
        this.T().h0().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$g(new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$subscribe$5(this)));
        this.T().q0().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$g(new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$subscribe$6(this)));
        androidx.lifecycle.LiveData v0_13 = this.T().V();
        androidx.lifecycle.LifecycleOwner v1_6 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$g v4_1 = new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$g;
        v4_1(new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$subscribe$7(this));
        v0_13.observe(v1_6, v4_1);
        return;
    }

    private final int a1()
    {
        if (this.R() != com.yunke.api.live.model.LivePlatform.DY) {
            return com.yunke.home.R$drawable.icon_mr_bg;
        } else {
            return com.yunke.home.R$drawable.icon_mr_tk_bg;
        }
    }

    public static synthetic void b0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.h1(p0, p1, p2);
        return;
    }

    private final void c()
    {
        kotlinx.coroutines.u1 v0_0 = this.h;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        if (this.d != null) {
            this.h = kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$autoRefresh$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public static synthetic void c0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.n1(p0, p1);
        return;
    }

    public static synthetic void d0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.o1(p0, p1);
        return;
    }

    public static synthetic void e0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.e1(p0);
        return;
    }

    public static final void e1(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        int v0_3 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) p2.getVb()).clLayerToolbar;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "clLayerToolbar");
        x.c.e(v0_3);
        p2.r = 0;
        return;
    }

    public static synthetic void f0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.m1(p0);
        return;
    }

    public static final synthetic void g0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        p0.S0();
        return;
    }

    private final void g1()
    {
        if ((this.R() != com.yunke.api.live.model.LivePlatform.XHS) && (this.R() != com.yunke.api.live.model.LivePlatform.WX_VIDEO)) {
            ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnCoverSwitch.setChecked(0);
            ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnCoverSwitch.setEnabled(1);
        } else {
            ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnCoverSwitch.setChecked(1);
            ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnCoverSwitch.setEnabled(0);
        }
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnCoverSwitch.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.quicklive.digital.d(this));
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).etLiveTitle.setEnabled(((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).tvLiveTitle.setEnabled(((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).slCoverBase.setEnabled(((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).ivCover.setEnabled(((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).tvUpdateCoverAndTitle.setEnabled(((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).tvUpdateCover.setEnabled(((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnCoverSwitch.isChecked());
        return;
    }

    public static final synthetic void h0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        p0.T0();
        return;
    }

    public static final void h1(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "buttonView");
        p2.performHapticFeedback(1);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) p1.getVb()).etLiveTitle.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) p1.getVb()).tvLiveTitle.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) p1.getVb()).slCoverBase.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) p1.getVb()).ivCover.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) p1.getVb()).tvUpdateCoverAndTitle.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) p1.getVb()).tvUpdateCover.setEnabled(p3);
        return;
    }

    public static final synthetic void i0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        p0.U0();
        return;
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnBack.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.digital.a(this));
        androidx.appcompat.widget.AppCompatImageView v1_0 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).tvDesc;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "tvDesc");
        x.c.n(v1_0, 0, new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$initView$2(this), 1, 0);
        this.g1();
        androidx.appcompat.widget.AppCompatImageView v0_31 = a3.a.a;
        androidx.appcompat.widget.AppCompatImageView v1_20 = this.R();
        android.text.InputFilter$LengthFilter v2_8 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).tvStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8, "tvStart");
        com.yunke.api.live.model.LivePlatform v3_5 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnStartLive;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "btnStartLive");
        String v5_3 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnTimerStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "btnTimerStart");
        v0_31.e(v1_20, v2_8, v3_5, v5_3);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvRemote.a(com.yunke.home.R$drawable.icon_choose_room, "选择数字人");
        androidx.appcompat.widget.AppCompatImageView v1_28 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvSmartReply;
        com.yunke.api.live.model.LivePlatform v3_8 = this.getString(com.yunke.home.R$string.home_add_replay);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "getString(...)");
        v1_28.a(com.yunke.home.R$drawable.selector_choose_add_reply, v3_8);
        androidx.appcompat.widget.AppCompatImageView v1_31 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvAddPaster;
        com.yunke.api.live.model.LivePlatform v3_10 = this.getString(com.yunke.home.R$string.home_add_paster);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_10, "getString(...)");
        v1_31.a(com.yunke.home.R$drawable.icon_choose_add_paster, v3_10);
        androidx.appcompat.widget.AppCompatImageView v1_34 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvDuration;
        com.yunke.api.live.model.LivePlatform v3_12 = this.getString(com.yunke.home.R$string.home_live_time_setting);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_12, "getString(...)");
        v1_34.a(com.yunke.home.R$drawable.icon_choose_duration_setting, v3_12);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvAddBGMusic.a(com.yunke.home.R$drawable.icon_choose_bgmusic, "背景音乐");
        if (!this.U()) {
            androidx.appcompat.widget.AppCompatImageView v1_41 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvAddShopCar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "cmvAddShopCar");
            x.c.e(v1_41);
        } else {
            androidx.appcompat.widget.AppCompatImageView v1_1 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvAddShopCar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "cmvAddShopCar");
            x.c.r(v1_1);
            ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvAddShopCar.a(com.yunke.home.R$drawable.icon_ks_shop_car, "直播弹窗");
        }
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).tvLiveTitle.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.digital.b(this));
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).etLiveTitle.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(v0_31.d(this.R()))})));
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).tvLiveActionTips.setText(this.getString(com.yunke.home.R$string.home_camera_tips_title));
        androidx.appcompat.widget.AppCompatImageView v0_10 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).tvLiveActionTipsContent;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "tvLiveActionTipsContent");
        x.c.e(v0_10);
        androidx.appcompat.widget.AppCompatImageView v0_13 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).llLiveCameraTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "llLiveCameraTips");
        x.c.e(v0_13);
        com.bumptech.glide.Glide.with(this.requireContext()).load(Integer.valueOf(com.yunke.home.R$drawable.icon_mr_bg)).into(((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).ivCover);
        androidx.appcompat.widget.AppCompatButton v7_0 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnStartLive;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "btnStartLive");
        x.c.n(v7_0, 0, new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$initView$4(this), 1, 0);
        androidx.appcompat.widget.AppCompatButton v7_1 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnTimerStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "btnTimerStart");
        x.c.n(v7_1, 0, new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$initView$5(this), 1, 0);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvRemote.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvDuration.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvAddPaster.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvSmartReply.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvAddBGMusic.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvAddShopCar.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).ivCover.setOnClickListener(this);
        return;
    }

    public static final synthetic void j0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0, com.LanSongSDK.box.LSOCamLayer p1, com.LanSongSDK.box.LSOGreenMattingType p2)
    {
        p0.V0(p1, p2);
        return;
    }

    public static final synthetic void k0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        p0.c();
        return;
    }

    public static final synthetic com.yunke.api.live.model.MixWindowParam l0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        return p0.X0();
    }

    public static final synthetic void m0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        p0.Y0();
        return;
    }

    public static final void m1(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p2.d != null) {
            com.yunke.home.view.YKLayerTouchView v0_7 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) p2.getVb()).touchView;
            int v1_4 = p2.d;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
            v0_7.setTouchPlayer(v1_4);
        }
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) p2.getVb()).touchView.m(((com.yunke.home.databinding.FragmentLiveDigitalBinding) p2.getVb()).displayView.getViewWidth(), ((com.yunke.home.databinding.FragmentLiveDigitalBinding) p2.getVb()).displayView.getViewHeight());
        return;
    }

    public static final synthetic boolean n0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        return p0.Z0();
    }

    public static final void n1(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.android.lib.base.fragment.tools.b.c(p2, 0, 1, 0);
        return;
    }

    public static final synthetic String o0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        return p0.x;
    }

    public static final void o1(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.appcompat.widget.AppCompatEditText v2_12 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) p1.getVb()).tvLiveTitle;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_12, "tvLiveTitle");
        x.c.e(v2_12);
        androidx.appcompat.widget.AppCompatEditText v2_3 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) p1.getVb()).etLiveTitle;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "etLiveTitle");
        x.c.r(v2_3);
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) p1.getVb()).etLiveTitle.requestFocus();
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) p1.getVb()).etLiveTitle.setSelection(((com.yunke.home.databinding.FragmentLiveDigitalBinding) p1.getVb()).etLiveTitle.length());
        return;
    }

    public static final synthetic int p0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        return p0.a1();
    }

    public static final synthetic com.LanSongSDK.box.LSOCamLayer q0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        return p0.e;
    }

    private final void q1()
    {
        if (!this.m.get()) {
            this.k1();
        }
        return;
    }

    public static final synthetic com.LanSongSDK.box.LSOCamLayer r0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        return p0.r;
    }

    public static final synthetic androidx.media3.exoplayer.ExoPlayer s0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        return p0.j;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$exoplayerListener$1 t0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        return p0.v;
    }

    public static final synthetic com.LanSongSDK.box.LSOGreenMattingType u0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        return p0.q;
    }

    public static final synthetic com.lansosdk.box.LSOLayerRender v0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        return p0.d;
    }

    private final void v1()
    {
        if (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isLiving()) {
            this.w1();
            return;
        } else {
            y1.a$a v0_4 = new y1.a$a(this.requireContext()).n(1).j(Boolean.TRUE);
            android.content.Context v2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
            v0_4.d(new com.yunke.home.ui.dialog.CommonDialog(v2, "提醒", "当前有任务正在执行\n是否终止重新开播", 0, "仅终止", "终止并重新开播", com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$startLiveImmediate$1.INSTANCE, new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$startLiveImmediate$2(this), 0, 264, 0)).J();
            return;
        }
    }

    public static final synthetic com.lansosdk.box.LSOOutSideCamera w0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        return p0.i;
    }

    private final void w1()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$startLiveImmediateReally$1(this, 0), 3, 0);
        return;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView x0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        return p0.p;
    }

    public static final synthetic com.LanSongSDK.box.LSOCamLayer y0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        return p0.f;
    }

    private final void y1()
    {
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).touchView.g();
        this.l.clear();
        if (!this.n) {
            com.lansosdk.box.LSOLayerDisplayView v0_21 = this.f;
            if (v0_21 != null) {
                this.l.add(v0_21);
            }
            com.lansosdk.box.LSOLayerDisplayView v0_1 = this.e;
            if (v0_1 != null) {
                this.l.add(v0_1);
            }
        } else {
            com.lansosdk.box.LSOLayerDisplayView v0_2 = this.e;
            if (v0_2 != null) {
                this.l.add(v0_2);
            }
            com.lansosdk.box.LSOLayerDisplayView v0_4 = this.f;
            if (v0_4 != null) {
                this.l.add(v0_4);
            }
        }
        com.lansosdk.box.LSOLayerDisplayView v0_5 = this.d;
        if (v0_5 != null) {
            v0_5.setOnPlayerOutLayers(this.l);
        }
        if (!this.m.compareAndSet(0, 1)) {
            com.lansosdk.box.LSOLayerDisplayView v0_9 = this.d;
            if (v0_9 != null) {
                v0_9.updateLayerDisplayView(((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).displayView.surfaceTexture(), this.l);
            }
        } else {
            com.lansosdk.box.LSOLayerRender v3 = this.d;
            if (v3 != null) {
                v3.addLayerDisplayView(((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).displayView.surfaceTexture(), ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).displayView.getViewWidth(), ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).displayView.getViewHeight(), this.l, new com.LanSongSDK.box.LSODisplayViewOption(3, 1));
                return;
            }
        }
        return;
    }

    public static final synthetic void z0(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p0)
    {
        p0.d1();
        return;
    }

    public com.yunke.api.live.model.LiveType S()
    {
        return this.o;
    }

    public final void S0()
    {
        int v1_3 = new Object[0];
        timber.log.Timber.a.a("addCameraLayer", v1_3);
        com.lansosdk.box.LSOLayerRender v0_1 = this.d;
        if (v0_1 != null) {
            v0_1.addSurfaceLayer(((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).displayView.getViewWidth(), ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).displayView.getViewHeight(), new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$addCameraLayer$1(this));
        }
        return;
    }

    public final void U0()
    {
        com.lansosdk.box.LSOLayerRender v0 = this.d;
        if (v0 != null) {
            v0.addSurfaceLayer(((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).displayView.getViewWidth(), ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).displayView.getViewHeight(), new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$addVideoLayer$1(this));
        }
        return;
    }

    public final void V0(com.LanSongSDK.box.LSOCamLayer p1, com.LanSongSDK.box.LSOGreenMattingType p2)
    {
        if (p1 != null) {
            p1.setGreenMattingType(p2);
            p1.setGreenMattingLevel(this.T().S());
            p1.setMattingGreenMinThreshold(((float) this.T().R()));
            p1.setMattingGreenMaxThreshold(((float) this.T().Q()));
            return;
        } else {
            return;
        }
    }

    public void W(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "streamUrl");
        return;
    }

    public void X(com.yunke.api.live.model.LiveInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveInfo");
        this.r1();
        String v0_7 = this.j;
        if (v0_7 != null) {
            v0_7.removeListener(this.v);
        }
        String v0_8 = this.j;
        if (v0_8 != null) {
            v0_8.stop();
        }
        String v0_1 = this.j;
        if (v0_1 != null) {
            v0_1.release();
        }
        this.j = 0;
        com.yunke.home.ui.liveStream.checker.LiveCheckerFragment v3_1 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.Companion.build(p3);
        v3_1.N(new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$f(v3_1));
        v3_1.show(this.getChildFragmentManager(), "LiveCheckerFragment");
        return;
    }

    public final com.yunke.api.live.model.MixWindowParam X0()
    {
        Object[] v1_0;
        String v0_0 = this.n;
        if (v0_0 == null) {
            v1_0 = this.e;
        } else {
            v1_0 = this.f;
        }
        String v0_1;
        if (v0_0 == null) {
            v0_1 = this.f;
        } else {
            v0_1 = this.e;
        }
        com.LanSongSDK.box.LSOGreenMattingType v2 = 0;
        if (v1_0 != null) {
            float v8;
            float v9;
            float v3_0 = v1_0.getPositionY();
            int v4_2 = (((float) this.t) - v1_0.getPositionX());
            if (com.yunke.base.utils.o.a.c()) {
                v8 = v3_0;
                v9 = v4_2;
            } else {
                float v3_3 = (((float) this.t) / 1149698048);
                v9 = ((((float) this.t) - v1_0.getPositionX()) / v3_3);
                v8 = (v1_0.getPositionY() / v3_3);
            }
            int v13;
            float v6_1 = v1_0.getScaleWidth();
            float v7 = v1_0.getScaleHeight();
            float v10 = v1_0.getRotation();
            boolean v12 = this.n;
            float v3_5 = v1_0.getGreenMattingType();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "getGreenMattingType(...)");
            com.yunke.api.live.model.GreenMattingType v11 = this.x1(v3_5);
            if ((v1_0.getScaleWidth() < ((float) this.t)) || (v1_0.getScaleHeight() < ((float) this.u))) {
                v13 = 0;
            } else {
                v13 = 1;
            }
            com.yunke.api.live.model.MixWindowParam v5_7 = new com.yunke.api.live.model.MixWindowParam(v6_1, v7, v8, v9, v10, v11, v12, v13);
            if (v0_1 != null) {
                v2 = v0_1.getGreenMattingType();
            }
            if (v2 != com.LanSongSDK.box.LSOGreenMattingType.NONE) {
                this.T().F0(1);
            }
            String v0_4 = new StringBuilder();
            v0_4.append("mixWindow:");
            v0_4.append(v5_7);
            Object[] v1_4 = new Object[0];
            timber.log.Timber.a.a(v0_4.toString(), v1_4);
            return v5_7;
        } else {
            return 0;
        }
    }

    public final void Y0()
    {
        if (this.f != null) {
            kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$changeCameraLayerIndex$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final int b1()
    {
        return this.u;
    }

    public final int c1()
    {
        return this.t;
    }

    public final void d1()
    {
        if (this.s) {
            this.s = 0;
            ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).clLayerToolbar.animate().translationX(0).setDuration(300).withEndAction(new com.yunke.home.ui.liveStream.quicklive.digital.c(this)).start();
            return;
        } else {
            return;
        }
    }

    public final void f1()
    {
        com.lansosdk.box.LSOOutSideCamera v0_1 = new com.lansosdk.box.LSOOutSideCamera(this.requireActivity(), 1080, 1920);
        v0_1.initCamera();
        this.i = v0_1;
        return;
    }

    public final void i1()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$initDefaultVideo$1(this, 0), 3, 0);
        return;
    }

    public final void j1()
    {
        androidx.media3.exoplayer.ExoPlayer v0_3 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.requireContext()).build();
        this.j = v0_3;
        if (v0_3 != null) {
            v0_3.setPlayWhenReady(1);
        }
        androidx.media3.exoplayer.ExoPlayer v0_1 = this.j;
        if (v0_1 != null) {
            v0_1.addListener(this.v);
        }
        return;
    }

    public final void k1()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$initRender$1(this, 0), 3, 0);
        return;
    }

    public final void l1()
    {
        if (this.d != null) {
            com.yunke.home.view.YKLayerTouchView v0_15 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).touchView;
            com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$d v1_5 = this.d;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5);
            v0_15.setTouchPlayer(v1_5);
            ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).touchView.setShowSwitchButton(1);
            ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).touchView.setMattingOn(1);
        }
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).displayView.onCreate(new com.yunke.home.ui.liveStream.quicklive.digital.e(this));
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).touchView.setOnLayerTouchListener(new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$d(this));
        return;
    }

    public void onClick(android.view.View p11)
    {
        Boolean v11_11;
        if (p11 == null) {
            v11_11 = 0;
        } else {
            v11_11 = Integer.valueOf(p11.getId());
        }
        android.content.Context v1_2 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).ivCover.getId();
        if ((v11_11 == null) || (v11_11.intValue() != v1_2)) {
            android.content.Context v1_6 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvRemote.getId();
            if ((v11_11 == null) || (v11_11.intValue() != v1_6)) {
                com.yunke.home.ui.liveStream.QuickLiveViewModel v0_7 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvAddBGMusic.getId();
                if ((v11_11 == null) || (v11_11.intValue() != v0_7)) {
                    com.yunke.home.ui.liveStream.QuickLiveViewModel v0_11 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvAddShopCar.getId();
                    if ((v11_11 == null) || (v11_11.intValue() != v0_11)) {
                        com.yunke.home.ui.liveStream.QuickLiveViewModel v0_15 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvAddPaster.getId();
                        if ((v11_11 == null) || (v11_11.intValue() != v0_15)) {
                            com.yunke.home.ui.liveStream.QuickLiveViewModel v0_19 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvSmartReply.getId();
                            if ((v11_11 == null) || (v11_11.intValue() != v0_19)) {
                                com.yunke.home.ui.liveStream.QuickLiveViewModel v0_23 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvDuration.getId();
                                if ((v11_11 != null) && (v11_11.intValue() == v0_23)) {
                                    int v7 = this.T().M();
                                    int v5 = this.T().p0();
                                    int v6 = this.T().o0();
                                    Boolean v11_4 = this.T().n0();
                                    if (v5 != 0) {
                                        android.content.Context v1_1 = this.requireContext();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
                                        com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog v3_1 = new com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog(v1_1);
                                        v3_1.a0(this.T().O(), v5, v6, v7, Integer.valueOf(v11_4), 0);
                                        v3_1.c0(new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$e(this));
                                        Boolean v11_9 = Boolean.FALSE;
                                        com.lxj.xpopup.core.BasePopupView v10_6 = new y1.a$a(this.requireContext()).m(1).j(v11_9).n(1).l(v11_9).d(v3_1);
                                        if (v10_6 != null) {
                                            v10_6.J();
                                        }
                                    } else {
                                        com.lxj.xpopup.core.BasePopupView v10_7 = this.requireContext();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_7, "requireContext(...)");
                                        com.android.lib.base.utils.l.a.d(v10_7, "请先选择直播素材");
                                        return;
                                    }
                                }
                                return;
                            } else {
                                this.I();
                                return;
                            }
                        } else {
                            this.K();
                            return;
                        }
                    } else {
                        this.Z(this.T().m0());
                        return;
                    }
                } else {
                    this.D();
                    return;
                }
            } else {
                com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment.F(this, 0, 1, 0);
                return;
            }
        } else {
            this.W0();
            return;
        }
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        int v2_5 = com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE.getLayerSizeForUI(this.T().e0());
        this.t = ((Number) v2_5.getFirst()).intValue();
        this.u = ((Number) v2_5.getSecond()).intValue();
        return;
    }

    public void onDestroyView()
    {
        this.r1();
        int v0_0 = this.j;
        if (v0_0 != 0) {
            v0_0.removeListener(this.v);
        }
        int v0_2 = this.j;
        if (v0_2 != 0) {
            v0_2.stop();
        }
        int v0_3 = this.j;
        if (v0_3 != 0) {
            v0_3.release();
        }
        this.j = 0;
        super.onDestroyView();
        return;
    }

    public void onPause()
    {
        super.onPause();
        this.d1();
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.q1();
        android.graphics.SurfaceTexture v0_9 = this.T().m0();
        if ((v0_9 == null) || (v0_9.isOpen() != 1)) {
            ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvAddShopCar.c("已关闭", 0);
        } else {
            android.graphics.SurfaceTexture v0_5 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).cmvAddShopCar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "cmvAddShopCar");
            com.yunke.home.view.ChooseMaterialEnterView.d(v0_5, "已开启", 0, 2, 0);
        }
        android.graphics.SurfaceTexture v0_6 = this.i;
        if (v0_6 != null) {
            v0_6.release();
        }
        this.f1();
        android.graphics.SurfaceTexture v0_8 = this.g;
        if (v0_8 != null) {
            com.lansosdk.box.LSOOutSideCamera v5_1 = this.i;
            if (v5_1 != null) {
                v5_1.startCamera(v0_8);
            }
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.T().J0(this.S());
        android.view.View v2_2 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).touchView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "touchView");
        x.c.p(v2_2, this.t, this.u);
        android.view.View v2_5 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).displayView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "displayView");
        x.c.p(v2_5, this.t, this.u);
        android.view.View v2_8 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).viewMask;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8, "viewMask");
        x.c.p(v2_8, this.t, this.u);
        this.initView();
        this.j1();
        this.a0();
        return;
    }

    public final void p1(String p4, boolean p5)
    {
        String v0_0 = this.j;
        if (v0_0 != null) {
            androidx.media3.common.MediaItem v1_3 = new androidx.media3.common.MediaItem$Builder().setUri(p4).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "build(...)");
            v0_0.clearMediaItems();
            v0_0.addMediaItem(v1_3);
            v0_0.setRepeatMode(p5);
            v0_0.prepare();
            v0_0.play();
            this.k = p4;
            Object[] v5_2 = new StringBuilder();
            v5_2.append("Playing video: ");
            v5_2.append(p4);
            Object[] v5_4 = new Object[0];
            timber.log.Timber.a.a(v5_2.toString(), v5_4);
        }
        return;
    }

    public final void r1()
    {
        if (this.getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle$State.CREATED)) {
            Object[] v3 = new Object[0];
            timber.log.Timber.a.a("releaseLayer", v3);
            this.m.set(0);
            this.d1();
            ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).touchView.g();
            com.lansosdk.box.LSOLayerRender v0_5 = this.h;
            if (v0_5 != null) {
                kotlinx.coroutines.u1$a.b(v0_5, 0, 1, 0);
            }
            com.lansosdk.box.LSOLayerRender v0_6 = this.i;
            if (v0_6 != null) {
                v0_6.release();
            }
            com.lansosdk.box.LSOLayerRender v0_7 = this.e;
            if (v0_7 != null) {
                com.lansosdk.box.LSOLayerRender v2_2 = this.d;
                if (v2_2 != null) {
                    v2_2.releaseLayer(v0_7, 0);
                }
                this.e = 0;
            }
            com.lansosdk.box.LSOLayerRender v0_9 = this.f;
            if (v0_9 != null) {
                com.lansosdk.box.LSOLayerRender v2_3 = this.d;
                if (v2_3 != null) {
                    v2_3.releaseLayer(v0_9, 0);
                }
                this.f = 0;
            }
            com.lansosdk.box.LSOLayerRender v0_10 = this.d;
            if (v0_10 != null) {
                v0_10.release();
            }
            this.d = 0;
            this.g = 0;
            return;
        } else {
            return;
        }
    }

    public final void s1(com.luck.picture.lib.entity.LocalMedia p1)
    {
        this.w = p1;
        return;
    }

    public final void t1()
    {
        android.widget.TextView v1_2 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnSwitchLayer;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "btnSwitchLayer");
        x.c.n(v1_2, 0, new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$setupToolbarClickListeners$1(this), 1, 0);
        android.widget.TextView v1_0 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnToggleMatting;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "btnToggleMatting");
        x.c.n(v1_0, 0, new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$setupToolbarClickListeners$2(this), 1, 0);
        android.widget.TextView v1_1 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnExitFullScreen;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "btnExitFullScreen");
        x.c.n(v1_1, 0, new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$setupToolbarClickListeners$3(this), 1, 0);
        return;
    }

    public final void u1()
    {
        if (!this.s) {
            this.s = 1;
            android.view.ViewPropertyAnimator v0_10 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).clLayerToolbar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "clLayerToolbar");
            x.c.r(v0_10);
            android.view.ViewPropertyAnimator v0_4 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).clLayerToolbar.animate();
            long v1_0 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
            v0_4.translationX((- ((float) com.android.lib.base.utils.j.b(v1_0, 80)))).setDuration(300).start();
            this.z1();
            this.t1();
            return;
        } else {
            return;
        }
    }

    public final com.yunke.api.live.model.GreenMattingType x1(com.LanSongSDK.box.LSOGreenMattingType p1)
    {
        kotlin.NoWhenBranchMatchedException v0_5 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$a.a[p1.ordinal()];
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

    public final void z1()
    {
        if (this.r != null) {
            String v0_3;
            if (this.q == com.LanSongSDK.box.LSOGreenMattingType.NONE) {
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
            String v0_2;
            ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.getVb()).btnToggleMatting.setCompoundDrawablesWithIntrinsicBounds(0, v1_0, 0, 0);
            android.widget.TextView v4_1 = this.getVb();
            if (v0_3 == null) {
                v0_2 = "抠绿关闭";
            } else {
                v0_2 = "抠绿开启";
            }
            ((com.yunke.home.databinding.FragmentLiveDigitalBinding) v4_1).btnToggleMatting.setText(v0_2);
        }
        return;
    }
}
