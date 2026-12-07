package com.yunke.helper.ui;
public final class EasyShuttleLabelActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityEasyShuttleLabelBinding a;

    static EasyShuttleLabelActivity()
    {
        return;
    }

    public EasyShuttleLabelActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.EasyShuttleLabelActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.EasyShuttleLabelActivity.P(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.EasyShuttleLabelActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.EasyShuttleLabelActivity.O(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.EasyShuttleLabelActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.EasyShuttleLabelActivity.N(p0, p1);
        return;
    }

    private static final void N(com.yunke.helper.ui.EasyShuttleLabelActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        android.widget.TextView v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        android.widget.TextView v2_3 = v2_1.tvMergeLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "binding.tvMergeLabel");
        p1.Q(v2_3);
        return;
    }

    private static final void O(com.yunke.helper.ui.EasyShuttleLabelActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        android.widget.TextView v4_1 = p3.a;
        String v0_0 = 0;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        android.widget.TextView v4_2 = v4_1.tvLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "binding.tvLabel");
        com.yunke.helper.ui.databinding.ActivityEasyShuttleLabelBinding v2_0 = p3.a;
        if (v2_0 != null) {
            v0_0 = v2_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        p3.R(v4_2, v0_0.tvMergeLabel.getText().toString());
        return;
    }

    private static final void P(com.yunke.helper.ui.EasyShuttleLabelActivity p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        android.widget.TextView v5_1 = p4.a;
        String v0_0 = 0;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        android.widget.TextView v5_2 = v5_1.tvLabelRemove;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "binding.tvLabelRemove");
        String v2_0 = p4.a;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        String v2_2 = v2_0.tvMergeLabel.getText();
        com.yunke.helper.ui.databinding.ActivityEasyShuttleLabelBinding v3 = p4.a;
        if (v3 != null) {
            v0_0 = v3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v0_2 = v0_0.tvLabel.getText();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v2_2);
        v1_1.append(",");
        v1_1.append(v0_2);
        p4.R(v5_2, v1_1.toString());
        return;
    }

    private final void R(android.widget.TextView p8, String p9)
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        java.util.List v0_7 = p8.getText().toString();
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            java.util.List v0_1;
            java.util.List v0_0 = new kotlin.text.Regex(",").split(v0_7, 0);
            if (v0_0.isEmpty()) {
                v0_1 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                boolean v1_8 = v0_0.listIterator(v0_0.size());
                while (v1_8.hasPrevious()) {
                    if (((String) v1_8.previous()).length() != 0) {
                        v0_1 = kotlin.collections.CollectionsKt.take(v0_0, (v1_8.nextIndex() + 1));
                    }
                }
            }
            boolean v1_11 = new String[0];
            java.util.List v0_4 = ((String[]) v0_1.toArray(v1_11));
            java.util.List v0_6 = java.util.Arrays.asList(java.util.Arrays.copyOf(v0_4, v0_4.length));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "asList(*s.split(\",\".toRe…         .toTypedArray())");
            v4_1.addAll(v0_6);
        }
        int v5_5 = new java.util.ArrayList();
        java.util.List v0_9 = com.yunke.common.utils.b0.h("key_wechat_only_labels", "");
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            java.util.List v0_10 = new com.google.gson.Gson().fromJson(v0_9, new com.yunke.helper.ui.EasyShuttleLabelActivity$showSelectLabel$2().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "Gson().fromJson(lableJso…abelEntity?>?>() {}.type)");
            v5_5.addAll(((java.util.Collection) v0_10));
        }
        if (!android.text.TextUtils.isEmpty(p9)) {
            java.util.List v0_13 = v5_5.iterator();
            com.lxj.xpopup.XPopup$Builder v9_2 = kotlin.collections.CollectionsKt.toSet(new kotlin.text.Regex(",").split(p9, 0));
            while (v0_13.hasNext()) {
                if (v9_2.contains(((com.yunke.helper.task.data.LabelEntity) v0_13.next()).getLabelName())) {
                    v0_13.remove();
                }
            }
        }
        java.util.List v0_14 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).N(v0_14).O(0).j0(v0_14).r(new com.yunke.helper.dialog.GroupLabelDialog(this, "选择微信标签", "更新微信标签列表", v4_1, v5_5).c0(new com.yunke.helper.ui.EasyShuttleLabelActivity$showSelectLabel$3(p8, this))).P();
        return;
    }

    public final java.util.List M(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "string");
        if (android.text.TextUtils.isEmpty(p8)) {
            return 0;
        } else {
            return kotlin.text.StringsKt.split$default(p8, new String[] {","}), 0, 0, 6, 0);
        }
    }

    public final void Q(android.widget.TextView p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "textView");
        new com.yunke.helper.dialog.BreakUpLabelDialogFragment().q(p3.getText().toString()).r(new com.yunke.helper.ui.EasyShuttleLabelActivity$showDialog$1(this, p3)).show(this.getSupportFragmentManager(), "");
        return;
    }

    protected void initView()
    {
        android.widget.Button v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityEasyShuttleLabelBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "一键操作");
        android.widget.Button v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvMergeLabel.setOnClickListener(new com.yunke.helper.ui.z1(this));
        android.widget.Button v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvLabel.setOnClickListener(new com.yunke.helper.ui.a2(this));
        android.widget.Button v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvLabelRemove.setOnClickListener(new com.yunke.helper.ui.b2(this));
        android.widget.Button v0_7 = this.a;
        if (v0_7 != null) {
            v1 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.btn.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p14)
    {
        java.util.List v2_2;
        String v1_0 = 0;
        if (p14 == null) {
            v2_2 = 0;
        } else {
            v2_2 = Integer.valueOf(p14.getId());
        }
        Long v3_1 = this.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        Long v3_3 = v3_1.btn.getId();
        if ((v2_2 != null) && (v2_2.intValue() == v3_3)) {
            java.util.List v2_1 = this.a;
            if (v2_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_1 = 0;
            }
            if (v2_1.tvMergeLabel.getText().toString().length() != 0) {
                java.util.List v2_8 = this.a;
                if (v2_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_8 = 0;
                }
                java.util.List v2_10 = v2_8.tvLabel.getText();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "binding.tvLabel.text");
                if (v2_10.length() == 0) {
                    java.util.List v2_13 = this.a;
                    if (v2_13 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_13 = 0;
                    }
                    java.util.List v2_15 = v2_13.tvLabelRemove.getText();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_15, "binding.tvLabelRemove.text");
                    if (v2_15.length() == 0) {
                        java.util.List v2_17 = this.a;
                        if (v2_17 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_17 = 0;
                        }
                        java.util.List v2_19 = v2_17.etKeyLabel.getText();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_19, "binding.etKeyLabel.text");
                        if (v2_19.length() == 0) {
                            com.yunke.common.util.a.b(this, "请至少设置一种操作方式");
                            return;
                        }
                    }
                }
                java.util.List v2_21 = this.a;
                if (v2_21 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_21 = 0;
                }
                java.util.List v2_29;
                java.util.List v2_23 = v2_21.etCount.getText();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_23, "binding.etCount.text");
                if (v2_23.length() != 0) {
                    java.util.List v2_25 = this.a;
                    if (v2_25 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_25 = 0;
                    }
                    v2_29 = Integer.parseInt(v2_25.etCount.getText().toString());
                } else {
                    v2_29 = 35;
                }
                Long v3_9 = this.a;
                if (v3_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_9 = 0;
                }
                Long v3_0 = this.M(v3_9.tvLabel.getText().toString());
                java.util.List v5_0 = this.a;
                if (v5_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_0 = 0;
                }
                java.util.List v5_4 = this.M(v5_0.tvLabelRemove.getText().toString());
                java.util.List v6_0 = this.a;
                if (v6_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_0 = 0;
                }
                java.util.List v6_9;
                if (!android.text.TextUtils.isEmpty(v6_0.etKeyLabel.getText().toString())) {
                    java.util.List v6_5 = this.a;
                    if (v6_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v6_5 = 0;
                    }
                    v6_9 = kotlin.text.StringsKt.split$default(v6_5.etKeyLabel.getText().toString(), new String[] {"，"}), 0, 0, 6, 0);
                } else {
                    v6_9 = 0;
                }
                int v7_1 = this.a;
                if (v7_1 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v7_1 = 0;
                }
                int v7_9;
                int v7_3 = v7_1.editBreakUp.getText();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "binding.editBreakUp.text");
                if (v7_3.length() != 0) {
                    int v7_5 = this.a;
                    if (v7_5 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v7_5 = 0;
                    }
                    v7_9 = Integer.parseInt(v7_5.editBreakUp.getText().toString());
                } else {
                    v7_9 = 0;
                }
                com.yunke.helper.ui.databinding.ActivityEasyShuttleLabelBinding v9_2 = new StringBuilder();
                v9_2.append("--mergeCount:");
                v9_2.append(v2_29);
                v9_2.append("--key");
                v9_2.append(v6_9);
                v9_2.append("--mergeLabel:");
                v9_2.append(v3_0);
                v9_2.append("--removeLabel:");
                v9_2.append(v5_4);
                com.yunke.util.LogUtils.a.c(v9_2.toString());
                String v8_3 = this.a;
                if (v8_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_3 = 0;
                }
                String v8_12;
                if (!android.text.TextUtils.isEmpty(v8_3.etTime.getText().toString())) {
                    String v8_8 = this.a;
                    if (v8_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v8_8 = 0;
                    }
                    v8_12 = Long.parseLong(v8_8.etTime.getText().toString());
                } else {
                    v8_12 = 0;
                }
                String v10_5 = this.a;
                if (v10_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v10_5 = 0;
                }
                String v10_8 = v10_5.tvMergeLabel.getText().toString();
                String v8_13 = Long.valueOf(v8_12);
                com.yunke.helper.ui.databinding.ActivityEasyShuttleLabelBinding v9_4 = this.a;
                if (v9_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_4 = 0;
                }
                String v1_3;
                if (!android.text.TextUtils.isEmpty(v9_4.etVerify.getText())) {
                    com.yunke.helper.ui.databinding.ActivityEasyShuttleLabelBinding v9_8 = this.a;
                    if (v9_8 != null) {
                        v1_0 = v9_8;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v1_3 = v1_0.etVerify.getText().toString();
                } else {
                    v1_3 = "";
                }
                if (com.yunke.helper.task.m4.J3(this, v10_8, v3_0, v8_13, v2_29, v5_4, v6_9, v7_9, v1_3)) {
                    this.finish();
                }
            } else {
                com.yunke.common.util.a.b(this, "请设置合并后的标签");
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
        int v0_1 = com.yunke.helper.ui.databinding.ActivityEasyShuttleLabelBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…asyShuttleLabelActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
