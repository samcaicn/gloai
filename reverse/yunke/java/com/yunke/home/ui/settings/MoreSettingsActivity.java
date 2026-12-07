package com.yunke.home.ui.settings;
public final class MoreSettingsActivity extends com.android.lib.base.activity.BaseUIActivity {
    public static final com.yunke.home.ui.settings.MoreSettingsActivity$Companion Companion;
    public boolean b;

    static MoreSettingsActivity()
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.Companion = new com.yunke.home.ui.settings.MoreSettingsActivity$Companion(0);
        return;
    }

    public MoreSettingsActivity()
    {
        return;
    }

    public static synthetic void A(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.i0(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.settings.MoreSettingsActivity p0, String p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.p0(p0, p1);
        return;
    }

    public static synthetic void C(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.Z(p0, p1);
        return;
    }

    public static synthetic void D(com.yunke.home.ui.settings.MoreSettingsActivity p0, android.widget.RadioGroup p1, int p2)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.O(p0, p1, p2);
        return;
    }

    public static synthetic void E(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.Q(p0, p1);
        return;
    }

    public static synthetic boolean F(com.yunke.home.ui.settings.MoreSettingsActivity p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        return com.yunke.home.ui.settings.MoreSettingsActivity.T(p0, p1, p2, p3);
    }

    public static synthetic void G(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.k0(p0, p1);
        return;
    }

    public static synthetic void H(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.j0(p0, p1);
        return;
    }

    public static final synthetic void I(com.yunke.home.ui.settings.MoreSettingsActivity p0)
    {
        p0.l0();
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.settings.MoreSettingsActivity p0)
    {
        p0.o0();
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.settings.MoreSettingsActivity p0)
    {
        p0.q0();
        return;
    }

    public static final void O(com.yunke.home.ui.settings.MoreSettingsActivity p1, android.widget.RadioGroup p2, int p3)
    {
        int v1_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        if (p3 != ((com.yunke.home.databinding.ActivityMoreSettingsBinding) p1.n()).rbAuto.getId()) {
            if (p3 != ((com.yunke.home.databinding.ActivityMoreSettingsBinding) p1.n()).rbLevel1.getId()) {
                if (p3 != ((com.yunke.home.databinding.ActivityMoreSettingsBinding) p1.n()).rbLevel2.getId()) {
                    if (p3 != ((com.yunke.home.databinding.ActivityMoreSettingsBinding) p1.n()).rbLevel3.getId()) {
                        if (p3 != ((com.yunke.home.databinding.ActivityMoreSettingsBinding) p1.n()).rbLevel4.getId()) {
                            v1_5 = 0;
                        } else {
                            v1_5 = 4;
                        }
                    } else {
                        v1_5 = 3;
                    }
                } else {
                    v1_5 = 2;
                }
            } else {
                v1_5 = 1;
            }
        } else {
            v1_5 = -1;
        }
        com.yunke.api.home.e.a.u(v1_5);
        return;
    }

    public static final void Q(android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        p1.performHapticFeedback(1);
        com.yunke.api.home.e.a.v(p2);
        return;
    }

    public static final boolean T(com.yunke.home.ui.settings.MoreSettingsActivity p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (p2 != 6) {
            return 0;
        } else {
            p0.M();
            return 1;
        }
    }

    public static final void U(com.yunke.home.ui.settings.MoreSettingsActivity p0, android.view.View p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (!p2) {
            p0.M();
            return;
        } else {
            ((com.yunke.home.databinding.ActivityMoreSettingsBinding) p0.n()).etShopCarChangeInterval.selectAll();
            return;
        }
    }

    public static final void X(com.yunke.home.ui.settings.MoreSettingsActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.startActivity(new android.content.Intent(p1, com.yunke.home.ui.problem.ProblemFeedbackActivity));
        return;
    }

    public static final void Y(com.yunke.home.ui.settings.MoreSettingsActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.startActivity(new android.content.Intent(p1, com.yunke.home.ui.contactus.ContactusActivity));
        return;
    }

    public static final void Z(android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        p1.performHapticFeedback(1);
        com.yunke.api.home.e.a.E(p2);
        return;
    }

    public static final void a0(android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        p1.performHapticFeedback(1);
        com.yunke.api.home.e.a.D(p2);
        return;
    }

    public static final void b0(android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        p1.performHapticFeedback(1);
        com.yunke.api.home.a.a.b(p2);
        return;
    }

    public static final void c0(android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        p1.performHapticFeedback(1);
        com.yunke.api.home.g.a.b(p2);
        return;
    }

    public static final void d0(com.yunke.home.ui.settings.MoreSettingsActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.s0();
        return;
    }

    public static final void e0(android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        p1.performHapticFeedback(1);
        com.yunke.api.home.f.a.b(p2);
        return;
    }

    public static final void f0(android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        p1.performHapticFeedback(1);
        com.yunke.api.home.e.a.B(p2);
        return;
    }

    public static final void g0(android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        p1.performHapticFeedback(1);
        com.yunke.api.home.h.a.b(p2);
        return;
    }

    public static final void h0(android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        p1.performHapticFeedback(1);
        com.yunke.api.home.i.a.b(p2);
        return;
    }

    public static final void i0(android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        p1.performHapticFeedback(1);
        com.yunke.api.home.e.a.t(p2);
        return;
    }

    public static final void j0(android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        p1.performHapticFeedback(1);
        com.yunke.api.home.e.a.y(p2);
        return;
    }

    public static final void k0(android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        p1.performHapticFeedback(1);
        com.yunke.api.home.e.a.C(p2);
        return;
    }

    public static synthetic void o(com.yunke.home.ui.settings.MoreSettingsActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.d0(p0, p1);
        return;
    }

    public static synthetic void p(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.g0(p0, p1);
        return;
    }

    public static final void p0(com.yunke.home.ui.settings.MoreSettingsActivity p3, String p4)
    {
        String v4_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "nicknamesText");
        String v4_4 = com.yunke.api.home.c.a.b(p4);
        com.yunke.api.home.e.a.w(v4_4);
        p3.m0();
        if (!v4_4.isEmpty()) {
            String v4_1 = v4_4.size();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("已保存 ");
            v1_2.append(v4_1);
            v1_2.append(" 个昵称");
            v4_3 = v1_2.toString();
        } else {
            v4_3 = "已清空忽略名单";
        }
        com.android.lib.base.utils.l.a.d(p3, v4_3);
        return;
    }

    public static synthetic void q(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.f0(p0, p1);
        return;
    }

    public static synthetic void r(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.c0(p0, p1);
        return;
    }

    public static final void r0(com.yunke.home.ui.settings.MoreSettingsActivity p3, String p4)
    {
        String v4_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "wordsText");
        String v4_4 = com.yunke.api.home.d.a.c(p4);
        com.yunke.api.home.e.a.x(v4_4);
        p3.n0();
        if (!v4_4.isEmpty()) {
            String v4_1 = v4_4.size();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("已保存 ");
            v1_2.append(v4_1);
            v1_2.append(" 个屏蔽词");
            v4_3 = v1_2.toString();
        } else {
            v4_3 = "已清空屏蔽词";
        }
        com.android.lib.base.utils.l.a.d(p3, v4_3);
        return;
    }

    public static synthetic void s(com.yunke.home.ui.settings.MoreSettingsActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.X(p0, p1);
        return;
    }

    public static synthetic void t(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.a0(p0, p1);
        return;
    }

    public static synthetic void u(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.b0(p0, p1);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.settings.MoreSettingsActivity p0, String p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.r0(p0, p1);
        return;
    }

    public static synthetic void w(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.e0(p0, p1);
        return;
    }

    public static synthetic void x(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.h0(p0, p1);
        return;
    }

    public static synthetic void y(com.yunke.home.ui.settings.MoreSettingsActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.Y(p0, p1);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.settings.MoreSettingsActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity.U(p0, p1, p2);
        return;
    }

    public final varargs void L(android.view.View p8, com.kyleduo.switchbutton.SwitchButton p9, android.view.View[] p10)
    {
        x.c.c(p8, p9);
        this = p10.length;
        int v0 = 0;
        while (v0 < this) {
            android.view.View v1 = p10[v0];
            x.c.n(v1, 0, new com.yunke.home.ui.settings.MoreSettingsActivity$bindSwitchRow$1$1(p9), 1, 0);
            x.c.c(p8, v1);
            v0++;
        }
        return;
    }

    public final void M()
    {
        String v2_3;
        String v0_0 = com.yunke.api.home.e.a;
        int v1 = v0_0.h();
        String v2_8 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).etShopCarChangeInterval.getText();
        String v3 = 0;
        if (v2_8 == null) {
            v2_3 = 0;
        } else {
            String v2_0 = v2_8.toString();
            if (v2_0 == null) {
            } else {
                String v2_2 = kotlin.text.StringsKt__StringsKt.T0(v2_0).toString();
                if (v2_2 == null) {
                } else {
                    v2_3 = kotlin.text.s.l(v2_2);
                }
            }
        }
        if ((v2_3 != null) && (v2_3.intValue() >= 40)) {
            if (v2_3.intValue() != v1) {
                v0_0.z(v2_3.intValue());
                return;
            }
        } else {
            String v0_4 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).etShopCarChangeInterval.getText();
            if (v0_4 != null) {
                v3 = v0_4.toString();
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3, String.valueOf(v1))) {
                com.android.lib.base.utils.l.a.d(this, "商品切换间隔不能小于40秒");
                ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).etShopCarChangeInterval.setText(String.valueOf(v1));
            }
        }
        return;
    }

    public final void N()
    {
        int v0_12 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).groupDyBitrate;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "groupDyBitrate");
        int v1_6 = com.yunke.base.utils.DeviceBrandUtil.a;
        x.c.s(v0_12, v1_6.i());
        if (v1_6.i()) {
            int v0_8;
            int v0_3 = com.yunke.api.home.e.a.b();
            if (v0_3 == -1) {
                v0_8 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rbAuto.getId();
            } else {
                if (v0_3 == 1) {
                    v0_8 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rbLevel1.getId();
                } else {
                    if (v0_3 == 2) {
                        v0_8 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rbLevel2.getId();
                    } else {
                        if (v0_3 == 3) {
                            v0_8 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rbLevel3.getId();
                        } else {
                            if (v0_3 == 4) {
                                v0_8 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rbLevel4.getId();
                            } else {
                                v0_8 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rbDefault.getId();
                            }
                        }
                    }
                }
            }
            ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).llBitRateHook.check(v0_8);
            ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).llBitRateHook.setOnCheckedChangeListener(new com.yunke.home.ui.settings.h(this));
            return;
        } else {
            return;
        }
    }

    public final void P()
    {
        com.yunke.home.ui.settings.i v0_7 = kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.base.utils.DeviceBrandUtil.a.c(), "XT2601-1");
        boolean v1_5 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).groupDySpeakerOutput;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "groupDySpeakerOutput");
        x.c.s(v1_5, v0_7);
        if (v0_7 != null) {
            ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchDySpeakerOutput.setChecked(com.yunke.api.home.e.a.l());
            ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchDySpeakerOutput.setOnCheckedChangeListener(new com.yunke.home.ui.settings.i());
            return;
        } else {
            return;
        }
    }

    public final void R()
    {
        String v0_4 = com.yunke.home.ui.settings.u.a.b(this);
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).groupModuleScope;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "groupModuleScope");
        x.c.s(v1_3, v0_4);
        if (v0_4 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v1_0 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowModuleScope;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "rowModuleScope");
            x.c.n(v1_0, 0, new com.yunke.home.ui.settings.MoreSettingsActivity$initModuleScopeEntry$1(this), 1, 0);
            return;
        } else {
            return;
        }
    }

    public final void S()
    {
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).etShopCarChangeInterval.setText(String.valueOf(com.yunke.api.home.e.a.h()));
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).etShopCarChangeInterval.setOnEditorActionListener(new com.yunke.home.ui.settings.j(this));
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).etShopCarChangeInterval.setOnFocusChangeListener(new com.yunke.home.ui.settings.k(this));
        return;
    }

    public final void V()
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        return;
    }

    public final void W()
    {
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).titleBar.t(new com.yunke.home.ui.settings.MoreSettingsActivity$a(this));
        this.R();
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvUploadLog.setOnClickListener(new com.yunke.home.ui.settings.m(this));
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvContactUs.setOnClickListener(new com.yunke.home.ui.settings.r(this));
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvLogout.setOnClickListener(new com.yunke.home.ui.settings.s(this));
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchViolationAutoStop.setChecked(com.yunke.api.home.f.a.a());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchViolationAutoStop.setOnCheckedChangeListener(new com.yunke.home.ui.settings.t());
        com.kyleduo.switchbutton.SwitchButton v1_64 = com.yunke.api.home.e.a;
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchUseDyLivePro.setChecked(v1_64.o());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchUseDyLivePro.setOnCheckedChangeListener(new com.yunke.home.ui.settings.b());
        this.N();
        this.P();
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchWXAuto.setChecked(com.yunke.api.home.h.a.a());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchWXAuto.setOnCheckedChangeListener(new com.yunke.home.ui.settings.c());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchWXLandscapeStart.setChecked(com.yunke.api.home.i.a.a());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchWXLandscapeStart.setOnCheckedChangeListener(new com.yunke.home.ui.settings.d());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchAutoCloseLiveStream.setChecked(v1_64.k());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchAutoCloseLiveStream.setOnCheckedChangeListener(new com.yunke.home.ui.settings.e());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchScriptLive.setChecked(v1_64.n());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchScriptLive.setOnCheckedChangeListener(new com.yunke.home.ui.settings.f());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchUseNewInteract.setChecked(v1_64.p());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchUseNewInteract.setOnCheckedChangeListener(new com.yunke.home.ui.settings.g());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchWxVideoDigitalHumanScheduledBroadcast.setChecked(v1_64.s());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchWxVideoDigitalHumanScheduledBroadcast.setOnCheckedChangeListener(new com.yunke.home.ui.settings.n());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchWxVideoAutoHumanVerify.setChecked(v1_64.r());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchWxVideoAutoHumanVerify.setOnCheckedChangeListener(new com.yunke.home.ui.settings.o());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchHideDigitalPersonPause.setChecked(com.yunke.api.home.a.a.a());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchHideDigitalPersonPause.setOnCheckedChangeListener(new com.yunke.home.ui.settings.p());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchVoicePause.setChecked(com.yunke.api.home.g.a.a());
        ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchVoicePause.setOnCheckedChangeListener(new com.yunke.home.ui.settings.q());
        this.S();
        this.m0();
        com.kyleduo.switchbutton.SwitchButton v1_14 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowIgnoreBarrageNickname;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "rowIgnoreBarrageNickname");
        x.c.n(v1_14, 0, new com.yunke.home.ui.settings.MoreSettingsActivity$initView$16(this), 1, 0);
        this.n0();
        com.kyleduo.switchbutton.SwitchButton v1_16 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowIgnoreBarrageWords;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16, "rowIgnoreBarrageWords");
        x.c.n(v1_16, 0, new com.yunke.home.ui.settings.MoreSettingsActivity$initView$17(this), 1, 0);
        androidx.constraintlayout.widget.ConstraintLayout v0_53 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowViolationAutoStop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_53, "rowViolationAutoStop");
        com.kyleduo.switchbutton.SwitchButton v1_20 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchViolationAutoStop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_20, "switchViolationAutoStop");
        int v2_15 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvViolationAutoStop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_15, "tvViolationAutoStop");
        androidx.appcompat.widget.AppCompatTextView v3_3 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvViolationAutoStopTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "tvViolationAutoStopTips");
        androidx.appcompat.widget.AppCompatTextView v5_1 = new android.view.View[2];
        v5_1[0] = v2_15;
        v5_1[1] = v3_3;
        this.L(v0_53, v1_20, v5_1);
        androidx.constraintlayout.widget.ConstraintLayout v0_58 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowUseDyLivePro;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_58, "rowUseDyLivePro");
        com.kyleduo.switchbutton.SwitchButton v1_24 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchUseDyLivePro;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_24, "switchUseDyLivePro");
        androidx.appcompat.widget.AppCompatTextView v3_7 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvUseDyLivePro;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "tvUseDyLivePro");
        androidx.appcompat.widget.AppCompatTextView v5_5 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvUseDyLiveProTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "tvUseDyLiveProTips");
        String v7_1 = new android.view.View[2];
        v7_1[0] = v3_7;
        v7_1[1] = v5_5;
        this.L(v0_58, v1_24, v7_1);
        androidx.constraintlayout.widget.ConstraintLayout v0_62 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowDySpeakerOutput;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_62, "rowDySpeakerOutput");
        com.kyleduo.switchbutton.SwitchButton v1_30 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchDySpeakerOutput;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_30, "switchDySpeakerOutput");
        androidx.appcompat.widget.AppCompatTextView v3_11 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvDySpeakerOutput;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_11, "tvDySpeakerOutput");
        androidx.appcompat.widget.AppCompatTextView v5_9 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvDySpeakerOutputTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_9, "tvDySpeakerOutputTips");
        String v7_3 = new android.view.View[2];
        v7_3[0] = v3_11;
        v7_3[1] = v5_9;
        this.L(v0_62, v1_30, v7_3);
        androidx.constraintlayout.widget.ConstraintLayout v0_67 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowWXAuto;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_67, "rowWXAuto");
        com.kyleduo.switchbutton.SwitchButton v1_34 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchWXAuto;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_34, "switchWXAuto");
        androidx.appcompat.widget.AppCompatTextView v3_15 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvWXAuto;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_15, "tvWXAuto");
        androidx.appcompat.widget.AppCompatTextView v5_13 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvWXAutoTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_13, "tvWXAutoTips");
        String v7_5 = new android.view.View[2];
        v7_5[0] = v3_15;
        v7_5[1] = v5_13;
        this.L(v0_67, v1_34, v7_5);
        androidx.constraintlayout.widget.ConstraintLayout v0_72 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowWXLandscapeStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_72, "rowWXLandscapeStart");
        com.kyleduo.switchbutton.SwitchButton v1_39 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchWXLandscapeStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_39, "switchWXLandscapeStart");
        androidx.appcompat.widget.AppCompatTextView v3_19 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvWXLandscapeStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_19, "tvWXLandscapeStart");
        androidx.appcompat.widget.AppCompatTextView v5_17 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvWXLandscapeStartTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_17, "tvWXLandscapeStartTips");
        String v7_7 = new android.view.View[2];
        v7_7[0] = v3_19;
        v7_7[1] = v5_17;
        this.L(v0_72, v1_39, v7_7);
        androidx.constraintlayout.widget.ConstraintLayout v0_75 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowWxVideoDigitalHumanScheduledBroadcast;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_75, "rowWxVideoDigitalHumanScheduledBroadcast");
        com.kyleduo.switchbutton.SwitchButton v1_44 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchWxVideoDigitalHumanScheduledBroadcast;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_44, "switchWxVideoDigitalHumanScheduledBroadcast");
        androidx.appcompat.widget.AppCompatTextView v3_23 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvWxVideoDigitalHumanScheduledBroadcast;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_23, "tvWxVideoDigitalHumanScheduledBroadcast");
        androidx.appcompat.widget.AppCompatTextView v5_21 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvWxVideoDigitalHumanScheduledBroadcastTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_21, "tvWxVideoDigitalHumanScheduledBroadcastTips");
        String v7_9 = new android.view.View[2];
        v7_9[0] = v3_23;
        v7_9[1] = v5_21;
        this.L(v0_75, v1_44, v7_9);
        androidx.constraintlayout.widget.ConstraintLayout v0_79 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowWxVideoAutoHumanVerify;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_79, "rowWxVideoAutoHumanVerify");
        com.kyleduo.switchbutton.SwitchButton v1_48 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchWxVideoAutoHumanVerify;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_48, "switchWxVideoAutoHumanVerify");
        androidx.appcompat.widget.AppCompatTextView v3_27 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvWxVideoAutoHumanVerify;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_27, "tvWxVideoAutoHumanVerify");
        androidx.appcompat.widget.AppCompatTextView v5_25 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvWxVideoAutoHumanVerifyTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_25, "tvWxVideoAutoHumanVerifyTips");
        String v7_11 = new android.view.View[2];
        v7_11[0] = v3_27;
        v7_11[1] = v5_25;
        this.L(v0_79, v1_48, v7_11);
        androidx.constraintlayout.widget.ConstraintLayout v0_84 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowScriptLive;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_84, "rowScriptLive");
        com.kyleduo.switchbutton.SwitchButton v1_55 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchScriptLive;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_55, "switchScriptLive");
        androidx.appcompat.widget.AppCompatTextView v3_31 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvScriptLive;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_31, "tvScriptLive");
        androidx.appcompat.widget.AppCompatTextView v5_29 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvScriptLiveTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_29, "tvScriptLiveTips");
        String v7_13 = new android.view.View[2];
        v7_13[0] = v3_31;
        v7_13[1] = v5_29;
        this.L(v0_84, v1_55, v7_13);
        androidx.constraintlayout.widget.ConstraintLayout v0_87 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowUseNewInteract;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_87, "rowUseNewInteract");
        com.kyleduo.switchbutton.SwitchButton v1_59 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchUseNewInteract;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_59, "switchUseNewInteract");
        androidx.appcompat.widget.AppCompatTextView v3_35 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvUseNewInteract;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_35, "tvUseNewInteract");
        androidx.appcompat.widget.AppCompatTextView v5_33 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvUseNewInteractTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_33, "tvUseNewInteractTips");
        String v7_15 = new android.view.View[2];
        v7_15[0] = v3_35;
        v7_15[1] = v5_33;
        this.L(v0_87, v1_59, v7_15);
        androidx.constraintlayout.widget.ConstraintLayout v0_93 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowHideDigitalPersonPause;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_93, "rowHideDigitalPersonPause");
        com.kyleduo.switchbutton.SwitchButton v1_63 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchHideDigitalPersonPause;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_63, "switchHideDigitalPersonPause");
        androidx.appcompat.widget.AppCompatTextView v3_39 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvHideDigitalPersonPause;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_39, "tvHideDigitalPersonPause");
        androidx.appcompat.widget.AppCompatTextView v5_37 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvHideDigitalPersonPauseTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_37, "tvHideDigitalPersonPauseTips");
        String v7_17 = new android.view.View[2];
        v7_17[0] = v3_39;
        v7_17[1] = v5_37;
        this.L(v0_93, v1_63, v7_17);
        androidx.constraintlayout.widget.ConstraintLayout v0_96 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowVoicePause;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_96, "rowVoicePause");
        com.kyleduo.switchbutton.SwitchButton v1_69 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchVoicePause;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_69, "switchVoicePause");
        androidx.appcompat.widget.AppCompatTextView v3_43 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvVoicePause;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_43, "tvVoicePause");
        androidx.appcompat.widget.AppCompatTextView v5_41 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvVoicePauseTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_41, "tvVoicePauseTips");
        String v7_19 = new android.view.View[2];
        v7_19[0] = v3_43;
        v7_19[1] = v5_41;
        this.L(v0_96, v1_69, v7_19);
        androidx.constraintlayout.widget.ConstraintLayout v0_99 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).rowAutoCloseLiveStream;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_99, "rowAutoCloseLiveStream");
        com.kyleduo.switchbutton.SwitchButton v1_73 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).switchAutoCloseLiveStream;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_73, "switchAutoCloseLiveStream");
        androidx.appcompat.widget.AppCompatTextView v3_47 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvAutoCloseLiveStream;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_47, "tvAutoCloseLiveStream");
        androidx.appcompat.widget.AppCompatTextView v5_45 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvAutoCloseLiveStreamTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_45, "tvAutoCloseLiveStreamTips");
        android.view.View[] v4_6 = new android.view.View[2];
        v4_6[0] = v3_47;
        v4_6[1] = v5_45;
        this.L(v0_99, v1_73, v4_6);
        return;
    }

    public final void l0()
    {
        if (!this.b) {
            this.b = 1;
            ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvLogout.setEnabled(0);
            kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.settings.MoreSettingsActivity$performLogout$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void m0()
    {
        String v0_1;
        String v0_4 = com.yunke.api.home.e.a.e().size();
        androidx.appcompat.widget.AppCompatTextView v2_3 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvIgnoreBarrageNicknameCount;
        if (v0_4 <= null) {
            v0_1 = "未设置";
        } else {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append(v0_4);
            v1_1.append("人");
            v0_1 = v1_1.toString();
        }
        v2_3.setText(v0_1);
        return;
    }

    public final void n0()
    {
        String v0_1;
        String v0_4 = com.yunke.api.home.e.a.f().size();
        androidx.appcompat.widget.AppCompatTextView v2_3 = ((com.yunke.home.databinding.ActivityMoreSettingsBinding) this.n()).tvIgnoreBarrageWordsCount;
        if (v0_4 <= null) {
            v0_1 = "未设置";
        } else {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append(v0_4);
            v1_1.append("词");
            v0_1 = v1_1.toString();
        }
        v2_3.setText(v0_1);
        return;
    }

    public final void o0()
    {
        new y1.a$a(this).j(Boolean.FALSE).d(new com.yunke.home.ui.dialog.IgnoreBarrageNicknameDialog(this, kotlin.collections.CollectionsKt___CollectionsKt.k0(com.yunke.api.home.e.a.e(), "\n", 0, 0, 0, 0, 0, 62, 0)).S(new com.yunke.home.ui.settings.l(this))).J();
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        com.yunke.api.home.UserConfigSyncManager.a.o();
        return;
    }

    public void onPause()
    {
        this.M();
        super.onPause();
        return;
    }

    public final void q0()
    {
        new y1.a$a(this).j(Boolean.FALSE).d(new com.yunke.home.ui.dialog.IgnoreBarrageWordsDialog(this, kotlin.collections.CollectionsKt___CollectionsKt.k0(com.yunke.api.home.e.a.f(), "\n", 0, 0, 0, 0, 0, 62, 0)).S(new com.yunke.home.ui.settings.a(this))).J();
        return;
    }

    public final void s0()
    {
        if (!this.b) {
            y1.a$a v1_5 = this.getString(com.yunke.home.R$string.logout_title);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "getString(...)");
            String v3_0 = this.getString(com.yunke.home.R$string.logout_message);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "getString(...)");
            com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(this, v1_5, v3_0);
            v0_1.S(new com.yunke.home.ui.settings.MoreSettingsActivity$b(this));
            new y1.a$a(this).j(Boolean.FALSE).d(v0_1).J();
            return;
        } else {
            return;
        }
    }

    public void setupViews(android.os.Bundle p1)
    {
        this.V();
        this.W();
        return;
    }
}
