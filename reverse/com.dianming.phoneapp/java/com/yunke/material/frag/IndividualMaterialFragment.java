package com.yunke.material.frag;
public final class IndividualMaterialFragment extends androidx.fragment.app.Fragment {
    private com.yunke.material.databinding.FragmentIndividualMaterialBinding a;
    private final kotlin.Lazy b;
    private android.view.View c;
    private com.yunke.material.adapter.IndividualMaterialAdapter d;
    private com.yunke.material.adapter.MaterialLabelAdapter e;
    private com.zhy.view.flowlayout.b f;
    private androidx.recyclerview.widget.RecyclerView g;
    private com.zhy.view.flowlayout.TagFlowLayout h;
    private final com.chad.library.adapter.base.listener.OnItemClickListener i;
    private final com.chad.library.adapter.base.listener.OnItemChildClickListener j;

    public IndividualMaterialFragment()
    {
        com.yunke.material.frag.IndividualMaterialFragment$onItemChildClickListener$1 v0_6 = new com.yunke.material.frag.IndividualMaterialFragment$special$$inlined$viewModels$default$1(this);
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.material.vm.IndividualMaterialViewModel), new com.yunke.material.frag.IndividualMaterialFragment$special$$inlined$viewModels$default$2(v0_6), new com.yunke.material.frag.IndividualMaterialFragment$special$$inlined$viewModels$default$3(v0_6, this));
        this.i = new com.yunke.material.frag.IndividualMaterialFragment$onItemClickListener$1(this);
        this.j = new com.yunke.material.frag.IndividualMaterialFragment$onItemChildClickListener$1(this);
        return;
    }

    public static final synthetic com.yunke.material.adapter.IndividualMaterialAdapter A(com.yunke.material.frag.IndividualMaterialFragment p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.material.adapter.MaterialLabelAdapter B(com.yunke.material.frag.IndividualMaterialFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.zhy.view.flowlayout.b C(com.yunke.material.frag.IndividualMaterialFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.material.vm.IndividualMaterialViewModel D(com.yunke.material.frag.IndividualMaterialFragment p0)
    {
        return p0.N();
    }

    public static final synthetic void E(com.yunke.material.frag.IndividualMaterialFragment p0, com.zhy.view.flowlayout.b p1)
    {
        p0.f = p1;
        return;
    }

    private final void F()
    {
        androidx.lifecycle.MutableLiveData v0_5 = this.N().b();
        com.yunke.material.frag.IndividualMaterialFragment$bindLiveData$3 v1_3 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireActivity()");
        v0_5.observeStatus(v1_3, new com.yunke.material.frag.e(this));
        this.N().b().observe(this.requireActivity(), new com.yunke.material.frag.f(new com.yunke.material.frag.IndividualMaterialFragment$a(this)));
        this.N().c().observe(this, new com.yunke.material.frag.g(new com.yunke.material.frag.IndividualMaterialFragment$bindLiveData$3(this)));
        return;
    }

    private static final void G(com.yunke.material.frag.IndividualMaterialFragment p4, com.yunke.material.MaterialLiveDataStatus p5)
    {
        String v5_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        if (p5 != null) {
            v5_6 = com.yunke.material.frag.IndividualMaterialFragment$WhenMappings.a[p5.ordinal()];
        } else {
            v5_6 = -1;
        }
        if (v5_6 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 RESET");
            p4.a0();
            return;
        } else {
            com.yunke.util.LogUtils v2 = 0;
            if (v5_6 == 2) {
                com.yunke.util.LogUtils v4_1 = p4.a;
                if (v4_1 != null) {
                    v2 = v4_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.srlArticle.setRefreshing(1);
                com.yunke.util.LogUtils.a.c("-----数据状态 START");
                return;
            } else {
                if (v5_6 == 3) {
                    com.yunke.util.LogUtils v4_4 = p4.a;
                    if (v4_4 != null) {
                        v2 = v4_4;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2.srlArticle.setRefreshing(0);
                    com.yunke.util.LogUtils.a.c("-----数据状态 SUCCESS");
                    return;
                } else {
                    if (v5_6 == 4) {
                        com.yunke.util.LogUtils v4_7 = p4.a;
                        if (v4_7 != null) {
                            v2 = v4_7;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2.srlArticle.setRefreshing(0);
                        com.yunke.util.LogUtils.a.c("-----数据状态 ERROR");
                        return;
                    } else {
                        if (v5_6 == 5) {
                            com.yunke.util.LogUtils v4_10 = p4.a;
                            if (v4_10 != null) {
                                v2 = v4_10;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v2.srlArticle.setRefreshing(0);
                            com.yunke.util.LogUtils.a.c("-----数据状态 COMPLETE");
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    private static final void H(kotlin.jvm.functions.Function1 p1, Object p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        p1.invoke(p2);
        return;
    }

    private static final void I(kotlin.jvm.functions.Function1 p1, Object p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        p1.invoke(p2);
        return;
    }

    public static synthetic void K(com.yunke.material.frag.IndividualMaterialFragment p0, java.util.List p1, int p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.J(p1, p2, p3);
        return;
    }

    private final com.yunke.material.vm.IndividualMaterialViewModel N()
    {
        return ((com.yunke.material.vm.IndividualMaterialViewModel) this.b.getValue());
    }

    private final void O()
    {
        androidx.recyclerview.widget.RecyclerView v0_7;
        androidx.recyclerview.widget.RecyclerView v0_0 = this.getArguments();
        String v1 = 0;
        if (v0_0 == null) {
            v0_7 = 0;
        } else {
            v0_7 = Integer.valueOf(v0_0.getInt("type"));
        }
        String v2_0 = this.a;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        v2_0.clLabel.setVisibility(8);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
        if (v0_7.intValue() > 0) {
            this.N().g();
        }
        androidx.recyclerview.widget.RecyclerView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = ((androidx.constraintlayout.widget.ConstraintLayout) v0_3.clLabel.findViewById(com.yunke.material.R$id.cl_rv));
        String v2_3 = this.a;
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        String v2_6 = ((androidx.constraintlayout.widget.ConstraintLayout) v2_3.clLabel.findViewById(com.yunke.material.R$id.cl_flow));
        v2_6.setOnClickListener(new com.yunke.material.frag.a(v0_6, v2_6, this));
        int v4_4 = this.a;
        if (v4_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        v4_4.clLabel.findViewById(com.yunke.material.R$id.v_fade).setOnClickListener(new com.yunke.material.frag.c(v0_6, v2_6, this));
        androidx.recyclerview.widget.RecyclerView v0_9 = new com.yunke.material.adapter.MaterialLabelAdapter();
        this.e = v0_9;
        v0_9.setOnItemClickListener(new com.yunke.material.frag.d(this));
        androidx.recyclerview.widget.RecyclerView v0_10 = this.g;
        if (v0_10 != null) {
            v0_10.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext(), 0, 0));
        }
        androidx.recyclerview.widget.RecyclerView v0_12 = this.g;
        if (v0_12 != null) {
            String v2_12 = this.e;
            if (v2_12 != null) {
                v1 = v2_12;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            }
            v0_12.setAdapter(v1);
            return;
        } else {
            return;
        }
    }

    private static final void P(androidx.constraintlayout.widget.ConstraintLayout p0, androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.material.frag.IndividualMaterialFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p0.setVisibility(0);
        p1.setVisibility(8);
        int v0_1 = p2.e;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v0_1 = 0;
        }
        v0_1.notifyDataSetChanged();
        return;
    }

    private static final void Q(androidx.constraintlayout.widget.ConstraintLayout p0, androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.material.frag.IndividualMaterialFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p0.setVisibility(8);
        p1.setVisibility(0);
        int v0_1 = p2.f;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelFlowAdapter");
            v0_1 = 0;
        }
        v0_1.e();
        return;
    }

    private static final void R(com.yunke.material.frag.IndividualMaterialFragment p4, com.chad.library.adapter.base.BaseQuickAdapter p5, android.view.View p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "<anonymous parameter 1>");
        com.yunke.material.vm.IndividualMaterialViewModel v5_1 = p4.e;
        String v6_1 = 0;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v5_1 = 0;
        }
        com.yunke.material.vm.IndividualMaterialViewModel v5_3 = v5_1.getData().iterator();
        while (v5_3.hasNext()) {
            boolean v1_7 = ((com.yunke.common.net.entity.MaterialLabelEntity) v5_3.next());
            int v2_0 = v1_7.getId();
            String v3_0 = p4.e;
            if (v3_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
                v3_0 = 0;
            }
            if (!v2_0.equals(((com.yunke.common.net.entity.MaterialLabelEntity) v3_0.getData().get(p7)).getId())) {
                v1_7.setSelected(0);
            } else {
                v1_7.setSelected((v1_7.isSelected() ^ 1));
            }
        }
        com.yunke.material.vm.IndividualMaterialViewModel v5_4 = p4.e;
        if (v5_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v5_4 = 0;
        }
        v5_4.notifyDataSetChanged();
        com.yunke.material.vm.IndividualMaterialViewModel v5_5 = p4.N();
        boolean v1_1 = p4.e;
        if (!v1_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v1_1 = 0;
        }
        String v4_1;
        if (!((com.yunke.common.net.entity.MaterialLabelEntity) v1_1.getData().get(p7)).isSelected()) {
            v4_1 = "";
        } else {
            String v4_2 = p4.e;
            if (v4_2 != null) {
                v6_1 = v4_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            }
            v4_1 = ((com.yunke.common.net.entity.MaterialLabelEntity) v6_1.getData().get(p7)).getId();
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "if (mLabelAdapter.data[p…data[position].id else \"\"");
        v5_5.h(v4_1);
        return;
    }

    private final void S()
    {
        this.d = new com.yunke.material.adapter.IndividualMaterialAdapter();
        com.yunke.material.frag.i v0_4 = this.a;
        android.widget.TextView v2_0 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rvMaterial.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        com.yunke.material.frag.i v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this.requireContext(), 1);
        androidx.recyclerview.widget.RecyclerView v3_4 = androidx.core.content.ContextCompat.getDrawable(this.requireActivity(), com.yunke.material.R$drawable.line_transparent_10dp_di);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        androidx.recyclerview.widget.RecyclerView v3_5 = this.d;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_5 = 0;
        }
        v3_5.addChildClickViewIds(new int[] {com.yunke.material.R$id.image, com.yunke.material.R$id.image_video, com.yunke.material.R$id.send_group, com.yunke.material.R$id.ll_share, com.yunke.material.R$id.more}));
        androidx.recyclerview.widget.RecyclerView v3_6 = this.d;
        if (v3_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_6 = 0;
        }
        v3_6.setOnItemChildClickListener(this.j);
        androidx.recyclerview.widget.RecyclerView v3_7 = this.d;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_7 = 0;
        }
        v3_7.setOnItemClickListener(this.i);
        androidx.recyclerview.widget.RecyclerView v3_8 = this.a;
        if (v3_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_8 = 0;
        }
        v3_8.srlArticle.setOnRefreshListener(new com.yunke.material.frag.h(this));
        androidx.recyclerview.widget.RecyclerView v3_10 = this.a;
        if (v3_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_10 = 0;
        }
        v3_10.rvMaterial.addItemDecoration(v0_3);
        com.yunke.material.frag.i v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        com.yunke.material.frag.i v0_6 = v0_5.rvMaterial;
        int v1_1 = this.d;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_1 = 0;
        }
        v0_6.setAdapter(v1_1);
        com.yunke.material.frag.i v0_9 = android.view.LayoutInflater.from(this.requireContext()).inflate(com.yunke.material.R$layout.item_individual_empty, 0);
        this.c = v0_9;
        if (v0_9 != null) {
            v2_0 = ((android.widget.TextView) v0_9.findViewById(com.yunke.material.R$id.tv_create_individual_material));
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
        v2_0.setOnClickListener(new com.yunke.material.frag.i(this));
        return;
    }

    private static final void T(com.yunke.material.frag.IndividualMaterialFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.a0();
        return;
    }

    private static final void U(com.yunke.material.frag.IndividualMaterialFragment p2, android.view.View p3)
    {
        int v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        int v3_3 = p2.getArguments();
        if (v3_3 == 0) {
            v3_1 = 0;
        } else {
            v3_1 = Integer.valueOf(v3_3.getInt("type"));
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
        if (v3_1.intValue() <= 0) {
            p2.b0();
            return;
        } else {
            com.yunke.material.PublishIndividualMaterialActivity.i0(p2.getActivity(), v3_1.intValue(), 0);
            return;
        }
    }

    private final void V()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.material.frag.b v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.moreDown.setVisibility(8);
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.g = ((androidx.recyclerview.widget.RecyclerView) v0_1.clLabel.findViewById(com.yunke.material.R$id.label_rv));
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        this.h = ((com.zhy.view.flowlayout.TagFlowLayout) v0_5.clLabel.findViewById(com.yunke.material.R$id.gl_lable));
        android.widget.TextView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.all.setOnClickListener(new com.yunke.material.frag.j(this));
        android.widget.TextView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.delete.setOnClickListener(new com.yunke.material.frag.k(this));
        android.widget.TextView v0_13 = this.a;
        if (v0_13 != null) {
            v1_0 = v0_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.cancel.setOnClickListener(new com.yunke.material.frag.b(this));
        return;
    }

    private static final void W(com.yunke.material.frag.IndividualMaterialFragment p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        java.util.ArrayList v7_2 = new java.util.ArrayList();
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = p6.d;
        int v1_0 = 0;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = v0_6.getData().iterator();
        while (v0_1.hasNext()) {
            String v2_3 = ((com.yunke.common.net.entity.MyIndividualMaterialEntity) v0_1.next());
            if (v2_3.isSelect()) {
                v7_2.add(v2_3.getId());
            }
            v2_3.setShow(0);
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = p6.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.checkbox;
        int v4_0 = p6.a;
        if (v4_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        v0_3.setChecked((v4_0.checkbox.isChecked() ^ 1));
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = p6.a;
        if (v0_4 != null) {
            v1_0 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.moreDown.setVisibility(8);
        p6.J(v7_2, 0, 1);
        return;
    }

    private static final void X(com.yunke.material.frag.IndividualMaterialFragment p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v5_3 = p4.d;
        com.yunke.material.databinding.FragmentIndividualMaterialBinding v1 = 0;
        if (v5_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5_3 = 0;
        }
        int v5_1 = v5_3.getData().iterator();
        while (v5_1.hasNext()) {
            int v2_6 = ((com.yunke.common.net.entity.MyIndividualMaterialEntity) v5_1.next());
            v2_6.setSelect(0);
            v2_6.setShow(0);
        }
        int v5_2 = p4.d;
        if (v5_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5_2 = 0;
        }
        v5_2.notifyDataSetChanged();
        int v5_4 = p4.a;
        if (v5_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_4 = 0;
        }
        int v5_5 = v5_4.checkbox;
        int v2_1 = p4.a;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        v5_5.setChecked((v2_1.checkbox.isChecked() ^ 1));
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = p4.a;
        if (v4_1 != null) {
            v1 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.moreDown.setVisibility(8);
        return;
    }

    private static final void Y(com.yunke.material.frag.IndividualMaterialFragment p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        java.util.Iterator v6_2 = p5.a;
        com.yunke.material.adapter.IndividualMaterialAdapter v1 = 0;
        if (v6_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        java.util.Iterator v6_5 = v6_2.checkbox;
        String v2_0 = p5.a;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        v6_5.setChecked((v2_0.checkbox.isChecked() ^ 1));
        java.util.Iterator v6_1 = p5.d;
        if (v6_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v6_1 = 0;
        }
        java.util.Iterator v6_4 = v6_1.getData().iterator();
        while (v6_4.hasNext()) {
            com.yunke.common.net.entity.MyIndividualMaterialEntity v3_2 = ((com.yunke.common.net.entity.MyIndividualMaterialEntity) v6_4.next());
            boolean v4_0 = p5.a;
            if (!v4_0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_0 = 0;
            }
            v3_2.setSelect(v4_0.checkbox.isChecked());
        }
        com.yunke.material.adapter.IndividualMaterialAdapter v5_1 = p5.d;
        if (v5_1 != null) {
            v1 = v5_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v1.notifyDataSetChanged();
        return;
    }

    private final void a0()
    {
        com.yunke.util.LogUtils.a.c("-----数据刷新---refresh-----");
        com.yunke.material.vm.IndividualMaterialViewModel.f(this.N(), 0, 1, 0);
        this.N().g();
        return;
    }

    private final void b0()
    {
        com.lxj.xpopup.core.BasePopupView v0_2 = new com.lxj.xpopup.XPopup$Builder(this.requireContext());
        com.yunke.material.frag.IndividualMaterialFragment$showDialog$1 v2_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext()");
        v0_2.r(new com.yunke.material.BackMsgDialog(v2_2, "快捷回复功能即将下架，后续不再做维护。请使用新功能\"话术库\"创建快捷回复素材。").a0(new com.yunke.material.frag.IndividualMaterialFragment$showDialog$1(this))).P();
        return;
    }

    public static synthetic void m(com.yunke.material.frag.IndividualMaterialFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.material.frag.IndividualMaterialFragment.R(p0, p1, p2, p3);
        return;
    }

    public static synthetic void n(com.yunke.material.frag.IndividualMaterialFragment p0, android.view.View p1)
    {
        com.yunke.material.frag.IndividualMaterialFragment.Y(p0, p1);
        return;
    }

    public static synthetic void o(com.yunke.material.frag.IndividualMaterialFragment p0, android.view.View p1)
    {
        com.yunke.material.frag.IndividualMaterialFragment.X(p0, p1);
        return;
    }

    public static synthetic void p(com.yunke.material.frag.IndividualMaterialFragment p0, android.view.View p1)
    {
        com.yunke.material.frag.IndividualMaterialFragment.W(p0, p1);
        return;
    }

    public static synthetic void q(androidx.constraintlayout.widget.ConstraintLayout p0, androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.material.frag.IndividualMaterialFragment p2, android.view.View p3)
    {
        com.yunke.material.frag.IndividualMaterialFragment.Q(p0, p1, p2, p3);
        return;
    }

    public static synthetic void r(com.yunke.material.frag.IndividualMaterialFragment p0, android.view.View p1)
    {
        com.yunke.material.frag.IndividualMaterialFragment.U(p0, p1);
        return;
    }

    public static synthetic void s(androidx.constraintlayout.widget.ConstraintLayout p0, androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.material.frag.IndividualMaterialFragment p2, android.view.View p3)
    {
        com.yunke.material.frag.IndividualMaterialFragment.P(p0, p1, p2, p3);
        return;
    }

    public static synthetic void t(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        com.yunke.material.frag.IndividualMaterialFragment.H(p0, p1);
        return;
    }

    public static synthetic void u(com.yunke.material.frag.IndividualMaterialFragment p0)
    {
        com.yunke.material.frag.IndividualMaterialFragment.T(p0);
        return;
    }

    public static synthetic void v(com.yunke.material.frag.IndividualMaterialFragment p0, com.yunke.material.MaterialLiveDataStatus p1)
    {
        com.yunke.material.frag.IndividualMaterialFragment.G(p0, p1);
        return;
    }

    public static synthetic void w(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        com.yunke.material.frag.IndividualMaterialFragment.I(p0, p1);
        return;
    }

    public static final synthetic com.yunke.material.databinding.FragmentIndividualMaterialBinding x(com.yunke.material.frag.IndividualMaterialFragment p0)
    {
        return p0.a;
    }

    public static final synthetic android.view.View y(com.yunke.material.frag.IndividualMaterialFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.zhy.view.flowlayout.TagFlowLayout z(com.yunke.material.frag.IndividualMaterialFragment p0)
    {
        return p0.h;
    }

    public final void J(java.util.List p4, int p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "ids");
        com.yunke.common.utils.f.b();
        com.yunke.material.adapter.IndividualMaterialAdapter v4_2 = p4.iterator();
        while (v4_2.hasNext()) {
            com.yunke.common.net.d.with().D0(new com.yunke.common.net.request.material.TransmitMaterialBody().id(((String) v4_2.next()))).enqueue(new com.yunke.material.frag.IndividualMaterialFragment$deleteMaterial$1(this));
        }
        com.yunke.common.utils.f.a();
        com.yunke.material.adapter.IndividualMaterialAdapter v4_1 = 0;
        if (p6 != null) {
            com.yunke.material.vm.IndividualMaterialViewModel.f(this.N(), 0, 1, 0);
            return;
        } else {
            java.util.List v6_2 = this.d;
            if (v6_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v6_2 = 0;
            }
            v6_2.getData().remove(p5);
            com.yunke.material.adapter.IndividualMaterialAdapter v5_2 = this.d;
            if (v5_2 != null) {
                v4_1 = v5_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v4_1.notifyDataSetChanged();
            return;
        }
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener L()
    {
        return this.j;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener M()
    {
        return this.i;
    }

    public final com.yunke.material.frag.IndividualMaterialFragment Z(int p4)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        com.yunke.material.frag.IndividualMaterialFragment v1_1 = new com.yunke.material.frag.IndividualMaterialFragment();
        v0_1.putInt("type", p4);
        v1_1.setArguments(v0_1);
        return v1_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.material.databinding.FragmentIndividualMaterialBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.a = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.N().extras(this.getArguments());
        this.V();
        this.O();
        this.S();
        this.F();
        return;
    }
}
