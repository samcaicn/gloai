package com.yunke.helper.ui.wxWindows.scriptLibrary.fragment;
public final class ScriptLibraryFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.FragmentScriptLibraryBinding b;
    private com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter c;
    private final kotlin.Lazy d;
    private final kotlin.Lazy e;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener f;

    static ScriptLibraryFragment()
    {
        return;
    }

    public ScriptLibraryFragment()
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.b v0_4 = new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment$special$$inlined$viewModels$default$1(this);
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel), new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment$special$$inlined$viewModels$default$2(v0_4), new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment$special$$inlined$viewModels$default$3(v0_4, this));
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel), new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment$special$$inlined$activityViewModels$default$2(this));
        this.f = new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.b(this);
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment p0)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment.x(p0);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment.z(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentScriptLibraryBinding o(com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter p(com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel q(com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment p0)
    {
        return p0.t();
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel r(com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment p0)
    {
        return p0.u();
    }

    private final com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel t()
    {
        return ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel) this.d.getValue());
    }

    private final com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel u()
    {
        return ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel) this.e.getValue());
    }

    private final void v()
    {
        this.t().f().observeStatus(this, new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment$initLiveData$1(this));
        this.t().f().observe(this, new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment$initLiveData$2(this)));
        this.u().m().observe(this, new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment$initLiveData$3(this)));
        return;
    }

    private final void w()
    {
        this.c = new com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter();
        com.yunke.view.PTRefresh v0_5 = this.b;
        com.yunke.helper.ui.databinding.FragmentScriptLibraryBinding v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext(), 1, 0));
        com.yunke.view.PTRefresh v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.yunke.view.PTRefresh v0_3 = v0_2.rv;
        com.chad.library.adapter.base.listener.OnItemChildClickListener v3_2 = this.c;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_2 = 0;
        }
        v0_3.setAdapter(v3_2);
        com.yunke.view.PTRefresh v0_4 = this.c;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.addChildClickViewIds(new int[] {2131362348, 2131362365, 2131362606, 2131362329, 2131362356}));
        com.yunke.view.PTRefresh v0_6 = this.c;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        v0_6.setOnItemChildClickListener(this.f);
        com.yunke.view.PTRefresh v0_7 = this.b;
        if (v0_7 != null) {
            v2 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.a(this));
        return;
    }

    private static final void x(com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.t().d(1);
        return;
    }

    private static final void z(com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment p4, com.chad.library.adapter.base.BaseQuickAdapter p5, android.view.View p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "view");
        Class v5_1 = p4.c;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5_1 = 0;
        }
        Class v5_4 = ((com.yunke.common.net.entity.ScriptLibraryEntity) v5_1.getData().get(p7));
        switch (p6.getId()) {
            case 2131362329:
                androidx.fragment.app.FragmentActivity v6_5 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a;
                if (v6_5.i(v5_4)) {
                    android.content.Context v4_3 = p4.requireActivity();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "requireActivity()");
                    v6_5.c(v4_3, v5_4);
                    return;
                } else {
                }
            case 2131362348:
                if (kotlin.jvm.internal.Intrinsics.areEqual(v5_4.getCompanyCode(), "personal")) {
                    androidx.fragment.app.FragmentActivity v6_4 = new com.lxj.xpopup.XPopup$Builder(p4.requireContext()).N(Boolean.FALSE);
                    androidx.fragment.app.FragmentActivity v1 = p4.requireActivity();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireActivity()");
                    v6_4.r(new com.yunke.helper.dialog.DeleteDialog(v1, "提示", "是否删除当前话术", "删除").a0(new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment$onItemChildClickListener$1$1(v5_4, p4))).P();
                    return;
                } else {
                }
            case 2131362356:
                androidx.fragment.app.FragmentActivity v6_12 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a;
                if (v6_12.j(v5_4)) {
                    android.content.Context v4_11 = p4.requireActivity();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_11, "requireActivity()");
                    v6_12.e(v4_11, v5_4);
                    return;
                } else {
                }
            case 2131362365:
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v5_4.getCompanyCode(), "personal")) && (!v5_4.isWindow())) {
                    androidx.fragment.app.FragmentActivity v6_11 = p4.requireActivity();
                    android.content.Intent v7_9 = new android.content.Intent();
                    v7_9.putExtra("entity", com.yunke.util.GsonUtils.a.d(v5_4));
                    Class v5_10 = ((String) p4.t().b().getValue());
                    if (v5_10 == null) {
                        v5_10 = "";
                    }
                    v7_9.putExtra("groupName", v5_10);
                    v7_9.putExtra("moneyGroupId", p4.t().c());
                    v7_9.setClass(p4.requireContext(), com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity);
                    v6_11.startActivity(v7_9);
                    return;
                } else {
                }
            case 2131362606:
                android.content.Intent v7_7 = p4.requireActivity();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_7, "requireActivity()");
                String v0_9 = ((String) p4.u().q().getValue());
                if (v0_9 == null) {
                    v0_9 = "0";
                }
                android.content.Context v4_7 = ((Integer) p4.u().p().getValue());
                if (v4_7 == null) {
                    v4_7 = Integer.valueOf(0);
                }
                com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a.k(v7_7, v5_4, v0_9, v4_7.intValue());
                return;
            default:
        }
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentScriptLibraryBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireContext()))");
        this.b = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onResume()
    {
        super.onResume();
        this.t().d(1);
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.t().extras(this.getArguments());
        this.w();
        this.v();
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener s()
    {
        return this.f;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }

    public final com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment y(int p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment v0_2 = new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putString("groupName", p5);
        v1_1.putInt("id", p4);
        v0_2.setArguments(v1_1);
        return v0_2;
    }
}
