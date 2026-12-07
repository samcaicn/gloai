package com.yunke.home.ui.remotescript;
public final class LiveScriptListFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public static final com.yunke.home.ui.remotescript.LiveScriptListFragment$Companion Companion;
    public final kotlin.c d;
    public final kotlin.c e;
    public final kotlin.c f;

    static LiveScriptListFragment()
    {
        com.yunke.home.ui.remotescript.LiveScriptListFragment.Companion = new com.yunke.home.ui.remotescript.LiveScriptListFragment$Companion(0);
        return;
    }

    public LiveScriptListFragment()
    {
        this.d = kotlin.d.a(new com.yunke.home.ui.remotescript.LiveScriptListFragment$roomId$2(this));
        this.e = kotlin.d.a(new com.yunke.home.ui.remotescript.LiveScriptListFragment$viewModel$2(this));
        this.f = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.remotescript.LiveScriptListFragment$adapter$2(this));
        return;
    }

    public static final synthetic String J(com.yunke.home.ui.remotescript.LiveScriptListFragment p0)
    {
        return p0.L();
    }

    private final String L()
    {
        return ((String) this.d.getValue());
    }

    public void C()
    {
        super.C();
        this.M().e(this.L());
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.remotescript.LiveScriptListAdapter v1 = this.K();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentLiveScriptListBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final com.yunke.home.ui.remotescript.LiveScriptListAdapter K()
    {
        return ((com.yunke.home.ui.remotescript.LiveScriptListAdapter) this.f.getValue());
    }

    public final com.yunke.home.ui.remotescript.LiveScriptListViewModel M()
    {
        return ((com.yunke.home.ui.remotescript.LiveScriptListViewModel) this.e.getValue());
    }

    public final void N()
    {
        ((com.yunke.home.databinding.FragmentLiveScriptListBinding) this.getVb()).baseListLayout.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        ((com.yunke.home.databinding.FragmentLiveScriptListBinding) this.getVb()).baseListLayout.setAdapter(this.K());
        String v0_6 = ((com.yunke.home.databinding.FragmentLiveScriptListBinding) this.getVb()).baseListLayout;
        long v2_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
        v0_6.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 10)));
        com.lihang.ShadowLayout v1_3 = ((com.yunke.home.databinding.FragmentLiveScriptListBinding) this.getVb()).slBtn;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "slBtn");
        x.c.n(v1_3, 0, new com.yunke.home.ui.remotescript.LiveScriptListFragment$initRecyclerView$1(this), 1, 0);
        return;
    }

    public final void O()
    {
        ((com.yunke.home.databinding.FragmentLiveScriptListBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.remotescript.LiveScriptListFragment$a(this));
        return;
    }

    public final void P()
    {
        this.M().d().observe(this, new com.yunke.home.ui.remotescript.LiveScriptListFragment$b(new com.yunke.home.ui.remotescript.LiveScriptListFragment$observeData$1(this)));
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.c();
        return;
    }

    public void onViewPrepared(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        this.O();
        this.N();
        this.P();
        androidx.activity.OnBackPressedDispatcher v2_2 = this.requireActivity().getOnBackPressedDispatcher();
        androidx.lifecycle.LifecycleOwner v3_1 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getViewLifecycleOwner(...)");
        v2_2.addCallback(v3_1, new com.yunke.home.ui.remotescript.LiveScriptListFragment$onViewPrepared$1(this));
        return;
    }
}
