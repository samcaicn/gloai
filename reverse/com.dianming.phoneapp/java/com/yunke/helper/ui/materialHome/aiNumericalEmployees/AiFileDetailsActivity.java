package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiFileDetailsActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.ActivityAiFileDetailsBinding a;
    private final kotlin.Lazy b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiFileDetailsAdapter h;

    static AiFileDetailsActivity()
    {
        return;
    }

    public AiFileDetailsActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static final synthetic void J(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity p0, java.util.List p1)
    {
        p0.M(p1);
        return;
    }

    public static final synthetic void K(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity p0, java.util.List p1)
    {
        p0.N(p1);
        return;
    }

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel L()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel) this.b.getValue());
    }

    private final void M(java.util.List p12)
    {
        if (!p12.isEmpty()) {
            java.util.List v0_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p12, 10));
            int v12_3 = p12.iterator();
            int v1_0 = 0;
            while (v12_3.hasNext()) {
                String v2_1 = v12_3.next();
                int v3 = (v1_0 + 1);
                if (v1_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                String v2_2 = ((com.yunke.repository.model.ChunkEntity) v2_1);
                com.yunke.repository.model.GetAiFileDetails v4_1 = new com.yunke.repository.model.GetAiFileDetails(0, 0, 0, 0, 15, 0);
                v4_1.setPk(v2_2.getId());
                v4_1.setText(v2_2.getContent());
                v4_1.setSource(v2_2.getChunk_index());
                v4_1.setText_order(String.valueOf(v1_0));
                v0_3.add(v4_1);
                v1_0 = v3;
            }
            int v12_1 = this.h;
            if (v12_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v12_1 = 0;
            }
            v12_1.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v0_3));
            return;
        } else {
            return;
        }
    }

    private final void N(java.util.List p6)
    {
        int v0_1 = new java.util.ArrayList();
        java.util.List v6_3 = p6.iterator();
        while (v6_3.hasNext()) {
            String v1_1 = v6_3.next();
            String v2_1 = ((com.yunke.repository.model.GetAiFileDetails) v1_1);
            int v3_0 = v2_1.getText_order();
            if ((v3_0 != 0) && (v3_0.length() > 0)) {
                String v2_2 = v2_1.getText_order();
                if (v2_2 != null) {
                    int v3_2 = 0;
                    while (v3_2 < v2_2.length()) {
                        if (Character.isDigit(v2_2.charAt(v3_2))) {
                            v3_2++;
                        }
                    }
                    v0_1.add(v1_1);
                }
            }
        }
        java.util.List v6_1 = kotlin.collections.CollectionsKt.sortedWith(v0_1, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity$showContent$$inlined$sortedBy$1());
        if (!v6_1.isEmpty()) {
            int v0_3 = this.h;
            if (v0_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_3 = 0;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.model.GetAiFileDetails>");
            v0_3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v6_1));
            return;
        } else {
            return;
        }
    }

    public final void initLiveData()
    {
        this.L().l().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity$initLiveData$1(this)));
        this.L().z().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity$sam$androidx_lifecycle_Observer$0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity$initLiveData$2.a));
        this.L().r().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity$initLiveData$3(this)));
        return;
    }

    protected void initView()
    {
        String v0_15;
        String v0_0 = this.getIntent();
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_1 = 0;
        if (v0_0 == null) {
            v0_15 = 0;
        } else {
            v0_15 = v0_0.getStringExtra("fileId");
        }
        String v0_7;
        this.c = v0_15;
        String v0_1 = this.getIntent();
        if (v0_1 == null) {
            v0_7 = 0;
        } else {
            v0_7 = v0_1.getStringExtra("fileName");
        }
        String v0_10;
        this.d = v0_7;
        String v0_9 = this.getIntent();
        if (v0_9 == null) {
            v0_10 = 0;
        } else {
            v0_10 = v0_9.getStringExtra("robotType");
        }
        String v0_12;
        this.e = v0_10;
        String v0_11 = this.getIntent();
        if (v0_11 == null) {
            v0_12 = 0;
        } else {
            v0_12 = v0_11.getStringExtra("datasetId");
        }
        String v0_14;
        this.f = v0_12;
        String v0_13 = this.getIntent();
        if (v0_13 == null) {
            v0_14 = 0;
        } else {
            v0_14 = v0_13.getStringExtra("document_id");
        }
        this.g = v0_14;
        String v0_16 = this.c;
        if ((v0_16 != null) && (v0_16.length() != 0)) {
            String v0_18 = this.a;
            if (v0_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_18 = 0;
            }
            v0_18.titleBar.D(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity$initView$1(this));
            if (this.d != null) {
                String v0_21 = this.a;
                if (v0_21 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_21 = 0;
                }
                v0_21.titleBar.Y(this.d);
            }
            this.h = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiFileDetailsAdapter();
            String v0_25 = this.a;
            if (v0_25 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_25 = 0;
            }
            v0_25.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
            String v0_27 = this.a;
            if (v0_27 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_27 = 0;
            }
            String v0_28 = v0_27.rv;
            String v2_7 = this.h;
            if (v2_7 != null) {
                v1_1 = v2_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v0_28.setAdapter(v1_1);
            if ((android.text.TextUtils.isEmpty(this.e)) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.e, "5"))) {
                String v0_33 = this.L();
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_3 = this.c;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                v0_33.p0(v1_3);
            } else {
                if (!android.text.TextUtils.isEmpty(this.f)) {
                    String v0_6;
                    if (android.text.TextUtils.isEmpty(this.g)) {
                        v0_6 = this.c;
                    } else {
                        v0_6 = this.g;
                    }
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel.t(this.L(), v0_6, this.f, 0, 0, 12, 0);
                } else {
                    com.yunke.helper.util.f.a("知识库ID不能为空");
                    this.finish();
                    return;
                }
            }
            this.initLiveData();
            return;
        } else {
            this.finish();
            return;
        }
    }

    protected void onResume()
    {
        super.onResume();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiFileDetailsBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…s@AiFileDetailsActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
