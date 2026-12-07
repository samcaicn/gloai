package com.yunke.helper.ui.newMain.frag;
public final class NewMineFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int d = 8;
    private final kotlin.Lazy b;
    private final kotlin.Lazy c;

    static NewMineFragment()
    {
        return;
    }

    public NewMineFragment()
    {
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainShareViewModel), new com.yunke.helper.ui.newMain.frag.NewMineFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.newMain.frag.NewMineFragment$special$$inlined$activityViewModels$default$2(this));
        kotlin.Lazy v0_2 = new com.yunke.helper.ui.newMain.frag.NewMineFragment$special$$inlined$viewModels$default$1(this);
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.NewMineViewModel), new com.yunke.helper.ui.newMain.frag.NewMineFragment$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.newMain.frag.NewMineFragment$special$$inlined$viewModels$default$3(v0_2, this));
        return;
    }

    public static synthetic void m(androidx.fragment.app.FragmentActivity p0)
    {
        com.yunke.helper.ui.newMain.frag.NewMineFragment.t(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel n(com.yunke.helper.ui.newMain.frag.NewMineFragment p0)
    {
        return p0.u();
    }

    public static final synthetic com.yunke.helper.ui.newMain.NewMineViewModel o(com.yunke.helper.ui.newMain.frag.NewMineFragment p0)
    {
        return p0.v();
    }

    public static final synthetic void p(com.yunke.helper.ui.newMain.frag.NewMineFragment p0, com.yunke.helper.ui.newMain.MineFunctionUiModel p1)
    {
        p0.w(p1);
        return;
    }

    public static final synthetic void q(com.yunke.helper.ui.newMain.frag.NewMineFragment p0)
    {
        p0.y();
        return;
    }

    public static final synthetic void r(com.yunke.helper.ui.newMain.frag.NewMineFragment p0)
    {
        p0.z();
        return;
    }

    private final void s()
    {
        String v0_0 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "requireActivity()");
        if (!v0_0.isFinishing()) {
            com.yunke.common.utils.f.c(v0_0);
            new Thread(new com.yunke.helper.ui.newMain.frag.a(v0_0)).start();
            com.yunke.helper.util.f.a("修复完毕");
            return;
        } else {
            return;
        }
    }

    private static final void t(androidx.fragment.app.FragmentActivity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$activity");
        try {
            Thread.sleep(1000);
            String v1_3 = com.yunke.login.l0.C().userId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getNotNullAPPUser().userId");
            com.yunke.helper.autoTask.TaskWindowsManager.a.l(p3, v1_3);
            com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
            com.yunke.common.utils.b0.s("key_new_ww_task_json", 0);
            com.yunke.util.j.c("wxz", "NewMineFragment:  清空数据");
        } catch (InterruptedException) {
            return;
        }
        if (p3.isFinishing()) {
            return;
        } else {
            com.yunke.common.utils.f.a();
            return;
        }
    }

    private final com.yunke.helper.ui.home.viewmodel.MainShareViewModel u()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainShareViewModel) this.b.getValue());
    }

    private final com.yunke.helper.ui.newMain.NewMineViewModel v()
    {
        return ((com.yunke.helper.ui.newMain.NewMineViewModel) this.c.getValue());
    }

    private final void w(com.yunke.helper.ui.newMain.MineFunctionUiModel p10)
    {
        boolean v10_1 = p10.f();
        int v2_1 = 1;
        switch (v10_1.hashCode()) {
            case -1481178953:
                if (v10_1.equals("AI点数明细")) {
                    this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.materialHome.HomeAiHistoryActivity));
                    return;
                } else {
                }
            case -229024331:
                if (v10_1.equals("Stellar")) {
                    String v0_27 = this.requireActivity();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_27, "requireActivity()");
                    com.yunke.helper.stellar.StellarHomeActivity.b.a(v0_27);
                    return;
                } else {
                }
            case 1159831:
                if (v10_1.equals("赚钱")) {
                    boolean v10_14 = com.yunke.common.utils.b0.h("key_wx_open_id", "");
                    if ((v10_14) && (v10_14.length() != 0)) {
                        this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity));
                        return;
                    } else {
                        boolean v10_21 = new com.lxj.xpopup.XPopup$Builder(this.requireContext()).N(Boolean.FALSE);
                        int v2_0 = this.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireActivity()");
                        v10_21.r(new com.yunke.helper.dialog.BindWechatDialog(v2_0)).P();
                        return;
                    }
                } else {
                }
            case 615463784:
                if (v10_1.equals("上传日志")) {
                    boolean v10_11 = new android.content.Intent(this.requireContext(), com.yunke.helper.ui.mine.ProblemFeedbackActivity);
                    v10_11.putExtra("setting", 1);
                    this.startActivity(v10_11);
                    return;
                } else {
                }
            case 641296310:
                if (v10_1.equals("关于我们")) {
                    com.yunke.helper.ui.mine.AboutUsActivity.P(this.requireActivity());
                    return;
                } else {
                }
            case 650677940:
                if (v10_1.equals("切换企业")) {
                    boolean v10_6 = new android.content.Intent();
                    v10_6.setClass(this.requireActivity(), com.yunke.helper.ui.login.SwitchEnterpriseActivity);
                    v10_6.putExtra("userId", com.yunke.common.i.d().getUserId());
                    v10_6.putExtra("phone", com.yunke.common.i.d().getPhone());
                    v10_6.putExtra("type", 1);
                    this.startActivity(v10_6);
                    return;
                } else {
                }
            case 662500384:
                if ((v10_1.equals("功能介绍")) && (com.yunke.common.net.PrivateDomainAddress.a.a())) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.u().I().getValue(), Boolean.TRUE)) {
                        boolean v10_46;
                        boolean v10_45 = ((com.yunke.common.net.entity.VipInfoEntity) this.u().P().getValue());
                        if (!v10_45) {
                            v10_46 = 0;
                        } else {
                            v10_46 = v10_45.getIsVip();
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_46, "1")) {
                            v2_1 = 0;
                        }
                    } else {
                        v2_1 = 2;
                    }
                    boolean v10_2 = new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.web.WebActivity);
                    v10_2.putExtra("title", "功能介绍");
                    String v1_2 = com.yunke.login.m1.a().getToken();
                    long v3_1 = System.currentTimeMillis();
                    StringBuilder v5_1 = new StringBuilder();
                    v5_1.append("http://wxz.weitanzhen.com/website/memvershipTable?userId=");
                    v5_1.append(com.yunke.login.m1.a().userId);
                    v5_1.append("&token=");
                    v5_1.append(v1_2);
                    v5_1.append("&vip=");
                    v5_1.append(v2_1);
                    v5_1.append("&appId=wxbd48fb67ef313a1f&time=");
                    v5_1.append(v3_1);
                    v10_2.putExtra("url", v5_1.toString());
                    this.startActivity(v10_2);
                    return;
                } else {
                }
            case 696631938:
                if (v10_1.equals("在线客服")) {
                    com.yunke.helper.task.m4.l2(this.requireActivity(), this.u().J(), "", "", com.yunke.helper.utils.k.c(), -1, 1, 1, 1);
                    return;
                } else {
                }
            case 868374761:
                if (v10_1.equals("注销账户")) {
                    this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.mine.UnsubscribeActivity));
                    return;
                } else {
                }
            case 877093860:
                if (v10_1.equals("清除缓存")) {
                    this.s();
                    return;
                } else {
                }
            case 897790496:
                if (v10_1.equals("版本更新")) {
                    com.yunke.helper.util.f.a("暂无新版本!");
                    return;
                } else {
                }
            case 1178914608:
                if (v10_1.equals("隐私协议")) {
                    com.yunke.common.module.web.WebActivity.O(this.requireActivity(), com.yunke.common.net.d.e(), "隐私政策");
                    return;
                } else {
                }
            default:
        }
        return;
    }

    private final void x()
    {
        this.v().h(this.u().X());
        this.v().i(com.yunke.helper.utils.k.c());
        return;
    }

    private final void y()
    {
        this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.materialHome.PersonalInformationActivity));
        return;
    }

    private final void z()
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.u().N().getValue(), Boolean.FALSE)) {
            androidx.fragment.app.FragmentActivity v0_1 = this.requireActivity();
            android.content.Intent v1_1 = new android.content.Intent();
            v1_1.putExtra("type", "2");
            v1_1.setClass(this.requireActivity(), com.yunke.helper.ui.web.PayVipWebView);
            v0_1.startActivity(v1_1);
        }
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p7, android.view.ViewGroup p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "inflater");
        androidx.compose.runtime.internal.ComposableLambda v7_9 = this.requireActivity().getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_9, "requireActivity().window.decorView");
        v7_9.setSystemUiVisibility(9472);
        this.requireActivity().getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        android.content.Context v1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext()");
        androidx.compose.ui.platform.ComposeView v0_1 = new androidx.compose.ui.platform.ComposeView(v1, 0, 0, 6, 0);
        v0_1.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-2132879004, 1, new com.yunke.helper.ui.newMain.frag.NewMineFragment$onCreateView$1$1(this)));
        return v0_1;
    }

    public void onHiddenChanged(boolean p1)
    {
        super.onHiddenChanged(p1);
        if (!p1) {
            this.x();
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        if (!this.isHidden()) {
            this.x();
        }
        return;
    }

    public void onViewCreated(android.view.View p4, android.os.Bundle p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        super.onViewCreated(p4, p5);
        com.yunke.helper.ui.newMain.frag.NewMineFragment$onViewCreated$syncVip$1 v4_2 = new com.yunke.helper.ui.newMain.frag.NewMineFragment$onViewCreated$syncVip$1(this);
        this.u().P().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.newMain.frag.NewMineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.newMain.frag.NewMineFragment$onViewCreated$1(v4_2)));
        this.u().q().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.newMain.frag.NewMineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.newMain.frag.NewMineFragment$onViewCreated$2(v4_2)));
        this.u().N().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.newMain.frag.NewMineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.newMain.frag.NewMineFragment$onViewCreated$3(v4_2)));
        v4_2.invoke();
        return;
    }
}
