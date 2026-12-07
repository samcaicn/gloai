package com.yunke.helper.ui.materialHome;
public final class MaterialAddLabelActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityMaterialLabelAddBinding a;
    private java.util.ArrayList b;
    private int c;
    private String d;

    static MaterialAddLabelActivity()
    {
        return;
    }

    public MaterialAddLabelActivity()
    {
        this.d = "";
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.MaterialAddLabelActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.MaterialAddLabelActivity.M(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityMaterialLabelAddBinding K(com.yunke.helper.ui.materialHome.MaterialAddLabelActivity p0)
    {
        return p0.a;
    }

    public static final synthetic void L(com.yunke.helper.ui.materialHome.MaterialAddLabelActivity p0, java.util.ArrayList p1)
    {
        p0.b = p1;
        return;
    }

    private static final void M(com.yunke.helper.ui.materialHome.MaterialAddLabelActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        android.content.Intent v4_2 = new android.content.Intent(p3, com.yunke.helper.ui.tree.TaskTreeActivity);
        v4_2.putExtra("showUser", 0);
        v4_2.putExtra("data", com.yunke.util.GsonUtils.a.d(p3.b));
        com.demon.core.DeMonActivityResult v0_1 = com.demon.corektx.ActivityResultApiKt.getActivityResult(p3);
        if (v0_1 != null) {
            v0_1.c(v4_2, 0, new com.yunke.helper.ui.materialHome.MaterialAddLabelActivity$initView$lambda$1$$inlined$forActivityResult$default$1(p3));
            return;
        } else {
            return;
        }
    }

    protected void initView()
    {
        android.widget.TextView v0_4;
        android.widget.TextView v0_0 = this.getIntent();
        com.yunke.helper.ui.materialHome.w v1_0 = 0;
        if (v0_0 == null) {
            v0_4 = 0;
        } else {
            v0_4 = v0_0.getStringExtra("name");
        }
        com.yunke.helper.ui.materialHome.MaterialAddLabelActivity$initView$1 v2_0;
        com.yunke.helper.ui.materialHome.MaterialAddLabelActivity$initView$1 v2_10 = this.getIntent();
        if (v2_10 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v2_10.getStringExtra("id");
        }
        this.d = v2_0;
        if (String.valueOf(v0_4).length() > 0) {
            com.yunke.helper.ui.materialHome.MaterialAddLabelActivity$initView$1 v2_3 = this.a;
            if (v2_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_3 = 0;
            }
            v2_3.tvName.setText(v0_4);
        }
        android.widget.TextView v0_1 = this.getIntent();
        com.yunke.helper.ui.materialHome.MaterialAddLabelActivity$initView$1 v2_5 = 0;
        if (v0_1 != null) {
            v2_5 = v0_1.getIntExtra("type", 0);
        }
        this.c = v2_5;
        if (v2_5 == 1) {
            android.widget.TextView v0_3 = this.a;
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_3 = 0;
            }
            v0_3.groupLabel.setVisibility(8);
        }
        this.b = new java.util.ArrayList();
        android.widget.TextView v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.slSave.setOnClickListener(this);
        android.widget.TextView v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.titleBar.D(new com.yunke.helper.ui.materialHome.MaterialAddLabelActivity$initView$1(this));
        android.widget.TextView v0_12 = this.a;
        if (v0_12 != null) {
            v1_0 = v0_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvLabel.setOnClickListener(new com.yunke.helper.ui.materialHome.w(this));
        return;
    }

    public void onClick(android.view.View p13)
    {
        kotlin.Pair[] v13_3;
        kotlin.Pair v0_0 = 0;
        if (p13 == null) {
            v13_3 = 0;
        } else {
            v13_3 = Integer.valueOf(p13.getId());
        }
        kotlin.Pair v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        kotlin.Pair v1_2 = v1_0.slSave.getId();
        if ((v13_3 != null) && (v13_3.intValue() == v1_2)) {
            kotlin.Pair[] v13_2 = this.a;
            if (v13_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v13_2 = 0;
            }
            if (!android.text.TextUtils.isEmpty(v13_2.tvName.getText().toString())) {
                if (this.c != 1) {
                    kotlin.Pair[] v13_9 = this.a;
                    if (v13_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v13_9 = 0;
                    }
                    if (android.text.TextUtils.isEmpty(v13_9.tvLabel.getText().toString())) {
                        com.yunke.common.util.a.b(this, "请设置可见范围");
                        return;
                    }
                }
                kotlin.Pair[] v13_15;
                String v3_0 = this.b;
                if (v3_0 == null) {
                    v13_15 = 0;
                } else {
                    v13_15 = kotlin.collections.CollectionsKt.joinToString$default(v3_0, ",", 0, 0, 0, 0, com.yunke.helper.ui.materialHome.MaterialAddLabelActivity$onClick$ids$1.a, 30, 0);
                }
                kotlin.Pair v1_4 = this.a;
                if (v1_4 != null) {
                    v0_0 = v1_4;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {kotlin.TuplesKt.to("name", v0_0.tvName.getText().toString()), kotlin.TuplesKt.to("label", v13_15), kotlin.TuplesKt.to("type", Integer.valueOf(this.c)), kotlin.TuplesKt.to("id", this.d)}));
            } else {
                com.yunke.common.util.a.b(this, "请输入分组名称");
                return;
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
        int v0_1 = com.yunke.helper.ui.databinding.ActivityMaterialLabelAddBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…aterialAddLabelActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
