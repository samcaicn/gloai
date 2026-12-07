package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumberReplyLearningSettingActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int h = 8;
    private com.yunke.helper.ui.databinding.ActivityAiNumberLearningSettingWindowBinding a;
    private String b;
    private String c;
    private String d;
    private boolean e;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesFileAdapter f;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener g;

    static AiNumberReplyLearningSettingActivity()
    {
        return;
    }

    public AiNumberReplyLearningSettingActivity()
    {
        this.c = "";
        this.d = "";
        this.g = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.i(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyLearningSettingActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyLearningSettingActivity.P(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyLearningSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyLearningSettingActivity.O(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyLearningSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyLearningSettingActivity.N(p0, p1);
        return;
    }

    private final void M()
    {
        String v1_0 = this.f;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            v1_0 = 0;
        }
        com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {kotlin.TuplesKt.to("data", com.yunke.util.GsonUtils.a.d(v1_0.getData()))}));
        return;
    }

    private static final void N(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyLearningSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.M();
        return;
    }

    private static final void O(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyLearningSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private static final void P(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyLearningSettingActivity p4, com.chad.library.adapter.base.BaseQuickAdapter p5, android.view.View p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "view");
        android.content.Intent v1_0 = 0;
        if (p6.getId() == 2131363534) {
            boolean v5_1 = p4.f;
            if (!v5_1) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                v5_1 = 0;
            }
            v5_1.removeAt(p7);
        }
        if (p6.getId() == 2131366069) {
            boolean v5_3 = p4.f;
            if (!v5_3) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                v5_3 = 0;
            }
            boolean v5_6 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v5_3.getItem(p7)).getFileId();
            String v6_2 = p4.f;
            if (v6_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                v6_2 = 0;
            }
            String v6_5 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6_2.getItem(p7)).getFileName();
            String v0_2 = p4.f;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                v0_2 = 0;
            }
            String v0_5 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_2.getItem(p7)).getDocument_id();
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesFileAdapter v3 = p4.f;
            if (v3 != null) {
                v1_0 = v3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            }
            String v7_3 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_0.getItem(p7)).getChoose_dataset_id();
            if (!android.text.TextUtils.isEmpty(v5_6)) {
                android.content.Intent v1_3 = new android.content.Intent();
                v1_3.putExtra("fileId", v5_6);
                v1_3.putExtra("fileName", v6_5);
                if ((!android.text.TextUtils.isEmpty(p4.d)) && (kotlin.jvm.internal.Intrinsics.areEqual(p4.d, "5"))) {
                    v1_3.putExtra("robotType", p4.d);
                    if (!android.text.TextUtils.isEmpty(v7_3)) {
                        v1_3.putExtra("datasetId", v7_3);
                    } else {
                        v1_3.putExtra("datasetId", p4.b);
                    }
                    if (android.text.TextUtils.isEmpty(v0_5)) {
                        if (!android.text.TextUtils.isEmpty(v0_5)) {
                            v1_3.putExtra("document_id", v0_5);
                        }
                    } else {
                        v1_3.putExtra("document_id", v0_5);
                    }
                }
                v1_3.setClass(p4, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity);
                p4.startActivity(v1_3);
            }
        }
        return;
    }

    private final void initRv()
    {
        int v1_0 = this.a;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesFileAdapter v3 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v1_2 = v1_0.rvList.getLayoutParams();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        int v1_3 = ((androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) v1_2);
        v1_3.matchConstraintMaxHeight = ((int) (((double) com.blankj.utilcode.util.g1.g()) * 4604480259023595110));
        int[] v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.rvList.setLayoutParams(v1_3);
        int[] v0_6 = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesFileAdapter();
        this.f = v0_6;
        v0_6.refreshShowView(this.e);
        int[] v0_7 = this.f;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            v0_7 = 0;
        }
        v0_7.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this, "列表为空"));
        int[] v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.rvList.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        int[] v0_12 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        com.google.gson.Gson v4_7 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_7);
        v0_12.setDrawable(v4_7);
        com.google.gson.Gson v4_8 = this.a;
        if (v4_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_8 = 0;
        }
        v4_8.rvList.addItemDecoration(v0_12);
        int[] v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        int[] v0_15 = v0_14.rvList;
        com.chad.library.adapter.base.listener.OnItemChildClickListener v2_1 = this.f;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            v2_1 = 0;
        }
        v0_15.setAdapter(v2_1);
        int[] v0_18 = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyLearningSettingActivity$initRv$type$1().getType();
        com.chad.library.adapter.base.listener.OnItemChildClickListener v2_3 = this.f;
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            v2_3 = 0;
        }
        v2_3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(new com.google.gson.Gson().fromJson(this.c, v0_18)));
        int[] v0_21 = this.f;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            v0_21 = 0;
        }
        v0_21.setOnItemChildClickListener(this.g);
        int[] v0_22 = this.f;
        if (v0_22 != null) {
            v3 = v0_22;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
        }
        v3.addChildClickViewIds(new int[] {2131363534, 2131366069}));
        return;
    }

    public final void initLiveData()
    {
        return;
    }

    protected void initView()
    {
        this.b = this.getIntent().getStringExtra("datasetId");
        this.d = String.valueOf(this.getIntent().getStringExtra("robotType"));
        this.c = String.valueOf(this.getIntent().getStringExtra("data"));
        this.e = this.getIntent().getBooleanExtra("isOnlyOne", 0);
        if (!android.text.TextUtils.isEmpty(this.c)) {
            this.initRv();
            this.initLiveData();
            android.widget.TextView v0_10 = this.a;
            String v1_3 = 0;
            if (v0_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_10 = 0;
            }
            com.blankj.utilcode.util.u.q(v0_10.btn, 3000, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.j(this));
            android.widget.TextView v0_13 = this.a;
            if (v0_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_13 = 0;
            }
            v0_13.clClose.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.k(this));
            android.widget.TextView v0_15 = this.a;
            if (v0_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_15 = 0;
            }
            String v3_5;
            if (!this.e) {
                v3_5 = "返回";
            } else {
                v3_5 = "确认";
            }
            v0_15.tvBtn.setText(v3_5);
            android.widget.TextView v0_17 = this.a;
            if (v0_17 != null) {
                v1_3 = v0_17;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            String v1_5;
            if (this.e) {
                v1_5 = "设置";
            } else {
                v1_5 = "查看";
            }
            v1_3.tvTopTitle.setText(v1_5);
            return;
        } else {
            this.finish();
            return;
        }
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiNumberLearningSettingWindowBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…LearningSettingActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
