package com.yunke.home.ui.liveStream.quicklive.action;
public final class LiveActionFragment extends com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment implements android.view.View$OnClickListener {
    public com.yunke.api.live.model.LiveType d;
    public com.yunke.home.ui.liveStream.quicklive.CameraUIHelper e;
    public String f;
    public com.luck.picture.lib.entity.LocalMedia g;

    public LiveActionFragment()
    {
        this.d = com.yunke.api.live.model.LiveType.LIVE_ACTION;
        return;
    }

    private final void a0()
    {
        this.T().f0().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$c(new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$subscribe$1(this)));
        this.T().g0().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$c(new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$subscribe$2(this)));
        this.T().N().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$c(new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$subscribe$3(this)));
        this.T().h().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$c(new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$subscribe$4(this)));
        this.T().h0().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$c(new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$subscribe$5(this)));
        androidx.lifecycle.LiveData v0_11 = this.T().q0();
        androidx.lifecycle.LifecycleOwner v1_5 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$c v4_1 = new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$c;
        v4_1(new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$subscribe$6(this));
        v0_11.observe(v1_5, v4_1);
        return;
    }

    public static synthetic void b0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment.u0(p0, p1);
        return;
    }

    public static synthetic void c0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment.t0(p0, p1);
        return;
    }

    public static synthetic void d0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment.v0(p0, p1);
        return;
    }

    public static synthetic void e0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment.s0(p0, p1, p2);
        return;
    }

    public static final synthetic void f0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p0)
    {
        p0.m0();
        return;
    }

    public static final synthetic String g0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p0)
    {
        return p0.f;
    }

    public static final synthetic int h0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p0)
    {
        return p0.q0();
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.CameraUIHelper i0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p0)
    {
        return p0.e;
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnBack.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.action.a(this));
        this.r0();
        com.yunke.home.view.ChooseMaterialEnterView v0_49 = a3.a.a;
        com.yunke.home.ui.liveStream.quicklive.action.c v1_0 = this.R();
        android.text.InputFilter$LengthFilter v2_7 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).tvStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "tvStart");
        com.yunke.api.live.model.LivePlatform v3_5 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnStartLive;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "btnStartLive");
        String v4_3 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnTimerStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "btnTimerStart");
        v0_49.e(v1_0, v2_7, v3_5, v4_3);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvRemote.a(com.yunke.home.R$drawable.icon_add_audio_source, "添加语音");
        com.yunke.home.ui.liveStream.quicklive.action.c v1_28 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvSmartReply;
        com.yunke.api.live.model.LivePlatform v3_8 = this.getString(com.yunke.home.R$string.home_add_replay);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "getString(...)");
        v1_28.a(com.yunke.home.R$drawable.icon_choose_add_reply, v3_8);
        com.yunke.home.ui.liveStream.quicklive.action.c v1_32 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvAddPaster;
        com.yunke.api.live.model.LivePlatform v3_10 = this.getString(com.yunke.home.R$string.home_add_paster);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_10, "getString(...)");
        v1_32.a(com.yunke.home.R$drawable.icon_choose_add_paster, v3_10);
        com.yunke.home.ui.liveStream.quicklive.action.c v1_35 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvDuration;
        com.yunke.api.live.model.LivePlatform v3_12 = this.getString(com.yunke.home.R$string.home_live_time_setting);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_12, "getString(...)");
        v1_35.a(com.yunke.home.R$drawable.icon_choose_duration_setting, v3_12);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvAddBGMusic.a(com.yunke.home.R$drawable.icon_choose_bgmusic, "背景音乐");
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvChooseIAudioMode.a(com.yunke.home.R$drawable.icon_choose_add_reply, "互动音频播报模式");
        this.z0(this.T().X());
        if (!this.U()) {
            com.yunke.home.ui.liveStream.quicklive.action.c v1_47 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvAddShopCar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_47, "cmvAddShopCar");
            x.c.e(v1_47);
        } else {
            com.yunke.home.ui.liveStream.quicklive.action.c v1_1 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvAddShopCar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "cmvAddShopCar");
            x.c.r(v1_1);
            ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvAddShopCar.a(com.yunke.home.R$drawable.icon_ks_shop_car, "直播弹窗");
        }
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).tvLiveTitle.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.action.b(this));
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).etLiveTitle.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(v0_49.d(this.R()))})));
        this.e = new com.yunke.home.ui.liveStream.quicklive.CameraUIHelper(this);
        com.yunke.home.view.ChooseMaterialEnterView v0_8 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).llLiveCameraTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "llLiveCameraTips");
        x.c.r(v0_8);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).tvLiveActionTips.setText(this.getString(com.yunke.home.R$string.home_camera_tips_title));
        com.yunke.home.view.ChooseMaterialEnterView v0_14 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).tvLiveActionTipsContent;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "tvLiveActionTipsContent");
        x.c.e(v0_14);
        com.bumptech.glide.Glide.with(this.requireContext()).load(Integer.valueOf(com.yunke.home.R$drawable.icon_mr_bg)).into(((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).ivCover);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnStartLive.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.action.c(this));
        androidx.appcompat.widget.AppCompatButton v6 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnTimerStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6, "btnTimerStart");
        x.c.n(v6, 0, new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$initView$4(this), 1, 0);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvRemote.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvDuration.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvAddPaster.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvSmartReply.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).ivCover.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvAddShopCar.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvAddBGMusic.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvChooseIAudioMode.setOnClickListener(this);
        return;
    }

    public static final synthetic void j0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p0, String p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void k0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p0)
    {
        p0.y0();
        return;
    }

    public static final synthetic void l0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p0, int p1)
    {
        p0.z0(p1);
        return;
    }

    public static final void s0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        p2.performHapticFeedback(1);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) p1.getVb()).etLiveTitle.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) p1.getVb()).tvLiveTitle.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) p1.getVb()).slCoverBase.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) p1.getVb()).ivCover.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) p1.getVb()).tvUpdateCoverAndTitle.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) p1.getVb()).tvUpdateCover.setEnabled(p3);
        return;
    }

    public static final void t0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.android.lib.base.fragment.tools.b.c(p2, 0, 1, 0);
        return;
    }

    public static final void u0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.appcompat.widget.AppCompatEditText v2_12 = ((com.yunke.home.databinding.FragmentLiveActionBinding) p1.getVb()).tvLiveTitle;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_12, "tvLiveTitle");
        x.c.e(v2_12);
        androidx.appcompat.widget.AppCompatEditText v2_3 = ((com.yunke.home.databinding.FragmentLiveActionBinding) p1.getVb()).etLiveTitle;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "etLiveTitle");
        x.c.r(v2_3);
        ((com.yunke.home.databinding.FragmentLiveActionBinding) p1.getVb()).etLiveTitle.requestFocus();
        ((com.yunke.home.databinding.FragmentLiveActionBinding) p1.getVb()).etLiveTitle.setSelection(((com.yunke.home.databinding.FragmentLiveActionBinding) p1.getVb()).etLiveTitle.length());
        return;
    }

    public static final void v0(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (p0.o0()) {
            p0.x0();
            return;
        } else {
            return;
        }
    }

    public com.yunke.api.live.model.LiveType S()
    {
        return this.d;
    }

    public void X(com.yunke.api.live.model.LiveInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.Companion.build(p2).show(this.getChildFragmentManager(), "LiveCheckerFragment");
        return;
    }

    public final void m0()
    {
        String v3;
        String v1 = 0;
        if (!((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnCoverSwitch.isChecked()) {
            v3 = 0;
        } else {
            int v0_3 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).etLiveTitle.getText();
            if (v0_3 == 0) {
            } else {
                v3 = v0_3.toString();
            }
        }
        if (((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnCoverSwitch.isChecked()) {
            if (android.text.TextUtils.isEmpty(this.f)) {
                v1 = String.valueOf(this.q0());
            } else {
                v1 = this.f;
            }
        }
        com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment.Q(this, v3, v1, 0, 4, 0);
        return;
    }

    public final void n0()
    {
        j1.f.c(this).e(k1.d.c()).h(1).l(1).c(0).a(0).g(l2.a.g()).forResult(new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$a(this));
        return;
    }

    public final boolean o0()
    {
        if ((this.R() == com.yunke.api.live.model.LivePlatform.DY) || ((this.R() == com.yunke.api.live.model.LivePlatform.XHS) || ((this.R() == com.yunke.api.live.model.LivePlatform.TB) || (this.R() == com.yunke.api.live.model.LivePlatform.MT)))) {
            com.yunke.api.live.model.LivePlatform v0_5 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).etLiveTitle.getText();
            if ((v0_5 == null) || (v0_5.length() == 0)) {
                com.yunke.api.live.model.LivePlatform v1_3 = new Object[0];
                com.blankj.utilcode.util.ToastUtils.s(this.getString(com.yunke.home.R$string.hint_text_live_name), v1_3);
                return 0;
            }
        }
        return 1;
    }

    public void onClick(android.view.View p10)
    {
        int v10_1;
        if (p10 == 0) {
            v10_1 = 0;
        } else {
            v10_1 = Integer.valueOf(p10.getId());
        }
        com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog v0_2 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).ivCover.getId();
        if ((v10_1 == 0) || (v10_1.intValue() != v0_2)) {
            com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog v0_10 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvRemote.getId();
            if ((v10_1 == 0) || (v10_1.intValue() != v0_10)) {
                com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog v0_14 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvAddShopCar.getId();
                if ((v10_1 == 0) || (v10_1.intValue() != v0_14)) {
                    com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog v0_18 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvAddPaster.getId();
                    if ((v10_1 == 0) || (v10_1.intValue() != v0_18)) {
                        com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog v0_22 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvSmartReply.getId();
                        if ((v10_1 == 0) || (v10_1.intValue() != v0_22)) {
                            com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog v0_27 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvAddBGMusic.getId();
                            if ((v10_1 == 0) || (v10_1.intValue() != v0_27)) {
                                com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog v0_32 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvDuration.getId();
                                if ((v10_1 == 0) || (v10_1.intValue() != v0_32)) {
                                    com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog v0_6 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvChooseIAudioMode.getId();
                                    if ((v10_1 != 0) && (v10_1.intValue() == v0_6)) {
                                        this.p0();
                                    }
                                } else {
                                    int v4 = this.T().M();
                                    int v10_14 = this.T().n0();
                                    Boolean v1_0 = this.requireContext();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
                                    com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog v0_1 = new com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog(v1_0);
                                    com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog.b0(v0_1, this.T().O(), 0, 0, v4, Integer.valueOf(v10_14), 0, 32, 0);
                                    v0_1.c0(new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$b(this));
                                    Boolean v1_3 = Boolean.FALSE;
                                    com.lxj.xpopup.core.BasePopupView v9_5 = new y1.a$a(this.requireContext()).m(1).j(v1_3).n(1).l(v1_3).d(v0_1);
                                    if (v9_5 != null) {
                                        v9_5.J();
                                        return;
                                    }
                                }
                                return;
                            } else {
                                this.D();
                                return;
                            }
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
                this.C();
                return;
            }
        } else {
            this.n0();
            return;
        }
    }

    public void onPause()
    {
        super.onPause();
        com.yunke.home.ui.liveStream.quicklive.CameraUIHelper v0_1 = this.e;
        if (v0_1 != null) {
            v0_1.m();
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        String v0_0 = this.e;
        if (v0_0 != null) {
            String v1_7 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).viewFinder;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "viewFinder");
            v0_0.k(v1_7);
        }
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$onResume$1(this, 0), 3, 0);
        String v1_1 = this.T().m0();
        if ((v1_1 == null) || (v1_1.isOpen() != 1)) {
            ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvAddShopCar.c("已关闭", 0);
            return;
        } else {
            com.yunke.home.view.ChooseMaterialEnterView v9_6 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).cmvAddShopCar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_6, "cmvAddShopCar");
            com.yunke.home.view.ChooseMaterialEnterView.d(v9_6, "已开启", 0, 2, 0);
            return;
        }
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.T().J0(this.S());
        this.initView();
        this.a0();
        return;
    }

    public final void p0()
    {
        int v2_0;
        Boolean v1_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        if (this.T().X() != 0) {
            v2_0 = 0;
        } else {
            v2_0 = 1;
        }
        Boolean v1_3 = Boolean.FALSE;
        new y1.a$a(this.requireContext()).m(1).j(v1_3).n(1).l(v1_3).d(new com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog(v1_0, v2_0, "选择互动音频播报方式", "助播播报", "单主播播报", "助播播报互动音频，不打断主播讲解音频", "主播停下讲解，播报互动音频", new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$chooseInteractionAudioPlayMode$dialog$1(this))).J();
        return;
    }

    public final int q0()
    {
        if (this.R() != com.yunke.api.live.model.LivePlatform.DY) {
            return com.yunke.home.R$drawable.icon_mr_bg;
        } else {
            return com.yunke.home.R$drawable.icon_mr_tk_bg;
        }
    }

    public final void r0()
    {
        if ((this.R() != com.yunke.api.live.model.LivePlatform.XHS) && (this.R() != com.yunke.api.live.model.LivePlatform.WX_VIDEO)) {
            ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnCoverSwitch.setChecked(0);
            ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnCoverSwitch.setEnabled(1);
        } else {
            ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnCoverSwitch.setChecked(1);
            ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnCoverSwitch.setEnabled(0);
        }
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnCoverSwitch.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.quicklive.action.d(this));
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).etLiveTitle.setEnabled(((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).tvLiveTitle.setEnabled(((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).slCoverBase.setEnabled(((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).ivCover.setEnabled(((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).tvUpdateCoverAndTitle.setEnabled(((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).tvUpdateCover.setEnabled(((com.yunke.home.databinding.FragmentLiveActionBinding) this.getVb()).btnCoverSwitch.isChecked());
        return;
    }

    public final void w0(com.luck.picture.lib.entity.LocalMedia p1)
    {
        this.g = p1;
        return;
    }

    public final void x0()
    {
        if (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isLiving()) {
            this.y0();
            return;
        } else {
            y1.a$a v0_4 = new y1.a$a(this.requireContext()).n(1).j(Boolean.TRUE);
            android.content.Context v2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
            v0_4.d(new com.yunke.home.ui.dialog.CommonDialog(v2, "提醒", "当前有任务正在执行\n是否终止重新开播", 0, "仅终止", "终止并重新开播", com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$startLiveImmediate$1.INSTANCE, new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$startLiveImmediate$2(this), 0, 264, 0)).J();
            return;
        }
    }

    public final void y0()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$startLiveImmediateReally$1(this, 0), 3, 0);
        return;
    }

    public final void z0(int p2)
    {
        String v2_1;
        com.yunke.home.view.ChooseMaterialEnterView v1_1 = this.getVb();
        if (p2 != null) {
            v2_1 = "单主播";
        } else {
            v2_1 = "助播";
        }
        ((com.yunke.home.databinding.FragmentLiveActionBinding) v1_1).cmvChooseIAudioMode.c(v2_1, 1);
        return;
    }
}
