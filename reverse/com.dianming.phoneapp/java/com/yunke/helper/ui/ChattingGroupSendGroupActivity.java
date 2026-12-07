package com.yunke.helper.ui;
public final class ChattingGroupSendGroupActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.ActivityChattingGroupSendGroupBinding a;
    private java.util.ArrayList b;

    static ChattingGroupSendGroupActivity()
    {
        return;
    }

    public ChattingGroupSendGroupActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.ChattingGroupSendGroupActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.ChattingGroupSendGroupActivity.T(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.ChattingGroupSendGroupActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.ChattingGroupSendGroupActivity.R(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityChattingGroupSendGroupBinding L(com.yunke.helper.ui.ChattingGroupSendGroupActivity p0)
    {
        return p0.a;
    }

    public static final synthetic String M(com.yunke.helper.ui.ChattingGroupSendGroupActivity p0)
    {
        return p0.U();
    }

    public static final synthetic void N(com.yunke.helper.ui.ChattingGroupSendGroupActivity p0, java.util.List p1)
    {
        p0.X(p1);
        return;
    }

    private final void O()
    {
        com.lxj.xpopup.core.BasePopupView v0_6 = com.yunke.common.utils.b0.h("key_chatting_send_group", "");
        if (!android.text.TextUtils.isEmpty(v0_6)) {
            com.lxj.xpopup.core.BasePopupView v0_2 = ((com.yunke.common.net.entity.OperationCacheEntity) com.yunke.util.GsonUtils.a.a(v0_6, com.yunke.common.net.entity.OperationCacheEntity));
            if (v0_2 != null) {
                int v2_0 = 0;
                if (!android.text.TextUtils.isEmpty(v0_2.getMessage())) {
                    android.widget.TextView v1_12 = this.a;
                    if (v1_12 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_12 = 0;
                    }
                    v1_12.etVerify.setText(v0_2.getMessage());
                }
                android.widget.TextView v1_14 = v0_2.getLabelType();
                if (!android.text.TextUtils.isEmpty(v1_14)) {
                    String v4_7 = this.b;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_7);
                    String v4_8 = v4_7.iterator();
                    while (v4_8.hasNext()) {
                        int v6_1 = ((android.widget.LinearLayout) v4_8.next());
                        v6_1.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v6_1.getContentDescription(), v1_14));
                    }
                    String v4_9 = this.a;
                    if (v4_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_9 = 0;
                    }
                    int v6_4;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v1_14)) {
                        v6_4 = 0;
                    } else {
                        v6_4 = 8;
                    }
                    v4_9.settingLabel.setVisibility(v6_4);
                    String v4_11 = this.a;
                    if (v4_11 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_11 = 0;
                    }
                    v4_11.textView33.setVisibility(8);
                    if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v1_14)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual("2", v1_14)) {
                            android.widget.TextView v1_17 = this.a;
                            if (v1_17 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_17 = 0;
                            }
                            v1_17.textView32.setVisibility(8);
                            android.widget.TextView v1_20 = this.a;
                            if (v1_20 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_20 = 0;
                            }
                            v1_20.textView31.setVisibility(0);
                            android.widget.TextView v1_22 = this.a;
                            if (v1_22 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_22 = 0;
                            }
                            v1_22.textView31.setText(v0_2.getSplit());
                        }
                    } else {
                        android.widget.TextView v1_24 = this.a;
                        if (v1_24 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_24 = 0;
                        }
                        v1_24.textView32.setVisibility(0);
                        android.widget.TextView v1_26 = this.a;
                        if (v1_26 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_26 = 0;
                        }
                        v1_26.textView31.setVisibility(8);
                        android.widget.TextView v1_1 = this.a;
                        if (v1_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_1 = 0;
                        }
                        v1_1.textView32.setText(v0_2.getSplit());
                    }
                }
                android.widget.TextView v1_3 = v0_2.getIntervalTime();
                if ((!android.text.TextUtils.isEmpty(v1_3)) && (!kotlin.jvm.internal.Intrinsics.areEqual("0", v1_3))) {
                    String v4_3 = this.a;
                    if (v4_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_3 = 0;
                    }
                    v4_3.editText.setText(v1_3);
                    android.widget.TextView v1_4 = this.a;
                    if (v1_4 != null) {
                        v2_0 = v1_4;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2_0.editText.setSelected(1);
                }
                com.lxj.xpopup.core.BasePopupView v0_3 = v0_2.getmSendList();
                if ((v0_3 != null) && (v0_3.size() > 0)) {
                    new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.ChattingGroupSendGroupActivity$initCache$1(this, v0_3))).P();
                }
            }
        }
        return;
    }

    private final void P(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(138)).enqueue(new com.yunke.helper.ui.ChattingGroupSendGroupActivity$initCount$1(this, p4));
        return;
    }

    private static final void R(com.yunke.helper.ui.ChattingGroupSendGroupActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.getWindow();
        v0_2.addFlags(-2147483648);
        v0_2.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityChattingGroupSendGroupBinding v3 = 0;
        if (Math.abs(p6) != p5.getTotalScrollRange()) {
            v0_2.setStatusBarColor(p4.getResources().getColor(2131099981, 0));
            v0_2.getDecorView().setSystemUiVisibility(256);
            int v5_5 = p4.a;
            if (v5_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_5 = 0;
            }
            v5_5.titlebar.setBackground(androidx.core.content.ContextCompat.getColor(p4, 2131099981));
            int v5_7 = p4.a;
            if (v5_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_7 = 0;
            }
            v5_7.titlebar.setRightColor(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            int v5_9 = p4.a;
            if (v5_9 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_9 = 0;
            }
            v5_9.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            com.yunke.view.TitlebarUI v4_1 = p4.a;
            if (v4_1 != null) {
                v3 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titlebar.setLeftIvResId(2131231967);
            return;
        } else {
            v0_2.setStatusBarColor(p4.getResources().getColor(2131100721, 0));
            v0_2.getDecorView().setSystemUiVisibility(8192);
            int v5_15 = p4.a;
            if (v5_15 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_15 = 0;
            }
            v5_15.titlebar.setRightColor(androidx.core.content.ContextCompat.getColor(p4, 2131100671));
            int v5_17 = p4.a;
            if (v5_17 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_17 = 0;
            }
            v5_17.titlebar.setBackground(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            int v5_19 = p4.a;
            if (v5_19 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_19 = 0;
            }
            v5_19.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(p4, 2131100671));
            com.yunke.view.TitlebarUI v4_3 = p4.a;
            if (v4_3 != null) {
                v3 = v4_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titlebar.setLeftIvResId(2131232109);
            return;
        }
    }

    private final void S()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        com.yunke.helper.ui.ChattingGroupSendGroupActivity$initTitleBar$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.d();
        com.yunke.view.TitlebarUI v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        com.yunke.view.TitlebarUI v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.titlebar.setLeftIvResId(2131232111);
        com.yunke.view.TitlebarUI v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.titlebar.setRightText("视频教程");
        com.yunke.view.TitlebarUI v0_7 = this.a;
        if (v0_7 != null) {
            v1_0 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.ChattingGroupSendGroupActivity$initTitleBar$1(this));
        return;
    }

    private static final void T(com.yunke.helper.ui.ChattingGroupSendGroupActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(p2, "转发9个群组", "138");
        return;
    }

    private final String U()
    {
        String v0_0 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        String v0_3 = v0_0.iterator();
        while (v0_3.hasNext()) {
            android.widget.LinearLayout v1_1 = ((android.widget.LinearLayout) v0_3.next());
            if (v1_1.isSelected()) {
                return v1_1.getContentDescription().toString();
            }
        }
        return 0;
    }

    private final void V()
    {
        String v0_0 = this.U();
        String v1_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        String v2_10 = this.a;
        String v3 = 0;
        if (v2_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_10 = 0;
        }
        v1_1.setMessage(v2_10.etVerify.getText().toString());
        String v2_3 = this.a;
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        String v0_2;
        v1_1.setIntervalTime(v2_3.editText.getText().toString());
        v1_1.setLabelType(v0_0);
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v0_0)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual("2", v0_0)) {
                v0_2 = "";
            } else {
                String v0_3 = this.a;
                if (v0_3 != null) {
                    v3 = v0_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_2 = v3.textView31.getText().toString();
            }
        } else {
            String v0_6 = this.a;
            if (v0_6 != null) {
                v3 = v0_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_2 = v3.textView32.getText().toString();
        }
        v1_1.setSplit(v0_2);
        com.yunke.common.utils.b0.s("key_chatting_send_group", new com.google.gson.Gson().toJson(v1_1));
        return;
    }

    private final void W()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_3;
        java.util.HashSet v4_1 = new java.util.HashSet();
        com.yunke.helper.ui.ChattingGroupSendGroupActivity$showSelectLabel$2 v1_0 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", this.U())) {
            com.yunke.helper.ui.SelectLabel2Dialog v0_0 = this.a;
            if (v0_0 != null) {
                v1_0 = v0_0;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_3 = v1_0.textView31.getText().toString();
        } else {
            com.yunke.helper.ui.SelectLabel2Dialog v0_4 = this.a;
            if (v0_4 != null) {
                v1_0 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_3 = v1_0.textView32.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            com.yunke.helper.ui.ChattingGroupSendGroupActivity$showSelectLabel$2 v1_4 = new String[0];
            com.yunke.helper.ui.SelectLabel2Dialog v0_10 = ((String[]) new kotlin.text.Regex(",").split(v0_3, 0).toArray(v1_4));
            v4_1.addAll(kotlin.collections.CollectionsKt.listOf(java.util.Arrays.copyOf(v0_10, v0_10.length)));
        }
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        com.yunke.helper.ui.SelectLabel2Dialog v0_14 = com.yunke.common.utils.b0.h("key_wechat_group_name", "");
        if (!android.text.TextUtils.isEmpty(v0_14)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_14, new com.yunke.helper.ui.ChattingGroupSendGroupActivity$showSelectLabel$1().getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信群组", "更新微信群组列表", this, v4_1, v5_1).g(new com.yunke.helper.ui.ChattingGroupSendGroupActivity$showSelectLabel$2(this)).show();
        return;
    }

    private final void X(java.util.List p13)
    {
        int v7;
        String v0_0 = this.U();
        int v3 = 0;
        if (v0_0 == null) {
            v7 = 0;
        } else {
            int v4_1;
            switch (v0_0.hashCode()) {
                case 48:
                    if (v0_0.equals("0")) {
                        v4_1 = 4;
                    }
                    break;
                case 49:
                    if (v0_0.equals("1")) {
                        v4_1 = 5;
                    }
                    break;
                case 50:
                    if (v0_0.equals("2")) {
                        v4_1 = 6;
                    }
                    break;
                default:
            }
            v7 = v4_1;
        }
        int v4_4 = this.a;
        com.yunke.helper.ui.databinding.ActivityChattingGroupSendGroupBinding v5_0 = 0;
        if (v4_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        String v0_6;
        int v4_8 = Integer.valueOf(v4_4.etVerify.getText().toString());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "valueOf(binding.etVerify.text.toString())");
        int v4_9 = v4_8.intValue();
        if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v0_0)) {
            String v0_3;
            if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v0_0)) {
                String v0_2 = this.a;
                if (v0_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_2 = 0;
                }
                v0_3 = v0_2.textView31;
            } else {
                String v0_4 = this.a;
                if (v0_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_4 = 0;
                }
                v0_3 = v0_4.textView32;
            }
            v0_6 = v0_3.getText().toString();
        } else {
            v0_6 = "";
        }
        boolean v8_1 = v0_6;
        String v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v0_7.editText.getText())) {
            String v0_11 = this.a;
            if (v0_11 != null) {
                v5_0 = v0_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3 = Integer.parseInt(v5_0.editText.getText().toString());
        }
        if (com.yunke.helper.task.m4.P2(this, v4_9, v7, v8_1, v3, 0, p13)) {
            this.finish();
        }
        return;
    }

    public final void Q()
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.b1(this));
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        android.widget.TextView v0_3 = this.a;
        com.yunke.helper.ui.databinding.ActivityChattingGroupSendGroupBinding v2 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.titlebar.a(this, "转发9个群组");
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.btn.setOnClickListener(this);
        this.S();
        this.Q();
        this.P(this);
        android.widget.TextView v0_8 = new java.util.ArrayList();
        this.b = v0_8;
        int v4_1 = this.a;
        if (v4_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        v0_8.add(v4_1.tvFriendAll);
        android.widget.TextView v0_9 = this.b;
        if (v0_9 != null) {
            int v4_3 = this.a;
            if (v4_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_3 = 0;
            }
            v0_9.add(v4_3.tvFriendLabel);
        }
        android.widget.TextView v0_11 = this.b;
        if (v0_11 != null) {
            int v4_5 = this.a;
            if (v4_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_5 = 0;
            }
            v0_11.add(v4_5.tvNoFriendLabel);
        }
        android.widget.TextView v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.settingLabel.setVisibility(8);
        android.widget.TextView v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.tvFriendAll.setOnClickListener(this);
        android.widget.TextView v0_16 = this.a;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.tvHint.setOnClickListener(this);
        android.widget.TextView v0_18 = this.a;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        v0_18.tvFriendLabel.setOnClickListener(this);
        android.widget.TextView v0_20 = this.a;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.tvNoFriendLabel.setOnClickListener(this);
        android.widget.TextView v0_22 = this.a;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.settingLabel.setOnClickListener(this);
        android.widget.TextView v0_24 = this.a;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.llAddTime.setOnClickListener(this);
        android.widget.TextView v0_26 = this.a;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.tvFriendAll.setSelected(1);
        this.O();
        android.widget.TextView v0_1 = this.a;
        if (v0_1 != null) {
            v2 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.tvVideo.setOnClickListener(new com.yunke.helper.ui.c1(this));
        return;
    }

    public void onClick(android.view.View p7)
    {
        String v1_0;
        com.yunke.helper.ui.ChattingGroupSendGroupActivity$onClick$1 v0_0 = 0;
        if (p7 == null) {
            v1_0 = 0;
        } else {
            v1_0 = Integer.valueOf(p7.getId());
        }
        int v2_0 = this.a;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        int v2_2 = v2_0.tvHint.getId();
        if ((v1_0 == null) || (v1_0.intValue() != v2_2)) {
            int v2_7 = this.a;
            if (v2_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_7 = 0;
            }
            int v2_9 = v2_7.tvFriendAll.getId();
            if ((v1_0 == null) || (v1_0.intValue() != v2_9)) {
                int v2_10 = this.a;
                if (v2_10 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_10 = 0;
                }
                int v2_12 = v2_10.tvFriendLabel.getId();
                if ((v1_0 == null) || (v1_0.intValue() != v2_12)) {
                    int v2_13 = this.a;
                    if (v2_13 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_13 = 0;
                    }
                    int v2_15 = v2_13.tvNoFriendLabel.getId();
                    if ((v1_0 == null) || (v1_0.intValue() != v2_15)) {
                        String v7_31 = this.a;
                        if (v7_31 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v7_31 = 0;
                        }
                        String v7_34 = v7_31.settingLabel.getId();
                        if ((v1_0 == null) || (v1_0.intValue() != v7_34)) {
                            String v7_35 = this.a;
                            if (v7_35 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v7_35 = 0;
                            }
                            String v7_37 = v7_35.btn.getId();
                            if ((v1_0 == null) || (v1_0.intValue() != v7_37)) {
                                String v7_51 = this.a;
                                if (v7_51 != null) {
                                    v0_0 = v7_51;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                String v7_53 = v0_0.llAddTime.getId();
                                if ((v1_0 != null) && (v1_0.intValue() == v7_53)) {
                                    new com.yunke.helper.ui.SelectAddCountDialog(this, "群发间隔时间", "群发间隔时间设置").f(new com.yunke.helper.ui.ChattingGroupSendGroupActivity$onClick$1(this)).show();
                                }
                            } else {
                                if (com.yunke.helper.f0.a()) {
                                    String v7_39 = this.a;
                                    if (v7_39 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_39 = 0;
                                    }
                                    if (!android.text.TextUtils.isEmpty(v7_39.etVerify.getText().toString())) {
                                        String v7_44 = this.a;
                                        if (v7_44 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v7_44 = 0;
                                        }
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v7_44.etVerify.getText().toString())) {
                                            this.V();
                                            this.X(0);
                                            return;
                                        } else {
                                            com.yunke.helper.util.f.a("最少选择一条内容");
                                            return;
                                        }
                                    } else {
                                        com.yunke.helper.util.f.a("请输入要发送的条数");
                                        return;
                                    }
                                }
                            }
                        } else {
                            this.W();
                            return;
                        }
                    } else {
                        String v1_4 = this.b;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
                        String v1_5 = v1_4.iterator();
                        while (v1_5.hasNext()) {
                            int v2_4 = ((android.widget.LinearLayout) v1_5.next());
                            v2_4.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v2_4, p7));
                        }
                        String v1_6 = p7.getId();
                        int v2_17 = this.a;
                        if (v2_17 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_17 = 0;
                        }
                        if (v1_6 != v2_17.tvFriendAll.getId()) {
                            String v1_7 = p7.getId();
                            int v2_20 = this.a;
                            if (v2_20 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_20 = 0;
                            }
                            if (v1_7 != v2_20.tvFriendLabel.getId()) {
                                String v7_57 = p7.getId();
                                String v1_8 = this.a;
                                if (v1_8 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_8 = 0;
                                }
                                if (v7_57 == v1_8.tvNoFriendLabel.getId()) {
                                    String v7_58 = this.a;
                                    if (v7_58 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_58 = 0;
                                    }
                                    v7_58.settingLabel.setVisibility(0);
                                    String v7_1 = this.a;
                                    if (v7_1 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_1 = 0;
                                    }
                                    v7_1.textView31.setVisibility(0);
                                    String v7_3 = this.a;
                                    if (v7_3 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_3 = 0;
                                    }
                                    v7_3.textView32.setVisibility(8);
                                    String v7_5 = this.a;
                                    if (v7_5 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_5 = 0;
                                    }
                                    if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v7_5.textView31.getText().toString()).toString())) {
                                        String v7_12 = this.a;
                                        if (v7_12 != null) {
                                            v0_0 = v7_12;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        v0_0.textView33.setVisibility(8);
                                        return;
                                    } else {
                                        this.W();
                                        return;
                                    }
                                }
                            } else {
                                String v7_14 = this.a;
                                if (v7_14 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_14 = 0;
                                }
                                v7_14.settingLabel.setVisibility(0);
                                String v7_16 = this.a;
                                if (v7_16 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_16 = 0;
                                }
                                v7_16.textView32.setVisibility(0);
                                String v7_18 = this.a;
                                if (v7_18 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_18 = 0;
                                }
                                v7_18.textView31.setVisibility(8);
                                String v7_20 = this.a;
                                if (v7_20 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_20 = 0;
                                }
                                if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v7_20.textView32.getText().toString()).toString())) {
                                    String v7_27 = this.a;
                                    if (v7_27 != null) {
                                        v0_0 = v7_27;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v0_0.textView33.setVisibility(8);
                                    return;
                                } else {
                                    this.W();
                                    return;
                                }
                            }
                        } else {
                            String v7_29 = this.a;
                            if (v7_29 != null) {
                                v0_0 = v7_29;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v0_0.settingLabel.setVisibility(8);
                            return;
                        }
                    }
                }
            }
            return;
        } else {
            com.yunke.helper.ui.wxcontacts.AddressBookWebActivity.N(this, "操作指引", 0, "");
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityChattingGroupSendGroupBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…gGroupSendGroupActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
