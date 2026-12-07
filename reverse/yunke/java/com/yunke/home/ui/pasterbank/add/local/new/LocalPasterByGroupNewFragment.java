package com.yunke.home.ui.pasterbank.add.local.new;
public final class LocalPasterByGroupNewFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public String e;
    public androidx.activity.result.ActivityResultLauncher f;
    public final kotlin.c g;

    public LocalPasterByGroupNewFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_6 = kotlin.d.b(v1, new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel), new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$special$$inlined$viewModels$default$3(v0_6), new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$special$$inlined$viewModels$default$4(0, v0_6), new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$special$$inlined$viewModels$default$5(this, v0_6));
        this.g = kotlin.d.b(v1, new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$adapter$2(this));
        return;
    }

    public static synthetic void J(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment.W(p0, p1);
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment p0, int p1)
    {
        p0.R(p1);
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment p0, int p1)
    {
        p0.T(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.pasterbank.add.local.new.LocalPasterNewAdapter M(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment p0)
    {
        return p0.U();
    }

    public static final synthetic String N(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher O(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel P(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment p0)
    {
        return p0.V();
    }

    public static final synthetic void Q(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment p0, int p1)
    {
        p0.Y(p1);
        return;
    }

    private final void R(int p8)
    {
        com.yunke.home.model.db.table.PasterLayerConfigEntity v0_2 = ((com.yunke.home.model.db.table.PasterLayerConfigEntity) this.U().getItem(p8));
        if (v0_2 != null) {
            com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$a v2_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            com.yunke.home.ui.dialog.ChangeNameDialog v1_0 = new com.yunke.home.ui.dialog.ChangeNameDialog(v2_2, v0_2.getPasterName(), 0, 4, 0);
            v1_0.T(new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$a(v0_2, this, p8));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    private final void T(int p7)
    {
        com.yunke.home.model.db.table.PasterLayerConfigEntity v0_2 = ((com.yunke.home.model.db.table.PasterLayerConfigEntity) this.U().getItem(p7));
        if (v0_2 != null) {
            com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$c v2_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            String v3_1 = this.getString(com.yunke.home.R$string.dialog_del_material);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getString(...)");
            String v5_1 = this.getString(com.yunke.home.R$string.dialog_title_delete_msg);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getString(...)");
            com.yunke.home.ui.dialog.DelDialog v1_0 = new com.yunke.home.ui.dialog.DelDialog(v2_2, v3_1, v5_1);
            v1_0.S(new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$c(this, p7, v0_2));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    public static final void W(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment p6, androidx.activity.result.ActivityResult p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        long v0_1 = timber.log.Timber.a;
        String v1_7 = new StringBuilder();
        v1_7.append("mLauncher result=");
        v1_7.append(p7);
        v1_7.append(" ");
        String v4_0 = new Object[0];
        v0_1.a(v1_7.toString(), v4_0);
        if (p7.getResultCode() == -1) {
            com.yunke.home.model.db.table.PasterLayerConfigEntity v7_1 = p7.getData();
            if (v7_1 != null) {
                com.yunke.home.model.db.table.PasterLayerConfigEntity v7_3;
                if (android.os.Build$VERSION.SDK_INT < 33) {
                    v7_3 = ((com.yunke.home.model.db.table.PasterLayerConfigEntity) v7_1.getParcelableExtra("DATA"));
                } else {
                    v7_3 = ((com.yunke.home.model.db.table.PasterLayerConfigEntity) com.yunke.home.ui.bgmusic.local.e.a(v7_1, "DATA", com.yunke.home.model.db.table.PasterLayerConfigEntity));
                }
                String v1_6 = new StringBuilder();
                v1_6.append("mLauncher pasterMaterial=");
                v1_6.append(v7_3);
                v1_6.append(" ");
                Object[] v2_0 = new Object[0];
                v0_1.a(v1_6.toString(), v2_0);
                if (v7_3 != null) {
                    long v0_2 = p6.e;
                    if (v0_2 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
                        v0_2 = 0;
                    }
                    v7_3.setGroupId(Long.parseLong(v0_2));
                    p6.U().e(0, v7_3);
                }
            }
        }
        return;
    }

    private final void X()
    {
        String v0_5 = ((com.yunke.home.databinding.FragmentShowMediaBinding) this.getVb()).baseListLayout;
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
            ((com.yunke.home.databinding.FragmentShowMediaBinding) this.getVb()).clBottom.setVisibility(0);
        } else {
            ((com.yunke.home.databinding.FragmentShowMediaBinding) this.getVb()).clBottom.setVisibility(8);
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_4 = ((com.yunke.home.databinding.FragmentShowMediaBinding) this.getVb()).clBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "clBottom");
        x.c.n(v1_4, 0, new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$setupViews$2(this), 1, 0);
        return;
    }

    private final void Y(int p4)
    {
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v0_1 = new com.yunke.home.ui.dialog.ShowChangeDialogFragment(v1_1);
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_3 = this.getString(com.yunke.home.R$string.del_material);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(...)");
        v0_1.T(v1_3).U(new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$e(this, p4));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void Z()
    {
        androidx.lifecycle.LiveData v0_1 = this.V().h();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$d v3_1 = new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$d;
        v3_1(new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public void C()
    {
        super.C();
        com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel v0 = this.V();
        int v3_1 = this.e;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
            v3_1 = 0;
        }
        v0.i(Long.parseLong(v3_1));
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.pasterbank.add.local.new.LocalPasterNewAdapter v1 = this.U();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentShowMediaBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final void S()
    {
        y1.a$a v1_4 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog v0_1 = new com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog(v1_4, "选择画面比例", "原始比例", "横屏4:3");
        v0_1.setData(0);
        v0_1.V(new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment$b(this));
        Boolean v2_0 = Boolean.FALSE;
        com.lxj.xpopup.core.BasePopupView v5_5 = new y1.a$a(this.requireContext()).m(1).j(v2_0).n(1).l(v2_0).d(v0_1);
        if (v5_5 != null) {
            v5_5.J();
        }
        return;
    }

    public final com.yunke.home.ui.pasterbank.add.local.new.LocalPasterNewAdapter U()
    {
        return ((com.yunke.home.ui.pasterbank.add.local.new.LocalPasterNewAdapter) this.g.getValue());
    }

    public final com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel V()
    {
        return ((com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel) this.d.getValue());
    }

    public void onCreate(android.os.Bundle p3)
    {
        androidx.activity.result.ActivityResultLauncher v3_6;
        super.onCreate(p3);
        androidx.activity.result.ActivityResultLauncher v3_4 = this.getArguments();
        if (v3_4 == null) {
            v3_6 = 0;
        } else {
            v3_6 = v3_4.getString("group_id");
        }
        if (v3_6 != null) {
            this.e = v3_6;
            androidx.activity.result.ActivityResultLauncher v3_3 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.pasterbank.add.local.new.a(this));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "registerForActivityResult(...)");
            this.f = v3_3;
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
