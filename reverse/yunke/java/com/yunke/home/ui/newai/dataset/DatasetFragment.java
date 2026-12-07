package com.yunke.home.ui.newai.dataset;
public final class DatasetFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public final com.yunke.home.ui.newai.adapter.DatasetAdapter e;
    public int f;
    public final int g;

    public DatasetFragment()
    {
        int v0_6 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.newai.dataset.DatasetFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.newai.dataset.DatasetFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.newai.dataset.DatesetViewModel), new com.yunke.home.ui.newai.dataset.DatasetFragment$special$$inlined$viewModels$default$3(v0_6), new com.yunke.home.ui.newai.dataset.DatasetFragment$special$$inlined$viewModels$default$4(0, v0_6), new com.yunke.home.ui.newai.dataset.DatasetFragment$special$$inlined$viewModels$default$5(this, v0_6));
        this.e = new com.yunke.home.ui.newai.adapter.DatasetAdapter();
        this.g = 50;
        return;
    }

    public static synthetic void J(com.yunke.home.ui.newai.dataset.DatasetFragment p0, String p1, android.os.Bundle p2)
    {
        com.yunke.home.ui.newai.dataset.DatasetFragment.Q(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.ui.newai.adapter.DatasetAdapter K(com.yunke.home.ui.newai.dataset.DatasetFragment p0)
    {
        return p0.e;
    }

    public static final synthetic int L(com.yunke.home.ui.newai.dataset.DatasetFragment p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.home.ui.newai.dataset.DatesetViewModel M(com.yunke.home.ui.newai.dataset.DatasetFragment p0)
    {
        return p0.O();
    }

    private final void N(com.yunke.home.model.response.Dataset p7, int p8)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.newai.dataset.DatasetFragment$deleteDataset$1(this, p7, p8, 0), 3, 0);
        return;
    }

    private final void P()
    {
        this.getChildFragmentManager().setFragmentResultListener("knowledge_base_option_request_delete", this.getViewLifecycleOwner(), new com.yunke.home.ui.newai.dataset.d(this));
        return;
    }

    public static final void Q(com.yunke.home.ui.newai.dataset.DatasetFragment p2, String p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "bundle");
        com.yunke.home.model.response.Dataset v3_4 = ((com.yunke.home.model.response.Dataset) p4.getParcelable("dataset"));
        if (v3_4 != null) {
            int v4_1 = p4.getInt("position", -1);
            if (v4_1 >= 0) {
                p2.N(v3_4, v4_1);
                return;
            }
        }
        return;
    }

    private final void R()
    {
        this.O().g().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.newai.dataset.DatasetFragment$b(new com.yunke.home.ui.newai.dataset.DatasetFragment$subscribeData$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.O().f();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.newai.dataset.DatasetFragment$b v4_1 = new com.yunke.home.ui.newai.dataset.DatasetFragment$b;
        v4_1(new com.yunke.home.ui.newai.dataset.DatasetFragment$subscribeData$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.FragmentNewAiEmployeesBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.newai.dataset.DatasetFragment$a(this));
        ((com.yunke.home.databinding.FragmentNewAiEmployeesBinding) this.getVb()).ivCreate.setVisibility(0);
        android.widget.ImageView v1_1 = ((com.yunke.home.databinding.FragmentNewAiEmployeesBinding) this.getVb()).ivCreate;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "ivCreate");
        x.c.n(v1_1, 0, new com.yunke.home.ui.newai.dataset.DatasetFragment$initView$2(this), 1, 0);
        return;
    }

    public void B()
    {
        super.B();
        this.f = (this.f + this.g);
        this.O().i(this.f, this.g);
        return;
    }

    public void C()
    {
        super.C();
        this.f = 0;
        this.O().j();
        return;
    }

    public s.b F(android.view.View p9, android.os.Bundle p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "view");
        com.yunke.home.databinding.FragmentNewAiEmployeesBinding v9_7 = ((com.yunke.home.databinding.FragmentNewAiEmployeesBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "baseListLayout");
        v9_7.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        this.e.B(new com.yunke.home.ui.newai.dataset.DatasetFragment$provideListImplementation$1(this));
        this.e.C(new com.yunke.home.ui.newai.dataset.DatasetFragment$provideListImplementation$2(this));
        com.yunke.home.ui.newai.adapter.DatasetAdapter v2 = this.e;
        androidx.recyclerview.widget.RecyclerView v3 = ((com.yunke.home.databinding.FragmentNewAiEmployeesBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v2, v3, 1, 0, 8, 0);
    }

    public final com.yunke.home.ui.newai.dataset.DatesetViewModel O()
    {
        return ((com.yunke.home.ui.newai.dataset.DatesetViewModel) this.d.getValue());
    }

    public void onResume()
    {
        super.onResume();
        this.c();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.initView();
        this.R();
        this.P();
        return;
    }
}
