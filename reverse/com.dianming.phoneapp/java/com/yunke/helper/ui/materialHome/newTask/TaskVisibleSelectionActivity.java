package com.yunke.helper.ui.materialHome.newTask;
public final class TaskVisibleSelectionActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityTaskSelectionBinding a;
    private String b;
    private java.util.ArrayList c;
    private String d;

    static TaskVisibleSelectionActivity()
    {
        return;
    }

    public TaskVisibleSelectionActivity()
    {
        this.b = com.yunke.login.l0.C().userType;
        this.d = "0";
        return;
    }

    public static final synthetic void J(com.yunke.helper.ui.materialHome.newTask.TaskVisibleSelectionActivity p0, java.util.ArrayList p1)
    {
        p0.c = p1;
        return;
    }

    public final void K()
    {
        android.widget.TextView v0_0 = this.a;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v3_1;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.d, "0")) {
            v3_1 = "全部群组";
        } else {
            v3_1 = "全部客户";
        }
        v0_0.tvAll.setText(v3_1);
        android.widget.TextView v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v1_3;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.d, "0")) {
            v1_3 = "群聊名称关键词筛选";
        } else {
            v1_3 = "标签名称关键词筛选";
        }
        v1_0.tvLabel.setText(v1_3);
        return;
    }

    public final void L()
    {
        android.widget.TextView v0_0 = this.a;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v3_1;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.d, "0")) {
            v3_1 = "全部群组";
        } else {
            v3_1 = "全部客户";
        }
        v0_0.tvAll.setText(v3_1);
        android.widget.TextView v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v1_3;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.d, "0")) {
            v1_3 = "选择微信群组";
        } else {
            v1_3 = "选择微信标签";
        }
        v1_0.tvLabel.setText(v1_3);
        return;
    }

    public final void M(String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "label");
        android.text.SpannableString v0_3 = this.a;
        com.yunke.helper.ui.databinding.ActivityTaskSelectionBinding v1 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.slLabel.setVisibility(0);
        android.text.SpannableString v0_2 = new android.text.SpannableString(p13);
        int v3_1 = android.graphics.Color.parseColor("#333333");
        int v4_1 = android.graphics.Color.parseColor("#1D7BFF");
        android.text.style.ForegroundColorSpan v5_1 = new java.util.ArrayList();
        android.widget.TextView v13_1 = kotlin.text.StringsKt.indexOf$default(p13, 44, 0, 0, 6, 0);
        while (v13_1 >= null) {
            v5_1.add(Integer.valueOf(v13_1));
            v13_1 = kotlin.text.StringsKt.indexOf$default(p13, 44, (v13_1 + 1), 0, 4, 0);
        }
        android.widget.TextView v13_2 = v5_1.iterator();
        while (v13_2.hasNext()) {
            int v7_4 = ((Number) v13_2.next()).intValue();
            v0_2.setSpan(new android.text.style.ForegroundColorSpan(v3_1), v7_4, (v7_4 + 1), 33);
        }
        android.widget.TextView v13_4;
        if (v5_1.isEmpty()) {
            v13_4 = -1;
        } else {
            v13_4 = ((Number) kotlin.collections.CollectionsKt.last(v5_1)).intValue();
        }
        int v3_2 = p13.length();
        if (v13_4 != (v3_2 - 1)) {
            v0_2.setSpan(new android.text.style.ForegroundColorSpan(v4_1), (v13_4 + 1), v3_2, 33);
        }
        android.widget.TextView v13_8 = this.a;
        if (v13_8 != null) {
            v1 = v13_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvLabelText.setText(v0_2);
        return;
    }

    public final void N()
    {
        android.content.Intent v0_1 = new android.content.Intent(this, com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity);
        v0_1.putExtra("type", this.d);
        v0_1.putStringArrayListExtra("data", this.c);
        com.demon.core.DeMonActivityResult v1_1 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
        if (v1_1 != null) {
            v1_1.c(v0_1, 0, new com.yunke.helper.ui.materialHome.newTask.TaskVisibleSelectionActivity$startLabelActivity$$inlined$forActivityResult$default$1(this));
            return;
        } else {
            return;
        }
    }

    protected void initView()
    {
        this.c = new java.util.ArrayList();
        com.hjq.bar.TitleBar v1_17 = this.a;
        com.yunke.helper.ui.databinding.ActivityTaskSelectionBinding v3 = 0;
        if (v1_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_17 = 0;
        }
        com.hjq.bar.TitleBar v1_2;
        v1_17.cbAll.setChecked(1);
        com.hjq.bar.TitleBar v1_8 = this.getIntent();
        if (v1_8 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_8.getStringExtra("title");
        }
        String v5_3;
        String v5_2 = this.getIntent();
        if (v5_2 == null) {
            v5_3 = 0;
        } else {
            v5_3 = v5_2.getStringExtra("type");
        }
        if (v5_3 == null) {
            v5_3 = "0";
        }
        this.d = v5_3;
        String v5_5 = this.getIntent().getStringExtra("labels");
        String v8_1 = new StringBuilder();
        v8_1.append("---labels--labels--");
        v8_1.append(v5_5);
        com.yunke.util.LogUtils.a.c(v8_1.toString());
        if (!android.text.TextUtils.isEmpty(v5_5)) {
            java.util.ArrayList v7_3 = this.a;
            if (v7_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_3 = 0;
            }
            v7_3.cbAll.setChecked(0);
            java.util.ArrayList v7_5 = this.a;
            if (v7_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_5 = 0;
            }
            v7_5.cbLabel.setChecked(1);
            android.widget.EditText v4_6 = new com.yunke.helper.ui.materialHome.newTask.TaskVisibleSelectionActivity$initView$type$1().getType();
            java.util.ArrayList v7_7 = this.c;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_7);
            v7_7.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v5_5, v4_6)));
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b, "0")) {
                android.widget.EditText v4_11 = this.a;
                if (v4_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_11 = 0;
                }
                v4_11.slEditLabel.setVisibility(0);
                android.widget.EditText v4_13 = this.a;
                if (v4_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_13 = 0;
                }
                android.widget.EditText v4_14 = v4_13.editLabel;
                java.util.ArrayList v7_8 = this.c;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v7_8);
                v4_14.setText(kotlin.collections.CollectionsKt.joinToString$default(v7_8, ";", 0, 0, 0, 0, 0, 62, 0));
            } else {
                int v9_0 = this.c;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v9_0);
                this.M(kotlin.collections.CollectionsKt.joinToString$default(v9_0, ",", 0, 0, 0, 0, 0, 62, 0));
            }
        }
        android.widget.EditText v4_2 = this.a;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        if (android.text.TextUtils.isEmpty(v1_2)) {
            v1_2 = "可见范围";
        }
        v4_2.titleBar.Y(v1_2);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b, "0")) {
            this.K();
        } else {
            this.L();
        }
        com.hjq.bar.TitleBar v1_5 = this.a;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        v1_5.clLabel.setOnClickListener(this);
        com.hjq.bar.TitleBar v1_7 = this.a;
        if (v1_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_7 = 0;
        }
        v1_7.clAll.setOnClickListener(this);
        com.hjq.bar.TitleBar v1_10 = this.a;
        if (v1_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_10 = 0;
        }
        v1_10.slLabel.setOnClickListener(this);
        com.hjq.bar.TitleBar v1_12 = this.a;
        if (v1_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_12 = 0;
        }
        v1_12.tvBtn.setOnClickListener(this);
        com.hjq.bar.TitleBar v1_14 = this.a;
        if (v1_14 != null) {
            v3 = v1_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.titleBar.D(new com.yunke.helper.ui.materialHome.newTask.TaskVisibleSelectionActivity$initView$1(this));
        return;
    }

    public void onClick(android.view.View p13)
    {
        java.util.List v13_24;
        com.yunke.util.GsonUtils v0_0 = 0;
        if (p13 == null) {
            v13_24 = 0;
        } else {
            v13_24 = Integer.valueOf(p13.getId());
        }
        String v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        String v1_8 = v1_2.clAll.getId();
        if ((v13_24 == null) || (v13_24.intValue() != v1_8)) {
            String v1_11 = this.a;
            if (v1_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_11 = 0;
            }
            String v1_13 = v1_11.clLabel.getId();
            if ((v13_24 == null) || (v13_24.intValue() != v1_13)) {
                String v1_14 = this.a;
                if (v1_14 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_14 = 0;
                }
                String v1_1 = v1_14.slLabel.getId();
                if ((v13_24 == null) || (v13_24.intValue() != v1_1)) {
                    String v1_3 = this.a;
                    if (v1_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_3 = 0;
                    }
                    String v1_5 = v1_3.tvBtn.getId();
                    if ((v13_24 != null) && (v13_24.intValue() == v1_5)) {
                        java.util.List v13_4 = this.a;
                        if (v13_4 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v13_4 = 0;
                        }
                        String v1_7 = "";
                        if (!v13_4.cbAll.isChecked()) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b, "0")) {
                                java.util.List v13_9 = this.a;
                                if (v13_9 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v13_9 = 0;
                                }
                                if (!kotlin.text.StringsKt.isBlank(v13_9.editLabel.getText().toString())) {
                                    java.util.List v13_14 = this.a;
                                    if (v13_14 != null) {
                                        v0_0 = v13_14;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v1_7 = com.yunke.util.GsonUtils.a.d(kotlin.text.StringsKt.split$default(kotlin.text.StringsKt.replace$default(v0_0.editLabel.getText().toString(), "；", ";", 0, 4, 0), new String[] {";"}), 0, 0, 6, 0));
                                }
                            } else {
                                v1_7 = com.yunke.util.GsonUtils.a.d(this.c);
                            }
                        }
                        com.yunke.util.GsonUtils v0_5 = new StringBuilder();
                        v0_5.append("---labelText--");
                        v0_5.append(v1_7);
                        com.yunke.util.LogUtils.a.c(v0_5.toString());
                        com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {kotlin.TuplesKt.to("type", this.d), kotlin.TuplesKt.to("label", v1_7)}));
                    }
                } else {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, "0")) {
                        this.N();
                        return;
                    }
                }
                return;
            } else {
                java.util.List v13_34 = this.a;
                if (v13_34 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v13_34 = 0;
                }
                v13_34.cbAll.setChecked(0);
                java.util.List v13_36 = this.a;
                if (v13_36 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v13_36 = 0;
                }
                v13_36.cbLabel.setChecked(1);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b, "0")) {
                    java.util.List v13_40 = this.a;
                    if (v13_40 != null) {
                        v0_0 = v13_40;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v0_0.slEditLabel.setVisibility(0);
                    return;
                } else {
                    java.util.List v13_42 = this.c;
                    if ((v13_42 == null) || (v13_42.size() != 0)) {
                        java.util.List v13_44 = this.a;
                        if (v13_44 != null) {
                            v0_0 = v13_44;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v0_0.slLabel.setVisibility(0);
                        return;
                    } else {
                        this.N();
                        return;
                    }
                }
            }
        } else {
            java.util.List v13_25 = this.a;
            if (v13_25 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v13_25 = 0;
            }
            v13_25.slLabel.setVisibility(8);
            java.util.List v13_27 = this.a;
            if (v13_27 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v13_27 = 0;
            }
            v13_27.slEditLabel.setVisibility(8);
            java.util.List v13_29 = this.a;
            if (v13_29 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v13_29 = 0;
            }
            v13_29.cbAll.setChecked(1);
            java.util.List v13_32 = this.a;
            if (v13_32 != null) {
                v0_0 = v13_32;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.cbLabel.setChecked(0);
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityTaskSelectionBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…isibleSelectionActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
