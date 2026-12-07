package com.yunke.home.ui.interactionbank.remote;
public final class RemoteInteractionFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public int e;
    public int f;
    public com.yunke.home.model.vo.GroupVO g;
    public String h;
    public final kotlin.c i;

    public RemoteInteractionFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_8 = kotlin.d.b(v1, new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel), new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$special$$inlined$viewModels$default$3(v0_8), new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$special$$inlined$viewModels$default$4(0, v0_8), new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$special$$inlined$viewModels$default$5(this, v0_8));
        this.f = -1;
        this.h = "";
        this.i = kotlin.d.b(v1, new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$adapter$2(this));
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment p0, int p1)
    {
        p0.R(p1);
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment p0, int p1)
    {
        p0.S(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.remote.RemoteInteractionDetailAdapter L(com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment p0)
    {
        return p0.T();
    }

    public static final synthetic com.yunke.home.model.vo.GroupVO M(com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment p0)
    {
        return p0.g;
    }

    public static final synthetic int N(com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel O(com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment p0)
    {
        return p0.U();
    }

    public static final synthetic void P(com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void Q(com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment p0, int p1)
    {
        p0.W(p1);
        return;
    }

    private final void R(int p8)
    {
        com.yunke.api.live.model.InteractionAction v0_2 = ((com.yunke.api.live.model.InteractionAction) this.T().getItem(p8));
        if (v0_2 != null) {
            com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$a v2_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            com.yunke.home.ui.dialog.ChangeNameDialog v1_0 = new com.yunke.home.ui.dialog.ChangeNameDialog(v2_2, v0_2.getName(), 0, 4, 0);
            v1_0.T(new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$a(v0_2, this, p8));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    private final void S(int p7)
    {
        com.yunke.api.live.model.InteractionAction v0_2 = ((com.yunke.api.live.model.InteractionAction) this.T().getItem(p7));
        if (v0_2 != null) {
            com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$b v2_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            String v3_1 = this.getString(com.yunke.home.R$string.dialog_del_material);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getString(...)");
            String v5_1 = this.getString(com.yunke.home.R$string.dialog_title_delete_msg);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getString(...)");
            com.yunke.home.ui.dialog.DelDialog v1_0 = new com.yunke.home.ui.dialog.DelDialog(v2_2, v3_1, v5_1);
            v1_0.S(new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$b(this, v0_2, p7));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    private final void V()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.home.databinding.FragmentInteractionBinding) this.getVb()).baseListLayout;
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_2.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 12)));
        return;
    }

    private final void W(int p4)
    {
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v0_1 = new com.yunke.home.ui.dialog.ShowChangeDialogFragment(v1_1);
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_3 = this.getString(com.yunke.home.R$string.del_material);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(...)");
        v0_1.T(v1_3).U(new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$d(this, p4));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void X()
    {
        this.U().p().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$c(new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$subscribeData$1(this)));
        this.U().m().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$c(new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$subscribeData$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.U().i();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$c v4_1 = new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$c;
        v4_1(new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment$subscribeData$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    public void B()
    {
        super.B();
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel v0 = this.U();
        String v1_1 = this.g;
        int v2_0 = 0;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
            v1_1 = 0;
        }
        String v1_0 = v1_1.getGroupId();
        com.yunke.home.model.vo.GroupVO v4 = this.g;
        if (v4 != null) {
            v2_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
        }
        v0.l(v1_0, v2_0.getType(), this.e);
        return;
    }

    public void C()
    {
        super.C();
        this.e = 1;
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel v0_1 = this.U();
        String v1_0 = this.g;
        int v2_0 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
            v1_0 = 0;
        }
        String v1_1 = v1_0.getGroupId();
        com.yunke.home.model.vo.GroupVO v4 = this.g;
        if (v4 != null) {
            v2_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
        }
        v0_1.l(v1_1, v2_0.getType(), this.e);
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionDetailAdapter v1 = this.T();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentInteractionBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 1, 0, 8, 0);
    }

    public final com.yunke.home.ui.interactionbank.remote.RemoteInteractionDetailAdapter T()
    {
        return ((com.yunke.home.ui.interactionbank.remote.RemoteInteractionDetailAdapter) this.i.getValue());
    }

    public final com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel U()
    {
        return ((com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel) this.d.getValue());
    }

    public void onCreate(android.os.Bundle p3)
    {
        String v3_2;
        super.onCreate(p3);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        String v3_1 = this.getArguments();
        String v0_0 = 0;
        if (v3_1 == null) {
            v3_2 = 0;
        } else {
            v3_2 = ((com.yunke.home.model.vo.GroupVO) v3_1.getParcelable("group_vo"));
        }
        if (v3_2 != null) {
            this.g = v3_2;
            this.f = v3_2.getType();
            String v3_6 = this.g;
            if (v3_6 != null) {
                v0_0 = v3_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
            }
            this.h = v0_0.getName();
            return;
        } else {
            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
            return;
        }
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
        this.V();
        this.X();
        return;
    }

    public void q()
    {
        super.q();
        this.A().getStateLayoutConfig().b(4, this.getString(com.android.lib.base.R$string.base_error_no_data), "去企业后台添加回复");
        return;
    }
}
