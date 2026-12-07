package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiKnowledgeBaseChooseActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.ActivityAiKnowledgeBaseChooseBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter c;
    private java.util.List d;
    private String e;
    private com.chad.library.adapter.base.listener.OnItemClickListener f;

    static AiKnowledgeBaseChooseActivity()
    {
        return;
    }

    public AiKnowledgeBaseChooseActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = new java.util.ArrayList();
        this.f = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.c(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity.S(p0, p1, p2, p3);
        return;
    }

    public static final synthetic java.util.List K(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter L(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity p0)
    {
        return p0.c;
    }

    public static final synthetic void M(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity p0, java.util.List p1, java.util.List p2)
    {
        p0.T(p1, p2);
        return;
    }

    public static final synthetic void N(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity p0, java.util.List p1, java.util.List p2)
    {
        p0.U(p1, p2);
        return;
    }

    private final void O()
    {
        String v0_0 = this.c;
        StringBuilder v2_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        if (v0_0.getData() != null) {
            String v0_1 = this.c;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_1 = 0;
            }
            if (!v0_1.getData().isEmpty()) {
                String v0_4 = this.P();
                if ((v0_4 != null) && (!v0_4.isEmpty())) {
                    com.hjq.bar.TitleBar v1_2 = this.a;
                    if (v1_2 != null) {
                        v2_0 = v1_2;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    com.hjq.bar.TitleBar v1_3 = v2_0.titleBar;
                    String v0_5 = v0_4.size();
                    StringBuilder v2_2 = new StringBuilder();
                    v2_2.append("已选择");
                    v2_2.append(v0_5);
                    v2_2.append("个文件");
                    v1_3.Y(v2_2.toString());
                    return;
                } else {
                    String v0_8 = this.a;
                    if (v0_8 != null) {
                        v2_0 = v0_8;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2_0.titleBar.Y(this.getString(2132017251));
                    return;
                }
            }
        }
        String v0_10 = this.a;
        if (v0_10 != null) {
            v2_0 = v0_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_0.titleBar.Y(this.getString(2132017251));
        return;
    }

    private final java.util.List P()
    {
        java.util.Iterator v0_0 = this.c;
        java.util.ArrayList v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        if (!v0_0.getData().isEmpty()) {
            java.util.Iterator v0_1 = this.c;
            if (v0_1 != null) {
                v1_0 = v0_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            java.util.Iterator v0_2 = v1_0.getData();
            java.util.ArrayList v1_2 = new java.util.ArrayList();
            java.util.Iterator v0_3 = v0_2.iterator();
            while (v0_3.hasNext()) {
                Object v2_2 = v0_3.next();
                if (((com.yunke.common.net.entity.MaterialMsgsEntity) v2_2).isSelected()) {
                    v1_2.add(v2_2);
                }
            }
            return v1_2;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel R()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel) this.b.getValue());
    }

    private static final void S(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v2_4 = p1.c;
        p3 = 0;
        if (v2_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_4 = 0;
        }
        if (v2_4.getData() != null) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v2_1 = p1.c;
            if (v2_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v2_1 = 0;
            }
            if (!v2_1.getData().isEmpty()) {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v2_5 = p1.c;
                if (v2_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v2_5 = 0;
                }
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v2_8 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_5.getData().get(p4));
                v2_8.setSelected((v2_8.isSelected() ^ 1));
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v2_9 = p1.c;
                if (v2_9 != null) {
                    p3 = v2_9;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                p3.notifyDataSetChanged();
                p1.O();
            }
        }
        return;
    }

    private final void T(java.util.List p8, java.util.List p9)
    {
        com.yunke.util.j.a("datasetsList=====", com.yunke.util.GsonUtils.a.d(p8));
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v2 = 0;
        if ((p8 != null) && (!p8.isEmpty())) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v8_2 = p8.iterator();
            while (v8_2.hasNext()) {
                String v3_6 = ((com.yunke.repository.model.CompanyDatasetsListItemEntity) v8_2.next());
                if (v3_6 != null) {
                    String v4_5;
                    if (android.text.TextUtils.isEmpty(v3_6.getTitle())) {
                        String v4_4 = v3_6.getId();
                        com.yunke.common.net.entity.MaterialMsgsEntity v5_1 = new StringBuilder();
                        v5_1.append("Dataset_");
                        v5_1.append(v4_4);
                        v4_5 = v5_1.toString();
                    } else {
                        v4_5 = v3_6.getTitle();
                    }
                    com.yunke.common.net.entity.MaterialMsgsEntity v5_3 = new com.yunke.common.net.entity.MaterialMsgsEntity();
                    v5_3.setFileName(v4_5);
                    v5_3.setFileId(v3_6.getUrl());
                    if ((!android.text.TextUtils.isEmpty(this.e)) && (kotlin.jvm.internal.Intrinsics.areEqual(this.e, "5"))) {
                        v5_3.setDocument_id(v3_6.getId());
                        v5_3.setChoose_dataset_id(v3_6.getDataset_id());
                    }
                    v0_3.add(v5_3);
                }
            }
            if (!v0_3.isEmpty()) {
                if (!p9.isEmpty()) {
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v8_5 = v0_3.iterator();
                    while (v8_5.hasNext()) {
                        String v3_4 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v8_5.next());
                        v3_4.setSelected(p9.contains(v3_4.getFileId()));
                    }
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v8_6 = this.c;
                    if (v8_6 != null) {
                        v2 = v8_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    v2.setNewInstance(v0_3);
                    this.O();
                    return;
                } else {
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v8_7 = this.c;
                    if (v8_7 != null) {
                        v2 = v8_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    v2.setNewInstance(v0_3);
                    return;
                }
            } else {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v8_8 = this.c;
                if (v8_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_8 = 0;
                }
                v8_8.setNewInstance(0);
                return;
            }
        } else {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v8_1 = this.c;
            if (v8_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v8_1 = 0;
            }
            v8_1.setNewInstance(0);
            return;
        }
    }

    private final void U(java.util.List p7, java.util.List p8)
    {
        com.yunke.util.j.a("list=====", com.yunke.util.GsonUtils.a.d(p7));
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v2 = 0;
        if ((p7 != null) && (!p7.isEmpty())) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v7_1 = p7.iterator();
            while (v7_1.hasNext()) {
                com.yunke.common.net.entity.MaterialMsgsEntity v3_6 = ((com.yunke.repository.model.GetWorksBackItemModel) v7_1.next());
                if (v3_6 != null) {
                    boolean v4_3 = new com.yunke.common.net.entity.MaterialMsgsEntity();
                    v4_3.setFileName(v3_6.getFileName());
                    v4_3.setFileId(v3_6.getId());
                    v0_3.add(v4_3);
                }
            }
            if (!v0_3.isEmpty()) {
                if (!p8.isEmpty()) {
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v7_4 = v0_3.iterator();
                    while (v7_4.hasNext()) {
                        com.yunke.common.net.entity.MaterialMsgsEntity v3_4 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v7_4.next());
                        v3_4.setSelected(p8.contains(v3_4.getFileId()));
                    }
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v7_5 = this.c;
                    if (v7_5 != null) {
                        v2 = v7_5;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    v2.setNewInstance(v0_3);
                    this.O();
                    return;
                } else {
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v7_6 = this.c;
                    if (v7_6 != null) {
                        v2 = v7_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    v2.setNewInstance(v0_3);
                    return;
                }
            } else {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v7_7 = this.c;
                if (v7_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v7_7 = 0;
                }
                v7_7.setNewInstance(0);
                return;
            }
        } else {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v7_8 = this.c;
            if (v7_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v7_8 = 0;
            }
            v7_8.setNewInstance(0);
            return;
        }
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener Q()
    {
        return this.f;
    }

    protected void initView()
    {
        com.yunke.helper.widget.EmptyTaskView v0_0 = this.a;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.Y(this.getString(2132017251));
        com.yunke.helper.widget.EmptyTaskView v0_9 = String.valueOf(this.getIntent().getStringExtra("chooseJson"));
        this.e = this.getIntent().getStringExtra("robotType");
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            com.yunke.helper.widget.EmptyTaskView v0_10 = new com.google.gson.Gson().fromJson(v0_9, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity$initView$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "Gson().fromJson(\n       …}.type,\n                )");
            this.d = ((java.util.List) v0_10);
        }
        this.c = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiWorksChooseListItemAdapter();
        com.yunke.helper.widget.EmptyTaskView v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.titleBar.D(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity$initView$2(this));
        com.yunke.helper.widget.EmptyTaskView v0_16 = this.a;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        com.yunke.helper.widget.EmptyTaskView v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        com.yunke.helper.widget.EmptyTaskView v0_20 = v0_19.rv;
        String v3_15 = this.c;
        if (v3_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_15 = 0;
        }
        v0_20.setAdapter(v3_15);
        if ((android.text.TextUtils.isEmpty(this.e)) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.e, "5"))) {
            this.R().l0();
            this.R().k0().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity$initView$4(this)));
        } else {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel.w(this.R(), 0, 0, 3, 0);
            this.R().u().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity$initView$3(this)));
        }
        com.yunke.helper.widget.EmptyTaskView v0_1 = this.c;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_1 = 0;
        }
        v0_1.setOnItemClickListener(this.f);
        com.yunke.helper.widget.EmptyTaskView v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvBtn.setOnClickListener(this);
        com.yunke.helper.widget.EmptyTaskView v0_4 = this.c;
        if (v0_4 != null) {
            v2 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this, 2131233173, "暂无内容"));
        return;
    }

    public void onClick(android.view.View p3)
    {
        kotlin.Pair[] v3_2;
        String v0_0 = 0;
        if (p3 == null) {
            v3_2 = 0;
        } else {
            v3_2 = Integer.valueOf(p3.getId());
        }
        String v1_1 = this.a;
        if (v1_1 != null) {
            v0_0 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v0_2 = v0_0.tvBtn.getId();
        if ((v3_2 != null) && (v3_2.intValue() == v0_2)) {
            kotlin.Pair[] v3_3 = this.P();
            if ((v3_3 != null) && (!v3_3.isEmpty())) {
                com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {kotlin.TuplesKt.to("chooseBeanJson", com.yunke.util.GsonUtils.a.d(v3_3))}));
            }
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAiKnowledgeBaseChooseBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…ledgeBaseChooseActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }
}
