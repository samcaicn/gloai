package com.yunke.home.ui.timbre;
public final class SpeakListFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public final com.yunke.home.ui.timbre.SpeakAdapter e;

    public SpeakListFragment()
    {
        com.yunke.home.ui.timbre.SpeakAdapter v0_5 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.timbre.SpeakListFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.timbre.SpeakListFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.timbre.MySpeakListViewModel), new com.yunke.home.ui.timbre.SpeakListFragment$special$$inlined$viewModels$default$3(v0_5), new com.yunke.home.ui.timbre.SpeakListFragment$special$$inlined$viewModels$default$4(0, v0_5), new com.yunke.home.ui.timbre.SpeakListFragment$special$$inlined$viewModels$default$5(this, v0_5));
        this.e = new com.yunke.home.ui.timbre.SpeakAdapter(0, 1, 0);
        return;
    }

    public static final synthetic com.yunke.home.ui.timbre.MySpeakListViewModel J(com.yunke.home.ui.timbre.SpeakListFragment p0)
    {
        return p0.M();
    }

    public static final synthetic void K(com.yunke.home.ui.timbre.SpeakListFragment p0, com.yunke.api.home.model.SpeakInfo p1)
    {
        p0.O(p1);
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.timbre.SpeakListFragment p0, com.yunke.api.home.model.SpeakInfo p1)
    {
        p0.P(p1);
        return;
    }

    private final void N()
    {
        ((com.yunke.home.databinding.FragmentTimbreSpeakListBinding) this.getVb()).baseListLayout.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        com.yunke.home.ui.timbre.SpeakAdapter v0_3 = ((com.yunke.home.databinding.FragmentTimbreSpeakListBinding) this.getVb()).baseListLayout;
        int v2_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
        v0_3.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 10)));
        ((com.yunke.home.databinding.FragmentTimbreSpeakListBinding) this.getVb()).baseListLayout.setAdapter(this.e);
        this.e.B(new com.yunke.home.ui.timbre.SpeakListFragment$setupRecyclerView$1(this));
        this.e.A(new com.yunke.home.ui.timbre.SpeakListFragment$setupRecyclerView$2(this));
        return;
    }

    private final void Q()
    {
        this.M().d().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.timbre.SpeakListFragment$a(new com.yunke.home.ui.timbre.SpeakListFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.M().e();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.timbre.SpeakListFragment$a v4_1 = new com.yunke.home.ui.timbre.SpeakListFragment$a;
        v4_1(new com.yunke.home.ui.timbre.SpeakListFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public void C()
    {
        super.C();
        this.M().f();
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.timbre.SpeakAdapter v1 = this.e;
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentTimbreSpeakListBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final com.yunke.home.ui.timbre.MySpeakListViewModel M()
    {
        return ((com.yunke.home.ui.timbre.MySpeakListViewModel) this.d.getValue());
    }

    public final void O(com.yunke.api.home.model.SpeakInfo p5)
    {
        com.yunke.home.ui.timbre.SpeakListFragment$b v1_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.dialog.ChangeNameDialog v0_1 = new com.yunke.home.ui.dialog.ChangeNameDialog(v1_1, p5.getName(), "修改名称");
        v0_1.T(new com.yunke.home.ui.timbre.SpeakListFragment$b(this, p5));
        new y1.a$a(this.requireContext()).p(Boolean.TRUE).k(0).n(1).d(v0_1).J();
        return;
    }

    public final void P(com.yunke.api.home.model.SpeakInfo p4)
    {
        android.content.Context v1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext(...)");
        new y1.a$a(this.requireContext()).n(1).d(new com.yunke.home.ui.timbre.TimbreMoreBottomDialog(v1, p4, new com.yunke.home.ui.timbre.SpeakListFragment$showTimbreMoreDialog$dialog$1(this, p4))).J();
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
        this.N();
        this.Q();
        return;
    }
}
