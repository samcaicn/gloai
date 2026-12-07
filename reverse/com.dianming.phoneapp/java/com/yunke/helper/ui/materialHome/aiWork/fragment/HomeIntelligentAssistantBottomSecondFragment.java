package com.yunke.helper.ui.materialHome.aiWork.fragment;
public final class HomeIntelligentAssistantBottomSecondFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomSecondBinding b;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.DailyWorkSummaryAdapter c;
    private final kotlin.Lazy d;

    static HomeIntelligentAssistantBottomSecondFragment()
    {
        return;
    }

    public HomeIntelligentAssistantBottomSecondFragment()
    {
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainShareViewModel), new com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment$special$$inlined$activityViewModels$default$2(this));
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.r(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomSecondBinding n(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.adapter.DailyWorkSummaryAdapter o(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel p(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment p0)
    {
        return p0.q();
    }

    private final com.yunke.helper.ui.home.viewmodel.MainShareViewModel q()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainShareViewModel) this.d.getValue());
    }

    private static final void r(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v0_1 = p2.q();
        int v2_3 = p2.c;
        if (v2_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_3 = 0;
        }
        v0_1.G(1, v2_3.getData().size());
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_1 = com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomSecondBinding.inflate(p1, p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "inflate(inflater, container, false)");
        this.b = v1_1;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = v1_1.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.root");
        return v1_2;
    }

    public void onResume()
    {
        super.onResume();
        return;
    }

    public void onViewCreated(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        super.onViewCreated(p8, p9);
        this.c = new com.yunke.helper.ui.materialHome.aiWork.adapter.DailyWorkSummaryAdapter();
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v8_1 = this.b;
        com.yunke.helper.ui.materialHome.aiWork.adapter.DailyWorkSummaryAdapter v0_1 = 0;
        if (v8_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_1 = 0;
        }
        v8_1.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext(), 1, 0));
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v8_3 = this.b;
        if (v8_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_3 = 0;
        }
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v8_4 = v8_3.rv;
        com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment$sam$androidx_lifecycle_Observer$0 v1_2 = this.c;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_2 = 0;
        }
        v8_4.setAdapter(v1_2);
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v8_6 = this.c;
        if (v8_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v8_6 = 0;
        }
        v8_6.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.requireContext(), 2131233174, "暂无记录"));
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v8_8 = this.b;
        if (v8_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_8 = 0;
        }
        v8_8.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.materialHome.aiWork.fragment.s(this));
        this.q().F().observe(this, new com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment$onViewCreated$2(this)));
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v8_12 = this.q();
        int v9_5 = this.c;
        if (v9_5 != 0) {
            v0_1 = v9_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v8_12.G(1, v0_1.getData().size());
        return;
    }
}
