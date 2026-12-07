package com.yunke.home.ui.group.interaction;
public final class InteractionRemoteGroupFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public boolean d;
    public final kotlin.c e;
    public int f;
    public com.lxj.xpopup.core.BasePopupView g;
    public final kotlin.c h;

    public InteractionRemoteGroupFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_7 = kotlin.d.b(v1, new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$special$$inlined$viewModels$default$1(this)));
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel), new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$special$$inlined$viewModels$default$3(v0_7), new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$special$$inlined$viewModels$default$4(0, v0_7), new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$special$$inlined$viewModels$default$5(this, v0_7));
        this.f = 1;
        this.h = kotlin.d.b(v1, new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$adapter$2(this));
        return;
    }

    public static synthetic void J(com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment.X(p0, p1);
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment p0, int p1)
    {
        p0.S(p1);
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment p0, int p1)
    {
        p0.T(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.group.ManageGroupAdapter M(com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment p0)
    {
        return p0.U();
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView N(com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment p0)
    {
        return p0.g;
    }

    public static final synthetic int O(com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel P(com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment p0)
    {
        return p0.V();
    }

    public static final synthetic void Q(com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment p0, int p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void R(com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment p0, int p1)
    {
        p0.Z(p1);
        return;
    }

    private final void S(int p7)
    {
        com.lxj.xpopup.core.BasePopupView v7_10 = ((com.yunke.home.model.vo.GroupVO) this.U().getItem(p7));
        if (v7_10 != null) {
            int v1_5 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "requireContext(...)");
            com.yunke.home.ui.dialog.ChangeNameDialog v0_1 = new com.yunke.home.ui.dialog.ChangeNameDialog(v1_5, v7_10.getName(), 0, 4, 0);
            v0_1.T(new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$a(this, v7_10));
            this.g = new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
            return;
        } else {
            return;
        }
    }

    private final void T(int p6)
    {
        com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$b v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        String v2_2 = this.getString(com.yunke.home.R$string.del_lib_name_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
        String v4_1 = this.getString(com.yunke.home.R$string.del_lib_video_name_msg);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getString(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_2, v2_2, v4_1);
        v0_1.S(new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$b(this, p6));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final com.yunke.home.ui.group.ManageGroupAdapter U()
    {
        return ((com.yunke.home.ui.group.ManageGroupAdapter) this.h.getValue());
    }

    private final void W()
    {
        ((com.yunke.home.databinding.FragmentManageGroupBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$d(this));
        android.widget.TextView v0_1 = ((com.yunke.home.databinding.FragmentManageGroupBinding) this.getVb()).baseListLayout;
        v0_1.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        int v2_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
        v0_1.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_1, 10)));
        ((com.yunke.home.databinding.FragmentManageGroupBinding) this.getVb()).tvAdd.setOnClickListener(new com.yunke.home.ui.group.interaction.a(this));
        return;
    }

    public static final void X(com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.Y();
        return;
    }

    private final void Y()
    {
        y1.a$a v1_4 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
        com.lxj.xpopup.core.BasePopupView v0_3 = new com.yunke.home.ui.dialog.AddGroupDialog(v1_4, "添加分组");
        v0_3.T(new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$e(v0_3, this));
        this.g = new y1.a$a(this.requireContext()).p(Boolean.TRUE).h(0).o(0).k(0).d(v0_3).J();
        return;
    }

    private final void Z(int p4)
    {
        com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$f v1_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v0_1 = new com.yunke.home.ui.dialog.ShowChangeDialogFragment(v1_0);
        v0_1.U(new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$f(this, p4));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void a0()
    {
        this.V().j().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$c(new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$subscribe$1(this)));
        this.V().h().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$c(new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$subscribe$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.V().i();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$c v4_1 = new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$c;
        v4_1(new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment$subscribe$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    public void B()
    {
        super.B();
        com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel.l(this.V(), this.f, 0, 2, 0);
        return;
    }

    public void C()
    {
        super.C();
        this.f = 1;
        com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel.l(this.V(), this.f, 0, 2, 0);
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.group.ManageGroupAdapter v1 = this.U();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentManageGroupBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 1, 0, 8, 0);
    }

    public final com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel V()
    {
        return ((com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel) this.e.getValue());
    }

    public void onCreate(android.os.Bundle p2)
    {
        int v2_2;
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        int v2_1 = this.getArguments();
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.getBoolean("toAddGroup");
        }
        this.d = v2_2;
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
        this.W();
        this.a0();
        if (this.d) {
            this.d = 0;
            this.Y();
        }
        return;
    }
}
