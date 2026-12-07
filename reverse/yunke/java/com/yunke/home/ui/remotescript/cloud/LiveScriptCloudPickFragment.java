package com.yunke.home.ui.remotescript.cloud;
public final class LiveScriptCloudPickFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public static final com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$Companion Companion;
    public final kotlin.c d;
    public final kotlin.c e;
    public boolean f;
    public final kotlin.c g;
    public final kotlin.c h;

    static LiveScriptCloudPickFragment()
    {
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment.Companion = new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$Companion(0);
        return;
    }

    public LiveScriptCloudPickFragment()
    {
        this.d = kotlin.d.a(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$roomId$2(this));
        this.e = kotlin.d.a(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$viewModel$2(this));
        kotlin.c v0_1 = kotlin.LazyThreadSafetyMode.NONE;
        this.g = kotlin.d.b(v0_1, new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$categoryAdapter$2(this));
        this.h = kotlin.d.b(v0_1, new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$scriptAdapter$2(this));
        return;
    }

    public static final synthetic com.yunke.home.ui.remotescript.ScriptCategoryPickAdapter J(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment p0)
    {
        return p0.Q();
    }

    public static final synthetic String K(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment p0)
    {
        return p0.R();
    }

    public static final synthetic com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter L(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment p0)
    {
        return p0.S();
    }

    public static final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel M(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment p0)
    {
        return p0.T();
    }

    public static final synthetic boolean N(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment p0)
    {
        return p0.f;
    }

    public static final synthetic void O(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment p0, boolean p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void P(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment p0)
    {
        p0.W();
        return;
    }

    private final com.yunke.home.ui.remotescript.ScriptCategoryPickAdapter Q()
    {
        return ((com.yunke.home.ui.remotescript.ScriptCategoryPickAdapter) this.g.getValue());
    }

    private final String R()
    {
        return ((String) this.d.getValue());
    }

    private final com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter S()
    {
        return ((com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter) this.h.getValue());
    }

    private final void U()
    {
        ((com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$a(this));
        return;
    }

    private final void V()
    {
        this.T().q().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$b(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$observeData$1(this)));
        this.T().o().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$b(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$observeData$2(this)));
        this.T().r().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$b(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$observeData$3(this)));
        this.T().s().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$b(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$observeData$4(this)));
        androidx.lifecycle.LiveData v0_9 = this.T().p();
        androidx.lifecycle.LifecycleOwner v1_3 = this.getViewLifecycleOwner();
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$b v4_1 = new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$b;
        v4_1(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$observeData$5(this));
        v0_9.observe(v1_3, v4_1);
        return;
    }

    public void C()
    {
        super.C();
        this.T().t();
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter v1 = this.S();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel T()
    {
        return ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel) this.e.getValue());
    }

    public final void W()
    {
        com.lihang.ShadowLayout v0_1;
        com.lihang.ShadowLayout v0_8 = ((java.util.Set) this.T().s().getValue());
        int v1 = 0;
        if (v0_8 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_8.size();
        }
        com.lihang.ShadowLayout v2_2 = ((com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding) this.getVb()).tvSelectedCount;
        String v3_1 = new StringBuilder();
        v3_1.append("已选 ");
        v3_1.append(v0_1);
        v3_1.append(" 个");
        v2_2.setText(v3_1.toString());
        com.lihang.ShadowLayout v2_3 = this.getVb();
        if ((v0_1 > null) && (!this.f)) {
            v1 = 1;
        }
        int v5_5;
        ((com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding) v2_3).btnConfirm.setEnabled(v1);
        if (!((com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding) this.getVb()).btnConfirm.isEnabled()) {
            v5_5 = 1055286886;
        } else {
            v5_5 = 1065353216;
        }
        ((com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding) this.getVb()).btnConfirm.setAlpha(v5_5);
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.c();
        return;
    }

    public void onViewPrepared(android.view.View p7, android.os.Bundle p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "view");
        this.U();
        ((com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding) this.getVb()).rvCategories.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        ((com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding) this.getVb()).rvCategories.setAdapter(this.Q());
        String v7_6 = ((com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding) this.getVb()).rvCategories;
        com.lihang.ShadowLayout v0_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "requireContext(...)");
        v7_6.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v0_0, 1)));
        ((com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding) this.getVb()).baseListLayout.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        ((com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding) this.getVb()).baseListLayout.setAdapter(this.S());
        String v7_17 = ((com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding) this.getVb()).baseListLayout;
        com.lihang.ShadowLayout v0_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "requireContext(...)");
        v7_17.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v0_3, 10)));
        com.lihang.ShadowLayout v0_5 = ((com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding) this.getVb()).btnConfirm;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "btnConfirm");
        x.c.n(v0_5, 0, new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$onViewPrepared$1(this), 1, 0);
        this.V();
        return;
    }
}
