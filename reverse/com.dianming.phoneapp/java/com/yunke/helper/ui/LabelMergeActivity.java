package com.yunke.helper.ui;
public final class LabelMergeActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityLabelMergeBinding a;

    static LabelMergeActivity()
    {
        return;
    }

    public LabelMergeActivity()
    {
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityLabelMergeBinding J(com.yunke.helper.ui.LabelMergeActivity p0)
    {
        return p0.a;
    }

    private final void K(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(151)).enqueue(new com.yunke.helper.ui.LabelMergeActivity$initCount$1(this, p4));
        return;
    }

    private final void L()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.view.TitlebarUI v0_5 = v0_0.titleBar;
        v0_5.d();
        v0_5.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        v0_5.setLeftIvResId(2131232111);
        com.yunke.view.TitlebarUI v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titleBar.a(this, "标签合并");
        com.yunke.view.TitlebarUI v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(this, 2131100676));
        return;
    }

    private final void M()
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        java.util.List v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        java.util.List v0_0 = v0_1.tvLabel.getText().toString();
        if (!android.text.TextUtils.isEmpty(v0_0)) {
            java.util.List v0_3;
            java.util.List v0_2 = new kotlin.text.Regex(",").split(v0_0, 0);
            if (v0_2.isEmpty()) {
                v0_3 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                int v1_5 = v0_2.listIterator(v0_2.size());
                while (v1_5.hasPrevious()) {
                    if (((String) v1_5.previous()).length() != 0) {
                        v0_3 = kotlin.collections.CollectionsKt.take(v0_2, (v1_5.nextIndex() + 1));
                    }
                }
            }
            int v1_8 = new String[0];
            java.util.List v0_6 = ((String[]) v0_3.toArray(v1_8));
            java.util.List v0_8 = java.util.Arrays.asList(java.util.Arrays.copyOf(v0_6, v0_6.length));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "asList(*s.split(\",\".toRe…         .toTypedArray())");
            v4_1.addAll(v0_8);
        }
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        java.util.List v0_10 = com.yunke.common.utils.b0.h("key_wechat_only_labels", "");
        if (!android.text.TextUtils.isEmpty(v0_10)) {
            java.util.List v0_12 = new com.google.gson.Gson().fromJson(v0_10, new com.yunke.helper.ui.LabelMergeActivity$showSelectLabel$2().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "Gson().fromJson(lableJso…abelEntity?>?>() {}.type)");
            v5_1.addAll(((java.util.Collection) v0_12));
        }
        int v1_16 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).N(v1_16).O(0).j0(v1_16).r(new com.yunke.helper.dialog.GroupLabelDialog(this, "选择微信标签", "更新微信标签列表", v4_1, v5_1).c0(new com.yunke.helper.ui.LabelMergeActivity$showSelectLabel$3(this))).P();
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.L();
        this.K(this);
        android.widget.TextView v0_1 = this.a;
        com.yunke.helper.ui.databinding.ActivityLabelMergeBinding v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvLabel.setOnClickListener(this);
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.btn.setOnClickListener(this);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvMergeLabel.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p12)
    {
        boolean v12_7;
        java.util.List v0_0 = 0;
        if (!p12) {
            v12_7 = 0;
        } else {
            v12_7 = Integer.valueOf(p12.getId());
        }
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        String v1_15 = v1_1.tvLabel.getId();
        if ((!v12_7) || (v12_7.intValue() != v1_15)) {
            String v1_16 = this.a;
            if (v1_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_16 = 0;
            }
            String v1_18 = v1_16.tvMergeLabel.getId();
            if ((!v12_7) || (v12_7.intValue() != v1_18)) {
                String v1_21 = this.a;
                if (v1_21 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_21 = 0;
                }
                String v1_23 = v1_21.btn.getId();
                if ((v12_7) && (v12_7.intValue() == v1_23)) {
                    boolean v12_14 = this.a;
                    if (!v12_14) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_14 = 0;
                    }
                    if (!android.text.TextUtils.isEmpty(v12_14.tvLabel.getText())) {
                        boolean v12_18 = this.a;
                        if (!v12_18) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v12_18 = 0;
                        }
                        if (!android.text.TextUtils.isEmpty(v12_18.tvMergeLabel.getText())) {
                            boolean v12_22 = this.a;
                            if (!v12_22) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v12_22 = 0;
                            }
                            boolean v12_3;
                            if (!android.text.TextUtils.isEmpty(v12_22.etCount.getText())) {
                                boolean v12_26 = this.a;
                                if (!v12_26) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v12_26 = 0;
                                }
                                v12_3 = Integer.parseInt(v12_26.etCount.getText().toString());
                            } else {
                                v12_3 = 35;
                            }
                            String v1_0 = this.a;
                            if (v1_0 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_0 = 0;
                            }
                            long v3_0;
                            if (!android.text.TextUtils.isEmpty(v1_0.etTime.getText().toString())) {
                                String v1_6 = this.a;
                                if (v1_6 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_6 = 0;
                                }
                                v3_0 = Long.parseLong(v1_6.etTime.getText().toString());
                            } else {
                                v3_0 = 0;
                            }
                            String v1_11 = this.a;
                            if (v1_11 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_11 = 0;
                            }
                            String v1_14 = v1_11.tvMergeLabel.getText().toString();
                            String v5_0 = this.a;
                            if (v5_0 != null) {
                                v0_0 = v5_0;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            if (com.yunke.helper.task.m4.Y3(this, v1_14, kotlin.text.StringsKt.split$default(v0_0.tvLabel.getText().toString(), new String[] {","}), 0, 0, 6, 0), Long.valueOf(v3_0), v12_3)) {
                                this.finish();
                            }
                        } else {
                            com.yunke.helper.util.f.a("请输入标签名称");
                            return;
                        }
                    } else {
                        com.yunke.helper.util.f.a("请选择合并标签");
                        return;
                    }
                }
                return;
            } else {
                boolean v12_9 = new com.yunke.helper.dialog.BreakUpLabelDialogFragment();
                String v1_19 = this.a;
                if (v1_19 != null) {
                    v0_0 = v1_19;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v12_9.q(v0_0.tvMergeLabel.getText().toString()).r(new com.yunke.helper.ui.LabelMergeActivity$onClick$1(this)).show(this.getSupportFragmentManager(), "");
                return;
            }
        } else {
            this.M();
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityLabelMergeBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…this@LabelMergeActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
