package com.yunke.home.ui.timbre;
public final class SystemSpeakListFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public final com.yunke.home.ui.timbre.TimbreAdapter b;
    public com.yunke.home.ui.timbre.TimbrePreviewPlayer c;
    public String d;

    public SystemSpeakListFragment()
    {
        com.yunke.home.ui.timbre.TimbreAdapter v0_5 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.timbre.SystemSpeakListFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.timbre.SystemSpeakListFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.timbre.SystemSpeakListViewModel), new com.yunke.home.ui.timbre.SystemSpeakListFragment$special$$inlined$viewModels$default$3(v0_5), new com.yunke.home.ui.timbre.SystemSpeakListFragment$special$$inlined$viewModels$default$4(0, v0_5), new com.yunke.home.ui.timbre.SystemSpeakListFragment$special$$inlined$viewModels$default$5(this, v0_5));
        this.b = new com.yunke.home.ui.timbre.TimbreAdapter(0);
        return;
    }

    public static final synthetic String A(com.yunke.home.ui.timbre.SystemSpeakListFragment p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.home.ui.timbre.SystemSpeakListViewModel B(com.yunke.home.ui.timbre.SystemSpeakListFragment p0)
    {
        return p0.I();
    }

    public static final synthetic void C(com.yunke.home.ui.timbre.SystemSpeakListFragment p0, com.yunke.api.home.model.SpeakInfo p1)
    {
        p0.K(p1);
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.timbre.SystemSpeakListFragment p0, com.yunke.api.home.model.SpeakInfo p1)
    {
        p0.L(p1);
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.timbre.SystemSpeakListFragment p0, String p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.timbre.SystemSpeakListFragment p0)
    {
        p0.O();
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.timbre.SystemSpeakListFragment p0)
    {
        p0.P();
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.timbre.SystemSpeakListFragment p0)
    {
        p0.Q();
        return;
    }

    private final void N()
    {
        ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).rvTimbre.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).rvTimbre.setAdapter(this.b);
        com.yunke.home.ui.timbre.TimbreAdapter v0_6 = ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).rvTimbre;
        int v2_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
        v0_6.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 10)));
        this.b.t(new com.yunke.home.ui.timbre.SystemSpeakListFragment$setupRecyclerView$1(this));
        this.b.v(new com.yunke.home.ui.timbre.SystemSpeakListFragment$setupRecyclerView$2(this));
        return;
    }

    private final void O()
    {
        String v0_3 = ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).rvTimbre;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "rvTimbre");
        x.c.e(v0_3);
        android.widget.TextView v2_1 = ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).tvEmpty;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "tvEmpty");
        x.c.r(v2_1);
        return;
    }

    private final void P()
    {
        String v0_3 = ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).rvTimbre;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "rvTimbre");
        x.c.r(v0_3);
        android.widget.TextView v2_1 = ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).tvEmpty;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "tvEmpty");
        x.c.e(v2_1);
        return;
    }

    private final void Q()
    {
        com.yunke.home.ui.timbre.TimbreAdapter v0_0 = this.c;
        if (v0_0 != null) {
            v0_0.p();
        }
        this.d = 0;
        com.yunke.home.ui.timbre.TimbreAdapter v0_2 = this.b;
        v0_2.y(v0_2.o(), this.b.n(), this.b.m(), 0);
        return;
    }

    private final void R()
    {
        this.I().g().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.timbre.SystemSpeakListFragment$a(new com.yunke.home.ui.timbre.SystemSpeakListFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.I().f();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.timbre.SystemSpeakListFragment$a v4_1 = new com.yunke.home.ui.timbre.SystemSpeakListFragment$a;
        v4_1(new com.yunke.home.ui.timbre.SystemSpeakListFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public static final synthetic com.yunke.home.ui.timbre.TimbreAdapter z(com.yunke.home.ui.timbre.SystemSpeakListFragment p0)
    {
        return p0.b;
    }

    public final com.yunke.home.ui.timbre.SystemSpeakListViewModel I()
    {
        return ((com.yunke.home.ui.timbre.SystemSpeakListViewModel) this.a.getValue());
    }

    public final void J()
    {
        com.yunke.home.ui.timbre.f v0_1;
        com.yunke.home.ui.timbre.f v0_8 = this.I().f().getValue();
        com.yunke.api.home.model.PublicVoiceSearchFields v2_1 = 0;
        if (!(v0_8 instanceof p.a)) {
            v0_1 = 0;
        } else {
            v0_1 = ((p.a) v0_8);
        }
        if (v0_1 != null) {
            v2_1 = ((com.yunke.api.home.model.PublicVoiceSearchFields) v0_1.c());
        }
        com.yunke.home.ui.timbre.f v0_6 = ((com.yunke.home.ui.timbre.f) this.I().e().getValue());
        if (v0_6 == null) {
            v0_6 = new com.yunke.home.ui.timbre.f(0, 0, 0, 0, 15, 0);
        }
        y1.a$a v1_2 = new y1.a$a(this.requireContext()).n(1);
        android.content.Context v4_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "requireContext(...)");
        v1_2.d(new com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog(v4_1, v2_1, v0_6, new com.yunke.home.ui.timbre.SystemSpeakListFragment$onFilterClicked$1(this))).J();
        return;
    }

    public final void K(com.yunke.api.home.model.SpeakInfo p3)
    {
        android.content.Context v0_0 = p3.getDemoUrl();
        if ((v0_0 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_0))) {
            this.Q();
            this.b.z(p3.getSpeakId());
            return;
        } else {
            android.content.Context v0_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "requireContext(...)");
            com.yunke.home.ui.timbre.TimbreAdapter v2_1 = this.getString(com.android.lib.base.R$string.base_error_no_data);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getString(...)");
            com.android.lib.base.utils.l.a.d(v0_1, v2_1);
            return;
        }
    }

    public final void L(com.yunke.api.home.model.SpeakInfo p5)
    {
        android.content.Context v0_0 = p5.getDemoUrl();
        if ((v0_0 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_0))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b.p(), p5.getSpeakId())) {
                this.b.z(p5.getSpeakId());
            }
            com.yunke.home.ui.timbre.TimbrePreviewPlayer v1_2 = this.c;
            if (v1_2 != null) {
                if ((!v1_2.l()) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.d, p5.getSpeakId()))) {
                    this.Q();
                    this.d = p5.getSpeakId();
                    this.b.y(p5.getSpeakId(), 0, 0, 1);
                    v1_2.m(v0_0);
                    return;
                } else {
                    this.Q();
                    return;
                }
            } else {
                return;
            }
        } else {
            android.content.Context v0_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "requireContext(...)");
            com.yunke.home.ui.timbre.TimbreAdapter v4_2 = this.getString(com.android.lib.base.R$string.base_error_no_data);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "getString(...)");
            com.android.lib.base.utils.l.a.d(v0_1, v4_2);
            return;
        }
    }

    public final void M()
    {
        android.content.Context v1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext(...)");
        this.c = new com.yunke.home.ui.timbre.TimbrePreviewPlayer(v1, new com.yunke.home.ui.timbre.SystemSpeakListFragment$setupPreviewPlayer$1(this), new com.yunke.home.ui.timbre.SystemSpeakListFragment$setupPreviewPlayer$2(this), new com.yunke.home.ui.timbre.SystemSpeakListFragment$setupPreviewPlayer$3(this));
        return;
    }

    public void onDestroyView()
    {
        int v0_0 = this.c;
        if (v0_0 != 0) {
            v0_0.n();
        }
        this.c = 0;
        super.onDestroyView();
        return;
    }

    public void onStop()
    {
        com.yunke.home.ui.timbre.TimbrePreviewPlayer v0 = this.c;
        if (v0 != null) {
            v0.p();
        }
        super.onStop();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        ((com.yunke.home.databinding.FragmentTimbreTabContentBinding) this.getVb()).baseRefreshLayout.setEnabled(0);
        this.M();
        this.N();
        this.R();
        this.I().j();
        com.yunke.home.ui.timbre.SystemSpeakListViewModel.i(this.I(), 0, 1, 0);
        return;
    }
}
