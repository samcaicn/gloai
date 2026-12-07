package com.yunke.helper.ui.tree;
public final class TaskTreeSearchActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityTaskTreeSearchBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.materialHome.adapter.TaskTreeAdapter c;
    private java.util.ArrayList d;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener e;

    static TaskTreeSearchActivity()
    {
        return;
    }

    public TaskTreeSearchActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.tree.viewModel.TaskTreeSearchViewModel), new com.yunke.helper.ui.tree.TaskTreeSearchActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.tree.TaskTreeSearchActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.tree.TaskTreeSearchActivity$special$$inlined$viewModels$default$3(0, this));
        this.e = new com.yunke.helper.ui.tree.d(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.tree.TaskTreeSearchActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tree.TaskTreeSearchActivity.R(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.tree.TaskTreeSearchActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.tree.TaskTreeSearchActivity.S(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.TaskTreeAdapter L(com.yunke.helper.ui.tree.TaskTreeSearchActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.tree.viewModel.TaskTreeSearchViewModel M(com.yunke.helper.ui.tree.TaskTreeSearchActivity p0)
    {
        return p0.P();
    }

    private final com.yunke.helper.ui.tree.viewModel.TaskTreeSearchViewModel P()
    {
        return ((com.yunke.helper.ui.tree.viewModel.TaskTreeSearchViewModel) this.b.getValue());
    }

    private final void Q()
    {
        androidx.lifecycle.MutableLiveData v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.edit.addTextChangedListener(new com.yunke.helper.ui.tree.TaskTreeSearchActivity$initSearch$1(this));
        this.P().b().observe(this, new com.yunke.helper.ui.tree.TaskTreeSearchActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tree.TaskTreeSearchActivity$initSearch$2(this)));
        return;
    }

    private static final void R(com.yunke.helper.ui.tree.TaskTreeSearchActivity p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        String v0_0 = com.yunke.util.GsonUtils.a;
        String v1_5 = p5.P().a().values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "viewModel.dataList.values");
        String v1_1 = v0_0.d(kotlin.collections.CollectionsKt.toList(v1_5));
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("---ss---");
        v3_1.append(v1_1);
        com.yunke.util.LogUtils.a.c(v3_1.toString());
        kotlin.Pair[] v6_4 = p5.P().a().values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "viewModel.dataList.values");
        com.demon.corektx.ActivityResultApiKt.finishResult(p5, new kotlin.Pair[] {kotlin.TuplesKt.to("data", v0_0.d(kotlin.collections.CollectionsKt.toList(v6_4)))}));
        return;
    }

    private static final void S(com.yunke.helper.ui.tree.TaskTreeSearchActivity p5, com.chad.library.adapter.base.BaseQuickAdapter p6, android.view.View p7, int p8)
    {
        int v6_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "view");
        int v6_2 = p6.getItem(p8);
        com.yunke.helper.ui.materialHome.adapter.TaskTreeAdapter v1 = 0;
        if (!(v6_2 instanceof com.yunke.common.net.entity.WxzTreeEntity)) {
            v6_1 = 0;
        } else {
            v6_1 = ((com.yunke.common.net.entity.WxzTreeEntity) v6_2);
        }
        if (v6_1 != 0) {
            boolean v7_1 = p7.getId();
            if (v7_1 == 2131362272) {
                boolean v7_2 = p5.c;
                if (v7_2) {
                    v1 = v7_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                boolean v7_3 = v1.getViewByPosition(p8, 2131362078);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v7_3, "null cannot be cast to non-null type android.widget.CheckBox");
                boolean v7_4 = ((android.widget.CheckBox) v7_3);
                v7_4.setChecked((v7_4.isChecked() ^ 1));
                v6_1.setChecked(v7_4.isChecked());
                p5.P().e(v6_1.isChecked(), v6_1);
                return;
            } else {
                if (v7_1 == 2131365595) {
                    boolean v7_7 = p5.c;
                    if (v7_7) {
                        v1 = v7_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    boolean v7_8 = v1.getViewByPosition(p8, 2131362078);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v7_8, "null cannot be cast to non-null type android.widget.CheckBox");
                    boolean v7_9 = ((android.widget.CheckBox) v7_8);
                    if (!v6_1.isDept()) {
                        v7_9.setChecked((v7_9.isChecked() ^ 1));
                        v6_1.setChecked(v7_9.isChecked());
                        p5.P().e(v6_1.isChecked(), v6_1);
                    }
                }
            }
        }
        return;
    }

    private final void initRv()
    {
        this.c = new com.yunke.helper.ui.materialHome.adapter.TaskTreeAdapter();
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_5 = this.a;
        com.yunke.helper.ui.materialHome.adapter.TaskTreeAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        String v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232644);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        String v3_5 = this.a;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.rv.addItemDecoration(v0_3);
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_6 = v0_4.rv;
        int[] v1_0 = this.c;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_0 = 0;
        }
        v0_6.setAdapter(v1_0);
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_7 = this.c;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_7 = 0;
        }
        v0_7.addChildClickViewIds(new int[] {2131362272, 2131365595}));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_8 = this.c;
        if (v0_8 != null) {
            v2 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2.setOnItemChildClickListener(this.e);
        return;
    }

    public final void N(com.yunke.common.net.entity.WxzTreeEntity p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "entity");
        if (p3 == null) {
            java.util.ArrayList v3_2 = this.d;
            if (v3_2 != null) {
                v3_2.remove(p2);
            }
        } else {
            java.util.ArrayList v3_3 = this.d;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3);
            if (!v3_3.contains(p2)) {
                java.util.ArrayList v3_1 = this.d;
                if (v3_1 != null) {
                    v3_1.add(p2);
                    return;
                }
            }
        }
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener O()
    {
        return this.e;
    }

    protected void initView()
    {
        java.util.Iterator v0_0 = this.a;
        int v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "用户搜索");
        this.d = new java.util.ArrayList();
        java.util.Iterator v0_2 = this.getIntent();
        if (v0_2 != null) {
            java.util.Iterator v0_3 = v0_2.getStringExtra("data");
            if (v0_3 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "it");
                if (v0_3.length() <= 0) {
                    v0_3 = 0;
                }
                if (v0_3 != null) {
                    java.util.Iterator v0_4 = new com.google.gson.Gson().fromJson(v0_3, new com.yunke.helper.ui.tree.TaskTreeSearchActivity$initView$1$2$type$1().getType());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "Gson().fromJson(json, type)");
                    java.util.Iterator v0_6 = ((java.util.List) v0_4).iterator();
                    while (v0_6.hasNext()) {
                        this.P().e(1, ((com.yunke.common.net.entity.WxzTreeEntity) v0_6.next()));
                    }
                }
            }
        }
        this.initRv();
        this.Q();
        java.util.Iterator v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.slBtn.setOnClickListener(new com.yunke.helper.ui.tree.e(this));
        java.util.Iterator v0_9 = this.a;
        if (v0_9 != null) {
            v2 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.titleBar.setTitleClickListener(new com.yunke.helper.ui.tree.TaskTreeSearchActivity$initView$3(this));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityTaskTreeSearchBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…@TaskTreeSearchActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }
}
