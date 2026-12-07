package com.yunke.material.frag;
public final class WindowQuickReplyFragment extends androidx.fragment.app.Fragment {
    private com.yunke.material.databinding.FragmentWindowQuickReplyBinding a;
    private com.yunke.material.adapter.WindowQuickReplyAdapter b;
    private final kotlin.Lazy c;
    private com.yunke.material.adapter.MaterialLabelAdapter d;
    private com.zhy.view.flowlayout.b e;
    private androidx.recyclerview.widget.RecyclerView f;
    private com.zhy.view.flowlayout.TagFlowLayout g;
    private final com.chad.library.adapter.base.listener.OnItemClickListener h;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener i;

    public WindowQuickReplyFragment()
    {
        com.yunke.material.frag.z v0_6 = new com.yunke.material.frag.WindowQuickReplyFragment$special$$inlined$viewModels$default$1(this);
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.material.vm.WindowQuickReplyViewModel), new com.yunke.material.frag.WindowQuickReplyFragment$special$$inlined$viewModels$default$2(v0_6), new com.yunke.material.frag.WindowQuickReplyFragment$special$$inlined$viewModels$default$3(v0_6, this));
        this.h = new com.yunke.material.frag.WindowQuickReplyFragment$onItemClickListener$1(this);
        this.i = new com.yunke.material.frag.z(this);
        return;
    }

    public static final synthetic void A(com.yunke.material.frag.WindowQuickReplyFragment p0)
    {
        p0.S();
        return;
    }

    public static final synthetic void B(com.yunke.material.frag.WindowQuickReplyFragment p0, com.zhy.view.flowlayout.b p1)
    {
        p0.e = p1;
        return;
    }

    private final void C()
    {
        androidx.lifecycle.MutableLiveData v0_5 = this.I().d();
        com.yunke.material.frag.WindowQuickReplyFragment$bindLiveData$3 v1_3 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireActivity()");
        v0_5.observeStatus(v1_3, new com.yunke.material.frag.v(this));
        this.I().d().observe(this.requireActivity(), new com.yunke.material.frag.w(new com.yunke.material.frag.WindowQuickReplyFragment$a(this)));
        this.I().c().observe(this, new com.yunke.material.frag.x(new com.yunke.material.frag.WindowQuickReplyFragment$bindLiveData$3(this)));
        return;
    }

    private static final void D(com.yunke.material.frag.WindowQuickReplyFragment p4, com.yunke.material.MaterialLiveDataStatus p5)
    {
        String v5_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        if (p5 != null) {
            v5_6 = com.yunke.material.frag.WindowQuickReplyFragment$WhenMappings.a[p5.ordinal()];
        } else {
            v5_6 = -1;
        }
        if (v5_6 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 RESET");
            p4.S();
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

    private static final void E(kotlin.jvm.functions.Function1 p1, Object p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        p1.invoke(p2);
        return;
    }

    private static final void F(kotlin.jvm.functions.Function1 p1, Object p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        p1.invoke(p2);
        return;
    }

    private final com.yunke.material.vm.WindowQuickReplyViewModel I()
    {
        return ((com.yunke.material.vm.WindowQuickReplyViewModel) this.c.getValue());
    }

    private final void J()
    {
        androidx.recyclerview.widget.RecyclerView v0_0 = this.a;
        String v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clLabel.setVisibility(8);
        this.I().g();
        androidx.recyclerview.widget.RecyclerView v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_5 = ((androidx.constraintlayout.widget.ConstraintLayout) v0_2.clLabel.findViewById(com.yunke.material.R$id.cl_rv));
        android.content.Context v3_1 = this.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        android.content.Context v3_4 = ((androidx.constraintlayout.widget.ConstraintLayout) v3_1.clLabel.findViewById(com.yunke.material.R$id.cl_flow));
        v3_4.setOnClickListener(new com.yunke.material.frag.a0(v0_5, v3_4, this));
        int v4_3 = this.a;
        if (v4_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_3 = 0;
        }
        v4_3.clLabel.findViewById(com.yunke.material.R$id.v_fade).setOnClickListener(new com.yunke.material.frag.b0(v0_5, v3_4, this));
        androidx.recyclerview.widget.RecyclerView v0_7 = new com.yunke.material.adapter.MaterialLabelAdapter();
        this.d = v0_7;
        v0_7.setOnItemClickListener(new com.yunke.material.frag.c0(this));
        androidx.recyclerview.widget.RecyclerView v0_8 = this.f;
        if (v0_8 != null) {
            v0_8.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext(), 0, 0));
        }
        androidx.recyclerview.widget.RecyclerView v0_9 = this.f;
        if (v0_9 != null) {
            String v1_7 = this.d;
            if (v1_7 != null) {
                v2 = v1_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            }
            v0_9.setAdapter(v2);
            return;
        } else {
            return;
        }
    }

    private static final void K(androidx.constraintlayout.widget.ConstraintLayout p0, androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.material.frag.WindowQuickReplyFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p0.setVisibility(0);
        p1.setVisibility(8);
        int v0_1 = p2.d;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v0_1 = 0;
        }
        v0_1.notifyDataSetChanged();
        return;
    }

    private static final void L(androidx.constraintlayout.widget.ConstraintLayout p0, androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.material.frag.WindowQuickReplyFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p0.setVisibility(8);
        p1.setVisibility(0);
        int v0_1 = p2.e;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelFlowAdapter");
            v0_1 = 0;
        }
        v0_1.e();
        return;
    }

    private static final void M(com.yunke.material.frag.WindowQuickReplyFragment p4, com.chad.library.adapter.base.BaseQuickAdapter p5, android.view.View p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "<anonymous parameter 1>");
        com.yunke.material.vm.WindowQuickReplyViewModel v5_1 = p4.d;
        String v6_1 = 0;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v5_1 = 0;
        }
        com.yunke.material.vm.WindowQuickReplyViewModel v5_3 = v5_1.getData().iterator();
        while (v5_3.hasNext()) {
            boolean v1_7 = ((com.yunke.common.net.entity.MaterialLabelEntity) v5_3.next());
            int v2_0 = v1_7.getId();
            String v3_0 = p4.d;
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
        com.yunke.material.vm.WindowQuickReplyViewModel v5_4 = p4.d;
        if (v5_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v5_4 = 0;
        }
        v5_4.notifyDataSetChanged();
        com.yunke.material.vm.WindowQuickReplyViewModel v5_5 = p4.I();
        boolean v1_1 = p4.d;
        if (!v1_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v1_1 = 0;
        }
        String v4_1;
        if (!((com.yunke.common.net.entity.MaterialLabelEntity) v1_1.getData().get(p7)).isSelected()) {
            v4_1 = "";
        } else {
            String v4_2 = p4.d;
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

    private final void N()
    {
        this.b = new com.yunke.material.adapter.WindowQuickReplyAdapter();
        androidx.recyclerview.widget.RecyclerView v0_4 = this.a;
        com.yunke.material.adapter.WindowQuickReplyAdapter v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rvMaterial.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        androidx.recyclerview.widget.RecyclerView v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this.requireContext(), 1);
        androidx.recyclerview.widget.RecyclerView v3_4 = androidx.core.content.ContextCompat.getDrawable(this.requireActivity(), com.yunke.material.R$drawable.line_transparent_10dp_di);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        androidx.recyclerview.widget.RecyclerView v3_5 = this.b;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_5 = 0;
        }
        v3_5.addChildClickViewIds(new int[] {com.yunke.material.R$id.iv_video, com.yunke.material.R$id.iv_image}));
        androidx.recyclerview.widget.RecyclerView v3_6 = this.b;
        if (v3_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_6 = 0;
        }
        v3_6.setOnItemChildClickListener(this.i);
        androidx.recyclerview.widget.RecyclerView v3_7 = this.b;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_7 = 0;
        }
        v3_7.setOnItemClickListener(this.h);
        androidx.recyclerview.widget.RecyclerView v3_8 = this.a;
        if (v3_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_8 = 0;
        }
        v3_8.srlArticle.setOnRefreshListener(new com.yunke.material.frag.y(this));
        androidx.recyclerview.widget.RecyclerView v3_10 = this.a;
        if (v3_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_10 = 0;
        }
        v3_10.rvMaterial.addItemDecoration(v0_3);
        androidx.recyclerview.widget.RecyclerView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = v0_5.rvMaterial;
        com.yunke.material.adapter.WindowQuickReplyAdapter v1_1 = this.b;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_6.setAdapter(v2);
        return;
    }

    private static final void O(com.yunke.material.frag.WindowQuickReplyFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.S();
        return;
    }

    private final void P()
    {
        com.zhy.view.flowlayout.TagFlowLayout v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        this.f = ((androidx.recyclerview.widget.RecyclerView) v0_0.clLabel.findViewById(com.yunke.material.R$id.label_rv));
        com.zhy.view.flowlayout.TagFlowLayout v0_2 = this.a;
        if (v0_2 != null) {
            v1_0 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        this.g = ((com.zhy.view.flowlayout.TagFlowLayout) v1_0.clLabel.findViewById(com.yunke.material.R$id.gl_lable));
        this.J();
        return;
    }

    private static final void R(com.yunke.material.frag.WindowQuickReplyFragment p3, com.chad.library.adapter.base.BaseQuickAdapter p4, android.view.View p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        int v4_13 = p5.getId();
        int v1_0 = 0;
        if (v4_13 != com.yunke.material.R$id.iv_video) {
            if (v4_13 == com.yunke.material.R$id.iv_image) {
                int v4_1 = p3.b;
                if (v4_1 != 0) {
                    v1_0 = v4_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                int v4_7 = ((String) ((com.yunke.common.net.entity.material.MaterialEntity) v1_0.getData().get(p6)).getPics().get(0));
                if (v4_7 == 0) {
                    v4_7 = "";
                }
                int v1_2 = new StringBuilder();
                v1_2.append("mAdapter.data[position].content:");
                v1_2.append(v4_7);
                com.yunke.util.LogUtils.a.c(v1_2.toString());
                new com.lxj.xpopup.XPopup$Builder(p3.getContext()).e0(1).u(((android.widget.ImageView) p5), v4_7, new com.lxj.xpopup.util.e(com.yunke.material.R$drawable.default_image)).b0(0).d0(android.graphics.Color.parseColor("#000000")).P();
            }
            return;
        } else {
            int v4_12 = new android.content.Intent();
            android.widget.ImageView v5_2 = p3.b;
            if (v5_2 != null) {
                v1_0 = v5_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v4_12.putExtra("url", ((com.yunke.common.net.entity.material.MaterialEntity) v1_0.getData().get(p6)).getVideoUrl());
            v4_12.setClass(p3.requireContext(), com.yunke.material.PlayVideoActivity);
            p3.startActivity(v4_12);
            return;
        }
    }

    private final void S()
    {
        com.yunke.util.LogUtils.a.c("-----数据刷新---refresh-----");
        com.yunke.material.vm.WindowQuickReplyViewModel.f(this.I(), 0, 1, 0);
        this.I().g();
        return;
    }

    public static synthetic void m(com.yunke.material.frag.WindowQuickReplyFragment p0)
    {
        com.yunke.material.frag.WindowQuickReplyFragment.O(p0);
        return;
    }

    public static synthetic void n(androidx.constraintlayout.widget.ConstraintLayout p0, androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.material.frag.WindowQuickReplyFragment p2, android.view.View p3)
    {
        com.yunke.material.frag.WindowQuickReplyFragment.K(p0, p1, p2, p3);
        return;
    }

    public static synthetic void o(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        com.yunke.material.frag.WindowQuickReplyFragment.F(p0, p1);
        return;
    }

    public static synthetic void p(com.yunke.material.frag.WindowQuickReplyFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.material.frag.WindowQuickReplyFragment.R(p0, p1, p2, p3);
        return;
    }

    public static synthetic void q(com.yunke.material.frag.WindowQuickReplyFragment p0, com.yunke.material.MaterialLiveDataStatus p1)
    {
        com.yunke.material.frag.WindowQuickReplyFragment.D(p0, p1);
        return;
    }

    public static synthetic void r(androidx.constraintlayout.widget.ConstraintLayout p0, androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.material.frag.WindowQuickReplyFragment p2, android.view.View p3)
    {
        com.yunke.material.frag.WindowQuickReplyFragment.L(p0, p1, p2, p3);
        return;
    }

    public static synthetic void s(com.yunke.material.frag.WindowQuickReplyFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.material.frag.WindowQuickReplyFragment.M(p0, p1, p2, p3);
        return;
    }

    public static synthetic void t(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        com.yunke.material.frag.WindowQuickReplyFragment.E(p0, p1);
        return;
    }

    public static final synthetic com.yunke.material.databinding.FragmentWindowQuickReplyBinding u(com.yunke.material.frag.WindowQuickReplyFragment p0)
    {
        return p0.a;
    }

    public static final synthetic com.zhy.view.flowlayout.TagFlowLayout v(com.yunke.material.frag.WindowQuickReplyFragment p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.material.adapter.WindowQuickReplyAdapter w(com.yunke.material.frag.WindowQuickReplyFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.material.adapter.MaterialLabelAdapter x(com.yunke.material.frag.WindowQuickReplyFragment p0)
    {
        return p0.d;
    }

    public static final synthetic com.zhy.view.flowlayout.b y(com.yunke.material.frag.WindowQuickReplyFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.material.vm.WindowQuickReplyViewModel z(com.yunke.material.frag.WindowQuickReplyFragment p0)
    {
        return p0.I();
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener G()
    {
        return this.i;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener H()
    {
        return this.h;
    }

    public final com.yunke.material.frag.WindowQuickReplyFragment Q(String p3)
    {
        String v3_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        android.os.Bundle v0_2 = new android.os.Bundle();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "企业素材")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "部门素材")) {
                v3_2 = "4";
            } else {
                v3_2 = "2";
            }
        } else {
            v3_2 = "1";
        }
        v0_2.putString("type", v3_2);
        String v3_4 = new com.yunke.material.frag.WindowQuickReplyFragment();
        v3_4.setArguments(v0_2);
        return v3_4;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.material.databinding.FragmentWindowQuickReplyBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireContext()))");
        this.a = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        return v1_2.getRoot();
    }

    public void onResume()
    {
        super.onResume();
        this.S();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.P();
        this.N();
        this.I().extras(this.getArguments());
        this.C();
        return;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.i = p2;
        return;
    }
}
