package com.yunke.home.ui.pasterbank.add.local;
public final class AddPasterListFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$Companion Companion;
    public final kotlin.c a;
    public String b;
    public com.lxj.xpopup.core.BasePopupView c;
    public final kotlin.c d;
    public com.yunke.home.model.db.table.PasterMaterialGroupEntity e;
    public androidx.activity.result.ActivityResultLauncher f;

    static AddPasterListFragment()
    {
        com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.Companion = new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$Companion(0);
        return;
    }

    public AddPasterListFragment()
    {
        kotlin.c v0_0 = kotlin.LazyThreadSafetyMode.NONE;
        this.a = kotlin.d.b(v0_0, new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$mAdapter$2(this));
        this.b = "";
        kotlin.c v0_1 = kotlin.d.b(v0_0, new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel), new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$special$$inlined$viewModels$default$3(v0_1), new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$special$$inlined$viewModels$default$4(0, v0_1), new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$special$$inlined$viewModels$default$5(this, v0_1));
        return;
    }

    public static synthetic void A(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p0, com.chad.library.adapter4.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.T(p0, p1, p2, p3);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.V(p0, p1);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p0, com.chad.library.adapter4.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.U(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p0, String p1, int p2)
    {
        p0.N(p1, p2);
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p0, int p1)
    {
        p0.O(p1);
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p0, int p1)
    {
        p0.P(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter G(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p0)
    {
        return p0.R();
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher H(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView I(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p0)
    {
        return p0.c;
    }

    public static final synthetic String J(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p0)
    {
        return p0.b;
    }

    public static final synthetic void K(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p0, int p1, int p2)
    {
        p0.Y(p1, p2);
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p0)
    {
        p0.Z();
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p0, com.lxj.xpopup.core.BasePopupView p1)
    {
        p0.c = p1;
        return;
    }

    private final void O(int p8)
    {
        com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$a v0_4 = ((com.yunke.home.model.db.table.PasterMaterialEntity) this.R().getItem(p8));
        if (v0_4 != null) {
            android.content.Context v2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
            com.yunke.home.ui.dialog.ChangeNameDialog v1_0 = new com.yunke.home.ui.dialog.ChangeNameDialog(v2, v0_4.getFileName(), 0, 4, 0);
            v1_0.T(new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$a(this, p8));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    private final void P(int p6)
    {
        com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$b v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        String v2_2 = this.getString(com.yunke.home.R$string.dialog_title_confirmation_delete);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
        String v4_1 = this.getString(com.yunke.home.R$string.dialog_title_delete_msg);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getString(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_2, v2_2, v4_1);
        v0_1.S(new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$b(this, p6));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void S()
    {
        this.R().setAnimationEnable(1);
        ((com.yunke.home.databinding.FragmentAddPasterListBinding) this.getVb()).rvTokerRecord.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        this.R().setStateViewEnable(1);
        this.R().setStateView(new com.yunke.home.view.EmptyView(this.getContext(), com.yunke.home.R$drawable.icon_empty_bg, this.getString(com.yunke.home.R$string.empty_msg), 100));
        this.R().addOnItemChildClickListener(com.yunke.home.R$id.iv_show_change, new com.yunke.home.ui.pasterbank.add.local.e(this));
        this.R().addOnItemChildClickListener(com.yunke.home.R$id.rootView, new com.yunke.home.ui.pasterbank.add.local.f(this));
        ((com.yunke.home.databinding.FragmentAddPasterListBinding) this.getVb()).rvTokerRecord.setAdapter(this.R());
        return;
    }

    public static final void T(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p1, com.chad.library.adapter4.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 1>");
        p1.a0(p4);
        return;
    }

    public static final void U(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p1, com.chad.library.adapter4.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 1>");
        com.yunke.home.ui.videobank.play.VideoPlayFragment v2_3 = new com.yunke.home.ui.videobank.play.VideoPlayFragment();
        String v3_3 = new android.os.Bundle();
        v3_3.putString("uri", ((com.yunke.home.model.db.table.PasterMaterialEntity) p1.R().getItems().get(p4)).getFilePath());
        v2_3.setArguments(v3_3);
        v2_3.show(p1.getChildFragmentManager(), "VideoPlayFragment");
        return;
    }

    public static final void V(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        int v4_1 = p3.f;
        if (v4_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLauncher");
            v4_1 = 0;
        }
        android.content.Intent v3_1 = p3.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v4_1.launch(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsActivity$Companion.build$default(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsActivity.Companion, v3_1, 0, 2, 0));
        return;
    }

    public static final void X(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p6, androidx.activity.result.ActivityResult p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        timber.log.Timber$a v0_1 = timber.log.Timber.a;
        com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter v1_7 = new StringBuilder();
        v1_7.append("mLauncher result=");
        v1_7.append(p7);
        v1_7.append(" ");
        int v4_0 = new Object[0];
        v0_1.a(v1_7.toString(), v4_0);
        if (p7.getResultCode() == -1) {
            Object[] v7_1 = p7.getData();
            if (v7_1 != null) {
                Object[] v7_3;
                if (android.os.Build$VERSION.SDK_INT < 33) {
                    v7_3 = ((com.yunke.home.model.db.table.PasterMaterialEntity) v7_1.getParcelableExtra("pasterMaterial"));
                } else {
                    v7_3 = ((com.yunke.home.model.db.table.PasterMaterialEntity) com.yunke.home.ui.bgmusic.local.e.a(v7_1, "pasterMaterial", com.yunke.home.model.db.table.PasterMaterialEntity));
                }
                com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter v1_6 = new StringBuilder();
                v1_6.append("mLauncher pasterMaterial=");
                v1_6.append(v7_3);
                v1_6.append(" ");
                int v4_4 = new Object[0];
                v0_1.a(v1_6.toString(), v4_4);
                if (v7_3 != null) {
                    int v4_5;
                    com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter v1_9 = p6.e;
                    if (v1_9 == null) {
                        v4_5 = 0;
                    } else {
                        v4_5 = v1_9.getId();
                    }
                    v7_3.setGroupId(v4_5);
                    v7_3.setOrder(p6.R().getItems().size());
                    if (v7_3.getCreateTime() != null) {
                        p6.R().set(v7_3.getChangeId(), v7_3);
                    } else {
                        v7_3.setCreateTime(new java.util.Date());
                        v7_3.setUpdateTime(new java.util.Date());
                        p6.R().add(v7_3);
                    }
                }
                String v6_3 = com.blankj.utilcode.util.i.g(p6.R().getItems());
                Object[] v7_6 = new StringBuilder();
                v7_6.append("mLauncher pasterMaterial=$");
                v7_6.append(v6_3);
                v7_6.append(" ");
                Object[] v7_7 = new Object[0];
                v0_1.a(v7_6.toString(), v7_7);
            }
        }
        return;
    }

    private final void Z()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b, "new")) {
            com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel v0_9 = this.Q();
            com.yunke.home.model.db.table.PasterMaterialGroupEntity v1_3 = this.e;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
            v0_9.t(v1_3, this.R().getItems());
            return;
        } else {
            this.Q().q(new com.yunke.home.model.db.table.PasterMaterialGroupEntity(0, ((com.yunke.home.databinding.FragmentAddPasterListBinding) this.getVb()).etGroup.getText().toString(), new java.util.Date(), new java.util.Date(), this.R().getItems().size(), 0, 33, 0), this.R().getItems());
            return;
        }
    }

    private final void a0(int p4)
    {
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v0_1 = new com.yunke.home.ui.dialog.ShowChangeDialogFragment(v1_1);
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_3 = this.getString(com.yunke.home.R$string.del_paster);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(...)");
        v0_1.T(v1_3).U(new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$e(this, p4));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.FragmentAddPasterListBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$c(this));
        ((com.yunke.home.databinding.FragmentAddPasterListBinding) this.getVb()).tvAdd.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.d(this));
        return;
    }

    public static synthetic void z(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.X(p0, p1);
        return;
    }

    public final void N(String p6, int p7)
    {
        com.yunke.home.model.db.table.PasterMaterialEntity v0_5 = ((com.yunke.home.model.db.table.PasterMaterialEntity) this.R().getItem(p7));
        if (v0_5 != null) {
            v0_5.setFileName(p6);
            if (v0_5.getId() >= 0) {
                this.Q().p(v0_5.getId(), p6);
            }
        }
        com.yunke.home.model.db.table.PasterMaterialEntity v0_3 = ((com.yunke.home.model.db.table.PasterMaterialEntity) this.R().getItem(p7));
        if (v0_3 != null) {
            v0_3.setPasterName(p6);
        }
        this.R().notifyItemChanged(p7);
        return;
    }

    public final com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel Q()
    {
        return ((com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel) this.d.getValue());
    }

    public final com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter R()
    {
        return ((com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter) this.a.getValue());
    }

    public final void W()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b, "new")) {
            androidx.lifecycle.LiveData v0_6 = this.Q();
            androidx.lifecycle.LifecycleOwner v1_4 = this.e;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
            v0_6.i(v1_4.getId());
        }
        this.Q().m().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$d(new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$initViewModel$1(this)));
        androidx.lifecycle.LiveData v0_4 = this.Q().h();
        androidx.lifecycle.LifecycleOwner v1_3 = this.getViewLifecycleOwner();
        com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$d v4_1 = new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$d;
        v4_1(new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$initViewModel$2(this));
        v0_4.observe(v1_3, v4_1);
        return;
    }

    public final void Y(int p10, int p11)
    {
        com.yunke.home.model.db.table.PasterMaterialGroupEntity v0_5 = ((com.yunke.home.model.db.table.PasterMaterialEntity) this.R().getItem(p10));
        if ((v0_5 != null) && (v0_5.getId() >= 0)) {
            com.yunke.home.model.db.table.PasterMaterialGroupEntity v1_0 = this.e;
            int v2 = 0;
            if (v1_0 != null) {
                int v3_0;
                if (v1_0 == null) {
                    v3_0 = 0;
                } else {
                    v3_0 = v1_0.getMaterialSceneCount();
                }
                v1_0.setMaterialSceneCount((v3_0 - 1));
            }
            com.yunke.home.model.db.table.PasterMaterialGroupEntity v1_1 = this.e;
            if (v1_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                if (v1_1.getMaterialSceneCount() < 0) {
                    com.yunke.home.model.db.table.PasterMaterialGroupEntity v1_3 = this.e;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                    v1_3.setMaterialSceneCount(0);
                }
            }
            com.yunke.home.model.db.table.PasterMaterialGroupEntity v0_3;
            int v3_2 = this.Q();
            long v4 = v0_5.getId();
            com.yunke.home.model.db.table.PasterMaterialGroupEntity v0_2 = this.e;
            if (v0_2 == null) {
                v0_3 = 0;
            } else {
                v0_3 = Long.valueOf(v0_2.getId());
            }
            int v6 = v0_3;
            com.yunke.home.model.db.table.PasterMaterialGroupEntity v0_6 = this.e;
            if (v0_6 != null) {
                v2 = v0_6.getMaterialSceneCount();
            }
            v3_2.g(v4, v6, v2, p11);
        }
        this.R().removeAt(p10);
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        androidx.activity.result.ActivityResultLauncher v2_2;
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        androidx.activity.result.ActivityResultLauncher v2_1 = this.getArguments();
        if (v2_1 == null) {
            v2_2 = 0;
        } else {
            v2_2 = ((com.yunke.home.model.db.table.PasterMaterialGroupEntity) v2_1.getParcelable("group"));
        }
        this.e = v2_2;
        androidx.activity.result.ActivityResultLauncher v2_7 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.pasterbank.add.local.g(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "registerForActivityResult(...)");
        this.f = v2_7;
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        com.lxj.xpopup.core.BasePopupView v0_1 = this.c;
        if (v0_1 != null) {
            v0_1.p();
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.R().notifyDataSetChanged();
        return;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        com.hjq.bar.TitleBar v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        com.hjq.bar.TitleBar v3_9 = this.getArguments();
        String v4_1 = 0;
        if (v3_9 == null) {
            v3_1 = 0;
        } else {
            v3_1 = v3_9.getString("type");
        }
        com.yunke.home.model.db.table.PasterMaterialGroupEntity v0_3;
        this.b = String.valueOf(v3_1);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b, "new")) {
            v0_3 = 8;
        } else {
            v0_3 = 0;
        }
        ((com.yunke.home.databinding.FragmentAddPasterListBinding) this.getVb()).slGroup.setVisibility(v0_3);
        com.hjq.bar.TitleBar v3_8 = ((com.yunke.home.databinding.FragmentAddPasterListBinding) this.getVb()).titleBar;
        com.yunke.home.model.db.table.PasterMaterialGroupEntity v0_4 = this.getArguments();
        if (v0_4 == null) {
            com.yunke.home.model.db.table.PasterMaterialGroupEntity v0_6 = this.e;
            if (v0_6 != null) {
                v4_1 = v0_6.getGroupName();
            }
        } else {
            com.yunke.home.model.db.table.PasterMaterialGroupEntity v0_5 = v0_4.getString("groupName");
            if (v0_5 != null) {
                v4_1 = v0_5;
            }
        }
        v3_8.H(v4_1);
        this.initView();
        this.S();
        this.W();
        return;
    }
}
