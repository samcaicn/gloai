package com.yunke.home.ui.newai.dataset;
public final class KnowledgeBaseDetailFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public final com.yunke.home.ui.newai.adapter.DocumentListAdapter e;
    public com.yunke.home.model.response.Dataset f;

    public KnowledgeBaseDetailFragment()
    {
        com.yunke.home.ui.newai.adapter.DocumentListAdapter v0_5 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel), new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment$special$$inlined$viewModels$default$3(v0_5), new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment$special$$inlined$viewModels$default$4(0, v0_5), new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment$special$$inlined$viewModels$default$5(this, v0_5));
        this.e = new com.yunke.home.ui.newai.adapter.DocumentListAdapter();
        return;
    }

    public static synthetic void J(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment p0, com.yunke.home.model.response.Document p1, String p2, android.content.DialogInterface p3, int p4)
    {
        com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment.P(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment p0, String p1, android.os.Bundle p2)
    {
        com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment.O(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.model.response.Dataset L(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment p0)
    {
        return p0.f;
    }

    private final void N()
    {
        this.getChildFragmentManager().setFragmentResultListener("document_option_request_delete", this.getViewLifecycleOwner(), new com.yunke.home.ui.newai.dataset.f(this));
        this.M().g().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment$b(new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment$subscribeData$2(this)));
        androidx.lifecycle.LiveData v0_3 = this.M().f();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment$b v4_1 = new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment$b;
        v4_1(new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment$subscribeData$3(this));
        v0_3.observe(v1_1, v4_1);
        return;
    }

    public static final void O(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment p4, String p5, android.os.Bundle p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "bundle");
        String v5_5 = ((com.yunke.home.model.response.Document) p6.getParcelable("document"));
        if (v5_5 != null) {
            int v6_1 = p4.f;
            if (v6_1 != 0) {
                int v6_2 = v6_1.getId();
                if (v6_2 != 0) {
                    android.app.AlertDialog$Builder v0_4 = new android.app.AlertDialog$Builder(p4.requireContext()).setTitle("删除文档");
                    com.yunke.home.ui.newai.dataset.g v1_2 = v5_5.getTitle();
                    StringBuilder v2_1 = new StringBuilder();
                    v2_1.append("确定要删除「");
                    v2_1.append(v1_2);
                    v2_1.append("」吗？");
                    v0_4.setMessage(v2_1.toString()).setPositiveButton("删除", new com.yunke.home.ui.newai.dataset.g(p4, v5_5, v6_2)).setNegativeButton("取消", 0).show();
                }
            }
        }
        return;
    }

    public static final void P(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment p0, com.yunke.home.model.response.Document p1, String p2, android.content.DialogInterface p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$doc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$datasetId");
        p0.M().e(p1, p2);
        return;
    }

    private final void initView()
    {
        String v0_0 = this.f;
        if (v0_0 != null) {
            ((com.yunke.home.databinding.FragmentKnowledgeBaseDetailBinding) this.getVb()).titleBar.H(v0_0.getName());
        }
        ((com.yunke.home.databinding.FragmentKnowledgeBaseDetailBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment$a(this));
        android.widget.ImageView v1_2 = ((com.yunke.home.databinding.FragmentKnowledgeBaseDetailBinding) this.getVb()).ivCreateDoc;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "ivCreateDoc");
        x.c.n(v1_2, 0, new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment$initView$3(this), 1, 0);
        return;
    }

    public void C()
    {
        super.C();
        String v0_0 = this.f;
        if (v0_0 != null) {
            this.M().i(v0_0.getId());
        }
        return;
    }

    public s.b F(android.view.View p9, android.os.Bundle p10)
    {
        com.yunke.home.databinding.FragmentKnowledgeBaseDetailBinding v9_9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "view");
        com.yunke.home.databinding.FragmentKnowledgeBaseDetailBinding v9_6 = this.getArguments();
        if (v9_6 == null) {
            v9_9 = 0;
        } else {
            v9_9 = ((com.yunke.home.model.response.Dataset) v9_6.getParcelable("key_dataset"));
        }
        this.f = v9_9;
        com.yunke.home.databinding.FragmentKnowledgeBaseDetailBinding v9_3 = ((com.yunke.home.databinding.FragmentKnowledgeBaseDetailBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "baseListLayout");
        v9_3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        this.e.C(new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment$provideListImplementation$1(this));
        this.e.B(new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment$provideListImplementation$2(this));
        com.yunke.home.ui.newai.adapter.DocumentListAdapter v2 = this.e;
        androidx.recyclerview.widget.RecyclerView v3 = ((com.yunke.home.databinding.FragmentKnowledgeBaseDetailBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v2, v3, 0, 0, 8, 0);
    }

    public final com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel M()
    {
        return ((com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel) this.d.getValue());
    }

    public void onResume()
    {
        super.onResume();
        String v0_0 = this.f;
        if (v0_0 != null) {
            this.M().i(v0_0.getId());
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.initView();
        this.N();
        String v2_2 = this.f;
        if (v2_2 != null) {
            this.M().i(v2_2.getId());
        }
        return;
    }
}
