package com.yunke.home.ui.timbre;
public final class ChooseSpeakerFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public final com.yunke.home.ui.timbre.ChooseSpeakerAdapter b;

    public ChooseSpeakerFragment()
    {
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.timbre.ChooseSpeakerViewModel), new com.yunke.home.ui.timbre.ChooseSpeakerFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.timbre.ChooseSpeakerFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.timbre.ChooseSpeakerFragment$special$$inlined$activityViewModels$default$3(this));
        this.b = new com.yunke.home.ui.timbre.ChooseSpeakerAdapter();
        return;
    }

    public static final synthetic com.yunke.home.ui.timbre.ChooseSpeakerAdapter A(com.yunke.home.ui.timbre.ChooseSpeakerFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.home.ui.timbre.ChooseSpeakerViewModel B(com.yunke.home.ui.timbre.ChooseSpeakerFragment p0)
    {
        return p0.F();
    }

    public static final synthetic void C(com.yunke.home.ui.timbre.ChooseSpeakerFragment p0)
    {
        p0.K();
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.timbre.ChooseSpeakerFragment p0)
    {
        p0.L();
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.timbre.ChooseSpeakerFragment p0)
    {
        p0.M();
        return;
    }

    public static final void H(com.yunke.home.ui.timbre.ChooseSpeakerFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Intent v3_4 = p2.F().m();
        if (v3_4 != null) {
            p2.requireActivity().setResult(-1, com.yunke.home.ui.timbre.ChooseSpeakerActivity.Companion.createResultIntent(v3_4));
            p2.requireActivity().finish();
            return;
        } else {
            androidx.fragment.app.FragmentActivity v0_0 = p2.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "requireContext(...)");
            androidx.fragment.app.FragmentActivity v2_2 = p2.getString(com.yunke.home.R$string.please_select_timbre);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
            com.android.lib.base.utils.l.a.d(v0_0, v2_2);
            return;
        }
    }

    private final void I()
    {
        ((com.yunke.home.databinding.FragmentChooseSpeakerBinding) this.getVb()).baseRefreshLayout.setEnabled(0);
        ((com.yunke.home.databinding.FragmentChooseSpeakerBinding) this.getVb()).rvTimbre.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        ((com.yunke.home.databinding.FragmentChooseSpeakerBinding) this.getVb()).rvTimbre.setAdapter(this.b);
        com.yunke.home.ui.timbre.ChooseSpeakerAdapter v0_7 = ((com.yunke.home.databinding.FragmentChooseSpeakerBinding) this.getVb()).rvTimbre;
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_7.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 10)));
        this.b.z(new com.yunke.home.ui.timbre.ChooseSpeakerFragment$setupRecyclerView$1(this));
        return;
    }

    private final void J()
    {
        ((com.yunke.home.databinding.FragmentChooseSpeakerBinding) this.getVb()).titleBar.C(this.getString(com.yunke.home.R$string.timbre_filter_menu));
        ((com.yunke.home.databinding.FragmentChooseSpeakerBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.timbre.ChooseSpeakerFragment$b(this));
        return;
    }

    private final void N()
    {
        this.F().n().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.timbre.ChooseSpeakerFragment$a(new com.yunke.home.ui.timbre.ChooseSpeakerFragment$subscribe$1(this)));
        this.F().l().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.timbre.ChooseSpeakerFragment$a(new com.yunke.home.ui.timbre.ChooseSpeakerFragment$subscribe$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.F().k();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.timbre.ChooseSpeakerFragment$a v4_1 = new com.yunke.home.ui.timbre.ChooseSpeakerFragment$a;
        v4_1(new com.yunke.home.ui.timbre.ChooseSpeakerFragment$subscribe$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.timbre.ChooseSpeakerFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.timbre.ChooseSpeakerFragment.H(p0, p1);
        return;
    }

    public final com.yunke.home.ui.timbre.ChooseSpeakerViewModel F()
    {
        return ((com.yunke.home.ui.timbre.ChooseSpeakerViewModel) this.a.getValue());
    }

    public final void G()
    {
        ((com.yunke.home.databinding.FragmentChooseSpeakerBinding) this.getVb()).btnConfirm.setOnClickListener(new com.yunke.home.ui.timbre.g(this));
        return;
    }

    public final void K()
    {
        String v0_3 = ((com.yunke.home.databinding.FragmentChooseSpeakerBinding) this.getVb()).rvTimbre;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "rvTimbre");
        x.c.e(v0_3);
        android.widget.TextView v2_1 = ((com.yunke.home.databinding.FragmentChooseSpeakerBinding) this.getVb()).tvEmpty;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "tvEmpty");
        x.c.r(v2_1);
        return;
    }

    public final void L()
    {
        com.yunke.home.ui.timbre.f v0_1;
        com.yunke.home.ui.timbre.f v0_8 = this.F().k().getValue();
        com.yunke.api.home.model.PublicVoiceSearchFields v2_1 = 0;
        if (!(v0_8 instanceof p.a)) {
            v0_1 = 0;
        } else {
            v0_1 = ((p.a) v0_8);
        }
        if (v0_1 != null) {
            v2_1 = ((com.yunke.api.home.model.PublicVoiceSearchFields) v0_1.c());
        }
        com.yunke.home.ui.timbre.f v0_6 = ((com.yunke.home.ui.timbre.f) this.F().i().getValue());
        if (v0_6 == null) {
            v0_6 = new com.yunke.home.ui.timbre.f(0, 0, 0, 0, 15, 0);
        }
        y1.a$a v1_2 = new y1.a$a(this.requireContext()).n(1);
        android.content.Context v4_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "requireContext(...)");
        v1_2.d(new com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog(v4_1, v2_1, v0_6, new com.yunke.home.ui.timbre.ChooseSpeakerFragment$showFilterDialog$1(this))).J();
        return;
    }

    public final void M()
    {
        String v0_3 = ((com.yunke.home.databinding.FragmentChooseSpeakerBinding) this.getVb()).rvTimbre;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "rvTimbre");
        x.c.r(v0_3);
        android.widget.TextView v2_1 = ((com.yunke.home.databinding.FragmentChooseSpeakerBinding) this.getVb()).tvEmpty;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "tvEmpty");
        x.c.e(v2_1);
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.J();
        this.I();
        this.G();
        this.N();
        this.F().r();
        this.F().p();
        return;
    }
}
