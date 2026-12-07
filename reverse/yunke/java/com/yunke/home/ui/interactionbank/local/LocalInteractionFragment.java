package com.yunke.home.ui.interactionbank.local;
public final class LocalInteractionFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public int e;
    public int f;
    public com.yunke.home.model.vo.GroupVO g;
    public String h;
    public androidx.activity.result.ActivityResultLauncher i;
    public final kotlin.c j;

    public LocalInteractionFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_8 = kotlin.d.b(v1, new com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.interactionbank.detail.InteractionViewModel), new com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$special$$inlined$viewModels$default$3(v0_8), new com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$special$$inlined$viewModels$default$4(0, v0_8), new com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$special$$inlined$viewModels$default$5(this, v0_8));
        this.f = -1;
        this.h = "";
        this.j = kotlin.d.b(v1, new com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$adapter$2(this));
        return;
    }

    public static synthetic void J(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.interactionbank.local.LocalInteractionFragment.W(p0, p1);
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p0, int p1)
    {
        p0.S(p1);
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p0, int p1)
    {
        p0.T(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter M(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p0)
    {
        return p0.U();
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher N(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p0)
    {
        return p0.i;
    }

    public static final synthetic int O(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.detail.InteractionViewModel P(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p0)
    {
        return p0.V();
    }

    public static final synthetic void Q(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void R(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p0, int p1)
    {
        p0.Y(p1);
        return;
    }

    private final void S(int p8)
    {
        com.yunke.home.model.vo.InteractionDetailVO v0_2 = ((com.yunke.home.model.vo.InteractionDetailVO) this.U().getItem(p8));
        if (v0_2 != null) {
            com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$a v2_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            com.yunke.home.ui.dialog.ChangeNameDialog v1_0 = new com.yunke.home.ui.dialog.ChangeNameDialog(v2_2, v0_2.getInteractionMaterialEntity().getName(), 0, 4, 0);
            v1_0.T(new com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$a(v0_2, this, p8));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    private final void T(int p7)
    {
        com.yunke.home.model.vo.InteractionDetailVO v0_2 = ((com.yunke.home.model.vo.InteractionDetailVO) this.U().getItem(p7));
        if (v0_2 != null) {
            com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$b v2_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            String v3_1 = this.getString(com.yunke.home.R$string.dialog_del_material);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getString(...)");
            String v5_1 = this.getString(com.yunke.home.R$string.dialog_title_delete_msg);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getString(...)");
            com.yunke.home.ui.dialog.DelDialog v1_0 = new com.yunke.home.ui.dialog.DelDialog(v2_2, v3_1, v5_1);
            v1_0.S(new com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$b(this, p7, v0_2));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    private final com.yunke.home.ui.interactionbank.detail.InteractionViewModel V()
    {
        return ((com.yunke.home.ui.interactionbank.detail.InteractionViewModel) this.d.getValue());
    }

    public static final void W(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p3, androidx.activity.result.ActivityResult p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p4.getResultCode() == -1) {
            com.yunke.home.model.vo.InteractionDetailVO v4_3 = p4.getData();
            if (v4_3 != null) {
                com.yunke.home.model.vo.InteractionDetailVO v4_2 = ((com.yunke.home.model.vo.InteractionDetailVO) v4_3.getParcelableExtra("RETURN_DATA"));
                if (v4_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
                    Object[] v2_1 = new Object[0];
                    timber.log.Timber.a.a(v4_2.toString(), v2_1);
                    p3.U().add(v4_2);
                    p3.r();
                }
            }
        }
        return;
    }

    private final void X()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.home.databinding.FragmentInteractionBinding) this.getVb()).baseListLayout;
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_2.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 12)));
        return;
    }

    private final void Y(int p4)
    {
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v0_1 = new com.yunke.home.ui.dialog.ShowChangeDialogFragment(v1_1);
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_3 = this.getString(com.yunke.home.R$string.del_material);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(...)");
        v0_1.T(v1_3).U(new com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$d(this, p4));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void Z()
    {
        androidx.lifecycle.LiveData v0_1 = this.V().f();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$c v3_1 = new com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$c;
        v3_1(new com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$subscribeData$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public void B()
    {
        super.B();
        com.yunke.home.ui.interactionbank.detail.InteractionViewModel v0 = this.V();
        int v1_1 = this.g;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
            v1_1 = 0;
        }
        v0.g(Integer.parseInt(v1_1.getGroupId()), this.h, this.f, this.e);
        return;
    }

    public void C()
    {
        super.C();
        this.e = 0;
        com.yunke.home.ui.interactionbank.detail.InteractionViewModel v0_1 = this.V();
        int v1_2 = this.g;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
            v1_2 = 0;
        }
        v0_1.g(Integer.parseInt(v1_2.getGroupId()), this.h, this.f, this.e);
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter v1 = this.U();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentInteractionBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 1, 0, 8, 0);
    }

    public final com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter U()
    {
        return ((com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter) this.j.getValue());
    }

    public void onCreate(android.os.Bundle p3)
    {
        androidx.activity.result.ActivityResultLauncher v3_2;
        super.onCreate(p3);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        androidx.activity.result.ActivityResultLauncher v3_1 = this.getArguments();
        String v0_0 = 0;
        if (v3_1 == null) {
            v3_2 = 0;
        } else {
            v3_2 = ((com.yunke.home.model.vo.GroupVO) v3_1.getParcelable("group_vo"));
        }
        if (v3_2 != null) {
            this.g = v3_2;
            this.f = v3_2.getType();
            androidx.activity.result.ActivityResultLauncher v3_6 = this.g;
            if (v3_6 != null) {
                v0_0 = v3_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
            }
            this.h = v0_0.getName();
            androidx.activity.result.ActivityResultLauncher v3_11 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.interactionbank.local.d(this));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_11, "registerForActivityResult(...)");
            this.i = v3_11;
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
        this.X();
        this.Z();
        return;
    }
}
