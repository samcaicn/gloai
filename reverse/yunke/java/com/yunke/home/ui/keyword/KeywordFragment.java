package com.yunke.home.ui.keyword;
public final class KeywordFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public com.yunke.home.ui.dialog.AddKeywordDialog e;
    public final kotlin.c f;

    public KeywordFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_6 = kotlin.d.b(v1, new com.yunke.home.ui.keyword.KeywordFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.keyword.KeywordFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.keyword.KeyWordViewModel), new com.yunke.home.ui.keyword.KeywordFragment$special$$inlined$viewModels$default$3(v0_6), new com.yunke.home.ui.keyword.KeywordFragment$special$$inlined$viewModels$default$4(0, v0_6), new com.yunke.home.ui.keyword.KeywordFragment$special$$inlined$viewModels$default$5(this, v0_6));
        this.f = kotlin.d.b(v1, new com.yunke.home.ui.keyword.KeywordFragment$adapter$2(this));
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.keyword.KeywordFragment p0, com.yunke.home.model.db.table.KeywordEntity p1)
    {
        p0.O(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.keyword.KeywordAdapter K(com.yunke.home.ui.keyword.KeywordFragment p0)
    {
        return p0.P();
    }

    public static final synthetic com.yunke.home.ui.dialog.AddKeywordDialog L(com.yunke.home.ui.keyword.KeywordFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.home.ui.keyword.KeyWordViewModel M(com.yunke.home.ui.keyword.KeywordFragment p0)
    {
        return p0.Q();
    }

    public static final synthetic void N(com.yunke.home.ui.keyword.KeywordFragment p0)
    {
        p0.S();
        return;
    }

    private final void R()
    {
        ((com.yunke.home.databinding.FragmentKeywordManageBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.keyword.KeywordFragment$c(this));
        String v0_1 = ((com.yunke.home.databinding.FragmentKeywordManageBinding) this.getVb()).baseListLayout;
        v0_1.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        long v2_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
        v0_1.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_1, 10)));
        androidx.constraintlayout.widget.ConstraintLayout v1_4 = ((com.yunke.home.databinding.FragmentKeywordManageBinding) this.getVb()).clBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "clBottom");
        x.c.n(v1_4, 0, new com.yunke.home.ui.keyword.KeywordFragment$setupViews$3(this), 1, 0);
        return;
    }

    private final void S()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        com.yunke.home.ui.dialog.AddKeywordDialog v0_1 = new com.yunke.home.ui.dialog.AddKeywordDialog(v1_3, "添加关键词");
        v0_1.U(new com.yunke.home.ui.keyword.KeywordFragment$d(this));
        this.e = v0_1;
        new y1.a$a(this.requireContext()).p(Boolean.TRUE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void T()
    {
        this.Q().g().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.keyword.KeywordFragment$b(new com.yunke.home.ui.keyword.KeywordFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.Q().e();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.keyword.KeywordFragment$b v4_1 = new com.yunke.home.ui.keyword.KeywordFragment$b;
        v4_1(new com.yunke.home.ui.keyword.KeywordFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public void C()
    {
        super.C();
        this.Q().f();
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.keyword.KeywordAdapter v1 = this.P();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentKeywordManageBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final void O(com.yunke.home.model.db.table.KeywordEntity p5)
    {
        com.yunke.home.ui.keyword.KeywordFragment$a v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        String v2_2 = this.getString(com.yunke.home.R$string.dialog_title_delete_msg);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_2, "确定删除关键词？", v2_2);
        v0_1.S(new com.yunke.home.ui.keyword.KeywordFragment$a(this, p5));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public final com.yunke.home.ui.keyword.KeywordAdapter P()
    {
        return ((com.yunke.home.ui.keyword.KeywordAdapter) this.f.getValue());
    }

    public final com.yunke.home.ui.keyword.KeyWordViewModel Q()
    {
        return ((com.yunke.home.ui.keyword.KeyWordViewModel) this.d.getValue());
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        return;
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
        this.R();
        this.T();
        return;
    }
}
