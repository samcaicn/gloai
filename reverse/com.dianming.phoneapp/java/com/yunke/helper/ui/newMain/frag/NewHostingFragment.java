package com.yunke.helper.ui.newMain.frag;
public final class NewHostingFragment extends com.yunke.helper.ui.base.BaseFragment {
    private static final com.yunke.helper.ui.newMain.frag.NewHostingFragment$Companion e = None;
    public static final int f = 0;
    private static final long g = 2000;
    private final kotlin.Lazy b;
    private final kotlin.Lazy c;
    private long d;

    static NewHostingFragment()
    {
        com.yunke.helper.ui.newMain.frag.NewHostingFragment.e = new com.yunke.helper.ui.newMain.frag.NewHostingFragment$Companion(0);
        com.yunke.helper.ui.newMain.frag.NewHostingFragment.f = 8;
        return;
    }

    public NewHostingFragment()
    {
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel), new com.yunke.helper.ui.newMain.frag.NewHostingFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.newMain.frag.NewHostingFragment$special$$inlined$activityViewModels$default$2(this));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainShareViewModel), new com.yunke.helper.ui.newMain.frag.NewHostingFragment$special$$inlined$activityViewModels$default$3(this), new com.yunke.helper.ui.newMain.frag.NewHostingFragment$special$$inlined$activityViewModels$default$4(this));
        return;
    }

    private final void A(String p3)
    {
        Class v3_2;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "小红书")) {
            v3_2 = com.yunke.helper.ui.tiktok.TokerRecordActivity;
        } else {
            v3_2 = com.yunke.helper.ui.xhs.XiaoHongShuRecordActivity;
        }
        this.startActivity(new android.content.Intent(this.requireContext(), v3_2));
        return;
    }

    private final void B()
    {
        if (!this.J()) {
            android.content.Intent v0_2 = new android.content.Intent();
            v0_2.putExtra("type", "2");
            v0_2.setClass(this.requireActivity(), com.yunke.helper.ui.web.PayVipWebView);
            this.startActivity(v0_2);
            return;
        } else {
            return;
        }
    }

    private final void C(String p3)
    {
        android.content.Context v3_3;
        android.content.Intent v0_1 = new android.content.Intent();
        android.content.Context v3_2 = kotlin.text.StringsKt.toIntOrNull(p3);
        if (v3_2 == null) {
            v3_3 = 0;
        } else {
            v3_3 = v3_2.intValue();
        }
        v0_1.putExtra("id", v3_3);
        v0_1.setClass(this.requireContext(), com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity);
        this.startActivity(v0_1);
        return;
    }

    private final void D()
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel v0_0 = System.currentTimeMillis();
        if ((v0_0 - this.d) >= 2000) {
            this.d = v0_0;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) this.w().q().getValue()).o(), Boolean.TRUE)) {
                if (this.y(1)) {
                    if (((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) this.w().q().getValue()).l().length() != 0) {
                        this.w().v();
                        return;
                    } else {
                        com.yunke.common.util.a.b(this.requireContext(), "请先选择数智员工");
                        return;
                    }
                } else {
                    return;
                }
            } else {
                this.w().n();
                return;
            }
        } else {
            com.yunke.common.util.a.b(this.requireContext(), "操作过于频繁，请稍后再试");
            return;
        }
    }

    private final void E(String p2, boolean p3)
    {
        com.yunke.helper.task.m4.q4(0, p2, p3);
        return;
    }

    private final void F(com.yunke.repository.db.table.AppInstanceModel p8, String p9)
    {
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.ui.newMain.frag.NewHostingFragment$openWxSearchNickNameMore$1(p8, this, p9, 0), 3, 0);
        return;
    }

    private final void G()
    {
        this.w().y();
        return;
    }

    private final void H(int p5)
    {
        com.lxj.xpopup.XPopup$Builder v0_1 = new com.lxj.xpopup.XPopup$Builder(this.requireActivity());
        androidx.fragment.app.FragmentActivity v2 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireActivity()");
        v0_1.r(new com.yunke.helper.dialog.AiPointReminderDialog(v2, p5).a0(new com.yunke.helper.ui.newMain.frag.NewHostingFragment$showAiDialog$1(this))).P();
        return;
    }

    private final void I(int p5)
    {
        com.lxj.xpopup.XPopup$Builder v0_1 = new com.lxj.xpopup.XPopup$Builder(this.requireActivity());
        androidx.fragment.app.FragmentActivity v2 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireActivity()");
        v0_1.r(new com.yunke.helper.dialog.EnterpriseVipDialog(v2, p5)).P();
        return;
    }

    private final boolean J()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.v().N().getValue(), Boolean.TRUE)) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(this.v().I().getValue(), Boolean.FALSE)) {
                this.H(6);
                return 1;
            }
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual("smartHosting", this.v().q().getValue())) {
                int v2_3 = 8;
                if ((!kotlin.jvm.internal.Intrinsics.areEqual("standard", this.v().q().getValue())) && (kotlin.jvm.internal.Intrinsics.areEqual("senior", this.v().q().getValue()))) {
                    v2_3 = 9;
                }
                this.I(v2_3);
                return 1;
            }
        }
        return 0;
    }

    public static final synthetic void m(com.yunke.helper.ui.newMain.frag.NewHostingFragment p0)
    {
        p0.u();
        return;
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel n(com.yunke.helper.ui.newMain.frag.NewHostingFragment p0)
    {
        return p0.v();
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel o(com.yunke.helper.ui.newMain.frag.NewHostingFragment p0)
    {
        return p0.w();
    }

    public static final synthetic void p(com.yunke.helper.ui.newMain.frag.NewHostingFragment p0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p1)
    {
        p0.z(p1);
        return;
    }

    public static final synthetic void q(com.yunke.helper.ui.newMain.frag.NewHostingFragment p0, String p1)
    {
        p0.A(p1);
        return;
    }

    public static final synthetic void r(com.yunke.helper.ui.newMain.frag.NewHostingFragment p0, String p1)
    {
        p0.C(p1);
        return;
    }

    public static final synthetic void s(com.yunke.helper.ui.newMain.frag.NewHostingFragment p0)
    {
        p0.D();
        return;
    }

    public static final synthetic void t(com.yunke.helper.ui.newMain.frag.NewHostingFragment p0, String p1, boolean p2)
    {
        p0.E(p1, p2);
        return;
    }

    private final void u()
    {
        com.hjq.window.n.m("task_execute_log");
        com.hjq.window.n.J("task_execute_log");
        com.hjq.window.n.m("task_execute_suspend");
        com.hjq.window.n.J("task_execute_suspend");
        com.hjq.window.n.m("script_task_cancel");
        com.hjq.window.n.J("script_task_cancel");
        com.hjq.window.n.m("msg_deposit_ai");
        com.hjq.window.n.J("msg_deposit_ai");
        com.yunke.helper.script.Script.a.y(0);
        return;
    }

    private final com.yunke.helper.ui.home.viewmodel.MainShareViewModel v()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainShareViewModel) this.c.getValue());
    }

    private final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel w()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel) this.b.getValue());
    }

    private final void x()
    {
        com.yunke.helper.ui.newMain.frag.NewHostingFragment$initShareBridge$syncGate$1 v0_1 = new com.yunke.helper.ui.newMain.frag.NewHostingFragment$initShareBridge$syncGate$1(this);
        this.v().I().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.newMain.frag.NewHostingFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.newMain.frag.NewHostingFragment$initShareBridge$1(v0_1)));
        this.v().q().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.newMain.frag.NewHostingFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.newMain.frag.NewHostingFragment$initShareBridge$2(v0_1)));
        this.v().N().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.newMain.frag.NewHostingFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.newMain.frag.NewHostingFragment$initShareBridge$3(v0_1)));
        this.v().P().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.newMain.frag.NewHostingFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.newMain.frag.NewHostingFragment$initShareBridge$4(this, v0_1)));
        v0_1.invoke();
        return;
    }

    private final boolean y(boolean p5)
    {
        if (((p5 == null) || ((com.hjq.permissions.g0.j(this.requireContext(), new String[] {"android.permission.SYSTEM_ALERT_WINDOW"}))) && (com.hjq.permissions.g0.j(this.requireContext(), new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"}))))) && (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0()))) {
            if (this.v().Y()) {
                return 1;
            } else {
                return 0;
            }
        } else {
            if (p5 != null) {
                androidx.fragment.app.FragmentActivity v2_5 = Boolean.FALSE;
                com.lxj.xpopup.core.BasePopupView v5_7 = new com.lxj.xpopup.XPopup$Builder(this.requireActivity()).M(v2_5).N(v2_5).Z(1);
                androidx.fragment.app.FragmentActivity v2_7 = this.requireActivity();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "requireActivity()");
                v5_7.r(new com.yunke.helper.dialog.PermissionDialog(v2_7)).P();
            }
            return 0;
        }
    }

    private final void z(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p5)
    {
        if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            if (!android.text.TextUtils.isEmpty(p5.X())) {
                kotlin.Unit v0_6;
                String v3_0 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "requireContext()");
                kotlin.Unit v0_5 = com.yunke.repository.db.AppDB.Companion.get(v3_0).getAppInstanceDao().getAccountsByCategorySelectOnly("微信", p5.X());
                if (v0_5 == null) {
                    v0_6 = 0;
                } else {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_5.getAccount(), p5.X())) {
                        this.E(p5.N(), 1);
                    } else {
                        this.F(v0_5, p5.N());
                    }
                    v0_6 = kotlin.Unit.INSTANCE;
                }
                if (v0_6 == null) {
                    this.E(p5.N(), 1);
                }
                return;
            } else {
                this.E(p5.N(), 1);
                return;
            }
        } else {
            kotlin.Unit v0_10 = Boolean.FALSE;
            String v5_7 = new com.lxj.xpopup.XPopup$Builder(this.requireContext()).M(v0_10).N(v0_10).Z(1);
            android.content.Context v2_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext()");
            v5_7.r(new com.yunke.helper.dialog.PermissionDialog(v2_1)).P();
            return;
        }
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
        v0_1.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(115895590, 1, new com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1(this)));
        return v0_1;
    }

    public void onHiddenChanged(boolean p1)
    {
        super.onHiddenChanged(p1);
        if (!p1) {
            this.G();
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        if (!this.isHidden()) {
            this.G();
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        String v2_9 = com.yunke.common.utils.b0.h("KEY_GET_MORE_APP_INFO_OLD_HISTORY", "");
        com.yunke.common.utils.b0.s("KEY_GET_MORE_APP_INFO_OLD_HISTORY", "has");
        if (android.text.TextUtils.isEmpty(v2_9)) {
            int v3_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
            String v2_5 = com.yunke.repository.db.AppDB.Companion.get(v3_1).getAppInstanceDao().getAccountsAll();
            if ((v2_5 == null) || (v2_5.isEmpty())) {
                com.yunke.common.utils.b0.p("KEY_GET_MORE_APP_INFO", 1);
            }
        }
        this.x();
        return;
    }
}
