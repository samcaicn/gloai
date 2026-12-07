package com.yunke.helper.ui;
public final class ChattingCardSendFriendActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityChattingCardSendFriendBinding a;
    private java.util.ArrayList b;
    private int c;
    private int d;

    static ChattingCardSendFriendActivity()
    {
        return;
    }

    public ChattingCardSendFriendActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.ChattingCardSendFriendActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.ChattingCardSendFriendActivity.a0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.ChattingCardSendFriendActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.ChattingCardSendFriendActivity.W(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.ChattingCardSendFriendActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.ChattingCardSendFriendActivity.Z(p0, p1);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.ChattingCardSendFriendActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.ChattingCardSendFriendActivity.b0(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityChattingCardSendFriendBinding N(com.yunke.helper.ui.ChattingCardSendFriendActivity p0)
    {
        return p0.a;
    }

    public static final synthetic String O(com.yunke.helper.ui.ChattingCardSendFriendActivity p0)
    {
        return p0.c0();
    }

    public static final synthetic void P(com.yunke.helper.ui.ChattingCardSendFriendActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void Q(com.yunke.helper.ui.ChattingCardSendFriendActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.ChattingCardSendFriendActivity p0, java.util.List p1)
    {
        p0.g0(p1);
        return;
    }

    private final java.util.ArrayList S()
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
            java.util.Iterator v3_5 = new com.google.gson.Gson().fromJson(v3_4, new com.yunke.helper.ui.ChattingCardSendFriendActivity$getPeople$1().getType());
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

    private final void T()
    {
        com.lxj.xpopup.core.BasePopupView v0_6 = com.yunke.common.utils.b0.h("key_card_send_friend", "");
        if (!android.text.TextUtils.isEmpty(v0_6)) {
            com.lxj.xpopup.core.BasePopupView v0_2 = ((com.yunke.common.net.entity.OperationCacheEntity) com.yunke.util.GsonUtils.a.a(v0_6, com.yunke.common.net.entity.OperationCacheEntity));
            if (v0_2 != null) {
                android.widget.TextView v1_10 = this.a;
                com.yunke.helper.dialog.OperationCacheDialog v2_0 = 0;
                if (v1_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_10 = 0;
                }
                v1_10.etVerify.setText(v0_2.getMessage());
                android.widget.TextView v1_17 = this.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_17);
                android.widget.TextView v1_18 = v1_17.iterator();
                while (v1_18.hasNext()) {
                    String v4_2 = ((androidx.constraintlayout.widget.ConstraintLayout) v1_18.next());
                    v4_2.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v0_2.getLabelType(), v4_2.getContentDescription()));
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_2.getLabelType(), "1")) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v0_2.getLabelType(), "2")) {
                        android.widget.TextView v1_23 = this.a;
                        if (v1_23 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_23 = 0;
                        }
                        v1_23.settingLabel.setVisibility(0);
                        android.widget.TextView v1_26 = this.a;
                        if (v1_26 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_26 = 0;
                        }
                        v1_26.textView32.setVisibility(8);
                        android.widget.TextView v1_28 = this.a;
                        if (v1_28 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_28 = 0;
                        }
                        v1_28.textView31.setVisibility(0);
                        android.widget.TextView v1_30 = this.a;
                        if (v1_30 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_30 = 0;
                        }
                        v1_30.textView33.setVisibility(8);
                        android.widget.TextView v1_32 = this.a;
                        if (v1_32 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_32 = 0;
                        }
                        v1_32.textView31.setText(v0_2.getSplit());
                    }
                } else {
                    android.widget.TextView v1_35 = this.a;
                    if (v1_35 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_35 = 0;
                    }
                    v1_35.settingLabel.setVisibility(0);
                    android.widget.TextView v1_37 = this.a;
                    if (v1_37 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_37 = 0;
                    }
                    v1_37.textView32.setVisibility(0);
                    android.widget.TextView v1_39 = this.a;
                    if (v1_39 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_39 = 0;
                    }
                    v1_39.textView31.setVisibility(8);
                    android.widget.TextView v1_41 = this.a;
                    if (v1_41 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_41 = 0;
                    }
                    v1_41.textView32.setText(v0_2.getSplit());
                    android.widget.TextView v1_1 = this.a;
                    if (v1_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_1 = 0;
                    }
                    v1_1.textView33.setVisibility(8);
                }
                if (!android.text.TextUtils.isEmpty(v0_2.getAddStartIndex())) {
                    android.widget.TextView v1_5 = this.a;
                    if (v1_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_5 = 0;
                    }
                    v1_5.tvIndex.setText(v0_2.getAddStartIndex());
                }
                if (!android.text.TextUtils.isEmpty(v0_2.getIntervalTime())) {
                    android.widget.TextView v1_9 = this.a;
                    if (v1_9 != null) {
                        v2_0 = v1_9;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2_0.tvAddTime.setText(v0_2.getIntervalTime());
                }
                com.lxj.xpopup.core.BasePopupView v0_3 = v0_2.getmSendList();
                if ((v0_3 != null) && (v0_3.size() > 0)) {
                    new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.ChattingCardSendFriendActivity$initCache$1(this, v0_3))).P();
                }
            }
        }
        return;
    }

    private final void U(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(148)).enqueue(new com.yunke.helper.ui.ChattingCardSendFriendActivity$initCount$1(this, p4));
        return;
    }

    private static final void W(com.yunke.helper.ui.ChattingCardSendFriendActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.getWindow();
        v0_2.addFlags(-2147483648);
        v0_2.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityChattingCardSendFriendBinding v3 = 0;
        if (Math.abs(p6) != p5.getTotalScrollRange()) {
            v0_2.setStatusBarColor(p4.getResources().getColor(2131099981, 0));
            v0_2.getDecorView().setSystemUiVisibility(256);
            int v5_5 = p4.a;
            if (v5_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_5 = 0;
            }
            v5_5.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(p4, 2131099981));
            int v5_7 = p4.a;
            if (v5_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_7 = 0;
            }
            v5_7.titleBar.setRightColor(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            int v5_9 = p4.a;
            if (v5_9 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_9 = 0;
            }
            v5_9.titleBar.setTitleColor(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            com.yunke.view.TitlebarUI v4_1 = p4.a;
            if (v4_1 != null) {
                v3 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titleBar.setLeftIvResId(2131231967);
            return;
        } else {
            v0_2.setStatusBarColor(p4.getResources().getColor(2131100721, 0));
            v0_2.getDecorView().setSystemUiVisibility(8192);
            int v5_15 = p4.a;
            if (v5_15 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_15 = 0;
            }
            v5_15.titleBar.setRightColor(androidx.core.content.ContextCompat.getColor(p4, 2131100671));
            int v5_17 = p4.a;
            if (v5_17 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_17 = 0;
            }
            v5_17.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            int v5_19 = p4.a;
            if (v5_19 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_19 = 0;
            }
            v5_19.titleBar.setTitleColor(androidx.core.content.ContextCompat.getColor(p4, 2131100671));
            com.yunke.view.TitlebarUI v4_3 = p4.a;
            if (v4_3 != null) {
                v3 = v4_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titleBar.setLeftIvResId(2131232109);
            return;
        }
    }

    private final void X()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.view.TitlebarUI v0_2 = v0_0.titleBar;
        v0_2.d();
        v0_2.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        v0_2.setLeftIvResId(2131232111);
        v0_2.setRightText("视频教程");
        v0_2.setTitleClickListener(new com.yunke.helper.ui.ChattingCardSendFriendActivity$initTitleBar$1$1(this));
        return;
    }

    private final void Y()
    {
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(148).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.ChattingCardSendFriendActivity$initType$1(this));
        }
        return;
    }

    private static final void Z(com.yunke.helper.ui.ChattingCardSendFriendActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.widget.TextView v3_1 = p2.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        android.widget.TextView v3_3 = v3_1.tvIndex;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "binding.tvIndex");
        p2.d0(v3_3, "设置发送起点", "设置群发起点");
        return;
    }

    private static final void a0(com.yunke.helper.ui.ChattingCardSendFriendActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.widget.TextView v3_1 = p2.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        android.widget.TextView v3_3 = v3_1.tvAddTime;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "binding.tvAddTime");
        p2.d0(v3_3, "设置间隔时间", "设置群发间隔时间（秒）");
        return;
    }

    private static final void b0(com.yunke.helper.ui.ChattingCardSendFriendActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(p2, "转发视频号", "148");
        return;
    }

    private final String c0()
    {
        String v0_0 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        String v0_3 = v0_0.iterator();
        while (v0_3.hasNext()) {
            androidx.constraintlayout.widget.ConstraintLayout v1_1 = ((androidx.constraintlayout.widget.ConstraintLayout) v0_3.next());
            if (v1_1.isSelected()) {
                return v1_1.getContentDescription().toString();
            }
        }
        return 0;
    }

    private final void d0(android.widget.TextView p2, String p3, String p4)
    {
        new com.yunke.helper.ui.SelectAddCountDialog(this, p3, p4).f(new com.yunke.helper.ui.ChattingCardSendFriendActivity$setCountView$1(p2)).show();
        return;
    }

    private final void e0()
    {
        String v3_4;
        String v0_0 = this.c0();
        String v1_0 = 0;
        if (v0_0 == null) {
            v3_4 = "";
        } else {
            switch (v0_0.hashCode()) {
                case 48:
                    v0_0.equals("0");
                    break;
                case 49:
                    if (v0_0.equals("1")) {
                        String v3_7 = this.a;
                        if (v3_7 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_7 = 0;
                        }
                        v3_4 = v3_7.textView32.getText().toString();
                    }
                    break;
                case 50:
                    if (v0_0.equals("2")) {
                        String v3_1 = this.a;
                        if (v3_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_1 = 0;
                        }
                        v3_4 = v3_1.textView31.getText().toString();
                    }
                    break;
                default:
            }
        }
        com.yunke.common.net.entity.OperationCacheEntity v4_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        String v5_0 = this.a;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        v4_1.setMessage(v5_0.etVerify.getText().toString());
        v4_1.setLabelType(v0_0);
        v4_1.setSplit(v3_4);
        String v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v4_1.setIntervalTime(v0_1.tvAddTime.getText().toString());
        String v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4_1.setAddStartIndex(v1_0.tvIndex.getText().toString());
        com.yunke.common.utils.b0.s("key_card_send_friend", com.yunke.util.GsonUtils.a.d(v4_1));
        return;
    }

    private final void f0()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_3;
        java.util.HashSet v4_1 = new java.util.HashSet();
        com.yunke.helper.ui.ChattingCardSendFriendActivity$showSelectLabel$2 v1_0 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", this.c0())) {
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
            com.yunke.helper.ui.ChattingCardSendFriendActivity$showSelectLabel$2 v1_4 = new String[0];
            com.yunke.helper.ui.SelectLabel2Dialog v0_10 = ((String[]) new kotlin.text.Regex(",").split(v0_3, 0).toArray(v1_4));
            v4_1.addAll(kotlin.collections.CollectionsKt.listOf(java.util.Arrays.copyOf(v0_10, v0_10.length)));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_14 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_14)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_14, new com.yunke.helper.ui.ChattingCardSendFriendActivity$showSelectLabel$1().getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.ChattingCardSendFriendActivity$showSelectLabel$2(this)).show();
        return;
    }

    private final void g0(java.util.List p15)
    {
        String v5_4;
        int v8;
        int v0_0 = this.c0();
        if (v0_0 == 0) {
            v5_4 = 0;
            v8 = v5_4;
        } else {
            switch (v0_0.hashCode()) {
                case 48:
                    if (v0_0.equals("0")) {
                        v5_4 = 2;
                    }
                    break;
                case 49:
                    if (v0_0.equals("1")) {
                        v8 = 1;
                    }
                    break;
                case 50:
                    if (v0_0.equals("2")) {
                        v8 = 3;
                    }
                    break;
                default:
            }
        }
        int v0_6;
        com.yunke.helper.ui.ChattingCardSendFriendActivity v6_0 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v0_0)) {
            int v0_3;
            if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v0_0)) {
                int v0_2 = this.a;
                if (v0_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_2 = 0;
                }
                v0_3 = v0_2.textView31;
            } else {
                int v0_4 = this.a;
                if (v0_4 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_4 = 0;
                }
                v0_3 = v0_4.textView32;
            }
            v0_6 = v0_3.getText().toString();
        } else {
            v0_6 = "";
        }
        boolean v9 = v0_6;
        int v0_7 = this.a;
        if (v0_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        int v10;
        String v7 = v0_7.etVerify.getText().toString();
        if (v8 != 3) {
            v10 = 0;
        } else {
            v10 = this.S();
        }
        int v0_11 = this.a;
        if (v0_11 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        int v11 = (Integer.parseInt(v0_11.tvIndex.getText().toString()) - 1);
        int v0_16 = this.a;
        if (v0_16 != 0) {
            v6_0 = v0_16;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (com.yunke.helper.task.m4.M2(this, v7, v8, v9, v10, v11, Integer.parseInt(v6_0.tvAddTime.getText().toString()), p15)) {
            if ((!com.yunke.common.utils.b0.n()) && (this.d == 1)) {
                com.yunke.helper.task.data.b0.b(148, this.c);
            }
            this.finish();
        }
        return;
    }

    public final void V()
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.y0(this));
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        android.widget.TextView v0_4 = this.a;
        com.yunke.helper.ui.databinding.ActivityChattingCardSendFriendBinding v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.titleBar.a(this, "转发视频号");
        this.X();
        this.V();
        this.Y();
        this.U(this);
        android.widget.TextView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.btn.setOnClickListener(this);
        android.widget.TextView v0_9 = new java.util.ArrayList();
        this.b = v0_9;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = this.a;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        v0_9.add(v4_1.clAllGroup);
        android.widget.TextView v0_10 = this.b;
        if (v0_10 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v4_3 = this.a;
            if (v4_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_3 = 0;
            }
            v0_10.add(v4_3.clFriendGroup);
        }
        android.widget.TextView v0_12 = this.b;
        if (v0_12 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v4_5 = this.a;
            if (v4_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_5 = 0;
            }
            v0_12.add(v4_5.clNoFriendLabel);
        }
        android.widget.TextView v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.clAllGroup.setSelected(1);
        android.widget.TextView v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.clAllGroup.setOnClickListener(this);
        android.widget.TextView v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.clFriendGroup.setOnClickListener(this);
        android.widget.TextView v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.clNoFriendLabel.setOnClickListener(this);
        android.widget.TextView v0_21 = this.a;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.settingLabel.setOnClickListener(this);
        android.widget.TextView v0_23 = this.a;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.settingLabel.setVisibility(8);
        android.widget.TextView v0_25 = this.a;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.clIndex.setOnClickListener(new com.yunke.helper.ui.v0(this));
        android.widget.TextView v0_27 = this.a;
        if (v0_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_27 = 0;
        }
        v0_27.tvAddTime.setOnClickListener(new com.yunke.helper.ui.w0(this));
        android.widget.TextView v0_2 = this.a;
        if (v0_2 != null) {
            v2 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.tvVideo.setOnClickListener(new com.yunke.helper.ui.x0(this));
        this.T();
        return;
    }

    public void onClick(android.view.View p7)
    {
        int v1_0;
        com.yunke.helper.ui.databinding.ActivityChattingCardSendFriendBinding v0 = 0;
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
        int v2_2 = v2_0.settingLabel.getId();
        if ((v1_0 == 0) || (v1_0.intValue() != v2_2)) {
            int v2_5 = this.a;
            if (v2_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_5 = 0;
            }
            int v2_7 = v2_5.clAllGroup.getId();
            if ((v1_0 == 0) || (v1_0.intValue() != v2_7)) {
                int v2_8 = this.a;
                if (v2_8 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_8 = 0;
                }
                int v2_10 = v2_8.clFriendGroup.getId();
                if ((v1_0 == 0) || (v1_0.intValue() != v2_10)) {
                    int v2_11 = this.a;
                    if (v2_11 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_11 = 0;
                    }
                    int v2_13 = v2_11.clNoFriendLabel.getId();
                    if ((v1_0 == 0) || (v1_0.intValue() != v2_13)) {
                        android.widget.TextView v7_31 = this.a;
                        if (v7_31 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v7_31 = 0;
                        }
                        android.widget.TextView v7_33 = v7_31.btn.getId();
                        if ((v1_0 != 0) && (v1_0.intValue() == v7_33)) {
                            this.e0();
                            this.g0(0);
                        }
                    } else {
                        int v1_3 = this.b;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                        int v1_4 = v1_3.iterator();
                        while (v1_4.hasNext()) {
                            int v2_4 = ((androidx.constraintlayout.widget.ConstraintLayout) v1_4.next());
                            v2_4.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v2_4, p7));
                        }
                        int v1_5 = p7.getId();
                        int v2_15 = this.a;
                        if (v2_15 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_15 = 0;
                        }
                        if (v1_5 != v2_15.clAllGroup.getId()) {
                            int v1_6 = p7.getId();
                            int v2_18 = this.a;
                            if (v2_18 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_18 = 0;
                            }
                            if (v1_6 != v2_18.clFriendGroup.getId()) {
                                android.widget.TextView v7_34 = p7.getId();
                                int v1_7 = this.a;
                                if (v1_7 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_7 = 0;
                                }
                                if (v7_34 == v1_7.clNoFriendLabel.getId()) {
                                    android.widget.TextView v7_35 = this.a;
                                    if (v7_35 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_35 = 0;
                                    }
                                    v7_35.settingLabel.setVisibility(0);
                                    android.widget.TextView v7_1 = this.a;
                                    if (v7_1 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_1 = 0;
                                    }
                                    v7_1.textView31.setVisibility(0);
                                    android.widget.TextView v7_3 = this.a;
                                    if (v7_3 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_3 = 0;
                                    }
                                    v7_3.textView32.setVisibility(8);
                                    android.widget.TextView v7_5 = this.a;
                                    if (v7_5 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_5 = 0;
                                    }
                                    if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v7_5.textView31.getText().toString()).toString())) {
                                        android.widget.TextView v7_12 = this.a;
                                        if (v7_12 != null) {
                                            v0 = v7_12;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        v0.textView33.setVisibility(8);
                                        return;
                                    } else {
                                        this.f0();
                                        return;
                                    }
                                }
                            } else {
                                android.widget.TextView v7_14 = this.a;
                                if (v7_14 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_14 = 0;
                                }
                                v7_14.settingLabel.setVisibility(0);
                                android.widget.TextView v7_16 = this.a;
                                if (v7_16 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_16 = 0;
                                }
                                v7_16.textView32.setVisibility(0);
                                android.widget.TextView v7_18 = this.a;
                                if (v7_18 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_18 = 0;
                                }
                                v7_18.textView31.setVisibility(8);
                                android.widget.TextView v7_20 = this.a;
                                if (v7_20 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_20 = 0;
                                }
                                if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v7_20.textView32.getText().toString()).toString())) {
                                    android.widget.TextView v7_27 = this.a;
                                    if (v7_27 != null) {
                                        v0 = v7_27;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v0.textView33.setVisibility(8);
                                    return;
                                } else {
                                    this.f0();
                                    return;
                                }
                            }
                        } else {
                            android.widget.TextView v7_29 = this.a;
                            if (v7_29 != null) {
                                v0 = v7_29;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v0.settingLabel.setVisibility(8);
                            return;
                        }
                    }
                }
            }
            return;
        } else {
            this.f0();
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityChattingCardSendFriendBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…gCardSendFriendActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
