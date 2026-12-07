package com.yunke.home.ui.alai.dataset;
public final class ALKnowledgeBaseDetailFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public final com.yunke.home.ui.newai.adapter.DocumentListAdapter e;
    public com.yunke.home.model.response.Dataset f;

    public ALKnowledgeBaseDetailFragment()
    {
        com.yunke.home.ui.newai.adapter.DocumentListAdapter v0_5 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel), new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$special$$inlined$viewModels$default$3(v0_5), new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$special$$inlined$viewModels$default$4(0, v0_5), new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$special$$inlined$viewModels$default$5(this, v0_5));
        this.e = new com.yunke.home.ui.newai.adapter.DocumentListAdapter();
        return;
    }

    public static final synthetic com.yunke.home.model.response.Dataset J(com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel K(com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment p0)
    {
        return p0.L();
    }

    private final void M()
    {
        this.L().f().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$b(new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$subscribeData$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.L().e();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$b v4_1 = new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$b;
        v4_1(new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$subscribeData$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    private final void initView()
    {
        com.hjq.bar.TitleBar v0_0 = this.f;
        if (v0_0 != null) {
            ((com.yunke.home.databinding.FragmentKnowledgeBaseDetailBinding) this.getVb()).titleBar.H(v0_0.getName());
        }
        ((com.yunke.home.databinding.FragmentKnowledgeBaseDetailBinding) this.getVb()).ivCreateDoc.setVisibility(0);
        com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$a v1_1 = ((com.yunke.home.databinding.FragmentKnowledgeBaseDetailBinding) this.getVb()).ivCreateDoc;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "ivCreateDoc");
        x.c.n(v1_1, 0, new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$initView$2(this), 1, 0);
        ((com.yunke.home.databinding.FragmentKnowledgeBaseDetailBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$a(this));
        return;
    }

    public void C()
    {
        super.C();
        String v0_0 = this.f;
        if (v0_0 != null) {
            this.L().h(v0_0.getId());
        }
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        String v8_9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        String v8_8 = this.getArguments();
        if (v8_8 == null) {
            v8_9 = 0;
        } else {
            v8_9 = ((com.yunke.home.model.response.Dataset) v8_8.getParcelable("key_dataset"));
        }
        this.f = v8_9;
        ((com.yunke.home.databinding.FragmentKnowledgeBaseDetailBinding) this.getVb()).baseListLayout.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        this.e.B(new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$provideListImplementation$1(this));
        com.yunke.home.ui.newai.adapter.DocumentListAdapter v1 = this.e;
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentKnowledgeBaseDetailBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel L()
    {
        return ((com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel) this.d.getValue());
    }

    public void onResume()
    {
        super.onResume();
        String v0_0 = this.f;
        if (v0_0 != null) {
            this.L().h(v0_0.getId());
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.initView();
        this.M();
        String v2_2 = this.f;
        if (v2_2 != null) {
            this.L().h(v2_2.getId());
        }
        return;
    }
}
