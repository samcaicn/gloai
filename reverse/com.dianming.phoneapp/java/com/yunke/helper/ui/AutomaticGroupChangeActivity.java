package com.yunke.helper.ui;
public final class AutomaticGroupChangeActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityAutomaticGroupChangeBinding a;
    private java.util.ArrayList b;
    private int c;
    private java.util.ArrayList d;
    private int e;

    static AutomaticGroupChangeActivity()
    {
        return;
    }

    public AutomaticGroupChangeActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.AutomaticGroupChangeActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.AutomaticGroupChangeActivity.V(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.AutomaticGroupChangeActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.AutomaticGroupChangeActivity.Y(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.AutomaticGroupChangeActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.AutomaticGroupChangeActivity.a0(p0, p1);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.AutomaticGroupChangeActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.AutomaticGroupChangeActivity.Z(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAutomaticGroupChangeBinding N(com.yunke.helper.ui.AutomaticGroupChangeActivity p0)
    {
        return p0.a;
    }

    public static final synthetic String O(com.yunke.helper.ui.AutomaticGroupChangeActivity p0)
    {
        return p0.b0();
    }

    public static final synthetic void P(com.yunke.helper.ui.AutomaticGroupChangeActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void Q(com.yunke.helper.ui.AutomaticGroupChangeActivity p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.AutomaticGroupChangeActivity p0, java.util.List p1)
    {
        p0.f0(p1);
        return;
    }

    private final void S()
    {
        com.lxj.xpopup.core.BasePopupView v0_8 = com.yunke.common.utils.b0.h("key_automatic_group_change", "");
        if (!android.text.TextUtils.isEmpty(v0_8)) {
            com.lxj.xpopup.core.BasePopupView v0_2 = ((com.yunke.common.net.entity.OperationCacheEntity) com.yunke.util.GsonUtils.a.a(v0_8, com.yunke.common.net.entity.OperationCacheEntity));
            if (v0_2 != null) {
                com.yunke.helper.dialog.OperationCacheDialog v1_11 = this.a;
                com.yunke.helper.dialog.OperationCacheDialog v2_0 = 0;
                if (v1_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_11 = 0;
                }
                v1_11.etVerify.setText(v0_2.getMessage());
                com.yunke.helper.dialog.OperationCacheDialog v1_18 = this.a;
                if (v1_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_18 = 0;
                }
                v1_18.etFriend.setText(v0_2.getListPhone());
                com.yunke.helper.dialog.OperationCacheDialog v1_20 = this.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_20);
                com.yunke.helper.dialog.OperationCacheDialog v1_21 = v1_20.iterator();
                while (v1_21.hasNext()) {
                    String v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) v1_21.next());
                    v4_1.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v0_2.getLabelType(), v4_1.getContentDescription()));
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_2.getLabelType(), "1")) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v0_2.getLabelType(), "2")) {
                        com.yunke.helper.dialog.OperationCacheDialog v1_27 = this.a;
                        if (v1_27 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_27 = 0;
                        }
                        v1_27.settingLabel.setVisibility(0);
                        com.yunke.helper.dialog.OperationCacheDialog v1_29 = this.a;
                        if (v1_29 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_29 = 0;
                        }
                        v1_29.textView32.setVisibility(8);
                        com.yunke.helper.dialog.OperationCacheDialog v1_31 = this.a;
                        if (v1_31 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_31 = 0;
                        }
                        v1_31.textView31.setVisibility(0);
                        com.yunke.helper.dialog.OperationCacheDialog v1_34 = this.a;
                        if (v1_34 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_34 = 0;
                        }
                        v1_34.textView33.setVisibility(8);
                        com.yunke.helper.dialog.OperationCacheDialog v1_36 = this.a;
                        if (v1_36 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_36 = 0;
                        }
                        v1_36.textView31.setText(v0_2.getSplit());
                    }
                } else {
                    com.yunke.helper.dialog.OperationCacheDialog v1_38 = this.a;
                    if (v1_38 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_38 = 0;
                    }
                    v1_38.settingLabel.setVisibility(0);
                    com.yunke.helper.dialog.OperationCacheDialog v1_40 = this.a;
                    if (v1_40 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_40 = 0;
                    }
                    v1_40.textView32.setVisibility(0);
                    com.yunke.helper.dialog.OperationCacheDialog v1_42 = this.a;
                    if (v1_42 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_42 = 0;
                    }
                    v1_42.textView31.setVisibility(8);
                    com.yunke.helper.dialog.OperationCacheDialog v1_2 = this.a;
                    if (v1_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_2 = 0;
                    }
                    v1_2.textView32.setText(v0_2.getSplit());
                    com.yunke.helper.dialog.OperationCacheDialog v1_4 = this.a;
                    if (v1_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_4 = 0;
                    }
                    v1_4.textView33.setVisibility(8);
                }
                if (!android.text.TextUtils.isEmpty(v0_2.getAddStartIndex())) {
                    com.yunke.helper.dialog.OperationCacheDialog v1_8 = this.a;
                    if (v1_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_8 = 0;
                    }
                    v1_8.tvIndex.setText(v0_2.getAddStartIndex());
                }
                com.yunke.helper.dialog.OperationCacheDialog v1_10 = this.a;
                if (v1_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_10 = 0;
                }
                v1_10.tvScroll.setSelected(v0_2.isFirstPhoto());
                com.yunke.helper.dialog.OperationCacheDialog v1_13 = this.a;
                if (v1_13 != null) {
                    v2_0 = v1_13;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2_0.tvSearch.setSelected((v0_2.isFirstPhoto() ^ 1));
                com.yunke.helper.dialog.OperationCacheDialog v1_15 = v0_2.getmSendList();
                if ((v1_15 != null) && ((v1_15.size() > 0) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_2.getLabelType(), "1")) && (v0_2.isFirstPhoto())))) {
                    new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.AutomaticGroupChangeActivity$initCache$1(this, v1_15))).P();
                }
            }
        }
        return;
    }

    private final void T(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(146)).enqueue(new com.yunke.helper.ui.AutomaticGroupChangeActivity$initCount$1(this, p4));
        return;
    }

    private static final void V(com.yunke.helper.ui.AutomaticGroupChangeActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.getWindow();
        v0_2.addFlags(-2147483648);
        v0_2.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityAutomaticGroupChangeBinding v3 = 0;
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

    private final void W()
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
        v0_2.setTitleClickListener(new com.yunke.helper.ui.AutomaticGroupChangeActivity$initTitleBar$1$1(this));
        return;
    }

    private final void X()
    {
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(146).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.AutomaticGroupChangeActivity$initType$1(this));
        }
        return;
    }

    private static final void Y(com.yunke.helper.ui.AutomaticGroupChangeActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        android.widget.TextView v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        android.widget.TextView v2_3 = v2_1.tvIndex;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "binding.tvIndex");
        p1.c0(v2_3, "设置换群起点", "设置换群起点");
        return;
    }

    private static final void Z(com.yunke.helper.ui.AutomaticGroupChangeActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.widget.TextView v3_1 = p2.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        android.widget.TextView v3_3 = v3_1.tvAddTime;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "binding.tvAddTime");
        p2.c0(v3_3, "设置间隔时间", "设置加人间隔时间（秒）");
        return;
    }

    private static final void a0(com.yunke.helper.ui.AutomaticGroupChangeActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(p2, "自动换群", "146");
        return;
    }

    private final String b0()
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

    private final void c0(android.widget.TextView p2, String p3, String p4)
    {
        new com.yunke.helper.ui.SelectAddCountDialog(this, p3, p4).f(new com.yunke.helper.ui.AutomaticGroupChangeActivity$setCountView$1(p2)).show();
        return;
    }

    private final void d0()
    {
        String v3_4;
        String v0_0 = this.b0();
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
        v4_1.setListPhone(v0_1.etFriend.getText().toString());
        String v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v4_1.setAddStartIndex(v0_5.tvIndex.getText().toString());
        String v0_9 = this.a;
        if (v0_9 != null) {
            v1_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4_1.setFirstPhoto(v1_0.tvScroll.isSelected());
        com.yunke.common.utils.b0.s("key_automatic_group_change", com.yunke.util.GsonUtils.a.d(v4_1));
        return;
    }

    private final void e0()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_3;
        java.util.HashSet v4_1 = new java.util.HashSet();
        com.yunke.helper.ui.AutomaticGroupChangeActivity$showSelectLabel$2 v1_0 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", this.b0())) {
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
            com.yunke.helper.ui.AutomaticGroupChangeActivity$showSelectLabel$2 v1_4 = new String[0];
            com.yunke.helper.ui.SelectLabel2Dialog v0_10 = ((String[]) new kotlin.text.Regex(",").split(v0_3, 0).toArray(v1_4));
            v4_1.addAll(kotlin.collections.CollectionsKt.listOf(java.util.Arrays.copyOf(v0_10, v0_10.length)));
        }
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        com.yunke.helper.ui.SelectLabel2Dialog v0_14 = com.yunke.common.utils.b0.h("key_wechat_group_name", "");
        if (!android.text.TextUtils.isEmpty(v0_14)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_14, new com.yunke.helper.ui.AutomaticGroupChangeActivity$showSelectLabel$1().getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信群组", "更新微信群组列表", this, v4_1, v5_1).g(new com.yunke.helper.ui.AutomaticGroupChangeActivity$showSelectLabel$2(this)).show();
        return;
    }

    private final void f0(java.util.List p15)
    {
        int v1_0 = this.b0();
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        String v4_0 = 0;
        if (v1_0 != 0) {
            switch (v1_0.hashCode()) {
                case 48:
                    v1_0.equals("0");
                    break;
                case 49:
                    if (v1_0.equals("1")) {
                        String v6_9 = this.a;
                        if (v6_9 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v6_9 = 0;
                        }
                        v2_1.addAll(kotlin.text.StringsKt.split$default(v6_9.textView32.getText().toString(), new String[] {","}), 0, 0, 6, 0));
                    }
                    break;
                case 50:
                    if (v1_0.equals("2")) {
                        String v6_4 = this.a;
                        if (v6_4 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v6_4 = 0;
                        }
                        v2_1.addAll(kotlin.text.StringsKt.split$default(v6_4.textView31.getText().toString(), new String[] {","}), 0, 0, 6, 0));
                    }
                    break;
                default:
            }
        }
        String v6_13 = this.a;
        if (v6_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_13 = 0;
        }
        String v6_17 = Integer.parseInt(v6_13.tvIndex.getText().toString());
        java.util.List v7_2 = this.a;
        if (v7_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_2 = 0;
        }
        java.util.List v7_6 = kotlin.text.StringsKt.split$default(v7_2.etFriend.getText().toString(), new String[] {"#"}), 0, 0, 6, 0);
        java.util.List v8_4 = this.a;
        if (v8_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_4 = 0;
        }
        java.util.List v8_7 = v8_4.etVerify.getText().toString();
        String v9_5 = this.a;
        if (v9_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_5 = 0;
        }
        String v9_1 = v9_5.tvAddTime.getText().toString();
        com.yunke.helper.ui.databinding.ActivityAutomaticGroupChangeBinding v10_0 = this.a;
        if (v10_0 != null) {
            v4_0 = v10_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v7_1;
        com.yunke.helper.ui.AutomaticGroupChangeActivity v0_0;
        java.util.List v5_0;
        String v3_0;
        String v6_1;
        java.util.List v8_0;
        String v4_3;
        if (!v4_0.tvScroll.isSelected()) {
            v4_3 = v7_6;
            v7_1 = "1";
            v0_0 = this;
            v5_0 = v8_7;
            v8_0 = p15;
            v3_0 = v6_17;
            v6_1 = v9_1;
        } else {
            v4_3 = v7_6;
            v7_1 = "0";
            v3_0 = v6_17;
            v5_0 = v8_7;
            v6_1 = v9_1;
            v8_0 = p15;
            v0_0 = this;
        }
        if (com.yunke.helper.task.m4.C2(v0_0, v1_0, v2_1, v3_0, v4_3, v5_0, v6_1, v7_1, v8_0)) {
            if ((!com.yunke.common.utils.b0.n()) && (v0_0.e == 1)) {
                com.yunke.helper.task.data.b0.b(146, v0_0.c);
            }
            this.finish();
        }
        return;
    }

    public final void U()
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.e0(this));
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        android.widget.TextView v0_4 = this.a;
        com.yunke.helper.ui.databinding.ActivityAutomaticGroupChangeBinding v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.titleBar.a(this, "自动换群");
        this.W();
        this.U();
        this.X();
        this.T(this);
        android.widget.TextView v0_16 = this.a;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.btn.setOnClickListener(this);
        this.b = new java.util.ArrayList();
        this.d = new java.util.ArrayList();
        android.widget.TextView v0_22 = this.b;
        if (v0_22 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v4_1 = this.a;
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            v0_22.add(v4_1.clAllGroup);
        }
        android.widget.TextView v0_24 = this.b;
        if (v0_24 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v4_3 = this.a;
            if (v4_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_3 = 0;
            }
            v0_24.add(v4_3.clFriendGroup);
        }
        android.widget.TextView v0_25 = this.b;
        if (v0_25 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v4_5 = this.a;
            if (v4_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_5 = 0;
            }
            v0_25.add(v4_5.clNoFriendLabel);
        }
        android.widget.TextView v0_26 = this.a;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.clAllGroup.setSelected(1);
        android.widget.TextView v0_28 = this.a;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.clAllGroup.setOnClickListener(this);
        android.widget.TextView v0_30 = this.a;
        if (v0_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        v0_30.clFriendGroup.setOnClickListener(this);
        android.widget.TextView v0_32 = this.a;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.clNoFriendLabel.setOnClickListener(this);
        android.widget.TextView v0_34 = this.a;
        if (v0_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_34 = 0;
        }
        v0_34.settingLabel.setOnClickListener(this);
        android.widget.TextView v0_36 = this.a;
        if (v0_36 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_36 = 0;
        }
        v0_36.tvScroll.setSelected(1);
        android.widget.TextView v0_38 = this.a;
        if (v0_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_38 = 0;
        }
        v0_38.tvSearch.setSelected(0);
        android.widget.TextView v0_40 = this.d;
        if (v0_40 != null) {
            com.yunke.helper.ui.d0 v1_0 = this.a;
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_0 = 0;
            }
            v0_40.add(v1_0.tvScroll);
        }
        android.widget.TextView v0_1 = this.d;
        if (v0_1 != null) {
            com.yunke.helper.ui.d0 v1_2 = this.a;
            if (v1_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_2 = 0;
            }
            v0_1.add(v1_2.tvSearch);
        }
        android.widget.TextView v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.settingLabel.setVisibility(8);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.clIndex.setOnClickListener(new com.yunke.helper.ui.b0(this));
        android.widget.TextView v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.tvAddTime.setOnClickListener(new com.yunke.helper.ui.c0(this));
        android.widget.TextView v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.tvSearch.setOnClickListener(this);
        android.widget.TextView v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.tvScroll.setOnClickListener(this);
        android.widget.TextView v0_14 = this.a;
        if (v0_14 != null) {
            v2 = v0_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.tvVideo.setOnClickListener(new com.yunke.helper.ui.d0(this));
        this.S();
        return;
    }

    public void onClick(android.view.View p7)
    {
        int v1_0;
        int v0_0 = 0;
        if (p7 == null) {
            v1_0 = 0;
        } else {
            v1_0 = Integer.valueOf(p7.getId());
        }
        boolean v2_0 = this.a;
        if (!v2_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        boolean v2_2 = v2_0.settingLabel.getId();
        if ((v1_0 == 0) || (v1_0.intValue() != v2_2)) {
            boolean v2_11 = this.a;
            if (!v2_11) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_11 = 0;
            }
            boolean v2_14 = v2_11.clAllGroup.getId();
            if ((v1_0 == 0) || (v1_0.intValue() != v2_14)) {
                boolean v2_15 = this.a;
                if (!v2_15) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_15 = 0;
                }
                boolean v2_17 = v2_15.clFriendGroup.getId();
                if ((v1_0 == 0) || (v1_0.intValue() != v2_17)) {
                    boolean v2_18 = this.a;
                    if (!v2_18) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_18 = 0;
                    }
                    boolean v2_20 = v2_18.clNoFriendLabel.getId();
                    if ((v1_0 == 0) || (v1_0.intValue() != v2_20)) {
                        boolean v2_5 = this.a;
                        if (!v2_5) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_5 = 0;
                        }
                        boolean v2_7 = v2_5.tvScroll.getId();
                        if ((v1_0 == 0) || (v1_0.intValue() != v2_7)) {
                            boolean v2_8 = this.a;
                            if (!v2_8) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_8 = 0;
                            }
                            boolean v2_10 = v2_8.tvSearch.getId();
                            if ((v1_0 == 0) || (v1_0.intValue() != v2_10)) {
                                com.yunke.helper.r0 v7_31 = this.a;
                                if (v7_31 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_31 = 0;
                                }
                                com.yunke.helper.r0 v7_33 = v7_31.btn.getId();
                                if ((v1_0 == 0) || ((v1_0.intValue() != v7_33) || (!com.yunke.helper.f0.a()))) {
                                    return;
                                } else {
                                    if (!com.yunke.common.utils.b0.n()) {
                                        com.yunke.helper.r0 v7_36 = this.e;
                                        if ((v7_36 != 1) || (this.c == 0)) {
                                            if (v7_36 != 2) {
                                                if ((v7_36 != null) && (this.c != 0)) {
                                                    return;
                                                } else {
                                                    new com.yunke.helper.r0(this).show();
                                                    return;
                                                }
                                            } else {
                                                new com.yunke.helper.s0(this, 0, 146).show();
                                                return;
                                            }
                                            int v0_1 = this.d;
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                                            int v0_2 = v0_1.iterator();
                                            while (v0_2.hasNext()) {
                                                int v1_3 = ((android.widget.TextView) v0_2.next());
                                                v1_3.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v1_3, p7));
                                            }
                                            return;
                                        }
                                    }
                                    com.yunke.helper.r0 v7_37 = this.a;
                                    if (v7_37 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_37 = 0;
                                    }
                                    if (!android.text.TextUtils.isEmpty(v7_37.etFriend.getText().toString())) {
                                        this.d0();
                                        this.f0(0);
                                        return;
                                    } else {
                                        com.yunke.helper.util.f.a("请设置好友昵称或微信号！");
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        int v1_8 = this.b;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_8);
                        int v1_9 = v1_8.iterator();
                        while (v1_9.hasNext()) {
                            boolean v2_4 = ((androidx.constraintlayout.widget.ConstraintLayout) v1_9.next());
                            v2_4.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v2_4, p7));
                        }
                        int v1_10 = p7.getId();
                        boolean v2_22 = this.a;
                        if (!v2_22) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_22 = 0;
                        }
                        if (v1_10 != v2_22.clAllGroup.getId()) {
                            int v1_11 = p7.getId();
                            boolean v2_25 = this.a;
                            if (!v2_25) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_25 = 0;
                            }
                            if (v1_11 != v2_25.clFriendGroup.getId()) {
                                com.yunke.helper.r0 v7_48 = p7.getId();
                                int v1_12 = this.a;
                                if (v1_12 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_12 = 0;
                                }
                                if (v7_48 == v1_12.clNoFriendLabel.getId()) {
                                    com.yunke.helper.r0 v7_49 = this.a;
                                    if (v7_49 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_49 = 0;
                                    }
                                    v7_49.settingLabel.setVisibility(0);
                                    com.yunke.helper.r0 v7_1 = this.a;
                                    if (v7_1 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_1 = 0;
                                    }
                                    v7_1.textView31.setVisibility(0);
                                    com.yunke.helper.r0 v7_3 = this.a;
                                    if (v7_3 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_3 = 0;
                                    }
                                    v7_3.textView32.setVisibility(8);
                                    com.yunke.helper.r0 v7_5 = this.a;
                                    if (v7_5 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v7_5 = 0;
                                    }
                                    if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v7_5.textView31.getText().toString()).toString())) {
                                        com.yunke.helper.r0 v7_12 = this.a;
                                        if (v7_12 != null) {
                                            v0_0 = v7_12;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        v0_0.textView33.setVisibility(8);
                                        return;
                                    } else {
                                        this.e0();
                                        return;
                                    }
                                }
                            } else {
                                com.yunke.helper.r0 v7_14 = this.a;
                                if (v7_14 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_14 = 0;
                                }
                                v7_14.settingLabel.setVisibility(0);
                                com.yunke.helper.r0 v7_16 = this.a;
                                if (v7_16 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_16 = 0;
                                }
                                v7_16.textView32.setVisibility(0);
                                com.yunke.helper.r0 v7_18 = this.a;
                                if (v7_18 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_18 = 0;
                                }
                                v7_18.textView31.setVisibility(8);
                                com.yunke.helper.r0 v7_20 = this.a;
                                if (v7_20 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_20 = 0;
                                }
                                if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v7_20.textView32.getText().toString()).toString())) {
                                    com.yunke.helper.r0 v7_27 = this.a;
                                    if (v7_27 != null) {
                                        v0_0 = v7_27;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v0_0.textView33.setVisibility(8);
                                    return;
                                } else {
                                    this.e0();
                                    return;
                                }
                            }
                        } else {
                            com.yunke.helper.r0 v7_29 = this.a;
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
            this.e0();
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAutomaticGroupChangeBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…aticGroupChangeActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
