package com.yunke.home.ui.timbre;
public final class MySpeakListFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public final com.yunke.home.ui.timbre.TimbreAdapter b;

    public MySpeakListFragment()
    {
        com.yunke.home.ui.timbre.TimbreAdapter v0_5 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.timbre.MySpeakListFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.timbre.MySpeakListFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.timbre.MySpeakListViewModel), new com.yunke.home.ui.timbre.MySpeakListFragment$special$$inlined$viewModels$default$3(v0_5), new com.yunke.home.ui.timbre.MySpeakListFragment$special$$inlined$viewModels$default$4(0, v0_5), new com.yunke.home.ui.timbre.MySpeakListFragment$special$$inlined$viewModels$default$5(this, v0_5));
        this.b = new com.yunke.home.ui.timbre.TimbreAdapter(0, 1, 0);
        return;
    }

    public static final synthetic com.yunke.home.ui.timbre.TimbreAdapter A(com.yunke.home.ui.timbre.MySpeakListFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.home.ui.timbre.MySpeakListViewModel B(com.yunke.home.ui.timbre.MySpeakListFragment p0)
    {
        return p0.G();
    }

    public static final synthetic void C(com.yunke.home.ui.timbre.MySpeakListFragment p0)
    {
        p0.K();
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.timbre.MySpeakListFragment p0)
    {
        p0.L();
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.timbre.MySpeakListFragment p0, com.yunke.api.home.model.SpeakInfo p1)
    {
        p0.M(p1);
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.timbre.MySpeakListFragment p0, com.yunke.api.home.model.SpeakInfo p1)
    {
        p0.N(p1);
        return;
    }

    private final com.yunke.home.ui.timbre.MySpeakListViewModel G()
    {
        return ((com.yunke.home.ui.timbre.MySpeakListViewModel) this.a.getValue());
    }

    private final void H()
    {
        ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).rvTimbre.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).rvTimbre.setAdapter(this.b);
        com.yunke.home.ui.timbre.TimbreAdapter v0_6 = ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).rvTimbre;
        int v2_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
        v0_6.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 10)));
        this.b.u(new com.yunke.home.ui.timbre.MySpeakListFragment$setupRecyclerView$1(this));
        this.b.t(new com.yunke.home.ui.timbre.MySpeakListFragment$setupRecyclerView$2(this));
        return;
    }

    public static final void J(com.yunke.home.ui.timbre.MySpeakListFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.G().f();
        return;
    }

    private final void K()
    {
        String v0_3 = ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).rvTimbre;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "rvTimbre");
        x.c.e(v0_3);
        android.widget.TextView v2_1 = ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).tvEmpty;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "tvEmpty");
        x.c.r(v2_1);
        return;
    }

    private final void L()
    {
        String v0_3 = ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).rvTimbre;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "rvTimbre");
        x.c.r(v0_3);
        android.widget.TextView v2_1 = ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).tvEmpty;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "tvEmpty");
        x.c.e(v2_1);
        return;
    }

    private final void M(com.yunke.api.home.model.SpeakInfo p5)
    {
        com.yunke.home.ui.timbre.MySpeakListFragment$b v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        com.yunke.home.ui.dialog.ChangeNameDialog v0_1 = new com.yunke.home.ui.dialog.ChangeNameDialog(v1_2, p5.getName(), this.getString(com.yunke.home.R$string.timbre_modify_name));
        v0_1.T(new com.yunke.home.ui.timbre.MySpeakListFragment$b(this, p5));
        new y1.a$a(this.requireContext()).p(Boolean.TRUE).k(0).n(1).d(v0_1).J();
        return;
    }

    private final void N(com.yunke.api.home.model.SpeakInfo p4)
    {
        android.content.Context v1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext(...)");
        new y1.a$a(this.requireContext()).n(1).d(new com.yunke.home.ui.timbre.TimbreMoreBottomDialog(v1, p4, new com.yunke.home.ui.timbre.MySpeakListFragment$showTimbreMoreDialog$dialog$1(this, p4))).J();
        return;
    }

    private final void O()
    {
        this.G().d().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.timbre.MySpeakListFragment$a(new com.yunke.home.ui.timbre.MySpeakListFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.G().e();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.timbre.MySpeakListFragment$a v4_1 = new com.yunke.home.ui.timbre.MySpeakListFragment$a;
        v4_1(new com.yunke.home.ui.timbre.MySpeakListFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.timbre.MySpeakListFragment p0)
    {
        com.yunke.home.ui.timbre.MySpeakListFragment.J(p0);
        return;
    }

    public final void I()
    {
        ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).baseRefreshLayout.setOnRefreshListener(new com.yunke.home.ui.timbre.p(this));
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.G().f();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.H();
        this.I();
        this.O();
        return;
    }
}
