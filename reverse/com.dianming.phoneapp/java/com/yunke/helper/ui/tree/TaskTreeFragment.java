package com.yunke.helper.ui.tree;
public final class TaskTreeFragment extends com.yunke.helper.ui.base.BaseFragment implements android.view.View$OnClickListener {
    public static final com.yunke.helper.ui.tree.TaskTreeFragment$Companion i;
    public static final int j;
    private com.yunke.helper.ui.databinding.FragmentTaskTreeBinding b;
    private com.yunke.helper.ui.materialHome.adapter.TaskTreeAdapter c;
    private final kotlin.Lazy d;
    private java.util.List e;
    private String f;
    private boolean g;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener h;

    static TaskTreeFragment()
    {
        com.yunke.helper.ui.tree.TaskTreeFragment.i = new com.yunke.helper.ui.tree.TaskTreeFragment$Companion(0);
        com.yunke.helper.ui.tree.TaskTreeFragment.j = 8;
        return;
    }

    public TaskTreeFragment()
    {
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.tree.viewModel.TaskTreeViewModel), new com.yunke.helper.ui.tree.TaskTreeFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.tree.TaskTreeFragment$special$$inlined$activityViewModels$default$2(this));
        this.h = new com.yunke.helper.ui.tree.b(this);
        return;
    }

    private final void B(String p8, String p9, android.widget.CheckBox p10, int p11)
    {
        com.yunke.helper.ui.tree.TaskTreeFragment v2_1;
        com.yunke.helper.ui.tree.TaskTreeFragment$nextDept$1 v1_2 = p10.isChecked();
        com.yunke.helper.ui.tree.TaskTreeFragment v2_6 = new StringBuilder();
        v2_6.append("----nextDept---");
        v2_6.append(v1_2);
        com.yunke.util.LogUtils.a.c(v2_6.toString());
        retrofit2.Call v0_1 = com.yunke.common.net.d.C();
        com.yunke.helper.ui.tree.TaskTreeFragment$nextDept$1 v1_1 = new com.yunke.common.net.request.WxzTreeBody();
        if (this.g != 1) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        v0_1.i(v1_1.showUser(v2_1).id(p8).onlyUseAuth(1).productIds(kotlin.collections.CollectionsKt.listOf("wxz"))).enqueue(new com.yunke.helper.ui.tree.TaskTreeFragment$nextDept$1(this, p10, p8, p9, p11));
        return;
    }

    private static final void C(com.yunke.helper.ui.tree.TaskTreeFragment p5, com.chad.library.adapter.base.BaseQuickAdapter p6, android.view.View p7, int p8)
    {
        String v6_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "view");
        String v6_3 = p6.getItem(p8);
        String v1_0 = 0;
        if (!(v6_3 instanceof com.yunke.common.net.entity.WxzTreeEntity)) {
            v6_1 = 0;
        } else {
            v6_1 = ((com.yunke.common.net.entity.WxzTreeEntity) v6_3);
        }
        if (v6_1 != null) {
            boolean v7_1 = p7.getId();
            if (v7_1 == 2131362272) {
                boolean v7_2 = p5.c;
                if (v7_2) {
                    v1_0 = v7_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                boolean v7_3 = v1_0.getViewByPosition(p8, 2131362078);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v7_3, "null cannot be cast to non-null type android.widget.CheckBox");
                boolean v7_4 = ((android.widget.CheckBox) v7_3);
                v7_4.setChecked((v7_4.isChecked() ^ 1));
                v6_1.setChecked(v7_4.isChecked());
                p5.v().l(v7_4.isChecked(), v6_1);
                return;
            } else {
                if (v7_1 == 2131365595) {
                    boolean v7_6 = p5.c;
                    if (v7_6) {
                        v1_0 = v7_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    boolean v7_7 = v1_0.getViewByPosition(p8, 2131362078);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v7_7, "null cannot be cast to non-null type android.widget.CheckBox");
                    boolean v7_8 = ((android.widget.CheckBox) v7_7);
                    if (v6_1.isDept()) {
                        String v0_6 = v6_1.getId();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "wxzTreeEntity.id");
                        String v6_2 = v6_1.getName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "wxzTreeEntity.name");
                        p5.B(v0_6, v6_2, v7_8, p8);
                        return;
                    } else {
                        v7_8.setChecked((v7_8.isChecked() ^ 1));
                        v6_1.setChecked(v7_8.isChecked());
                        p5.v().l(v6_1.isChecked(), v6_1);
                        return;
                    }
                }
            }
        }
        return;
    }

    private static final void D(com.yunke.helper.ui.tree.TaskTreeFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.ui.tree.TaskTreeActivity v0_1 = p0.getActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type com.yunke.helper.ui.tree.TaskTreeActivity");
        ((com.yunke.helper.ui.tree.TaskTreeActivity) v0_1).R();
        return;
    }

    private final void F(android.widget.CheckBox p2, int p3)
    {
        p2.setChecked((p2.isChecked() ^ 1));
        com.yunke.helper.ui.tree.viewModel.TaskTreeViewModel v0_5 = this.c;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_5 = 0;
        }
        com.yunke.common.net.entity.WxzTreeEntity v3_2 = ((com.yunke.common.net.entity.WxzTreeEntity) v0_5.getData().get(p3));
        v3_2.setChecked(p2.isChecked());
        this.v().l(p2.isChecked(), v3_2);
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.tree.TaskTreeFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.tree.TaskTreeFragment.D(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.tree.TaskTreeFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.tree.TaskTreeFragment.C(p0, p1, p2, p3);
        return;
    }

    public static final synthetic boolean o(com.yunke.helper.ui.tree.TaskTreeFragment p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.helper.ui.tree.viewModel.TaskTreeViewModel p(com.yunke.helper.ui.tree.TaskTreeFragment p0)
    {
        return p0.v();
    }

    public static final synthetic void q(com.yunke.helper.ui.tree.TaskTreeFragment p0, android.widget.CheckBox p1, int p2)
    {
        p0.F(p1, p2);
        return;
    }

    private final void r()
    {
        this.s(1);
        return;
    }

    private final void s(int p3)
    {
        com.yunke.helper.ui.tree.TaskTreeActivity v0_0 = this.getActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0, "null cannot be cast to non-null type com.yunke.helper.ui.tree.TaskTreeActivity");
        ((com.yunke.helper.ui.tree.TaskTreeActivity) v0_0).P(p3);
        return;
    }

    private final void t()
    {
        com.yunke.helper.ui.tree.TaskTreeActivity v0_0 = this.getActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0, "null cannot be cast to non-null type com.yunke.helper.ui.tree.TaskTreeActivity");
        ((com.yunke.helper.ui.tree.TaskTreeActivity) v0_0).exit();
        return;
    }

    private final com.yunke.helper.ui.tree.viewModel.TaskTreeViewModel v()
    {
        return ((com.yunke.helper.ui.tree.viewModel.TaskTreeViewModel) this.d.getValue());
    }

    private final void x()
    {
        java.util.Iterator v0_0 = this.e;
        if ((v0_0 != null) && (v0_0 != null)) {
            java.util.Iterator v0_2 = v0_0.iterator();
            while (v0_2.hasNext()) {
                com.yunke.common.net.entity.WxzTreeEntity v1_3 = ((com.yunke.common.net.entity.WxzTreeEntity) v0_2.next());
                boolean v2_2 = this.v();
                String v3 = v1_3.getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "it.id");
                v1_3.setChecked(v2_2.h(v3));
            }
        }
        this.v().e().observe(this, new com.yunke.helper.ui.tree.TaskTreeFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tree.TaskTreeFragment$initLivedata$2(this)));
        return;
    }

    private final void y(java.util.List p6)
    {
        this.c = new com.yunke.helper.ui.materialHome.adapter.TaskTreeAdapter();
        int[] v0_4 = this.b;
        com.yunke.helper.ui.materialHome.adapter.TaskTreeAdapter v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        int[] v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this.requireContext(), 1);
        String v3_4 = androidx.core.content.ContextCompat.getDrawable(this.requireContext(), 2131232644);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        String v3_5 = this.b;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.rv.addItemDecoration(v0_3);
        int[] v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        int[] v0_6 = v0_5.rv;
        int v1_0 = this.c;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_0 = 0;
        }
        v0_6.setAdapter(v1_0);
        if (!p6.isEmpty()) {
            int[] v0_8 = this.c;
            if (v0_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_8 = 0;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p6, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.WxzTreeEntity>");
            v0_8.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p6));
        }
        com.chad.library.adapter.base.listener.OnItemChildClickListener v6_2 = this.c;
        if (v6_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v6_2 = 0;
        }
        v6_2.addChildClickViewIds(new int[] {2131362272, 2131365595}));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v6_3 = this.c;
        if (v6_3 != null) {
            v2 = v6_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2.setOnItemChildClickListener(this.h);
        return;
    }

    private final void z()
    {
        com.yunke.view.TitlebarUI v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.setTitleClickListener(new com.yunke.helper.ui.tree.TaskTreeFragment$initTitle$1(this));
        return;
    }

    public final void A()
    {
        java.util.Iterator v0_0 = this.c;
        com.yunke.common.net.entity.WxzTreeEntity v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        if (!v0_0.getData().isEmpty()) {
            java.util.Iterator v0_1 = com.yunke.util.LogUtils.a;
            v0_1.c("当前有父部门，那么全选或者取消全选后需要给父部门的设置一下");
            String v3_1 = this.c;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_1 = 0;
            }
            String v3_5 = ((com.yunke.common.net.entity.WxzTreeEntity) v3_1.getData().get(0)).getPid();
            int v5_1 = new StringBuilder();
            v5_1.append("pid: ");
            v5_1.append(v3_5);
            v0_1.c(v5_1.toString());
            if ((v3_5 != null) && (v3_5.length() != 0)) {
                java.util.Iterator v0_3 = this.c;
                if (v0_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_3 = 0;
                }
                java.util.Iterator v0_4 = v0_3.getData();
                int v5_3 = 1;
                if ((v0_4 == null) || (!v0_4.isEmpty())) {
                    java.util.Iterator v0_5 = v0_4.iterator();
                    while (v0_5.hasNext()) {
                        if (!((com.yunke.common.net.entity.WxzTreeEntity) v0_5.next()).isChecked()) {
                            v5_3 = 0;
                            break;
                        }
                    }
                }
                java.util.Iterator v0_6 = com.yunke.util.LogUtils.a;
                boolean v6_7 = new StringBuilder();
                v6_7.append("---toggleSelection---");
                v6_7.append(v3_5);
                v6_7.append(v5_3);
                v0_6.c(v6_7.toString());
                boolean v6_10 = new com.yunke.common.net.entity.WxzTreeEntity();
                v6_10.setId(v3_5);
                v6_10.setChecked(v5_3);
                v6_10.setName(this.f);
                this.v().l(v5_3, v6_10);
                if (v5_3 != 0) {
                    v0_6.c("---都全选了，只保留父部门就行----");
                    java.util.Iterator v0_8 = this.c;
                    if (v0_8 != null) {
                        v1_0 = v0_8;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    java.util.Iterator v0_11 = v1_0.getData().iterator();
                    while (v0_11.hasNext()) {
                        this.v().l(0, ((com.yunke.common.net.entity.WxzTreeEntity) v0_11.next()));
                    }
                }
            }
        }
        return;
    }

    public final void E()
    {
        java.util.Iterator v0_0 = this.c;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        java.util.Iterator v0_2 = v0_0.getData().iterator();
        int v3 = 0;
        while (v0_2.hasNext()) {
            int v4_1 = v0_2.next();
            int v5 = (v3 + 1);
            if (v3 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v4_2 = ((com.yunke.common.net.entity.WxzTreeEntity) v4_1);
            boolean v6_3 = ((com.yunke.common.net.entity.WxzTreeEntity) this.v().d().get(v4_2.getId()));
            if ((v6_3) && (v6_3.isChecked() != v4_2.isChecked())) {
                v4_2.setChecked(v6_3.isChecked());
                int v4_3 = this.c;
                if (v4_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_3 = 0;
                }
                v4_3.notifyItemChanged(v3);
            }
            v3 = v5;
        }
        return;
    }

    public void onClick(android.view.View p1)
    {
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        com.yunke.util.LogUtils.a.c("---onCreate---");
        java.util.List v3_5 = this.getArguments();
        if (v3_5 != null) {
            com.google.gson.Gson v0_8 = v3_5.getString("dataKey");
            this.f = v3_5.getString("title");
            this.g = v3_5.getBoolean("showUser");
            if ((v0_8 != null) && (v0_8.length() != 0)) {
                this.e = this.v().c(v0_8);
            }
            if (this.e == null) {
                java.util.List v3_2 = v3_5.getString("body");
                if ((v3_2 != null) && (v3_2.length() != 0)) {
                    this.e = ((java.util.List) new com.google.gson.Gson().fromJson(v3_2, new com.yunke.helper.ui.tree.TaskTreeFragment$onCreate$1$1().getType()));
                }
            }
        }
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        com.yunke.util.LogUtils.a.c("---onCreateView---");
        androidx.constraintlayout.widget.ConstraintLayout v1_1 = com.yunke.helper.ui.databinding.FragmentTaskTreeBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "inflate(LayoutInflater.from(requireActivity()))");
        this.b = v1_1;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_1.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onViewCreated(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        super.onViewCreated(p8, p9);
        com.yunke.util.LogUtils.a.c("---onViewCreated---");
        this.z();
        this.x();
        android.widget.TextView v8_1 = this.b;
        com.yunke.helper.ui.tree.a v9_2 = 0;
        if (v8_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_1 = 0;
        }
        android.widget.TextView v8_2 = v8_1.titleBar;
        androidx.activity.OnBackPressedDispatcher v1_0 = this.requireActivity();
        androidx.lifecycle.LifecycleOwner v2_0 = this.f;
        if (v2_0 == null) {
            v2_0 = "组织架构";
        }
        v8_2.a(v1_0, v2_0);
        android.widget.TextView v8_3 = this.e;
        if (v8_3 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v8_3);
            this.y(v8_3);
        }
        androidx.activity.OnBackPressedDispatcher v1_1 = this.requireActivity().getOnBackPressedDispatcher();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireActivity().onBackPressedDispatcher");
        androidx.activity.OnBackPressedDispatcherKt.addCallback$default(v1_1, this.getViewLifecycleOwner(), 0, new com.yunke.helper.ui.tree.TaskTreeFragment$onViewCreated$1(this), 2, 0);
        android.widget.TextView v8_7 = this.b;
        if (v8_7 != null) {
            v9_2 = v8_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v9_2.tvEdit.setOnClickListener(new com.yunke.helper.ui.tree.a(this));
        return;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.h = p2;
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener u()
    {
        return this.h;
    }

    public final void w()
    {
        this.A();
        this.r();
        return;
    }
}
