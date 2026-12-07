package com.yunke.home.ui.timbre;
public final class ChooseSpeakerTabFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.timbre.ChooseSpeakerTabFragment$Companion Companion;
    public final kotlin.c a;
    public final kotlin.c b;
    public final kotlin.c c;

    static ChooseSpeakerTabFragment()
    {
        com.yunke.home.ui.timbre.ChooseSpeakerTabFragment.Companion = new com.yunke.home.ui.timbre.ChooseSpeakerTabFragment$Companion(0);
        return;
    }

    public ChooseSpeakerTabFragment()
    {
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.timbre.ChooseSpeakerViewModel), new com.yunke.home.ui.timbre.ChooseSpeakerTabFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.timbre.ChooseSpeakerTabFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.timbre.ChooseSpeakerTabFragment$special$$inlined$activityViewModels$default$3(this));
        this.b = kotlin.d.a(new com.yunke.home.ui.timbre.ChooseSpeakerTabFragment$isMyTab$2(this));
        this.c = kotlin.d.a(com.yunke.home.ui.timbre.ChooseSpeakerTabFragment$adapter$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.home.ui.timbre.ChooseSpeakerViewModel A(com.yunke.home.ui.timbre.ChooseSpeakerTabFragment p0)
    {
        return p0.F();
    }

    public static final synthetic boolean B(com.yunke.home.ui.timbre.ChooseSpeakerTabFragment p0)
    {
        return p0.G();
    }

    public static final synthetic void C(com.yunke.home.ui.timbre.ChooseSpeakerTabFragment p0)
    {
        p0.I();
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.timbre.ChooseSpeakerTabFragment p0)
    {
        p0.J();
        return;
    }

    private final com.yunke.home.ui.timbre.ChooseSpeakerViewModel F()
    {
        return ((com.yunke.home.ui.timbre.ChooseSpeakerViewModel) this.a.getValue());
    }

    private final void H()
    {
        ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).rvTimbre.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).rvTimbre.setAdapter(this.E());
        this.E().z(new com.yunke.home.ui.timbre.ChooseSpeakerTabFragment$setupRecyclerView$1(this));
        return;
    }

    private final void I()
    {
        String v0_3 = ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).rvTimbre;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "rvTimbre");
        x.c.e(v0_3);
        android.widget.TextView v2_1 = ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).tvEmpty;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "tvEmpty");
        x.c.r(v2_1);
        return;
    }

    private final void J()
    {
        String v0_3 = ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).rvTimbre;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "rvTimbre");
        x.c.r(v0_3);
        android.widget.TextView v2_1 = ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).tvEmpty;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "tvEmpty");
        x.c.e(v2_1);
        return;
    }

    private final void K()
    {
        androidx.lifecycle.LiveData v0_1;
        if (!this.G()) {
            v0_1 = this.F().o();
        } else {
            v0_1 = this.F().j();
        }
        v0_1.observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.timbre.ChooseSpeakerTabFragment$a(new com.yunke.home.ui.timbre.ChooseSpeakerTabFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_3 = this.F().l();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.timbre.ChooseSpeakerTabFragment$a v4_1 = new com.yunke.home.ui.timbre.ChooseSpeakerTabFragment$a;
        v4_1(new com.yunke.home.ui.timbre.ChooseSpeakerTabFragment$subscribe$2(this));
        v0_3.observe(v1_1, v4_1);
        return;
    }

    public static final synthetic com.yunke.home.ui.timbre.ChooseSpeakerAdapter z(com.yunke.home.ui.timbre.ChooseSpeakerTabFragment p0)
    {
        return p0.E();
    }

    public final com.yunke.home.ui.timbre.ChooseSpeakerAdapter E()
    {
        return ((com.yunke.home.ui.timbre.ChooseSpeakerAdapter) this.c.getValue());
    }

    public final boolean G()
    {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    public void onResume()
    {
        super.onResume();
        int v0_0 = this.G();
        com.yunke.home.ui.timbre.ChooseSpeakerViewModel v2_1 = this.F();
        if (v0_0 == 0) {
            com.yunke.home.ui.timbre.ChooseSpeakerViewModel.t(v2_1, 0, 1, 0);
            return;
        } else {
            v2_1.q();
            return;
        }
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).baseRefreshLayout.setEnabled(0);
        this.H();
        this.K();
        return;
    }
}
