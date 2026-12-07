package com.yunke.home.ui.liveStream.quicklive.video;
public final class LiveVideoFragment extends com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment implements android.view.View$OnClickListener {
    public com.yunke.api.live.model.LiveType d;
    public com.lxj.xpopup.core.BasePopupView e;
    public String f;
    public androidx.media3.exoplayer.ExoPlayer g;
    public String h;
    public com.luck.picture.lib.entity.LocalMedia i;
    public final com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$exoplayerListener$1 j;

    public LiveVideoFragment()
    {
        this.d = com.yunke.api.live.model.LiveType.LIVE_VIDEO;
        this.j = new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$exoplayerListener$1();
        return;
    }

    private final void A0()
    {
        if (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isLiving()) {
            this.B0();
            return;
        } else {
            y1.a$a v0_4 = new y1.a$a(this.requireContext()).n(1).j(Boolean.TRUE);
            android.content.Context v2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
            v0_4.d(new com.yunke.home.ui.dialog.CommonDialog(v2, "提醒", "当前有任务正在执行\n是否终止重新开播", 0, "仅终止", "终止并重新开播", com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$startLiveImmediate$1.INSTANCE, new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$startLiveImmediate$2(this), 0, 264, 0)).J();
            return;
        }
    }

    private final void B0()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$startLiveImmediateReally$1(this, 0), 3, 0);
        return;
    }

    private final void a0()
    {
        this.T().j0().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$d(new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$subscribe$1(this)));
        this.T().f0().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$d(new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$subscribe$2(this)));
        this.T().g0().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$d(new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$subscribe$3(this)));
        this.T().N().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$d(new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$subscribe$4(this)));
        this.T().h().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$d(new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$subscribe$5(this)));
        this.T().h0().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$d(new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$subscribe$6(this)));
        this.T().q0().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$d(new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$subscribe$7(this)));
        androidx.lifecycle.LiveData v0_15 = this.T().V();
        androidx.lifecycle.LifecycleOwner v1_7 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$d v4_1 = new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$d;
        v4_1(new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$subscribe$8(this));
        v0_15.observe(v1_7, v4_1);
        return;
    }

    public static synthetic void b0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment.v0(p0, p1);
        return;
    }

    public static synthetic void c0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment.s0(p0, p1, p2);
        return;
    }

    public static synthetic void d0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment.w0(p0, p1);
        return;
    }

    public static final synthetic void e0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p0)
    {
        p0.n0();
        return;
    }

    public static final synthetic boolean f0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p0)
    {
        return p0.p0();
    }

    public static final synthetic String g0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p0)
    {
        return p0.f;
    }

    public static final synthetic int h0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p0)
    {
        return p0.q0();
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView i0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p0)
    {
        return p0.e;
    }

    private final void initView()
    {
        this.r0();
        com.yunke.home.view.ChooseMaterialEnterView v0_0 = a3.a.a;
        androidx.appcompat.widget.AppCompatImageView v1_35 = this.R();
        android.text.InputFilter$LengthFilter v2_21 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).tvStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_21, "tvStart");
        int v3_2 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnStartLive;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "btnStartLive");
        com.yunke.api.live.model.LivePlatform v5_6 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnTimerStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "btnTimerStart");
        v0_0.e(v1_35, v2_21, v3_2, v5_6);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnBack.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.video.a(this));
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvRemote.a(com.yunke.home.R$drawable.icon_choose_local_video, "添加视频/数字人");
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvLocal.a(com.yunke.home.R$drawable.icon_green_matting_off, "绿幕抠像");
        int v3_3 = 1;
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvLocal.c("未开启", 1);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddAudio.setEnabled(1);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddAudio.a(com.yunke.home.R$drawable.icon_add_audio_source, "添加音频");
        androidx.appcompat.widget.AppCompatImageView v1_53 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvSmartReply;
        com.yunke.api.live.model.LivePlatform v5_9 = this.getString(com.yunke.home.R$string.home_add_replay);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_9, "getString(...)");
        v1_53.a(com.yunke.home.R$drawable.selector_choose_add_reply, v5_9);
        androidx.appcompat.widget.AppCompatImageView v1_56 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddPaster;
        com.yunke.api.live.model.LivePlatform v5_11 = this.getString(com.yunke.home.R$string.home_add_paster);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_11, "getString(...)");
        v1_56.a(com.yunke.home.R$drawable.icon_choose_add_paster, v5_11);
        androidx.appcompat.widget.AppCompatImageView v1_59 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvDuration;
        com.yunke.api.live.model.LivePlatform v5_13 = this.getString(com.yunke.home.R$string.home_live_time_setting);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_13, "getString(...)");
        v1_59.a(com.yunke.home.R$drawable.icon_choose_duration_setting, v5_13);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddBGMusic.a(com.yunke.home.R$drawable.icon_choose_bgmusic, "背景音乐");
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvRatioType.a(com.yunke.home.R$drawable.icon_adjust_ratio, "画面比例");
        if (!this.U()) {
            androidx.appcompat.widget.AppCompatImageView v1_6 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddShopCar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "cmvAddShopCar");
            x.c.e(v1_6);
        } else {
            androidx.appcompat.widget.AppCompatImageView v1_9 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddShopCar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "cmvAddShopCar");
            x.c.r(v1_9);
            ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddShopCar.a(com.yunke.home.R$drawable.icon_ks_shop_car, "直播弹窗");
        }
        androidx.appcompat.widget.AppCompatImageView v1_15 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvRatioType;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_15, "cmvRatioType");
        if ((this.T().f() != com.yunke.api.live.model.LivePlatform.DY) && (this.T().f() != com.yunke.api.live.model.LivePlatform.CUSTOM)) {
            v3_3 = 0;
        }
        x.c.s(v1_15, v3_3);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).tvLiveTitle.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.video.b(this));
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).etLiveTitle.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(v0_0.d(this.R()))})));
        this.t0();
        com.yunke.home.view.ChooseMaterialEnterView v0_6 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).llLiveCameraTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "llLiveCameraTips");
        x.c.e(v0_6);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).tvLiveActionTips.setText(this.getString(com.yunke.home.R$string.home_video_tips_title));
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).tvLiveActionTipsContent.setText(this.getString(com.yunke.home.R$string.home_video_tips_content));
        com.bumptech.glide.Glide.with(this.requireContext()).load(Integer.valueOf(com.yunke.home.R$drawable.icon_mr_bg)).into(((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).ivCover);
        androidx.appcompat.widget.AppCompatButton v7_0 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnStartLive;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "btnStartLive");
        x.c.n(v7_0, 0, new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$initView$3(this), 1, 0);
        androidx.appcompat.widget.AppCompatButton v7_1 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnTimerStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "btnTimerStart");
        x.c.n(v7_1, 0, new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$initView$4(this), 1, 0);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvRemote.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvLocal.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvDuration.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddPaster.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvSmartReply.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).ivCover.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddShopCar.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddAudio.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddBGMusic.setOnClickListener(this);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvRatioType.setOnClickListener(this);
        return;
    }

    public static final synthetic void j0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p0, String p1, boolean p2)
    {
        p0.y0(p1, p2);
        return;
    }

    public static final synthetic void k0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p0, String p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void l0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p0)
    {
        p0.A0();
        return;
    }

    public static final synthetic void m0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p0)
    {
        p0.B0();
        return;
    }

    private final void n0()
    {
        String v3;
        String v1 = 0;
        if (!((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnCoverSwitch.isChecked()) {
            v3 = 0;
        } else {
            int v0_3 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).etLiveTitle.getText();
            if (v0_3 == 0) {
            } else {
                v3 = v0_3.toString();
            }
        }
        if (((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnCoverSwitch.isChecked()) {
            if (android.text.TextUtils.isEmpty(this.f)) {
                v1 = String.valueOf(this.q0());
            } else {
                v1 = this.f;
            }
        }
        com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment.Q(this, v3, v1, 0, 4, 0);
        return;
    }

    private final void o0()
    {
        j1.f.c(this).e(k1.d.c()).h(1).l(1).c(0).a(0).g(l2.a.g()).forResult(new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$a(this));
        return;
    }

    private final boolean p0()
    {
        if ((this.R() == com.yunke.api.live.model.LivePlatform.DY) || ((this.R() == com.yunke.api.live.model.LivePlatform.XHS) || ((this.R() == com.yunke.api.live.model.LivePlatform.TB) || (this.R() == com.yunke.api.live.model.LivePlatform.MT)))) {
            com.lxj.xpopup.core.BasePopupView v0_6 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).etLiveTitle.getText();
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
            this.e = v0_15.d(new com.yunke.home.ui.dialog.LiveBroadcastDialog(v3_1, "还未选择直播视频\n请选择后开启直播", new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$b(this))).J();
            return 0;
        }
    }

    private final int q0()
    {
        if (this.R() != com.yunke.api.live.model.LivePlatform.DY) {
            return com.yunke.home.R$drawable.icon_mr_bg;
        } else {
            return com.yunke.home.R$drawable.icon_mr_tk_bg;
        }
    }

    private final void r0()
    {
        if ((this.R() != com.yunke.api.live.model.LivePlatform.XHS) && (this.R() != com.yunke.api.live.model.LivePlatform.WX_VIDEO)) {
            ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnCoverSwitch.setChecked(0);
            ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnCoverSwitch.setEnabled(1);
        } else {
            ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnCoverSwitch.setChecked(1);
            ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnCoverSwitch.setEnabled(0);
        }
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnCoverSwitch.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.quicklive.video.c(this));
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).etLiveTitle.setEnabled(((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).tvLiveTitle.setEnabled(((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).slCoverBase.setEnabled(((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).ivCover.setEnabled(((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).tvUpdateCoverAndTitle.setEnabled(((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnCoverSwitch.isChecked());
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).tvUpdateCover.setEnabled(((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).btnCoverSwitch.isChecked());
        return;
    }

    public static final void s0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        p2.performHapticFeedback(1);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) p1.getVb()).etLiveTitle.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) p1.getVb()).tvLiveTitle.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) p1.getVb()).slCoverBase.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) p1.getVb()).ivCover.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) p1.getVb()).tvUpdateCoverAndTitle.setEnabled(p3);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) p1.getVb()).tvUpdateCover.setEnabled(p3);
        return;
    }

    private final void t0()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$initDefaultVideo$1(this, 0), 3, 0);
        return;
    }

    private final void u0()
    {
        androidx.media3.exoplayer.ExoPlayer v0_15 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.requireContext()).build();
        this.g = v0_15;
        if (v0_15 != null) {
            v0_15.setPlayWhenReady(1);
        }
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).videoViewRecord.setPlayer(this.g);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).videoViewRecord.setUseController(0);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).videoViewRecord.setKeepContentOnPlayerReset(1);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).videoViewRecord.setShutterBackgroundColor(0);
        androidx.media3.exoplayer.ExoPlayer v0_14 = this.g;
        if (v0_14 != null) {
            v0_14.addListener(this.j);
        }
        return;
    }

    public static final void v0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.android.lib.base.fragment.tools.b.c(p2, 0, 1, 0);
        return;
    }

    public static final void w0(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.appcompat.widget.AppCompatEditText v2_12 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) p1.getVb()).tvLiveTitle;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_12, "tvLiveTitle");
        x.c.e(v2_12);
        androidx.appcompat.widget.AppCompatEditText v2_3 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) p1.getVb()).etLiveTitle;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "etLiveTitle");
        x.c.r(v2_3);
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) p1.getVb()).etLiveTitle.requestFocus();
        ((com.yunke.home.databinding.FragmentLiveVideoBinding) p1.getVb()).etLiveTitle.setSelection(((com.yunke.home.databinding.FragmentLiveVideoBinding) p1.getVb()).etLiveTitle.length());
        return;
    }

    private final void y0(String p4, boolean p5)
    {
        String v0_0 = this.g;
        if (v0_0 != null) {
            androidx.media3.common.MediaItem v1_3 = new androidx.media3.common.MediaItem$Builder().setUri(p4).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "build(...)");
            v0_0.clearMediaItems();
            v0_0.addMediaItem(v1_3);
            v0_0.setRepeatMode(p5);
            v0_0.prepare();
            v0_0.play();
            this.h = p4;
            Object[] v5_2 = new StringBuilder();
            v5_2.append("Playing video: ");
            v5_2.append(p4);
            Object[] v5_4 = new Object[0];
            timber.log.Timber.a.a(v5_2.toString(), v5_4);
        }
        return;
    }

    public com.yunke.api.live.model.LiveType S()
    {
        return this.d;
    }

    public void W(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "streamUrl");
        if (p2.length() != 0) {
            this.x0(p2);
            return;
        } else {
            this.t0();
            return;
        }
    }

    public void X(com.yunke.api.live.model.LiveInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveInfo");
        String v0_4 = this.g;
        if (v0_4 != null) {
            v0_4.removeListener(this.j);
        }
        String v0_5 = this.g;
        if (v0_5 != null) {
            v0_5.stop();
        }
        String v0_6 = this.g;
        if (v0_6 != null) {
            v0_6.release();
        }
        this.g = 0;
        com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.Companion.build(p3).show(this.getChildFragmentManager(), "LiveCheckerFragment");
        return;
    }

    public void onClick(android.view.View p13)
    {
        Boolean v13_7;
        if (p13 == null) {
            v13_7 = 0;
        } else {
            v13_7 = Integer.valueOf(p13.getId());
        }
        android.content.Context v1_3 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).ivCover.getId();
        if ((v13_7 == null) || (v13_7.intValue() != v1_3)) {
            android.content.Context v1_12 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvRemote.getId();
            if ((v13_7 == null) || (v13_7.intValue() != v1_12)) {
                com.yunke.home.ui.liveStream.QuickLiveViewModel v0_35 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvLocal.getId();
                if ((v13_7 == null) || (v13_7.intValue() != v0_35)) {
                    com.yunke.home.ui.liveStream.QuickLiveViewModel v0_4 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddAudio.getId();
                    if ((v13_7 == null) || (v13_7.intValue() != v0_4)) {
                        com.yunke.home.ui.liveStream.QuickLiveViewModel v0_8 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddBGMusic.getId();
                        if ((v13_7 == null) || (v13_7.intValue() != v0_8)) {
                            com.yunke.home.ui.liveStream.QuickLiveViewModel v0_12 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddShopCar.getId();
                            if ((v13_7 == null) || (v13_7.intValue() != v0_12)) {
                                com.yunke.home.ui.liveStream.QuickLiveViewModel v0_16 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddPaster.getId();
                                if ((v13_7 == null) || (v13_7.intValue() != v0_16)) {
                                    com.yunke.home.ui.liveStream.QuickLiveViewModel v0_20 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvSmartReply.getId();
                                    if ((v13_7 == null) || (v13_7.intValue() != v0_20)) {
                                        com.yunke.home.ui.liveStream.QuickLiveViewModel v0_24 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvDuration.getId();
                                        if ((v13_7 == null) || (v13_7.intValue() != v0_24)) {
                                            com.yunke.home.ui.liveStream.QuickLiveViewModel v0_31 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvRatioType.getId();
                                            if ((v13_7 != null) && (v13_7.intValue() == v0_31)) {
                                                this.O();
                                            }
                                        } else {
                                            int v7 = this.T().M();
                                            int v5 = this.T().p0();
                                            Boolean v13_6 = this.T().n0();
                                            if (v5 != 0) {
                                                android.content.Context v1_8 = this.requireContext();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "requireContext(...)");
                                                com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog v3_1 = new com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog(v1_8);
                                                com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog.b0(v3_1, this.T().O(), v5, 0, v7, Integer.valueOf(v13_6), 0, 32, 0);
                                                v3_1.c0(new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$c(this));
                                                com.lxj.xpopup.core.BasePopupView v12_6 = new y1.a$a(this.requireContext()).m(1).j(Boolean.TRUE).n(1).l(Boolean.FALSE).d(v3_1);
                                                if (v12_6 != null) {
                                                    v12_6.J();
                                                    return;
                                                }
                                            } else {
                                                com.lxj.xpopup.core.BasePopupView v12_7 = this.requireContext();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_7, "requireContext(...)");
                                                com.android.lib.base.utils.l.a.d(v12_7, "请先选择直播素材");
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
                        this.C();
                        return;
                    }
                } else {
                    com.yunke.home.ui.liveStream.QuickLiveViewModel v0_45;
                    ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvLocal.setSelected((((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvLocal.isSelected() ^ 1));
                    if (!((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvLocal.isSelected()) {
                        v0_45 = "未开启";
                    } else {
                        v0_45 = "已开启";
                    }
                    ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvLocal.c(v0_45, 1);
                    if (!((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvLocal.isSelected()) {
                        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvLocal.a(com.yunke.home.R$drawable.icon_green_matting_off, "绿幕抠像");
                    } else {
                        ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvLocal.a(com.yunke.home.R$drawable.icon_green_matting_on, "绿幕抠像");
                    }
                    this.T().K0(((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvLocal.isSelected());
                    return;
                }
            } else {
                com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment.M(this, 0, 1, 0);
                return;
            }
        } else {
            this.o0();
            return;
        }
    }

    public void onDestroyView()
    {
        super.onDestroyView();
        int v0_0 = this.g;
        if (v0_0 != 0) {
            v0_0.removeListener(this.j);
        }
        int v0_1 = this.g;
        if (v0_1 != 0) {
            v0_1.stop();
        }
        Object v1_1;
        Object v1_0 = this.g;
        if (v1_0 == null) {
            v1_1 = 0;
        } else {
            v1_0.release();
            v1_1 = kotlin.l.a;
        }
        kotlin.Result.constructor-impl(v1_1);
        this.g = 0;
        return;
    }

    public void onPause()
    {
        super.onPause();
        androidx.media3.exoplayer.ExoPlayer v0 = this.g;
        if (v0 != null) {
            v0.pause();
        }
        com.bumptech.glide.Glide.with(this).pauseRequests();
        return;
    }

    public void onResume()
    {
        super.onResume();
        androidx.media3.exoplayer.ExoPlayer v0_8 = this.T().m0();
        if ((v0_8 == null) || (v0_8.isOpen() != 1)) {
            ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddShopCar.c("已关闭", 0);
        } else {
            androidx.media3.exoplayer.ExoPlayer v0_6 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.getVb()).cmvAddShopCar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "cmvAddShopCar");
            com.yunke.home.view.ChooseMaterialEnterView.d(v0_6, "已开启", 0, 2, 0);
        }
        androidx.media3.exoplayer.ExoPlayer v0_7 = this.g;
        if (v0_7 != null) {
            v0_7.play();
        }
        com.bumptech.glide.Glide.with(this).resumeRequests();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.T().J0(this.S());
        this.u0();
        this.initView();
        this.a0();
        return;
    }

    public final void x0(String p7)
    {
        if (p7.length() != 0) {
            try {
                this.y0(p7, 0);
                return;
            } catch (StringBuilder v1_2) {
                String v3 = v1_2.getMessage();
                StringBuilder v4_1 = new StringBuilder();
                v4_1.append("Failed to play stream: ");
                v4_1.append(p7);
                v4_1.append(", error: ");
                v4_1.append(v3);
                String v0_1 = new Object[0];
                timber.log.Timber.a.d(v4_1.toString(), v0_1);
                android.content.Context v6_1 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "requireContext(...)");
                String v0_3 = v1_2.getMessage();
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("播放失败: ");
                v1_1.append(v0_3);
                com.android.lib.base.utils.l.a.d(v6_1, v1_1.toString());
                return;
            }
        } else {
            return;
        }
    }

    public final void z0(com.luck.picture.lib.entity.LocalMedia p1)
    {
        this.i = p1;
        return;
    }
}
