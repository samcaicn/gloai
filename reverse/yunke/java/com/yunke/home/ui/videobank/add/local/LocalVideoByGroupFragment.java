package com.yunke.home.ui.videobank.add.local;
public final class LocalVideoByGroupFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public String e;
    public com.lxj.xpopup.core.BasePopupView f;
    public final kotlin.c g;

    public LocalVideoByGroupFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_6 = kotlin.d.b(v1, new com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel), new com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$special$$inlined$viewModels$default$3(v0_6), new com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$special$$inlined$viewModels$default$4(0, v0_6), new com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$special$$inlined$viewModels$default$5(this, v0_6));
        this.g = kotlin.d.b(v1, new com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$adapter$2(this));
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment p0, int p1)
    {
        p0.R(p1);
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment p0, int p1)
    {
        p0.S(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoAdapter L(com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment p0)
    {
        return p0.T();
    }

    public static final synthetic String M(com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView N(com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel O(com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment p0)
    {
        return p0.U();
    }

    public static final synthetic void P(com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment p0, com.lxj.xpopup.core.BasePopupView p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void Q(com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment p0, int p1)
    {
        p0.W(p1);
        return;
    }

    private final void R(int p8)
    {
        com.yunke.home.model.vo.ChooseVideoLibraryVO v0_2 = ((com.yunke.home.model.vo.ChooseVideoLibraryVO) this.T().getItem(p8));
        if (v0_2 != null) {
            com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$a v2_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            com.yunke.home.ui.dialog.ChangeNameDialog v1_0 = new com.yunke.home.ui.dialog.ChangeNameDialog(v2_2, v0_2.getVideo().getName(), 0, 4, 0);
            v1_0.T(new com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$a(v0_2, this, p8));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    private final void S(int p7)
    {
        com.yunke.home.model.vo.ChooseVideoLibraryVO v0_2 = ((com.yunke.home.model.vo.ChooseVideoLibraryVO) this.T().getItem(p7));
        if (v0_2 != null) {
            com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$b v2_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            String v3_1 = this.getString(com.yunke.home.R$string.dialog_del_material);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getString(...)");
            String v5_1 = this.getString(com.yunke.home.R$string.dialog_title_delete_msg);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getString(...)");
            com.yunke.home.ui.dialog.DelDialog v1_0 = new com.yunke.home.ui.dialog.DelDialog(v2_2, v3_1, v5_1);
            v1_0.S(new com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$b(this, p7, v0_2));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    private final void V()
    {
        String v0_5 = ((com.yunke.home.databinding.FragmentShowMediaVideoBinding) this.getVb()).baseListLayout;
        v0_5.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        long v2_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
        v0_5.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 5)));
        String v0_2 = this.e;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
            v0_2 = 0;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_2, "-1")) {
            ((com.yunke.home.databinding.FragmentShowMediaVideoBinding) this.getVb()).clBottom.setVisibility(0);
        } else {
            ((com.yunke.home.databinding.FragmentShowMediaVideoBinding) this.getVb()).clBottom.setVisibility(8);
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_4 = ((com.yunke.home.databinding.FragmentShowMediaVideoBinding) this.getVb()).clBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "clBottom");
        x.c.n(v1_4, 0, new com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$setupViews$2(this), 1, 0);
        return;
    }

    private final void W(int p4)
    {
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v0_1 = new com.yunke.home.ui.dialog.ShowChangeDialogFragment(v1_1);
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_3 = this.getString(com.yunke.home.R$string.del_material);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(...)");
        v0_1.T(v1_3).U(new com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$d(this, p4));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void X()
    {
        this.U().k().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$c(new com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.U().h();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$c v4_1 = new com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$c;
        v4_1(new com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public void C()
    {
        super.C();
        com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel v0 = this.U();
        int v1_1 = this.e;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
            v1_1 = 0;
        }
        v0.l(Integer.parseInt(v1_1));
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.videobank.add.local.LocalVideoAdapter v1 = this.T();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentShowMediaVideoBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final com.yunke.home.ui.videobank.add.local.LocalVideoAdapter T()
    {
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoAdapter) this.g.getValue());
    }

    public final com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel U()
    {
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel) this.d.getValue());
    }

    public void onCreate(android.os.Bundle p3)
    {
        int v3_3;
        super.onCreate(p3);
        int v3_2 = this.getArguments();
        if (v3_2 == 0) {
            v3_3 = 0;
        } else {
            v3_3 = v3_2.getString("group_id");
        }
        if (v3_3 != 0) {
            this.e = v3_3;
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
}
