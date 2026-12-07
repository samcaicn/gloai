package com.yunke.helper.ui.newMain.frag;
public final class NewHomeFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int e = 8;
    private final kotlin.Lazy b;
    private final kotlin.Lazy c;
    private long d;

    static NewHomeFragment()
    {
        return;
    }

    public NewHomeFragment()
    {
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainShareViewModel), new com.yunke.helper.ui.newMain.frag.NewHomeFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.newMain.frag.NewHomeFragment$special$$inlined$activityViewModels$default$2(this));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel), new com.yunke.helper.ui.newMain.frag.NewHomeFragment$special$$inlined$activityViewModels$default$3(this), new com.yunke.helper.ui.newMain.frag.NewHomeFragment$special$$inlined$activityViewModels$default$4(this));
        return;
    }

    private final com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel A()
    {
        return ((com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel) this.c.getValue());
    }

    private final com.yunke.helper.ui.home.viewmodel.MainShareViewModel B()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainShareViewModel) this.b.getValue());
    }

    private final void C(com.yunke.repository.model.AppADSettingModel p4)
    {
        if ((p4 != null) && (!p4.getPopup().isEmpty())) {
            android.content.Intent v0_3 = new android.content.Intent();
            v0_3.putExtra("data", com.yunke.util.GsonUtils.a.d(p4.getPopup().get(0)));
            v0_3.setClass(this.requireActivity(), com.yunke.helper.ui.materialHome.HomeADDialogSettingActivity);
            this.startActivity(v0_3);
            return;
        } else {
            return;
        }
    }

    private final void D()
    {
        com.yunke.helper.ui.newMain.NewMainActivity.p.b(this.getActivity(), com.yunke.helper.ui.newMain.screen.NewMainTab.g);
        return;
    }

    private final void E(com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel p8)
    {
        androidx.fragment.app.FragmentActivity v1 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireActivity()");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.k(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a, v1, p8.l(), p8.m(), 0, 8, 0);
        return;
    }

    private final void F(com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel p4)
    {
        androidx.fragment.app.FragmentActivity v1 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireActivity()");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.l(v1, p4.l(), p4.m());
        return;
    }

    private final void G(com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel p4)
    {
        androidx.fragment.app.FragmentActivity v1 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireActivity()");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.r(v1, p4.l(), p4.m());
        return;
    }

    private final void H()
    {
        this.startActivity(new android.content.Intent(this.requireContext(), com.yunke.helper.ui.materialHome.HomeMsgActivity));
        return;
    }

    private final void I(com.yunke.helper.ui.newMain.model.CommonFunctionItem p4)
    {
        android.content.Intent v0_3 = com.yunke.helper.utils.FunctionConfigHelper.a.c(p4.l());
        if (v0_3 != null) {
            this.startActivity(new android.content.Intent(this.requireContext(), com.yunke.helper.ui.function.FunctionActivity).putExtra("functionItem", v0_3));
            return;
        } else {
            this.startActivity(new android.content.Intent(this.requireContext(), p4.h()));
            return;
        }
    }

    private final void J()
    {
        com.yunke.helper.ui.newMain.NewMainActivity.p.b(this.getActivity(), com.yunke.helper.ui.newMain.screen.NewMainTab.e);
        return;
    }

    private final void K()
    {
        androidx.fragment.app.FragmentActivity v0 = this.getActivity();
        if (v0 != null) {
            com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v0);
            return;
        } else {
            return;
        }
    }

    private final void L(int p7, int p8)
    {
        com.yunke.helper.ui.newMain.model.CusListType v0_0 = com.yunke.helper.ui.newMain.model.HomeSegmentDef.values();
        int v1_0 = v0_0.length;
        int v2_0 = 0;
        String v3_1 = Integer.valueOf(0);
        while (v2_0 < v1_0) {
            Integer v4_1 = v0_0[v2_0];
            if (v4_1.ordinal() != p7) {
                v2_0++;
            }
            if (v4_1 != null) {
                com.yunke.helper.ui.newMain.CusListActivity$Companion v7_2 = kotlin.TuplesKt.to(v4_1, Integer.valueOf(p8));
                android.content.Context v8_1 = com.yunke.helper.ui.newMain.model.HomeSegmentDef.c;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_2, kotlin.TuplesKt.to(v8_1, v3_1))) {
                    com.yunke.helper.ui.newMain.model.CusListType v0_3 = com.yunke.helper.ui.newMain.model.HomeSegmentDef.d;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_2, kotlin.TuplesKt.to(v0_3, v3_1))) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_2, kotlin.TuplesKt.to(v8_1, Integer.valueOf(1)))) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_2, kotlin.TuplesKt.to(v8_1, Integer.valueOf(2)))) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_2, kotlin.TuplesKt.to(v0_3, Integer.valueOf(1)))) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v7_2, kotlin.TuplesKt.to(v0_3, Integer.valueOf(2)))) {
                                        android.content.Context v8_9 = this.requireContext();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_9, "requireContext()");
                                        com.yunke.helper.ui.newMain.CusListActivity.c.a(v8_9, com.yunke.helper.ui.newMain.model.CusListType.h);
                                    }
                                } else {
                                    android.content.Context v8_10 = this.requireContext();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_10, "requireContext()");
                                    com.yunke.helper.ui.newMain.CusListActivity.c.a(v8_10, com.yunke.helper.ui.newMain.model.CusListType.g);
                                    return;
                                }
                            } else {
                                android.content.Context v8_11 = this.requireContext();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_11, "requireContext()");
                                com.yunke.helper.ui.newMain.CusListActivity.c.a(v8_11, com.yunke.helper.ui.newMain.model.CusListType.f);
                                return;
                            }
                        } else {
                            android.content.Context v8_12 = this.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_12, "requireContext()");
                            com.yunke.helper.ui.newMain.CusListActivity.c.a(v8_12, com.yunke.helper.ui.newMain.model.CusListType.e);
                            return;
                        }
                    } else {
                        com.yunke.helper.ui.newMain.NewMainActivity.p.b(this.getActivity(), com.yunke.helper.ui.newMain.screen.NewMainTab.e);
                        return;
                    }
                } else {
                    com.yunke.helper.ui.newMain.NewMainActivity.p.b(this.getActivity(), com.yunke.helper.ui.newMain.screen.NewMainTab.e);
                    return;
                }
            }
            return;
        }
        v4_1 = 0;
    }

    private final void M()
    {
        android.content.Context v1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext()");
        com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$Companion.b(com.yunke.helper.ui.newMain.material.MaterialLibraryActivity.c, v1, 0, 2, 0);
        return;
    }

    private final void N()
    {
        this.A().j();
        if ((com.yunke.helper.utils.k.f()) && (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0()))) {
            com.yunke.util.j.c("wxz", "---权限失效，重新获取---");
            com.yunke.util.WorkPhonePermissionsUtil v0_2 = com.yunke.util.WorkPhonePermissionsUtil.a;
            android.content.Context v1_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext()");
            v0_2.d(v1_1);
            android.content.Context v1_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext()");
            v0_2.b(v1_2);
            android.content.Context v1_3 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext()");
            v0_2.c(v1_3);
            android.content.Context v1_4 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext()");
            v0_2.e(v1_4);
        }
        this.O();
        this.y();
        return;
    }

    private final void O()
    {
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.ui.newMain.frag.NewHomeFragment$workPhoneKeepAlive$1(this, 0), 3, 0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel m(com.yunke.helper.ui.newMain.frag.NewHomeFragment p0)
    {
        return p0.A();
    }

    public static final synthetic void n(com.yunke.helper.ui.newMain.frag.NewHomeFragment p0, com.yunke.repository.model.AppADSettingModel p1)
    {
        p0.C(p1);
        return;
    }

    public static final synthetic void o(com.yunke.helper.ui.newMain.frag.NewHomeFragment p0)
    {
        p0.D();
        return;
    }

    public static final synthetic void p(com.yunke.helper.ui.newMain.frag.NewHomeFragment p0, com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel p1)
    {
        p0.E(p1);
        return;
    }

    public static final synthetic void q(com.yunke.helper.ui.newMain.frag.NewHomeFragment p0, com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel p1)
    {
        p0.F(p1);
        return;
    }

    public static final synthetic void r(com.yunke.helper.ui.newMain.frag.NewHomeFragment p0, com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel p1)
    {
        p0.G(p1);
        return;
    }

    public static final synthetic void s(com.yunke.helper.ui.newMain.frag.NewHomeFragment p0)
    {
        p0.H();
        return;
    }

    public static final synthetic void t(com.yunke.helper.ui.newMain.frag.NewHomeFragment p0, com.yunke.helper.ui.newMain.model.CommonFunctionItem p1)
    {
        p0.I(p1);
        return;
    }

    public static final synthetic void u(com.yunke.helper.ui.newMain.frag.NewHomeFragment p0)
    {
        p0.J();
        return;
    }

    public static final synthetic void v(com.yunke.helper.ui.newMain.frag.NewHomeFragment p0)
    {
        p0.K();
        return;
    }

    public static final synthetic void w(com.yunke.helper.ui.newMain.frag.NewHomeFragment p0, int p1, int p2)
    {
        p0.L(p1, p2);
        return;
    }

    public static final synthetic void x(com.yunke.helper.ui.newMain.frag.NewHomeFragment p0)
    {
        p0.M();
        return;
    }

    private final void y()
    {
        int v0_0 = this.getActivity();
        if (v0_0 != 0) {
            com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel v1 = this.A();
            try {
                int v0_2 = kotlin.Result.constructor-impl(Boolean.valueOf(com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.c(v0_0)));
            } catch (int v0_3) {
                v0_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_3));
            }
            if (kotlin.Result.isFailure-impl(v0_2)) {
                v0_2 = Boolean.FALSE;
            }
            v1.p(((Boolean) v0_2).booleanValue());
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.ui.newMain.frag.NewHomeFragment$checkQx$2(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    private final void z(int p8)
    {
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v0_0 = com.yunke.helper.appwidget.WidgetActivity.a;
        if (!v0_0.a()) {
            if ((System.currentTimeMillis() - this.d) >= 10000) {
                String v1_2;
                if ((System.currentTimeMillis() - this.d) >= 3000) {
                    v1_2 = 0;
                } else {
                    v1_2 = 1;
                }
                long v3_3 = new StringBuilder();
                v3_3.append("ad====");
                v3_3.append(v1_2);
                com.yunke.util.j.a("LogIntercepto", v3_3.toString());
                this.d = System.currentTimeMillis();
                v0_0.b(0);
                this.B().f(p8);
                return;
            } else {
                return;
            }
        } else {
            v0_0.b(0);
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
        v0_1.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1671331916, 1, new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onCreateView$1$1(this)));
        return v0_1;
    }

    public void onHiddenChanged(boolean p1)
    {
        super.onHiddenChanged(p1);
        if (!p1) {
            this.N();
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        if (!this.isHidden()) {
            this.N();
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        androidx.lifecycle.MutableLiveData v2_3 = com.yunke.helper.ui.newMain.NewMainActivity.p;
        if (v2_3.a()) {
            com.yunke.util.j.a("MainActivity onCreate", "--------fragment");
            v2_3.c(0);
            this.z(0);
            this.B().x().observe(this, new com.yunke.helper.ui.newMain.frag.NewHomeFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onViewCreated$1(this)));
        }
        return;
    }
}
