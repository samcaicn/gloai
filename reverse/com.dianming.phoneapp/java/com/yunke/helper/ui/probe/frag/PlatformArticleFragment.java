package com.yunke.helper.ui.probe.frag;
public final class PlatformArticleFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int f = 8;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.probe.adapter.ArticleAdapter c;
    private com.yunke.helper.ui.databinding.FragmentPlatformArticleBinding d;
    private com.chad.library.adapter.base.listener.OnItemClickListener e;

    static PlatformArticleFragment()
    {
        return;
    }

    public PlatformArticleFragment()
    {
        com.yunke.helper.ui.probe.frag.a v0_4 = new com.yunke.helper.ui.probe.frag.PlatformArticleFragment$special$$inlined$viewModels$default$1(this);
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.probe.viewmodel.ArticleViewModel), new com.yunke.helper.ui.probe.frag.PlatformArticleFragment$special$$inlined$viewModels$default$2(v0_4), new com.yunke.helper.ui.probe.frag.PlatformArticleFragment$special$$inlined$viewModels$default$3(v0_4, this));
        this.e = new com.yunke.helper.ui.probe.frag.a(this);
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.probe.frag.PlatformArticleFragment p0)
    {
        com.yunke.helper.ui.probe.frag.PlatformArticleFragment.u(p0);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.probe.frag.PlatformArticleFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.probe.frag.PlatformArticleFragment.w(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentPlatformArticleBinding o(com.yunke.helper.ui.probe.frag.PlatformArticleFragment p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.probe.adapter.ArticleAdapter p(com.yunke.helper.ui.probe.frag.PlatformArticleFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.probe.viewmodel.ArticleViewModel q(com.yunke.helper.ui.probe.frag.PlatformArticleFragment p0)
    {
        return p0.s();
    }

    private final void r()
    {
        com.yunke.helper.utils.MutableLiveDataStatus v0_3 = this.s().b();
        androidx.fragment.app.FragmentActivity v1_1 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireActivity()");
        v0_3.observeStatus(v1_1, new com.yunke.helper.ui.probe.frag.PlatformArticleFragment$bindLiveData$1(this));
        this.s().b().observe(this.requireActivity(), new com.yunke.helper.ui.probe.frag.PlatformArticleFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.probe.frag.PlatformArticleFragment$bindLiveData$2(this)));
        return;
    }

    private final com.yunke.helper.ui.probe.viewmodel.ArticleViewModel s()
    {
        return ((com.yunke.helper.ui.probe.viewmodel.ArticleViewModel) this.b.getValue());
    }

    private final void t()
    {
        com.yunke.view.PTRefresh v0_1 = new com.yunke.helper.ui.probe.adapter.ArticleAdapter();
        this.c = v0_1;
        v0_1.setAnimationEnable(1);
        com.yunke.view.PTRefresh v0_2 = this.c;
        com.yunke.helper.ui.databinding.FragmentPlatformArticleBinding v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setOnItemClickListener(this.e);
        com.yunke.view.PTRefresh v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        com.yunke.view.PTRefresh v0_4 = this.d;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rvArticle.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireActivity()));
        com.yunke.view.PTRefresh v0_7 = new androidx.recyclerview.widget.DividerItemDecoration(this.requireActivity(), 1);
        com.yunke.helper.ui.probe.frag.b v1_2 = androidx.core.content.ContextCompat.getDrawable(this.requireActivity(), 2131232647);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0_7.setDrawable(v1_2);
        com.yunke.helper.ui.probe.frag.b v1_3 = this.d;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.rvArticle.addItemDecoration(v0_7);
        com.yunke.view.PTRefresh v0_8 = this.d;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        com.yunke.view.PTRefresh v0_9 = v0_8.rvArticle;
        com.yunke.helper.ui.probe.frag.b v1_5 = this.c;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_5 = 0;
        }
        v0_9.setAdapter(v1_5);
        com.yunke.view.PTRefresh v0_10 = this.d;
        if (v0_10 != null) {
            v3 = v0_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.srlArticle.setOnRefreshListener(new com.yunke.helper.ui.probe.frag.b(this));
        return;
    }

    private static final void u(com.yunke.helper.ui.probe.frag.PlatformArticleFragment p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.helper.ui.probe.viewmodel.ArticleViewModel.d(p3.s(), 0, 1, 0);
        return;
    }

    private static final void w(com.yunke.helper.ui.probe.frag.PlatformArticleFragment p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 1>");
        android.content.Intent v2_1 = new android.content.Intent(p1.requireActivity(), com.yunke.helper.ui.web.ProbeWebActivity);
        String v3_1 = p1.c;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_1 = 0;
        }
        v2_1.putExtra("id", ((com.yunke.common.net.entity.ArticleInfoEntity) v3_1.getData().get(p4)).getId());
        v2_1.putExtra("type", 1);
        p1.startActivity(v2_1);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        com.yunke.view.PTRefresh v1_2 = com.yunke.helper.ui.databinding.FragmentPlatformArticleBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.d = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        com.yunke.view.PTRefresh v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onDestroyView()
    {
        super.onDestroyView();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.s().extras(this.getArguments());
        this.t();
        this.r();
        return;
    }

    public final com.yunke.helper.ui.probe.frag.PlatformArticleFragment v(com.yunke.common.net.entity.NameIdEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "articleItem");
        com.yunke.helper.ui.probe.frag.PlatformArticleFragment v1_1 = new com.yunke.helper.ui.probe.frag.PlatformArticleFragment();
        android.os.Bundle v2_1 = new android.os.Bundle();
        v2_1.putParcelable("articleItem", p4);
        v1_1.setArguments(v2_1);
        return v1_1;
    }
}
