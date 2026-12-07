package com.yunke.helper.ui.materialHome.aiWork.fragment;
public final class AiNumericalEmployeesOtherFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$Companion o;
    public static final int p;
    private com.yunke.helper.ui.databinding.FragmentAiNumericalEmployeesBinding b;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter c;
    private final kotlin.Lazy d;
    private final kotlin.Lazy e;
    private String f;
    private boolean g;
    private boolean h;
    private com.yunke.repository.model.GetChooseEnterpriseBodyModel i;
    private String j;
    private String k;
    private com.yunke.helper.widget.EmptyLoadingView l;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener m;
    private long n;

    static AiNumericalEmployeesOtherFragment()
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.o = new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$Companion(0);
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.p = 8;
        return;
    }

    public AiNumericalEmployeesOtherFragment()
    {
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel), new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$special$$inlined$activityViewModels$default$2(this));
        com.yunke.helper.ui.materialHome.aiWork.fragment.j v0_2 = new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$special$$inlined$viewModels$default$1(this);
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetFragmentModel), new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$special$$inlined$viewModels$default$3(v0_2, this));
        this.h = 1;
        this.j = "";
        this.k = "";
        this.m = new com.yunke.helper.ui.materialHome.aiWork.fragment.j(this);
        return;
    }

    private final void A(com.yunke.repository.model.IsChooseEmployeesErrorModel p5)
    {
        if ((kotlin.jvm.internal.Intrinsics.areEqual(this.f, p5.getRoodType())) && ((System.currentTimeMillis() - this.n) >= 3000)) {
            this.n = System.currentTimeMillis();
            if (!android.text.TextUtils.isEmpty(this.k)) {
                com.lxj.xpopup.XPopup$Builder v0_6 = new com.lxj.xpopup.XPopup$Builder(this.requireContext());
                android.content.Context v2_1 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext()");
                v0_6.r(new com.yunke.helper.dialog.AiNumbericalDialog(v2_1, p5.getErrorMsg()).a0(new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$backDialog$1(this))).P();
                return;
            }
        }
        return;
    }

    private final void B()
    {
        if (this.g) {
            androidx.fragment.app.FragmentActivity v0_2 = this.requireActivity();
            android.content.Intent v1_1 = new android.content.Intent();
            this.requireActivity().getIntent().setFlags(268468224);
            v1_1.putExtra("isFromGetDetails", 1);
            v1_1.setClass(this.requireActivity(), com.yunke.helper.ui.newMain.NewMainActivity);
            v0_2.startActivity(v1_1);
        }
        this.requireActivity().finish();
        return;
    }

    private final void C()
    {
        if (!android.text.TextUtils.isEmpty(this.k)) {
            String v0_2 = this.k;
            java.util.List v1_1 = this.c;
            if (v1_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v1_1 = 0;
            }
            this.L(v0_2, v1_1.getData());
            return;
        } else {
            return;
        }
    }

    private final void D()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.f, "3")) {
            this.F().c();
            return;
        } else {
            this.F().a();
            return;
        }
    }

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetFragmentModel F()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetFragmentModel) this.e.getValue());
    }

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel G()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel) this.d.getValue());
    }

    private static final void I(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        java.util.List v3_1 = p2.c;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter v0 = 0;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_1 = 0;
        }
        if (v3_1.getData() != null) {
            java.util.List v2_1 = p2.c;
            if (v2_1 != null) {
                v0 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v0.getData().isEmpty();
        }
        return;
    }

    private static final void J(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.util.LogUtils.a.c("---srlRefresh---");
        p2.D();
        return;
    }

    private static final void K(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p3, com.chad.library.adapter.base.BaseQuickAdapter p4, android.view.View p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        boolean v4_10 = p5.getId();
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter v0_1 = 0;
        if (v4_10 == 2131363479) {
            if (p3.h) {
                boolean v4_2 = p3.c;
                if (v4_2) {
                    v0_1 = v4_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                if (!v0_1.getData().isEmpty()) {
                    p3.N(p6);
                    return;
                }
            } else {
                boolean v4_6 = new com.lxj.xpopup.XPopup$Builder(p3.requireContext());
                void v3_1 = p3.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext()");
                v4_6.r(new com.yunke.helper.dialog.BackOneBtnToastDialog(v3_1, "当前数智员工由企业管理员设置，不支持修改，详情请联系管理员。")).P();
                return;
            }
        } else {
            if (v4_10 == 2131364642) {
                boolean v4_9 = new android.content.Intent();
                androidx.fragment.app.FragmentActivity v5_5 = p3.c;
                if (v5_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_5 = 0;
                }
                v4_9.putExtra("chooseRobotId", ((com.yunke.common.net.entity.EnterpriseEntity) v5_5.getItem(p6)).getId());
                androidx.fragment.app.FragmentActivity v5_9 = p3.c;
                if (v5_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_9 = 0;
                }
                v4_9.putExtra("chooseRobotName", ((com.yunke.common.net.entity.EnterpriseEntity) v5_9.getItem(p6)).getName());
                v4_9.putExtra("onlyOne", 0);
                v4_9.putExtra("isOther", 1);
                androidx.fragment.app.FragmentActivity v5_15 = p3.f;
                if (v5_15 == null) {
                    v5_15 = "3";
                }
                v4_9.putExtra("robotType", v5_15);
                androidx.fragment.app.FragmentActivity v5_16 = p3.c;
                if (v5_16 != null) {
                    v0_1 = v5_16;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v4_9.putExtra("isOpen", ((com.yunke.common.net.entity.EnterpriseEntity) v0_1.getItem(p6)).isChoose());
                v4_9.setClass(p3.requireActivity(), com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity);
                p3.startActivity(v4_9);
                return;
            }
        }
        return;
    }

    private final void L(String p8, java.util.List p9)
    {
        com.yunke.util.j.a("roodIdroodIdroodIdroodId====", p8);
        int v1_3 = this.c;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter v2 = 0;
        if (v1_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_3 = 0;
        }
        if ((!v1_3.getData().isEmpty()) && (!p9.isEmpty())) {
            int v1_2 = p9.size();
            int v4 = 0;
            while (v4 < v1_2) {
                com.yunke.common.net.entity.EnterpriseEntity v5_1 = ((com.yunke.common.net.entity.EnterpriseEntity) p9.get(v4));
                v5_1.setChoose(kotlin.jvm.internal.Intrinsics.areEqual(p8, v5_1.getId()));
                v4++;
            }
            String v8_1 = this.c;
            if (v8_1 != null) {
                v2 = v8_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v2.setNewInstance(p9);
            com.yunke.util.j.a("roodIdroodIdroodIdroodId====", com.yunke.util.GsonUtils.a.d(p9));
            return;
        } else {
            return;
        }
    }

    private final void M()
    {
        return;
    }

    private final void N(int p4)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_0 = this.c;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        String v4_3 = ((com.yunke.common.net.entity.EnterpriseEntity) v0_0.getItem(p4));
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_3 = v4_3.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "chooseBean.id");
        this.j = v0_3;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_1 = this.G();
        String v4_1 = v4_3.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "chooseBean.id");
        String v1_1 = this.f;
        if (v1_1 == null) {
            v1_1 = "3";
        }
        v0_1.c(v4_1, 1, v1_1);
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.J(p0);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.K(p0, p1, p2, p3);
        return;
    }

    public static synthetic void o(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.I(p0, p1);
        return;
    }

    public static final synthetic void p(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p0, boolean p1)
    {
        p0.z(p1);
        return;
    }

    public static final synthetic void q(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p0, com.yunke.repository.model.IsChooseEmployeesErrorModel p1)
    {
        p0.A(p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentAiNumericalEmployeesBinding r(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p0)
    {
        return p0.b;
    }

    public static final synthetic void s(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p0)
    {
        p0.C();
        return;
    }

    public static final synthetic String t(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p0)
    {
        return p0.k;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter u(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p0)
    {
        return p0.c;
    }

    public static final synthetic String v(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel w(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p0)
    {
        return p0.G();
    }

    public static final synthetic void x(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p0)
    {
        p0.M();
        return;
    }

    public static final synthetic void y(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p0, String p1)
    {
        p0.k = p1;
        return;
    }

    private final void z(boolean p3)
    {
        if (this.l == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("empty");
        }
        int v0_1 = this.l;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("empty");
            v0_1 = 0;
        }
        v0_1.c(p3);
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener E()
    {
        return this.m;
    }

    public final void H()
    {
        int v0_0 = this.b;
        String v2 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.slBtn.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.fragment.h(this));
        int v0_1 = this.i;
        if (v0_1 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            if (!android.text.TextUtils.isEmpty(v0_1.getRobotId())) {
                int v0_11 = this.i;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_11);
                this.k = v0_11.getRobotId();
                int v0_13 = this.i;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_13);
                this.h = v0_13.isModify();
            }
        }
        int v0_16 = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter();
        this.c = v0_16;
        v0_16.setShowSetting((com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter.Companion.a() ^ 1));
        int v0_17 = this.b;
        if (v0_17 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.rv.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.requireContext(), 2));
        int v0_19 = this.b;
        if (v0_19 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        int v0_20 = v0_19.rv;
        int v3_10 = this.c;
        if (v3_10 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_10 = 0;
        }
        v0_20.setAdapter(v3_10);
        this.G().N().observe(this, new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$initRv$2(this)));
        this.G().m0().observe(this, new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$initRv$3(this)));
        this.G().W().observe(this, new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$initRv$4(this)));
        this.F().b().observe(this, new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$initRv$5(this)));
        this.F().d().observe(this, new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$initRv$6(this)));
        int v0_2 = this.c;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.addChildClickViewIds(new int[] {2131363389, 2131364642, 2131363479}));
        int v0_3 = this.c;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setOnItemChildClickListener(this.m);
        int v0_4 = this.b;
        if (v0_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.materialHome.aiWork.fragment.i(this));
        this.l = new com.yunke.helper.widget.EmptyLoadingView(this.requireActivity(), 2131233173, "暂无创建");
        int v0_8 = this.c;
        if (v0_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_8 = 0;
        }
        String v1_4 = this.l;
        if (v1_4 != null) {
            v2 = v1_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("empty");
        }
        v0_8.setEmptyView(v2);
        this.z(1);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        androidx.constraintlayout.widget.ConstraintLayout v1_12;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_6 = this.getArguments();
        String v2_1 = 0;
        if (v1_6 == null) {
            v1_12 = 0;
        } else {
            v1_12 = v1_6.getString("position");
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_2;
        this.f = v1_12;
        androidx.constraintlayout.widget.ConstraintLayout v1_1 = this.getArguments();
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.getBoolean("isFromGetDetails");
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_4;
        this.g = v1_2;
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = this.getArguments();
        if (v1_3 == null) {
            v1_4 = 0;
        } else {
            v1_4 = v1_3.getSerializable("chooseModel");
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_5;
        if (!(v1_4 instanceof com.yunke.repository.model.GetChooseEnterpriseBodyModel)) {
            v1_5 = 0;
        } else {
            v1_5 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v1_4);
        }
        this.i = v1_5;
        androidx.constraintlayout.widget.ConstraintLayout v1_9 = com.yunke.helper.ui.databinding.FragmentAiNumericalEmployeesBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "inflate(LayoutInflater.from(requireActivity()))");
        this.b = v1_9;
        if (v1_9 != null) {
            v2_1 = v1_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        return v2_1.getRoot();
    }

    public void onResume()
    {
        super.onResume();
        if (this.f != null) {
            com.yunke.util.LogUtils.a.c("---onResume---");
            this.D();
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.H();
        return;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.m = p2;
        return;
    }
}
