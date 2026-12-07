package com.yunke.home.ui.script;
public final class RoomScriptListFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public static final com.yunke.home.ui.script.RoomScriptListFragment$Companion Companion;
    public final kotlin.c d;
    public final com.yunke.home.ui.script.RoomScriptAdapter e;

    static RoomScriptListFragment()
    {
        com.yunke.home.ui.script.RoomScriptListFragment.Companion = new com.yunke.home.ui.script.RoomScriptListFragment$Companion(0);
        return;
    }

    public RoomScriptListFragment()
    {
        com.yunke.home.ui.script.RoomScriptAdapter v0_5 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.script.RoomScriptListFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.script.RoomScriptListFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.script.RoomScriptListViewModel), new com.yunke.home.ui.script.RoomScriptListFragment$special$$inlined$viewModels$default$3(v0_5), new com.yunke.home.ui.script.RoomScriptListFragment$special$$inlined$viewModels$default$4(0, v0_5), new com.yunke.home.ui.script.RoomScriptListFragment$special$$inlined$viewModels$default$5(this, v0_5));
        this.e = new com.yunke.home.ui.script.RoomScriptAdapter();
        return;
    }

    public static final synthetic com.yunke.home.ui.script.RoomScriptListViewModel J(com.yunke.home.ui.script.RoomScriptListFragment p0)
    {
        return p0.M();
    }

    public static final synthetic void K(com.yunke.home.ui.script.RoomScriptListFragment p0, com.yunke.api.home.model.LiveScriptEntity p1)
    {
        p0.O(p1);
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.script.RoomScriptListFragment p0, com.yunke.api.home.model.LiveScriptEntity p1)
    {
        p0.P(p1);
        return;
    }

    private final com.yunke.home.ui.script.RoomScriptListViewModel M()
    {
        return ((com.yunke.home.ui.script.RoomScriptListViewModel) this.d.getValue());
    }

    private final void N()
    {
        ((com.yunke.home.databinding.FragmentRoomScriptListBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.script.RoomScriptListFragment$b(this));
        return;
    }

    private final void Q()
    {
        this.M().h().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.script.RoomScriptListFragment$a(new com.yunke.home.ui.script.RoomScriptListFragment$subscribe$1(this)));
        this.M().g().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.script.RoomScriptListFragment$a(new com.yunke.home.ui.script.RoomScriptListFragment$subscribe$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.M().k();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.script.RoomScriptListFragment$a v4_1 = new com.yunke.home.ui.script.RoomScriptListFragment$a;
        v4_1(new com.yunke.home.ui.script.RoomScriptListFragment$subscribe$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    public void B()
    {
        super.B();
        this.M().m();
        return;
    }

    public void C()
    {
        super.C();
        this.M().o();
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.script.RoomScriptAdapter v8_1 = ((androidx.recyclerview.widget.RecyclerView) p8.findViewById(com.android.lib.base.ui.a.c));
        if (v8_1 == null) {
            v8_1 = ((com.yunke.home.databinding.FragmentRoomScriptListBinding) this.getVb()).baseListLayout;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "baseListLayout");
        }
        androidx.recyclerview.widget.RecyclerView v2 = v8_1;
        v2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v2.setAdapter(this.e);
        com.yunke.home.ui.script.RoomScriptListFragment$provideListImplementation$3 v9_4 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "requireContext(...)");
        v2.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v9_4, 10)));
        com.yunke.home.ui.script.RoomScriptAdapter v8_7 = this.e;
        com.yunke.home.ui.script.RoomScriptListFragment$provideListImplementation$3 v9_6 = this.getArguments();
        com.yunke.home.ui.script.RoomScriptListFragment$provideListImplementation$3 v0_3 = 0;
        if (v9_6 != null) {
            com.yunke.home.ui.script.RoomScriptListFragment$provideListImplementation$3 v9_7 = Long.valueOf(v9_6.getLong("selected_script_id", -1));
            if (v9_7.longValue() >= 0) {
                v0_3 = v9_7;
            }
        }
        v8_7.C(v0_3);
        this.e.B(new com.yunke.home.ui.script.RoomScriptListFragment$provideListImplementation$2(this));
        this.e.A(new com.yunke.home.ui.script.RoomScriptListFragment$provideListImplementation$3(this));
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, this.e, v2, 1, 0, 8, 0);
    }

    public final void O(com.yunke.api.home.model.LiveScriptEntity p5)
    {
        com.yunke.home.ui.script.RoomScriptListFragment$c v1_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_0, "提醒", "确定删除该剧本？");
        v0_1.S(new com.yunke.home.ui.script.RoomScriptListFragment$c(this, p5));
        new y1.a$a(this.requireContext()).n(1).d(v0_1).J();
        return;
    }

    public final void P(com.yunke.api.home.model.LiveScriptEntity p7)
    {
        com.yunke.home.ui.script.RoomScriptListFragment$d v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        com.yunke.home.ui.dialog.EditTwoItemDialog v0_1 = new com.yunke.home.ui.dialog.EditTwoItemDialog(v1_2, 0, 0, 6, 0);
        v0_1.R(new com.yunke.home.ui.script.RoomScriptListFragment$d(this, p7));
        com.lxj.xpopup.core.BasePopupView v6_2 = Boolean.TRUE;
        new y1.a$a(this.requireContext()).i(v6_2).j(v6_2).n(1).d(v0_1).J();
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
