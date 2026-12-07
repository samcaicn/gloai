package com.yunke.home.ui.liveStream.quicklive.green;
public final class LiveGreenStep3 {
    public final com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment a;
    public com.lxj.xpopup.core.BasePopupView b;
    public String c;
    public com.luck.picture.lib.entity.LocalMedia d;
    public final kotlin.c e;
    public final kotlin.c f;

    public LiveGreenStep3(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fragment");
        this.a = p2;
        this.e = kotlin.d.a(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$binding$2(this));
        this.f = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$itemAdapter$2(this));
        return;
    }

    public static final void A(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p12, android.view.View p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "this$0");
        if (p12.q()) {
            if (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isLiving()) {
                p12.F();
                return;
            } else {
                y1.a$a v13_5 = new y1.a$a(p12.a.requireContext()).n(1).j(Boolean.TRUE);
                android.content.Context v1_1 = p12.a.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
                v13_5.d(new com.yunke.home.ui.dialog.CommonDialog(v1_1, "提醒", "当前有任务正在执行\n是否终止重新开播", 0, "仅终止", "终止并重新开播", com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$initStartLive$1$1.INSTANCE, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$initStartLive$1$2(p12), 0, 264, 0)).J();
                return;
            }
        } else {
            return;
        }
    }

    public static final void B(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.constraintlayout.widget.ConstraintLayout v2_6 = p1.r().getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "getRoot(...)");
        x.c.e(v2_6);
        androidx.constraintlayout.widget.ConstraintLayout v2_4 = ((com.yunke.home.databinding.FragmentLiveGreenBinding) p1.a.getVb()).layoutSelectVideo.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "getRoot(...)");
        x.c.e(v2_4);
        androidx.constraintlayout.widget.ConstraintLayout v1_5 = ((com.yunke.home.databinding.FragmentLiveGreenBinding) p1.a.getVb()).layoutSelectBackground.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "getRoot(...)");
        x.c.r(v1_5);
        return;
    }

    public static synthetic void a(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.A(p0, p1);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.B(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.y(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.x(p0, p1);
        return;
    }

    public static synthetic void e(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.w(p0, p1, p2);
        return;
    }

    public static final synthetic void f(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0)
    {
        p0.p();
        return;
    }

    public static final synthetic String g(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding h(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0)
    {
        return p0.r();
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment i(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenItemAdapter j(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0)
    {
        return p0.s();
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView k(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0)
    {
        return p0.b;
    }

    public static final synthetic void l(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0, String p1)
    {
        p0.D(p1);
        return;
    }

    public static final synthetic void m(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0, String p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void n(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0, com.luck.picture.lib.entity.LocalMedia p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void o(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p0)
    {
        p0.F();
        return;
    }

    public static final void w(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        p2.performHapticFeedback(1);
        p1.r().layoutCoverAndSetting.etLiveTitle.setEnabled(p3);
        p1.r().layoutCoverAndSetting.tvLiveTitle.setEnabled(p3);
        p1.r().layoutCoverAndSetting.slCoverBase.setEnabled(p3);
        p1.r().layoutCoverAndSetting.ivCover.setEnabled(p3);
        p1.r().layoutCoverAndSetting.tvUpdateCoverAndTitle.setEnabled(p3);
        p1.r().layoutCoverAndSetting.tvUpdateCover.setEnabled(p3);
        return;
    }

    public static final void x(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.appcompat.widget.AppCompatEditText v2_12 = p1.r().layoutCoverAndSetting.tvLiveTitle;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_12, "tvLiveTitle");
        x.c.e(v2_12);
        androidx.appcompat.widget.AppCompatEditText v2_3 = p1.r().layoutCoverAndSetting.etLiveTitle;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "etLiveTitle");
        x.c.r(v2_3);
        p1.r().layoutCoverAndSetting.etLiveTitle.requestFocus();
        p1.r().layoutCoverAndSetting.etLiveTitle.setSelection(p1.r().layoutCoverAndSetting.etLiveTitle.length());
        return;
    }

    public static final void y(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        j1.f.c(p1.a).e(k1.d.c()).h(1).l(1).c(0).a(0).g(l2.a.g()).forResult(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$c(p1));
        return;
    }

    public final void C()
    {
        this.v();
        this.z();
        this.u();
        return;
    }

    public final void D(String p11)
    {
        switch (p11.hashCode()) {
            case -2046933513:
                if (p11.equals("addShopCarType")) {
                    com.lxj.xpopup.core.BasePopupView v10_15 = this.a;
                    v10_15.Z(v10_15.T().m0());
                    return;
                } else {
                }
            case -1263505483:
                if (p11.equals("addAudio")) {
                    this.a.C();
                    return;
                } else {
                }
            case -1248270647:
                if (p11.equals("addReply")) {
                    this.a.I();
                    return;
                } else {
                }
            case -102540224:
                if (p11.equals("addPaster")) {
                    this.a.K();
                    return;
                } else {
                }
            case 140709314:
                if (p11.equals("addDurationTime")) {
                    int v7 = this.a.T().M();
                    int v5 = this.a.T().p0();
                    int v6 = this.a.T().o0();
                    com.yunke.home.ui.liveStream.QuickLiveViewModel v11_5 = this.a.T().n0();
                    if (v6 != 0) {
                        if (v5 == 0) {
                            Boolean v0_3 = this.a.T().k0();
                            if ((v0_3 == null) || (v0_3.length() == 0)) {
                                com.lxj.xpopup.core.BasePopupView v10_9 = this.a.requireContext();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_9, "requireContext(...)");
                                com.android.lib.base.utils.l.a.d(v10_9, "请选择背景素材");
                                return;
                            }
                        }
                        Boolean v0_7 = this.a.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "requireContext(...)");
                        int v3_1 = new com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog(v0_7);
                        v3_1.a0(this.a.T().O(), v5, v6, v7, Integer.valueOf(v11_5), 1);
                        v3_1.c0(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$d(this));
                        com.yunke.home.ui.liveStream.QuickLiveViewModel v11_11 = Boolean.FALSE;
                        com.lxj.xpopup.core.BasePopupView v10_7 = new y1.a$a(this.a.requireContext()).m(1).j(v11_11).n(1).l(v11_11).d(v3_1);
                        if (v10_7 == null) {
                        } else {
                            v10_7.J();
                            return;
                        }
                    } else {
                        com.lxj.xpopup.core.BasePopupView v10_11 = this.a.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_11, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v10_11, "请选择前景视频");
                        return;
                    }
                } else {
                }
            case 1058957360:
                if (p11.equals("addAudioSource")) {
                    com.yunke.home.ui.liveStream.QuickLiveViewModel v11_20 = this.a.T().k0();
                    if ((v11_20 != null) && ((v11_20.length() != 0) && (this.a.T().G() == com.yunke.api.live.model.AudioSourceType.BACK))) {
                        this.a.T().R0(com.yunke.api.live.model.AudioSourceType.FRONT);
                    }
                    Boolean v0_24;
                    Boolean v0_19 = this.a.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_19, "requireContext(...)");
                    com.yunke.home.ui.liveStream.QuickLiveViewModel v11_30 = new com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog(v0_19);
                    int v3_2 = 0;
                    if (this.a.T().G() != com.yunke.api.live.model.AudioSourceType.BACK) {
                        v0_24 = 0;
                    } else {
                        v0_24 = 1;
                    }
                    int v1_4 = this.a.T().k0();
                    if ((v1_4 == 0) || (v1_4.length() == 0)) {
                        v3_2 = 1;
                    }
                    v11_30.V(v0_24, (v3_2 ^ 1));
                    v11_30.W(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$e(this));
                    Boolean v0_29 = Boolean.FALSE;
                    com.lxj.xpopup.core.BasePopupView v10_22 = new y1.a$a(this.a.requireContext()).m(1).j(v0_29).n(1).l(v0_29).d(v11_30);
                    if (v10_22 == null) {
                    } else {
                        v10_22.J();
                        return;
                    }
                } else {
                }
            case 1712794879:
                if (p11.equals("addBgMusic")) {
                    this.a.D();
                    return;
                } else {
                }
            default:
        }
        return;
    }

    public final void E()
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO v0_8 = this.a.T().m0();
        if ((v0_8 == null) || (v0_8.isOpen() != 1)) {
            com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO v0_3 = ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) this.s().getItem(6));
            if (v0_3 != null) {
                v0_3.setBadgeText("已关闭");
                v0_3.setShowBadge(0);
                this.s().notifyItemChanged(6);
                return;
            }
        } else {
            com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO v0_7 = ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) this.s().getItem(6));
            if (v0_7 != null) {
                v0_7.setBadgeText("已开启");
                v0_7.setShowBadge(1);
                this.s().notifyItemChanged(6);
                return;
            }
        }
        return;
    }

    public final void F()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$startLiveImmediate$1(this, 0), 3, 0);
        return;
    }

    public final void G()
    {
        this.a.T().f0().observe(this.a.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$f(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$subscribe$1(this)));
        this.a.T().N().observe(this.a.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$f(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$subscribe$2(this)));
        this.a.T().h().observe(this.a.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$f(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$subscribe$3(this)));
        this.a.T().h0().observe(this.a.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$f(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$subscribe$4(this)));
        this.a.T().g0().observe(this.a.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$f(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$subscribe$5(this)));
        androidx.lifecycle.LiveData v0_17 = this.a.T().V();
        androidx.lifecycle.LifecycleOwner v1_11 = this.a.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$f v4_1 = new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$f;
        v4_1(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$subscribe$6(this));
        v0_17.observe(v1_11, v4_1);
        return;
    }

    public final void p()
    {
        String v0_4;
        String v1_4 = 0;
        if (!this.r().layoutCoverAndSetting.btnCoverSwitch.isChecked()) {
            v0_4 = 0;
        } else {
            String v0_3 = this.r().layoutCoverAndSetting.etLiveTitle.getText();
            if (v0_3 == null) {
            } else {
                v0_4 = v0_3.toString();
            }
        }
        if (this.r().layoutCoverAndSetting.btnCoverSwitch.isChecked()) {
            if (android.text.TextUtils.isEmpty(this.c)) {
                v1_4 = String.valueOf(a3.a.a.b(this.a.R()));
            } else {
                v1_4 = this.c;
            }
        }
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment v3_1 = this.a;
        v3_1.P(v0_4, v1_4, v3_1.k0().p());
        return;
    }

    public final boolean q()
    {
        com.lxj.xpopup.core.BasePopupView v1_7 = Integer.valueOf(0);
        if ((this.a.R() == com.yunke.api.live.model.LivePlatform.DY) || ((this.a.R() == com.yunke.api.live.model.LivePlatform.XHS) || ((this.a.R() == com.yunke.api.live.model.LivePlatform.TB) || (this.a.R() == com.yunke.api.live.model.LivePlatform.MT)))) {
            com.yunke.home.ui.dialog.LiveBroadcastDialog v2_12 = this.r().layoutCoverAndSetting.etLiveTitle.getText();
            if ((v2_12 == null) || (v2_12.length() == 0)) {
                com.lxj.xpopup.core.BasePopupView v1_6 = new Object[0];
                com.blankj.utilcode.util.ToastUtils.s(this.a.getString(com.yunke.home.R$string.hint_text_live_name), v1_6);
                return 0;
            }
        }
        if (this.a.g0() != null) {
            com.yunke.home.ui.dialog.LiveBroadcastDialog v2_21 = ((Integer) this.a.T().j0().getValue());
            if (v2_21 == null) {
                v2_21 = v1_7;
            }
            com.yunke.home.ui.dialog.LiveBroadcastDialog v2_22 = v2_21.intValue();
            android.content.Context v4_6 = ((Integer) this.a.T().i0().getValue());
            if (v4_6 != null) {
                v1_7 = v4_6;
            }
            com.lxj.xpopup.core.BasePopupView v1_8 = v1_7.intValue();
            if (v2_22 <= null) {
                com.yunke.home.ui.dialog.LiveBroadcastDialog v2_26 = this.a.T().k0();
                if ((v2_26 == null) || (v2_26.length() == 0)) {
                    com.lxj.xpopup.core.BasePopupView v1_1 = new y1.a$a(this.a.requireContext()).n(1);
                    android.content.Context v4_1 = this.a.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "requireContext(...)");
                    this.b = v1_1.d(new com.yunke.home.ui.dialog.LiveBroadcastDialog(v4_1, "还未选择背景\n请选择后开启直播", new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$a(this))).J();
                    return 0;
                }
            }
            if (v1_8 > null) {
                return 1;
            } else {
                com.lxj.xpopup.core.BasePopupView v1_11 = new y1.a$a(this.a.requireContext()).n(1);
                android.content.Context v4_9 = this.a.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_9, "requireContext(...)");
                this.b = v1_11.d(new com.yunke.home.ui.dialog.LiveBroadcastDialog(v4_9, "还未选择绿幕视频\n请选择后开启直播", new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$b(this))).J();
                return 0;
            }
        } else {
            android.content.Context v6_2 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v6_2, "图层还在创建中，请稍后重试");
            return 0;
        }
    }

    public final com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding r()
    {
        return ((com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding) this.e.getValue());
    }

    public final com.yunke.home.ui.liveStream.quicklive.green.LiveGreenItemAdapter s()
    {
        return ((com.yunke.home.ui.liveStream.quicklive.green.LiveGreenItemAdapter) this.f.getValue());
    }

    public final void t()
    {
        this.C();
        this.G();
        return;
    }

    public final void u()
    {
        java.util.List v1_1 = new com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO("addAudio", com.yunke.home.R$drawable.icon_add_audio_source, "添加音频", 0, 0, 0, 56, 0);
        int v5_2 = this.a.getString(com.yunke.home.R$string.home_add_replay);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "getString(...)");
        new com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO("addReply", com.yunke.home.R$drawable.selector_choose_add_reply, v5_2, 0, 0, 0, 56, 0);
        String v15_0 = this.a.getString(com.yunke.home.R$string.home_add_paster);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_0, "getString(...)");
        new com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO("addPaster", com.yunke.home.R$drawable.icon_choose_add_paster, v15_0, 0, 0, 0, 56, 0);
        new com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO("addAudioSource", com.yunke.home.R$drawable.icon_choose_audio_source, "播放音源", 0, 0, 0, 56, 0);
        String v15_2 = this.a.getString(com.yunke.home.R$string.home_live_time_setting);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_2, "getString(...)");
        new com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO("addDurationTime", com.yunke.home.R$drawable.icon_choose_duration_setting, v15_2, 0, 0, 0, 56, 0);
        java.util.List v1_3 = kotlin.collections.o.o(new com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO[] {v1_1, new com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO("addBgMusic", com.yunke.home.R$drawable.icon_choose_bgmusic, "背景音乐", 0, 0, 0, 56, 0)}));
        if (this.a.U()) {
            v1_3.add(new com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO("addShopCarType", com.yunke.home.R$drawable.icon_ks_shop_car, "直播弹窗", 0, 0, 0, 56, 0));
        }
        androidx.recyclerview.widget.RecyclerView v2_6 = this.r().layoutStartLive.rvItems;
        v2_6.setAdapter(this.s());
        int v4_7 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "requireContext(...)");
        v2_6.addItemDecoration(new com.luck.picture.lib.decoration.GridSpacingItemDecoration(3, com.android.lib.base.utils.j.b(v4_7, 10), 0));
        this.s().b(v1_3);
        return;
    }

    public final void v()
    {
        if ((this.a.R() != com.yunke.api.live.model.LivePlatform.XHS) && (this.a.R() != com.yunke.api.live.model.LivePlatform.WX_VIDEO)) {
            this.r().layoutCoverAndSetting.btnCoverSwitch.setChecked(0);
            this.r().layoutCoverAndSetting.btnCoverSwitch.setEnabled(1);
        } else {
            this.r().layoutCoverAndSetting.btnCoverSwitch.setChecked(1);
            this.r().layoutCoverAndSetting.btnCoverSwitch.setEnabled(0);
        }
        this.r().layoutCoverAndSetting.btnCoverSwitch.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.quicklive.green.h(this));
        this.r().layoutCoverAndSetting.etLiveTitle.setEnabled(this.r().layoutCoverAndSetting.btnCoverSwitch.isChecked());
        this.r().layoutCoverAndSetting.tvLiveTitle.setEnabled(this.r().layoutCoverAndSetting.btnCoverSwitch.isChecked());
        this.r().layoutCoverAndSetting.slCoverBase.setEnabled(this.r().layoutCoverAndSetting.btnCoverSwitch.isChecked());
        this.r().layoutCoverAndSetting.ivCover.setEnabled(this.r().layoutCoverAndSetting.btnCoverSwitch.isChecked());
        this.r().layoutCoverAndSetting.tvUpdateCoverAndTitle.setEnabled(this.r().layoutCoverAndSetting.btnCoverSwitch.isChecked());
        this.r().layoutCoverAndSetting.tvUpdateCover.setEnabled(this.r().layoutCoverAndSetting.btnCoverSwitch.isChecked());
        this.r().layoutCoverAndSetting.tvLiveTitle.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.green.i(this));
        this.r().layoutCoverAndSetting.etLiveTitle.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(a3.a.a.d(this.a.R()))})));
        com.bumptech.glide.Glide.with(this.a.requireContext()).load(Integer.valueOf(com.yunke.home.R$drawable.icon_mr_bg)).into(this.r().layoutCoverAndSetting.ivCover);
        this.r().layoutCoverAndSetting.ivCover.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.green.j(this));
        return;
    }

    public final void z()
    {
        com.yunke.home.ui.liveStream.quicklive.green.l v1_3 = this.a.R();
        android.widget.TextView v2_2 = this.r().layoutStartLive.tvStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "tvStart");
        androidx.constraintlayout.widget.ConstraintLayout v3_2 = this.r().layoutStartLive.btnStartLive;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "btnStartLive");
        androidx.appcompat.widget.AppCompatButton v4_3 = this.r().layoutStartLive.btnTimerStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "btnTimerStart");
        a3.a.a.e(v1_3, v2_2, v3_2, v4_3);
        this.r().layoutStartLive.btnStartLive.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.green.k(this));
        androidx.appcompat.widget.AppCompatButton v6 = this.r().layoutStartLive.btnTimerStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6, "btnTimerStart");
        x.c.n(v6, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$initStartLive$2(this), 1, 0);
        this.r().btnBackToBackground.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.green.l(this));
        return;
    }
}
