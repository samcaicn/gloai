package com.yunke.home.ui.script;
public final class ChooseScriptForStudioFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public final com.yunke.home.ui.script.RoomScriptAdapter e;

    public ChooseScriptForStudioFragment()
    {
        com.yunke.home.ui.script.RoomScriptAdapter v0_5 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.script.ChooseScriptForStudioFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.script.ChooseScriptForStudioFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.script.RoomScriptListViewModel), new com.yunke.home.ui.script.ChooseScriptForStudioFragment$special$$inlined$viewModels$default$3(v0_5), new com.yunke.home.ui.script.ChooseScriptForStudioFragment$special$$inlined$viewModels$default$4(0, v0_5), new com.yunke.home.ui.script.ChooseScriptForStudioFragment$special$$inlined$viewModels$default$5(this, v0_5));
        com.yunke.home.ui.script.RoomScriptAdapter v0_4 = new com.yunke.home.ui.script.RoomScriptAdapter();
        v0_4.D(0);
        this.e = v0_4;
        return;
    }

    public static final synthetic com.yunke.home.ui.script.RoomScriptListViewModel J(com.yunke.home.ui.script.ChooseScriptForStudioFragment p0)
    {
        return p0.K();
    }

    private final void L()
    {
        ((com.yunke.home.databinding.FragmentChooseScriptForStudioBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.script.ChooseScriptForStudioFragment$b(this));
        return;
    }

    private final void M()
    {
        androidx.lifecycle.LiveData v0_1 = this.K().h();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.script.ChooseScriptForStudioFragment$a v3_1 = new com.yunke.home.ui.script.ChooseScriptForStudioFragment$a;
        v3_1(new com.yunke.home.ui.script.ChooseScriptForStudioFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public void B()
    {
        super.B();
        this.K().m();
        return;
    }

    public void C()
    {
        super.C();
        this.K().o();
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.script.RoomScriptAdapter v8_1 = ((androidx.recyclerview.widget.RecyclerView) p8.findViewById(com.android.lib.base.ui.a.c));
        if (v8_1 == null) {
            v8_1 = ((com.yunke.home.databinding.FragmentChooseScriptForStudioBinding) this.getVb()).baseListLayout;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "baseListLayout");
        }
        androidx.recyclerview.widget.RecyclerView v2 = v8_1;
        v2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v2.setAdapter(this.e);
        com.yunke.home.ui.script.ChooseScriptForStudioFragment$provideListImplementation$2 v9_4 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "requireContext(...)");
        v2.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v9_4, 12)));
        com.yunke.home.ui.script.RoomScriptAdapter v8_7 = this.e;
        com.yunke.home.ui.script.ChooseScriptForStudioFragment$provideListImplementation$2 v9_6 = this.getArguments();
        com.yunke.home.ui.script.ChooseScriptForStudioFragment$provideListImplementation$2 v0_3 = 0;
        if (v9_6 != null) {
            com.yunke.home.ui.script.ChooseScriptForStudioFragment$provideListImplementation$2 v9_7 = Long.valueOf(v9_6.getLong("selected_script_id", -1));
            if (v9_7.longValue() >= 0) {
                v0_3 = v9_7;
            }
        }
        v8_7.C(v0_3);
        this.e.B(new com.yunke.home.ui.script.ChooseScriptForStudioFragment$provideListImplementation$2(this));
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, this.e, v2, 1, 0, 8, 0);
    }

    public final com.yunke.home.ui.script.RoomScriptListViewModel K()
    {
        return ((com.yunke.home.ui.script.RoomScriptListViewModel) this.d.getValue());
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
        this.L();
        this.M();
        return;
    }
}
