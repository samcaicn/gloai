package com.yunke.helper.ui;
public final class LabelRemoveDuplicatesActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityLabelRemoveDuplicatesBinding a;

    static LabelRemoveDuplicatesActivity()
    {
        return;
    }

    public LabelRemoveDuplicatesActivity()
    {
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityLabelRemoveDuplicatesBinding J(com.yunke.helper.ui.LabelRemoveDuplicatesActivity p0)
    {
        return p0.a;
    }

    private final void K(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(153)).enqueue(new com.yunke.helper.ui.LabelRemoveDuplicatesActivity$initCount$1(this, p4));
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
        v0_1.titleBar.a(this, "标签排除");
        com.yunke.view.TitlebarUI v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(this, 2131100676));
        return;
    }

    private final void M(android.widget.TextView p8)
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        java.util.List v0_7 = p8.getText().toString();
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            java.util.List v0_1;
            java.util.List v0_0 = new kotlin.text.Regex(",").split(v0_7, 0);
            if (v0_0.isEmpty()) {
                v0_1 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                int v1_4 = v0_0.listIterator(v0_0.size());
                while (v1_4.hasPrevious()) {
                    if (((String) v1_4.previous()).length() != 0) {
                        v0_1 = kotlin.collections.CollectionsKt.take(v0_0, (v1_4.nextIndex() + 1));
                    }
                }
            }
            int v1_7 = new String[0];
            java.util.List v0_4 = ((String[]) v0_1.toArray(v1_7));
            java.util.List v0_6 = java.util.Arrays.asList(java.util.Arrays.copyOf(v0_4, v0_4.length));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "asList(*s.split(\",\".toRe…         .toTypedArray())");
            v4_1.addAll(v0_6);
        }
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        java.util.List v0_9 = com.yunke.common.utils.b0.h("key_wechat_only_labels", "");
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            java.util.List v0_10 = new com.google.gson.Gson().fromJson(v0_9, new com.yunke.helper.ui.LabelRemoveDuplicatesActivity$showSelectLabel$2().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "Gson().fromJson(lableJso…abelEntity?>?>() {}.type)");
            v5_1.addAll(((java.util.Collection) v0_10));
        }
        int v1_16 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).N(v1_16).O(0).j0(v1_16).r(new com.yunke.helper.dialog.GroupLabelDialog(this, "选择微信标签", "更新微信标签列表", v4_1, v5_1).c0(new com.yunke.helper.ui.LabelRemoveDuplicatesActivity$showSelectLabel$3(p8, this))).P();
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.L();
        this.K(this);
        android.widget.Button v0_1 = this.a;
        com.yunke.helper.ui.databinding.ActivityLabelRemoveDuplicatesBinding v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvLabel.setOnClickListener(this);
        android.widget.Button v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvLabelRemove.setOnClickListener(this);
        android.widget.Button v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.btn.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p12)
    {
        boolean v12_6;
        Long v0_0 = 0;
        if (!p12) {
            v12_6 = 0;
        } else {
            v12_6 = Integer.valueOf(p12.getId());
        }
        java.util.List v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        java.util.List v1_14 = v1_3.tvLabel.getId();
        if ((!v12_6) || (v12_6.intValue() != v1_14)) {
            java.util.List v1_16 = this.a;
            if (v1_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_16 = 0;
            }
            java.util.List v1_18 = v1_16.tvLabelRemove.getId();
            if ((!v12_6) || (v12_6.intValue() != v1_18)) {
                java.util.List v1_19 = this.a;
                if (v1_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_19 = 0;
                }
                java.util.List v1_21 = v1_19.btn.getId();
                if ((v12_6) && (v12_6.intValue() == v1_21)) {
                    boolean v12_12 = this.a;
                    if (!v12_12) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_12 = 0;
                    }
                    if (!android.text.TextUtils.isEmpty(v12_12.tvLabel.getText())) {
                        boolean v12_16 = this.a;
                        if (!v12_16) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v12_16 = 0;
                        }
                        if (!android.text.TextUtils.isEmpty(v12_16.tvLabelRemove.getText())) {
                            boolean v12_20 = this.a;
                            if (!v12_20) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v12_20 = 0;
                            }
                            java.util.List v1_23 = kotlin.text.StringsKt.split$default(v12_20.tvLabel.getText().toString(), new String[] {","}), 0, 0, 6, 0).iterator();
                            while (v1_23.hasNext()) {
                                long v3_3 = ((String) v1_23.next());
                                java.util.List v4_0 = this.a;
                                if (v4_0 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v4_0 = 0;
                                }
                                if (kotlin.text.StringsKt.split$default(v4_0.tvLabelRemove.getText().toString(), new String[] {","}), 0, 0, 6, 0).contains(v3_3)) {
                                    com.yunke.helper.util.f.a("剔除标签不能包含在标签中");
                                    return;
                                }
                            }
                            java.util.List v1_0 = this.a;
                            if (v1_0 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_0 = 0;
                            }
                            long v3_1;
                            if (!android.text.TextUtils.isEmpty(v1_0.etTime.getText().toString())) {
                                java.util.List v1_6 = this.a;
                                if (v1_6 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_6 = 0;
                                }
                                v3_1 = Long.parseLong(v1_6.etTime.getText().toString());
                            } else {
                                v3_1 = 0;
                            }
                            java.util.List v1_11 = this.a;
                            if (v1_11 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_11 = 0;
                            }
                            java.util.List v1_15 = kotlin.text.StringsKt.split$default(v1_11.tvLabel.getText().toString(), new String[] {","}), 0, 0, 6, 0);
                            String v5_1 = this.a;
                            if (v5_1 != null) {
                                v0_0 = v5_1;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            if (!com.yunke.helper.task.m4.L3(this, v1_15, kotlin.text.StringsKt.split$default(v0_0.tvLabelRemove.getText().toString(), new String[] {","}), 0, 0, 6, 0), Long.valueOf(v3_1))) {
                                return;
                            } else {
                                this.finish();
                                return;
                            }
                        }
                    }
                    com.yunke.helper.util.f.a("请选择剔除标签");
                }
                return;
            } else {
                boolean v12_8 = this.a;
                if (v12_8) {
                    v0_0 = v12_8;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                boolean v12_10 = v0_0.tvLabelRemove;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_10, "binding.tvLabelRemove");
                this.M(v12_10);
                return;
            }
        } else {
            boolean v12_3 = this.a;
            if (v12_3) {
                v0_0 = v12_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            boolean v12_7 = v0_0.tvLabel;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_7, "binding.tvLabel");
            this.M(v12_7);
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityLabelRemoveDuplicatesBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…emoveDuplicatesActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
