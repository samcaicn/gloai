package com.yunke.helper.ui;
public final class ChattingGroupSendFriendActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityChattingGroupSendFriendBinding a;
    private java.util.ArrayList b;
    private int c;
    private int d;
    private String e;

    static ChattingGroupSendFriendActivity()
    {
        return;
    }

    public ChattingGroupSendFriendActivity()
    {
        this.e = "";
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.ChattingGroupSendFriendActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.ChattingGroupSendFriendActivity.W(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.ChattingGroupSendFriendActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.ChattingGroupSendFriendActivity.U(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityChattingGroupSendFriendBinding L(com.yunke.helper.ui.ChattingGroupSendFriendActivity p0)
    {
        return p0.a;
    }

    public static final synthetic int M(com.yunke.helper.ui.ChattingGroupSendFriendActivity p0)
    {
        return p0.d;
    }

    public static final synthetic String N(com.yunke.helper.ui.ChattingGroupSendFriendActivity p0)
    {
        return p0.X();
    }

    public static final synthetic void O(com.yunke.helper.ui.ChattingGroupSendFriendActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void P(com.yunke.helper.ui.ChattingGroupSendFriendActivity p0, java.util.List p1)
    {
        p0.a0(p1);
        return;
    }

    private final java.util.ArrayList Q()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.HashSet v1_1 = new java.util.HashSet();
        String[] v2_5 = this.a;
        if (v2_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_5 = 0;
        }
        java.util.Iterator v3_2 = new String[0];
        String[] v2_4 = ((String[]) kotlin.text.StringsKt.split$default(v2_5.textView31.getText().toString(), new String[] {","}), 0, 0, 6, 0).toArray(v3_2));
        java.util.Iterator v3_4 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v3_4)) {
            java.util.Iterator v3_5 = new com.google.gson.Gson().fromJson(v3_4, new com.yunke.helper.ui.ChattingGroupSendFriendActivity$getPeople$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "Gson().fromJson(labelStr…abelEntity?>?>() {}.type)");
            java.util.Iterator v3_7 = ((java.util.ArrayList) v3_5).iterator();
            while (v3_7.hasNext()) {
                java.util.Set v4_9 = ((com.yunke.helper.task.data.LabelEntity) v3_7.next());
                if (kotlin.collections.ArraysKt.contains(v2_4, v4_9.getLabelName())) {
                    java.util.Set v4_10 = v4_9.getLabelFriends();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "labelEntity.labelFriends");
                    v1_1.addAll(v4_10);
                }
            }
            v0_1.addAll(v1_1);
        }
        return v0_1;
    }

    private final void R()
    {
        com.lxj.xpopup.core.BasePopupView v0_6 = com.yunke.common.utils.b0.h("key_group_to_nine_friend_cache", "");
        if (!android.text.TextUtils.isEmpty(v0_6)) {
            com.lxj.xpopup.core.BasePopupView v0_2 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_6, com.yunke.common.net.entity.OperationCacheEntity));
            com.lxj.xpopup.XPopup$Builder v2_0 = 0;
            if (!android.text.TextUtils.isEmpty(v0_2.getMessage())) {
                android.widget.TextView v1_17 = this.a;
                if (v1_17 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_17 = 0;
                }
                v1_17.etVerify.setText(v0_2.getMessage());
            }
            android.widget.TextView v1_19 = v0_2.getLabelType();
            if (!android.text.TextUtils.isEmpty(v1_19)) {
                String v4_15 = this.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_15);
                String v4_16 = v4_15.iterator();
                while (v4_16.hasNext()) {
                    int v6_2 = ((android.widget.LinearLayout) v4_16.next());
                    v6_2.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v6_2.getContentDescription(), v1_19));
                }
                String v4_17 = this.a;
                if (v4_17 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_17 = 0;
                }
                int v6_5;
                if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v1_19)) {
                    v6_5 = 0;
                } else {
                    v6_5 = 8;
                }
                v4_17.settingLabel.setVisibility(v6_5);
                String v4_19 = this.a;
                if (v4_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_19 = 0;
                }
                v4_19.textView33.setVisibility(8);
                if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v1_19)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual("2", v1_19)) {
                        android.widget.TextView v1_22 = this.a;
                        if (v1_22 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_22 = 0;
                        }
                        v1_22.textView32.setVisibility(8);
                        android.widget.TextView v1_25 = this.a;
                        if (v1_25 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_25 = 0;
                        }
                        v1_25.textView31.setVisibility(0);
                        android.widget.TextView v1_28 = this.a;
                        if (v1_28 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_28 = 0;
                        }
                        v1_28.textView31.setText(v0_2.getSplit());
                    }
                } else {
                    android.widget.TextView v1_30 = this.a;
                    if (v1_30 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_30 = 0;
                    }
                    v1_30.textView32.setVisibility(0);
                    android.widget.TextView v1_32 = this.a;
                    if (v1_32 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_32 = 0;
                    }
                    v1_32.textView31.setVisibility(8);
                    android.widget.TextView v1_1 = this.a;
                    if (v1_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_1 = 0;
                    }
                    v1_1.textView32.setText(v0_2.getSplit());
                }
            }
            android.widget.TextView v1_3 = v0_2.getAddStartIndex();
            if (!android.text.TextUtils.isEmpty(v1_3)) {
                android.widget.TextView v1_4;
                if (kotlin.jvm.internal.Intrinsics.areEqual("0", v1_3)) {
                    v1_4 = 1;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "addStartIndex");
                    v1_4 = (Integer.parseInt(v1_3) + 1);
                }
                this.d = v1_4;
                android.widget.TextView v1_6 = this.a;
                if (v1_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_6 = 0;
                }
                android.widget.TextView v1_7 = v1_6.textView26;
                String v4_8 = String.format("从第%s个微信好友开始群发", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(this.d)}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "format(format, *args)");
                v1_7.setText(v4_8);
            }
            android.widget.TextView v1_9 = v0_2.getIntervalTime();
            if ((!android.text.TextUtils.isEmpty(v1_9)) && (!kotlin.jvm.internal.Intrinsics.areEqual("0", v1_9))) {
                String v4_11 = this.a;
                if (v4_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_11 = 0;
                }
                v4_11.editText.setText(v1_9);
                android.widget.TextView v1_10 = this.a;
                if (v1_10 != null) {
                    v2_0 = v1_10;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2_0.editText.setSelected(1);
            }
            com.lxj.xpopup.core.BasePopupView v0_3 = v0_2.getmSendList();
            if ((v0_3 != null) && (v0_3.size() > 0)) {
                new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.ChattingGroupSendFriendActivity$initCache$1(this, v0_3))).P();
            }
        }
        return;
    }

    private final void S(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(136)).enqueue(new com.yunke.helper.ui.ChattingGroupSendFriendActivity$initCount$1(this, p4));
        return;
    }

    private static final void U(com.yunke.helper.ui.ChattingGroupSendFriendActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.getWindow();
        v0_2.addFlags(-2147483648);
        v0_2.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityChattingGroupSendFriendBinding v3 = 0;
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

    private final void V()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        com.yunke.helper.ui.ChattingGroupSendFriendActivity$initTitleBar$1 v1_0 = 0;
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
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.ChattingGroupSendFriendActivity$initTitleBar$1(this));
        return;
    }

    private static final void W(com.yunke.helper.ui.ChattingGroupSendFriendActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(p2, "转发9个好友", "136");
        return;
    }

    private final String X()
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

    private final void Y()
    {
        String v0_0 = this.X();
        String v1_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        String v2_13 = this.a;
        String v3 = 0;
        if (v2_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_13 = 0;
        }
        v1_1.setMessage(v2_13.etVerify.getText().toString());
        String v2_3 = this.a;
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        String v2_8;
        if (kotlin.jvm.internal.Intrinsics.areEqual("从第1个微信好友开始群发", v2_3.textView26.getText().toString())) {
            v2_8 = "0";
        } else {
            v2_8 = String.valueOf((this.d - 1));
        }
        v1_1.setAddStartIndex(v2_8);
        String v2_11 = this.a;
        if (v2_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_11 = 0;
        }
        String v0_2;
        v1_1.setIntervalTime(v2_11.editText.getText().toString());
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
        com.yunke.common.utils.b0.s("key_group_to_nine_friend_cache", new com.google.gson.Gson().toJson(v1_1));
        return;
    }

    private final void Z()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_3;
        java.util.HashSet v4_1 = new java.util.HashSet();
        com.yunke.helper.ui.ChattingGroupSendFriendActivity$showSelectLabel$2 v1_0 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", this.X())) {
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
            com.yunke.helper.ui.ChattingGroupSendFriendActivity$showSelectLabel$2 v1_4 = new String[0];
            com.yunke.helper.ui.SelectLabel2Dialog v0_10 = ((String[]) new kotlin.text.Regex(",").split(v0_3, 0).toArray(v1_4));
            v4_1.addAll(kotlin.collections.CollectionsKt.listOf(java.util.Arrays.copyOf(v0_10, v0_10.length)));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_14 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_14)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_14, new com.yunke.helper.ui.ChattingGroupSendFriendActivity$showSelectLabel$1().getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.ChattingGroupSendFriendActivity$showSelectLabel$2(this)).show();
        return;
    }

    private final void a0(java.util.List p13)
    {
        java.util.List v7_3;
        boolean v1_0 = this.X();
        int v6 = 0;
        if (!v1_0) {
            v7_3 = 0;
        } else {
            switch (v1_0.hashCode()) {
                case 48:
                    if (v1_0.equals("0")) {
                        v7_3 = 2;
                    }
                    break;
                case 49:
                    if (v1_0.equals("1")) {
                        v7_3 = 1;
                    }
                    break;
                case 50:
                    if (v1_0.equals("2")) {
                        v7_3 = 3;
                    }
                    break;
                default:
            }
        }
        int v8_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityChattingGroupSendFriendBinding v10 = 0;
        if (v8_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_0 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v8_0.etVerify.getText().toString())) {
            int v8_5 = this.a;
            if (v8_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_5 = 0;
            }
            boolean v1_9;
            int v8_9 = Integer.valueOf(v8_5.etVerify.getText().toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_9, "valueOf(binding.etVerify.text.toString())");
            int v8_10 = v8_9.intValue();
            if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v1_0)) {
                boolean v1_6;
                if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v1_0)) {
                    boolean v1_5 = this.a;
                    if (!v1_5) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_5 = 0;
                    }
                    v1_6 = v1_5.textView31;
                } else {
                    boolean v1_7 = this.a;
                    if (!v1_7) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_7 = 0;
                    }
                    v1_6 = v1_7.textView32;
                }
                v1_9 = v1_6.getText().toString();
            } else {
                v1_9 = "";
            }
            int v4_1;
            if (v7_3 != 3) {
                v4_1 = 0;
            } else {
                v4_1 = this.Q();
            }
            String v2_13 = this.a;
            if (v2_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_13 = 0;
            }
            int v5_2;
            if (kotlin.jvm.internal.Intrinsics.areEqual("从第1个微信好友开始发送", v2_13.textView26.getText().toString())) {
                v5_2 = 0;
            } else {
                v5_2 = (this.d - 1);
            }
            String v2_0 = this.a;
            if (v2_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_0 = 0;
            }
            if (!android.text.TextUtils.isEmpty(v2_0.editText.getText().toString())) {
                String v2_5 = this.a;
                if (v2_5 != null) {
                    v10 = v2_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v6 = Integer.parseInt(v10.editText.getText().toString());
            }
            if (com.yunke.helper.task.m4.N2(this, v8_10, v7_3, v1_9, v4_1, v5_2, v6, p13)) {
                this.finish();
            }
            return;
        } else {
            com.yunke.helper.util.f.a("请输入要发送的条数");
            return;
        }
    }

    public final void T()
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.z0(this));
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        int v3 = 0;
        this.c = this.getIntent().getIntExtra("type", 0);
        this.e = this.getIntent().getStringExtra("labelName");
        if (!com.yunke.common.utils.b0.b("key_chatting_group_remind", 0)) {
            com.yunke.helper.ui.wxcontacts.AddressBookWebActivity.N(this, "操作指引", 0, this.e);
        }
        android.widget.TextView v0_23 = this.a;
        com.yunke.helper.ui.databinding.ActivityChattingGroupSendFriendBinding v2_0 = 0;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.titlebar.a(this, "转发9个好友");
        android.widget.TextView v0_25 = this.a;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.btn.setOnClickListener(this);
        this.V();
        this.T();
        this.S(this);
        android.widget.TextView v0_29 = new java.util.ArrayList();
        this.b = v0_29;
        int v5_1 = this.a;
        if (v5_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        v0_29.add(v5_1.tvFriendAll);
        android.widget.TextView v0_30 = this.b;
        if (v0_30 != null) {
            int v5_3 = this.a;
            if (v5_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_3 = 0;
            }
            v0_30.add(v5_3.tvFriendLabel);
        }
        android.widget.TextView v0_31 = this.b;
        if (v0_31 != null) {
            int v5_5 = this.a;
            if (v5_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_5 = 0;
            }
            v0_31.add(v5_5.tvNoFriendLabel);
        }
        android.widget.TextView v0_32 = this.a;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.settingLabel.setVisibility(8);
        android.widget.TextView v0_34 = this.a;
        if (v0_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_34 = 0;
        }
        v0_34.tvFriendAll.setOnClickListener(this);
        android.widget.TextView v0_37 = this.a;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        v0_37.tvFriendLabel.setOnClickListener(this);
        android.widget.TextView v0_39 = this.a;
        if (v0_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_39 = 0;
        }
        v0_39.tvNoFriendLabel.setOnClickListener(this);
        android.widget.TextView v0_41 = this.a;
        if (v0_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_41 = 0;
        }
        v0_41.settingLabel.setOnClickListener(this);
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvHint.setOnClickListener(this);
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.btn.setOnClickListener(this);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.llAddCount.setOnClickListener(this);
        android.widget.TextView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.textView26.setOnClickListener(this);
        android.widget.TextView v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.llAddTime.setOnClickListener(this);
        android.widget.TextView v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.tvFriendAll.setSelected(1);
        android.widget.TextView v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        if (this.c >= 1) {
            v3 = 8;
        }
        v0_14.llLabelPar.setVisibility(v3);
        this.R();
        android.widget.TextView v0_16 = this.a;
        if (v0_16 != null) {
            v2_0 = v0_16;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_0.tvVideo.setOnClickListener(new com.yunke.helper.ui.a1(this));
        return;
    }

    public void onClick(android.view.View p12)
    {
        String v1_0;
        com.yunke.helper.ui.ChattingGroupSendFriendActivity$onClick$2 v0_0 = 0;
        if (p12 == null) {
            v1_0 = 0;
        } else {
            v1_0 = Integer.valueOf(p12.getId());
        }
        int v2_0 = this.a;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        int v2_2 = v2_0.tvFriendAll.getId();
        int v4_0 = 0;
        if ((v1_0 == null) || (v1_0.intValue() != v2_2)) {
            int v2_6 = this.a;
            if (v2_6 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_6 = 0;
            }
            int v2_10 = v2_6.tvFriendLabel.getId();
            if ((v1_0 == null) || (v1_0.intValue() != v2_10)) {
                int v2_11 = this.a;
                if (v2_11 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_11 = 0;
                }
                int v2_13 = v2_11.tvNoFriendLabel.getId();
                if ((v1_0 == null) || (v1_0.intValue() != v2_13)) {
                    com.yunke.helper.ui.SelectAddCountDialog v12_27 = this.a;
                    if (v12_27 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_27 = 0;
                    }
                    com.yunke.helper.ui.SelectAddCountDialog v12_29 = v12_27.settingLabel.getId();
                    if ((v1_0 == null) || (v1_0.intValue() != v12_29)) {
                        com.yunke.helper.ui.SelectAddCountDialog v12_30 = this.a;
                        if (v12_30 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v12_30 = 0;
                        }
                        com.yunke.helper.ui.SelectAddCountDialog v12_32 = v12_30.tvHint.getId();
                        if ((v1_0 == null) || (v1_0.intValue() != v12_32)) {
                            com.yunke.helper.ui.SelectAddCountDialog v12_34 = this.a;
                            if (v12_34 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v12_34 = 0;
                            }
                            com.yunke.helper.ui.SelectAddCountDialog v12_36 = v12_34.btn.getId();
                            if ((v1_0 == null) || (v1_0.intValue() != v12_36)) {
                                com.yunke.helper.ui.SelectAddCountDialog v12_64 = this.a;
                                if (v12_64 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v12_64 = 0;
                                }
                                com.yunke.helper.ui.SelectAddCountDialog v12_66 = v12_64.llAddCount.getId();
                                if ((v1_0 == null) || (v1_0.intValue() != v12_66)) {
                                    com.yunke.helper.ui.SelectAddCountDialog v12_67 = this.a;
                                    if (v12_67 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v12_67 = 0;
                                    }
                                    com.yunke.helper.ui.SelectAddCountDialog v12_69 = v12_67.textView26.getId();
                                    if ((v1_0 == null) || (v1_0.intValue() != v12_69)) {
                                        com.yunke.helper.ui.SelectAddCountDialog v12_73 = this.a;
                                        if (v12_73 != null) {
                                            v0_0 = v12_73;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        com.yunke.helper.ui.SelectAddCountDialog v12_75 = v0_0.llAddTime.getId();
                                        if ((v1_0 == null) || (v1_0.intValue() != v12_75)) {
                                            return;
                                        } else {
                                            new com.yunke.helper.ui.SelectAddCountDialog(this, "群发间隔时间", "群发间隔时间设置").f(new com.yunke.helper.ui.ChattingGroupSendFriendActivity$onClick$2(this)).show();
                                            return;
                                        }
                                    }
                                }
                                com.yunke.helper.ui.ChattingGroupSendFriendActivity$onClick$2 v0_7 = String.format("上次发送到第%s个好友", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(this.d)}), 1));
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "format(format, *args)");
                                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", v0_7).f(new com.yunke.helper.ui.ChattingGroupSendFriendActivity$onClick$1(this)).show();
                                return;
                            } else {
                                if (com.yunke.helper.f0.a()) {
                                    com.yunke.helper.ui.SelectAddCountDialog v12_38 = this.a;
                                    if (v12_38 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v12_38 = 0;
                                    }
                                    if (!android.text.TextUtils.isEmpty(v12_38.etVerify.getText().toString())) {
                                        if (this.c != 1) {
                                            com.yunke.helper.ui.SelectAddCountDialog v12_44 = this.a;
                                            if (v12_44 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v12_44 = 0;
                                            }
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v12_44.etVerify.getText().toString())) {
                                                this.Y();
                                                this.a0(0);
                                                return;
                                            } else {
                                                com.yunke.helper.util.f.a("最少选择一条内容");
                                                return;
                                            }
                                        } else {
                                            com.yunke.helper.ui.SelectAddCountDialog v12_50 = this.a;
                                            if (v12_50 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v12_50 = 0;
                                            }
                                            com.yunke.helper.ui.SelectAddCountDialog v12_54 = Integer.valueOf(v12_50.etVerify.getText().toString());
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_54, "valueOf(binding.etVerify.text.toString())");
                                            int v7 = v12_54.intValue();
                                            java.util.List v9 = kotlin.collections.CollectionsKt.listOf(this.e);
                                            com.yunke.helper.ui.SelectAddCountDialog v12_56 = this.a;
                                            if (v12_56 != null) {
                                                v0_0 = v12_56;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            }
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual("从第1个微信好友开始发送", v0_0.textView26.getText().toString())) {
                                                v4_0 = (this.d - 1);
                                            }
                                            if (com.yunke.helper.task.m4.r2(this, 0, v7, 1, v9, v4_0)) {
                                                this.finish();
                                                return;
                                            }
                                        }
                                    } else {
                                        com.yunke.helper.util.f.a("请输入要发送的条数");
                                        return;
                                    }
                                }
                            }
                        } else {
                            com.yunke.helper.ui.wxcontacts.AddressBookWebActivity.N(this, "操作指引", 0, this.e);
                            return;
                        }
                    } else {
                        this.Z();
                        return;
                    }
                } else {
                    String v1_8 = this.b;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_8);
                    String v1_9 = v1_8.iterator();
                    while (v1_9.hasNext()) {
                        int v2_4 = ((android.widget.LinearLayout) v1_9.next());
                        v2_4.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v2_4, p12));
                    }
                    String v1_10 = p12.getId();
                    int v2_15 = this.a;
                    if (v2_15 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_15 = 0;
                    }
                    if (v1_10 != v2_15.tvFriendAll.getId()) {
                        String v1_11 = p12.getId();
                        int v2_18 = this.a;
                        if (v2_18 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_18 = 0;
                        }
                        if (v1_11 != v2_18.tvFriendLabel.getId()) {
                            com.yunke.helper.ui.SelectAddCountDialog v12_79 = p12.getId();
                            String v1_12 = this.a;
                            if (v1_12 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_12 = 0;
                            }
                            if (v12_79 == v1_12.tvNoFriendLabel.getId()) {
                                com.yunke.helper.ui.SelectAddCountDialog v12_80 = this.a;
                                if (v12_80 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v12_80 = 0;
                                }
                                v12_80.settingLabel.setVisibility(0);
                                com.yunke.helper.ui.SelectAddCountDialog v12_82 = this.a;
                                if (v12_82 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v12_82 = 0;
                                }
                                v12_82.textView31.setVisibility(0);
                                com.yunke.helper.ui.SelectAddCountDialog v12_84 = this.a;
                                if (v12_84 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v12_84 = 0;
                                }
                                v12_84.textView32.setVisibility(8);
                                com.yunke.helper.ui.SelectAddCountDialog v12_1 = this.a;
                                if (v12_1 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v12_1 = 0;
                                }
                                if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v12_1.textView31.getText().toString()).toString())) {
                                    com.yunke.helper.ui.SelectAddCountDialog v12_8 = this.a;
                                    if (v12_8 != null) {
                                        v0_0 = v12_8;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v0_0.textView33.setVisibility(8);
                                    return;
                                } else {
                                    this.Z();
                                    return;
                                }
                            }
                        } else {
                            com.yunke.helper.ui.SelectAddCountDialog v12_10 = this.a;
                            if (v12_10 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v12_10 = 0;
                            }
                            v12_10.settingLabel.setVisibility(0);
                            com.yunke.helper.ui.SelectAddCountDialog v12_12 = this.a;
                            if (v12_12 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v12_12 = 0;
                            }
                            v12_12.textView32.setVisibility(0);
                            com.yunke.helper.ui.SelectAddCountDialog v12_14 = this.a;
                            if (v12_14 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v12_14 = 0;
                            }
                            v12_14.textView31.setVisibility(8);
                            com.yunke.helper.ui.SelectAddCountDialog v12_16 = this.a;
                            if (v12_16 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v12_16 = 0;
                            }
                            if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v12_16.textView32.getText().toString()).toString())) {
                                com.yunke.helper.ui.SelectAddCountDialog v12_23 = this.a;
                                if (v12_23 != null) {
                                    v0_0 = v12_23;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                v0_0.textView33.setVisibility(8);
                                return;
                            } else {
                                this.Z();
                                return;
                            }
                        }
                    } else {
                        com.yunke.helper.ui.SelectAddCountDialog v12_25 = this.a;
                        if (v12_25 != null) {
                            v0_0 = v12_25;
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
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityChattingGroupSendFriendBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…GroupSendFriendActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
