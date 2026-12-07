package com.yunke.home.ui.task;
public final class LiveTaskListFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public static final com.yunke.home.ui.task.LiveTaskListFragment$Companion Companion;
    public int d;
    public int e;
    public final kotlin.c f;
    public final kotlin.c g;

    static LiveTaskListFragment()
    {
        com.yunke.home.ui.task.LiveTaskListFragment.Companion = new com.yunke.home.ui.task.LiveTaskListFragment$Companion(0);
        return;
    }

    public LiveTaskListFragment()
    {
        this.d = 1;
        this.e = -1;
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_1 = kotlin.d.b(v1, new com.yunke.home.ui.task.LiveTaskListFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.task.LiveTaskListFragment$special$$inlined$viewModels$default$1(this)));
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.task.LiveTaskViewModel), new com.yunke.home.ui.task.LiveTaskListFragment$special$$inlined$viewModels$default$3(v0_1), new com.yunke.home.ui.task.LiveTaskListFragment$special$$inlined$viewModels$default$4(0, v0_1), new com.yunke.home.ui.task.LiveTaskListFragment$special$$inlined$viewModels$default$5(this, v0_1));
        this.g = kotlin.d.b(v1, new com.yunke.home.ui.task.LiveTaskListFragment$adapter$2(this));
        return;
    }

    public static final synthetic com.yunke.home.ui.task.LiveTaskAdapter J(com.yunke.home.ui.task.LiveTaskListFragment p0)
    {
        return p0.O();
    }

    public static final synthetic int K(com.yunke.home.ui.task.LiveTaskListFragment p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.home.ui.task.LiveTaskViewModel L(com.yunke.home.ui.task.LiveTaskListFragment p0)
    {
        return p0.P();
    }

    public static final synthetic void M(com.yunke.home.ui.task.LiveTaskListFragment p0, String p1, int p2)
    {
        p0.Q(p1, p2);
        return;
    }

    public static final synthetic void N(com.yunke.home.ui.task.LiveTaskListFragment p0, int p1)
    {
        p0.d = p1;
        return;
    }

    private final void R()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.home.databinding.FragmentLiveTaskListBinding) this.getVb()).baseListLayout;
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_2.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 5)));
        return;
    }

    private final void S()
    {
        this.P().g().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.task.LiveTaskListFragment$b(new com.yunke.home.ui.task.LiveTaskListFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.P().i();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.task.LiveTaskListFragment$b v4_1 = new com.yunke.home.ui.task.LiveTaskListFragment$b;
        v4_1(new com.yunke.home.ui.task.LiveTaskListFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public void B()
    {
        this.P().h(this.d, 20, this.e);
        return;
    }

    public void C()
    {
        super.C();
        this.d = 1;
        this.P().h(this.d, 20, this.e);
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.task.LiveTaskAdapter v1 = this.O();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentLiveTaskListBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 1, 0, 8, 0);
    }

    public final com.yunke.home.ui.task.LiveTaskAdapter O()
    {
        return ((com.yunke.home.ui.task.LiveTaskAdapter) this.g.getValue());
    }

    public final com.yunke.home.ui.task.LiveTaskViewModel P()
    {
        return ((com.yunke.home.ui.task.LiveTaskViewModel) this.f.getValue());
    }

    public final void Q(String p5, int p6)
    {
        com.yunke.home.ui.task.LiveTaskListFragment$a v1_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_0, "确定作废该任务吗？", "");
        v0_1.S(new com.yunke.home.ui.task.LiveTaskListFragment$a(this, p5, p6));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        int v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        int v2_1 = this.getArguments();
        if (v2_1 == 0) {
            v2_2 = -1;
        } else {
            v2_2 = v2_1.getInt("type");
        }
        this.e = v2_2;
        this.R();
        this.S();
        this.c();
        return;
    }
}
