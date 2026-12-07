package com.yunke.home.ui.timbre;
public final class TimbreListFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public final com.yunke.home.ui.timbre.CombinedTimbreAdapter b;
    public com.yunke.home.ui.timbre.TimbrePreviewPlayer c;
    public String d;

    public TimbreListFragment()
    {
        com.yunke.home.ui.timbre.CombinedTimbreAdapter v0_5 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.timbre.TimbreListFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.timbre.TimbreListFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.timbre.TimbreListViewModel), new com.yunke.home.ui.timbre.TimbreListFragment$special$$inlined$viewModels$default$3(v0_5), new com.yunke.home.ui.timbre.TimbreListFragment$special$$inlined$viewModels$default$4(0, v0_5), new com.yunke.home.ui.timbre.TimbreListFragment$special$$inlined$viewModels$default$5(this, v0_5));
        this.b = new com.yunke.home.ui.timbre.CombinedTimbreAdapter();
        return;
    }

    public static final synthetic com.yunke.home.ui.timbre.CombinedTimbreAdapter A(com.yunke.home.ui.timbre.TimbreListFragment p0)
    {
        return p0.b;
    }

    public static final synthetic String B(com.yunke.home.ui.timbre.TimbreListFragment p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.home.ui.timbre.TimbreListViewModel C(com.yunke.home.ui.timbre.TimbreListFragment p0)
    {
        return p0.N();
    }

    public static final synthetic void D(com.yunke.home.ui.timbre.TimbreListFragment p0, com.yunke.api.home.model.SpeakInfo p1)
    {
        p0.O(p1);
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.timbre.TimbreListFragment p0, com.yunke.api.home.model.SpeakInfo p1)
    {
        p0.P(p1);
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.timbre.TimbreListFragment p0, com.yunke.api.home.model.SpeakInfo p1)
    {
        p0.Q(p1);
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.timbre.TimbreListFragment p0, String p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.timbre.TimbreListFragment p0)
    {
        p0.W();
        return;
    }

    public static final synthetic void I(com.yunke.home.ui.timbre.TimbreListFragment p0)
    {
        p0.X();
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.timbre.TimbreListFragment p0)
    {
        p0.Y();
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.timbre.TimbreListFragment p0, com.yunke.api.home.model.SpeakInfo p1)
    {
        p0.Z(p1);
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.timbre.TimbreListFragment p0, com.yunke.api.home.model.SpeakInfo p1)
    {
        p0.a0(p1);
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.timbre.TimbreListFragment p0)
    {
        p0.b0();
        return;
    }

    private final void P(com.yunke.api.home.model.SpeakInfo p5)
    {
        android.content.Context v0_0 = p5.getDemoUrl();
        if ((v0_0 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_0))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b.m(), p5.getSpeakId())) {
                this.b.u(p5.getSpeakId());
            }
            com.yunke.home.ui.timbre.TimbrePreviewPlayer v1_2 = this.c;
            if (v1_2 != null) {
                if ((!v1_2.l()) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.d, p5.getSpeakId()))) {
                    this.b0();
                    this.d = p5.getSpeakId();
                    this.b.t(p5.getSpeakId(), 0, 0, 1);
                    v1_2.m(v0_0);
                    return;
                } else {
                    this.b0();
                    return;
                }
            } else {
                return;
            }
        } else {
            android.content.Context v0_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "requireContext(...)");
            com.yunke.home.ui.timbre.CombinedTimbreAdapter v4_2 = this.getString(com.android.lib.base.R$string.base_error_no_data);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "getString(...)");
            com.android.lib.base.utils.l.a.d(v0_1, v4_2);
            return;
        }
    }

    private final void R()
    {
        android.content.Context v1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext(...)");
        this.c = new com.yunke.home.ui.timbre.TimbrePreviewPlayer(v1, new com.yunke.home.ui.timbre.TimbreListFragment$setupPreviewPlayer$1(this), new com.yunke.home.ui.timbre.TimbreListFragment$setupPreviewPlayer$2(this), new com.yunke.home.ui.timbre.TimbreListFragment$setupPreviewPlayer$3(this));
        return;
    }

    private final void S()
    {
        ((com.yunke.home.databinding.FragmentTimbreListBinding) this.getVb()).rvTimbre.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        ((com.yunke.home.databinding.FragmentTimbreListBinding) this.getVb()).rvTimbre.setAdapter(this.b);
        com.yunke.home.ui.timbre.CombinedTimbreAdapter v0_6 = ((com.yunke.home.databinding.FragmentTimbreListBinding) this.getVb()).rvTimbre;
        int v2_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
        v0_6.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 10)));
        this.b.q(new com.yunke.home.ui.timbre.TimbreListFragment$setupRecyclerView$1(this));
        this.b.s(new com.yunke.home.ui.timbre.TimbreListFragment$setupRecyclerView$2(this));
        this.b.r(new com.yunke.home.ui.timbre.TimbreListFragment$setupRecyclerView$3(this));
        return;
    }

    private final void T()
    {
        ((com.yunke.home.databinding.FragmentTimbreListBinding) this.getVb()).baseRefreshLayout.setOnRefreshListener(new com.yunke.home.ui.timbre.i0(this));
        return;
    }

    public static final void U(com.yunke.home.ui.timbre.TimbreListFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.N().k();
        return;
    }

    private final void V()
    {
        ((com.yunke.home.databinding.FragmentTimbreListBinding) this.getVb()).titleBar.H(this.getString(com.yunke.home.R$string.timbre_list_title));
        ((com.yunke.home.databinding.FragmentTimbreListBinding) this.getVb()).titleBar.C(this.getString(com.yunke.home.R$string.timbre_filter_menu));
        ((com.yunke.home.databinding.FragmentTimbreListBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.timbre.TimbreListFragment$b(this));
        return;
    }

    private final void W()
    {
        String v0_3 = ((com.yunke.home.databinding.FragmentTimbreListBinding) this.getVb()).rvTimbre;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "rvTimbre");
        x.c.e(v0_3);
        android.widget.TextView v2_1 = ((com.yunke.home.databinding.FragmentTimbreListBinding) this.getVb()).tvEmpty;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "tvEmpty");
        x.c.r(v2_1);
        return;
    }

    private final void X()
    {
        com.yunke.home.ui.timbre.f v0_1;
        com.yunke.home.ui.timbre.f v0_8 = this.N().h().getValue();
        com.yunke.api.home.model.PublicVoiceSearchFields v2_1 = 0;
        if (!(v0_8 instanceof p.a)) {
            v0_1 = 0;
        } else {
            v0_1 = ((p.a) v0_8);
        }
        if (v0_1 != null) {
            v2_1 = ((com.yunke.api.home.model.PublicVoiceSearchFields) v0_1.c());
        }
        com.yunke.home.ui.timbre.f v0_6 = ((com.yunke.home.ui.timbre.f) this.N().g().getValue());
        if (v0_6 == null) {
            v0_6 = new com.yunke.home.ui.timbre.f(0, 0, 0, 0, 15, 0);
        }
        y1.a$a v1_2 = new y1.a$a(this.requireContext()).n(1);
        android.content.Context v4_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "requireContext(...)");
        v1_2.d(new com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog(v4_1, v2_1, v0_6, new com.yunke.home.ui.timbre.TimbreListFragment$showFilterDialog$1(this))).J();
        return;
    }

    private final void Y()
    {
        String v0_3 = ((com.yunke.home.databinding.FragmentTimbreListBinding) this.getVb()).rvTimbre;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "rvTimbre");
        x.c.r(v0_3);
        android.widget.TextView v2_1 = ((com.yunke.home.databinding.FragmentTimbreListBinding) this.getVb()).tvEmpty;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "tvEmpty");
        x.c.e(v2_1);
        return;
    }

    private final void Z(com.yunke.api.home.model.SpeakInfo p5)
    {
        com.yunke.home.ui.timbre.TimbreListFragment$c v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        com.yunke.home.ui.dialog.ChangeNameDialog v0_1 = new com.yunke.home.ui.dialog.ChangeNameDialog(v1_2, p5.getName(), this.getString(com.yunke.home.R$string.timbre_modify_name));
        v0_1.T(new com.yunke.home.ui.timbre.TimbreListFragment$c(this, p5));
        new y1.a$a(this.requireContext()).p(Boolean.TRUE).k(0).n(1).d(v0_1).J();
        return;
    }

    private final void a0(com.yunke.api.home.model.SpeakInfo p4)
    {
        android.content.Context v1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext(...)");
        new y1.a$a(this.requireContext()).n(1).d(new com.yunke.home.ui.timbre.TimbreMoreBottomDialog(v1, p4, new com.yunke.home.ui.timbre.TimbreListFragment$showTimbreMoreDialog$dialog$1(this, p4))).J();
        return;
    }

    private final void b0()
    {
        com.yunke.home.ui.timbre.CombinedTimbreAdapter v0_0 = this.c;
        if (v0_0 != null) {
            v0_0.p();
        }
        this.d = 0;
        com.yunke.home.ui.timbre.CombinedTimbreAdapter v0_2 = this.b;
        v0_2.t(v0_2.l(), this.b.k(), this.b.j(), 0);
        return;
    }

    private final void c0()
    {
        this.N().i().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.timbre.TimbreListFragment$a(new com.yunke.home.ui.timbre.TimbreListFragment$subscribe$1(this)));
        this.N().h().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.timbre.TimbreListFragment$a(new com.yunke.home.ui.timbre.TimbreListFragment$subscribe$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.N().j();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.timbre.TimbreListFragment$a v4_1 = new com.yunke.home.ui.timbre.TimbreListFragment$a;
        v4_1(new com.yunke.home.ui.timbre.TimbreListFragment$subscribe$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.timbre.TimbreListFragment p0)
    {
        com.yunke.home.ui.timbre.TimbreListFragment.U(p0);
        return;
    }

    public final com.yunke.home.ui.timbre.TimbreListViewModel N()
    {
        return ((com.yunke.home.ui.timbre.TimbreListViewModel) this.a.getValue());
    }

    public final void O(com.yunke.api.home.model.SpeakInfo p4)
    {
        this.b0();
        if (!kotlin.text.t.u(p4.getState(), "unknown", 1)) {
            com.yunke.home.ui.timbre.TrialListeningActivity$Companion v0_0 = p4.getDemoUrl();
            if ((v0_0 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_0))) {
                android.content.Context v3_1 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
                com.yunke.home.ui.timbre.TrialListeningActivity.Companion.start(v3_1, p4, 1);
                return;
            } else {
                android.content.Context v3_2 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
                com.yunke.home.ui.timbre.RecordSoundActivity.Companion.start(v3_2, p4);
                return;
            }
        } else {
            android.content.Context v3_3 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "requireContext(...)");
            com.yunke.home.ui.timbre.RecordSoundActivity.Companion.start(v3_3, p4);
            return;
        }
    }

    public final void Q(com.yunke.api.home.model.SpeakInfo p3)
    {
        android.content.Context v0_0 = p3.getDemoUrl();
        if ((v0_0 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_0))) {
            this.b0();
            this.b.u(p3.getSpeakId());
            return;
        } else {
            android.content.Context v0_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "requireContext(...)");
            com.yunke.home.ui.timbre.CombinedTimbreAdapter v2_1 = this.getString(com.android.lib.base.R$string.base_error_no_data);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getString(...)");
            com.android.lib.base.utils.l.a.d(v0_1, v2_1);
            return;
        }
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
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

    public void onResume()
    {
        super.onResume();
        this.N().k();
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
        this.V();
        this.R();
        this.S();
        this.T();
        this.c0();
        this.N().l();
        return;
    }
}
