package com.yunke.helper.ui;
public final class LabelExtractCommonFriendsActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityLabelExtractCommonFriendsBinding a;

    static LabelExtractCommonFriendsActivity()
    {
        return;
    }

    public LabelExtractCommonFriendsActivity()
    {
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityLabelExtractCommonFriendsBinding J(com.yunke.helper.ui.LabelExtractCommonFriendsActivity p0)
    {
        return p0.a;
    }

    private final void K(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(154)).enqueue(new com.yunke.helper.ui.LabelExtractCommonFriendsActivity$initCount$1(this, p4));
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
        v0_1.titleBar.a(this, "提取共同好友");
        com.yunke.view.TitlebarUI v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(this, 2131100676));
        return;
    }

    private final void N()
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
            java.util.List v0_12 = new com.google.gson.Gson().fromJson(v0_10, new com.yunke.helper.ui.LabelExtractCommonFriendsActivity$showSelectLabel$2().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "Gson().fromJson(lableJso…abelEntity?>?>() {}.type)");
            v5_1.addAll(((java.util.Collection) v0_12));
        }
        int v1_16 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).N(v1_16).O(0).j0(v1_16).r(new com.yunke.helper.dialog.GroupLabelDialog(this, "选择微信标签", "更新微信标签列表", v4_1, v5_1).c0(new com.yunke.helper.ui.LabelExtractCommonFriendsActivity$showSelectLabel$3(this))).P();
        return;
    }

    public final boolean M(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "labelName");
        java.util.Iterator v0_5 = com.yunke.common.utils.b0.h("key_wechat_only_labels", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            java.util.Iterator v0_1 = new com.google.gson.Gson().fromJson(v0_5, new com.yunke.helper.ui.LabelExtractCommonFriendsActivity$labelNameExtract$labelList$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type kotlin.collections.List<com.yunke.helper.task.data.LabelEntity>");
            java.util.Iterator v0_4 = ((java.util.List) v0_1).iterator();
            while (v0_4.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p4, ((com.yunke.helper.task.data.LabelEntity) v0_4.next()).getLabelName())) {
                    return 1;
                }
            }
        }
        return 0;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.L();
        this.K(this);
        android.widget.Button v0_1 = this.a;
        com.yunke.helper.ui.databinding.ActivityLabelExtractCommonFriendsBinding v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvLabel.setOnClickListener(this);
        android.widget.Button v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.btn.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p12)
    {
        boolean v12_4;
        java.util.List v0_0 = 0;
        if (!p12) {
            v12_4 = 0;
        } else {
            v12_4 = Integer.valueOf(p12.getId());
        }
        Long v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        Long v1_3 = v1_1.tvLabel.getId();
        if ((!v12_4) || (v12_4.intValue() != v1_3)) {
            Long v1_4 = this.a;
            if (v1_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_4 = 0;
            }
            Long v1_6 = v1_4.btn.getId();
            if ((v12_4) && (v12_4.intValue() == v1_6)) {
                boolean v12_6 = this.a;
                if (!v12_6) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v12_6 = 0;
                }
                if (!android.text.TextUtils.isEmpty(v12_6.tvLabel.getText())) {
                    boolean v12_11 = this.a;
                    if (!v12_11) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_11 = 0;
                    }
                    if (!android.text.TextUtils.isEmpty(v12_11.etLabel.getText())) {
                        boolean v12_15 = this.a;
                        if (!v12_15) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v12_15 = 0;
                        }
                        long v3_1;
                        if (!android.text.TextUtils.isEmpty(v12_15.etTime.getText().toString())) {
                            boolean v12_20 = this.a;
                            if (!v12_20) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v12_20 = 0;
                            }
                            v3_1 = Long.parseLong(v12_20.etTime.getText().toString());
                        } else {
                            v3_1 = 0;
                        }
                        boolean v12_24 = this.a;
                        if (!v12_24) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v12_24 = 0;
                        }
                        boolean v12_27 = v12_24.etLabel.getText().toString();
                        Long v1_7 = this.a;
                        if (v1_7 != null) {
                            v0_0 = v1_7;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        if (com.yunke.helper.task.m4.K3(this, v12_27, kotlin.text.StringsKt.split$default(v0_0.tvLabel.getText().toString(), new String[] {","}), 0, 0, 6, 0), Long.valueOf(v3_1))) {
                            this.finish();
                        }
                    } else {
                        com.yunke.helper.util.f.a("请输入标签名称");
                        return;
                    }
                } else {
                    com.yunke.helper.util.f.a("请选择标签");
                    return;
                }
            }
            return;
        } else {
            this.N();
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityLabelExtractCommonFriendsBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…ctCommonFriendsActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
