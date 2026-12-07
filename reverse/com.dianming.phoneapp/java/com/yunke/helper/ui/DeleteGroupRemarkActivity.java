package com.yunke.helper.ui;
public final class DeleteGroupRemarkActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.ActivityDeleteGroupRemarkBinding a;
    private java.util.ArrayList b;
    private int c;
    private int d;
    private int e;
    private int f;

    static DeleteGroupRemarkActivity()
    {
        return;
    }

    public DeleteGroupRemarkActivity()
    {
        this.f = 10;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.DeleteGroupRemarkActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.DeleteGroupRemarkActivity.V(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.DeleteGroupRemarkActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.DeleteGroupRemarkActivity.Y(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.DeleteGroupRemarkActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.DeleteGroupRemarkActivity.a0(p0, p1);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.DeleteGroupRemarkActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.DeleteGroupRemarkActivity.Z(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityDeleteGroupRemarkBinding N(com.yunke.helper.ui.DeleteGroupRemarkActivity p0)
    {
        return p0.a;
    }

    public static final synthetic String O(com.yunke.helper.ui.DeleteGroupRemarkActivity p0)
    {
        return p0.b0();
    }

    public static final synthetic void P(com.yunke.helper.ui.DeleteGroupRemarkActivity p0, int p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void Q(com.yunke.helper.ui.DeleteGroupRemarkActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.DeleteGroupRemarkActivity p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.DeleteGroupRemarkActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    private final void T(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(145)).enqueue(new com.yunke.helper.ui.DeleteGroupRemarkActivity$initCount$1(this, p4));
        return;
    }

    private static final void V(com.yunke.helper.ui.DeleteGroupRemarkActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.getWindow();
        v0_2.addFlags(-2147483648);
        v0_2.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityDeleteGroupRemarkBinding v3 = 0;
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
        v0_2.setTitleClickListener(new com.yunke.helper.ui.DeleteGroupRemarkActivity$initTitleBar$1$1(this));
        return;
    }

    private final void X()
    {
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(145).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.DeleteGroupRemarkActivity$initType$1(this));
        }
        return;
    }

    private static final void Y(com.yunke.helper.ui.DeleteGroupRemarkActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.widget.TextView v3_1 = p2.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        android.widget.TextView v3_3 = v3_1.tvIndex;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "binding.tvIndex");
        p2.c0(v3_3, "发送起点", "设置发送起点");
        return;
    }

    private static final void Z(com.yunke.helper.ui.DeleteGroupRemarkActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.widget.TextView v3_1 = p2.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        android.widget.TextView v3_3 = v3_1.tvCount;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "binding.tvCount");
        p2.c0(v3_3, "执行个数", "设置执行个数");
        return;
    }

    private static final void a0(com.yunke.helper.ui.DeleteGroupRemarkActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(p2, "删除群备注", "145");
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
        new com.yunke.helper.ui.SelectAddCountDialog(this, p3, p4).f(new com.yunke.helper.ui.DeleteGroupRemarkActivity$setCountView$1(p2)).show();
        return;
    }

    private final void d0()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_3;
        java.util.HashSet v4_1 = new java.util.HashSet();
        com.yunke.helper.ui.DeleteGroupRemarkActivity$showSelectLabel$2 v1_0 = 0;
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
            com.yunke.helper.ui.DeleteGroupRemarkActivity$showSelectLabel$2 v1_4 = new String[0];
            com.yunke.helper.ui.SelectLabel2Dialog v0_10 = ((String[]) new kotlin.text.Regex(",").split(v0_3, 0).toArray(v1_4));
            v4_1.addAll(kotlin.collections.CollectionsKt.listOf(java.util.Arrays.copyOf(v0_10, v0_10.length)));
        }
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        com.yunke.helper.ui.SelectLabel2Dialog v0_14 = com.yunke.common.utils.b0.h("key_wechat_group_name", "");
        if (!android.text.TextUtils.isEmpty(v0_14)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_14, new com.yunke.helper.ui.DeleteGroupRemarkActivity$showSelectLabel$1().getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信群组", "更新微信群组列表", this, v4_1, v5_1).g(new com.yunke.helper.ui.DeleteGroupRemarkActivity$showSelectLabel$2(this)).show();
        return;
    }

    public final void U()
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.y1(this));
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        android.widget.TextView v0_6 = this.a;
        com.yunke.helper.ui.databinding.ActivityDeleteGroupRemarkBinding v2 = 0;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.titleBar.a(this, "删除群备注");
        this.W();
        this.U();
        this.X();
        this.T(this);
        android.widget.TextView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.btn.setOnClickListener(this);
        android.widget.TextView v0_12 = new java.util.ArrayList();
        this.b = v0_12;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = this.a;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        v0_12.add(v4_1.clAllGroup);
        android.widget.TextView v0_13 = this.b;
        if (v0_13 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v4_3 = this.a;
            if (v4_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_3 = 0;
            }
            v0_13.add(v4_3.clFriendGroup);
        }
        android.widget.TextView v0_15 = this.b;
        if (v0_15 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v4_5 = this.a;
            if (v4_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_5 = 0;
            }
            v0_15.add(v4_5.clNoFriendLabel);
        }
        android.widget.TextView v0_16 = this.a;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.clAllGroup.setSelected(1);
        android.widget.TextView v0_18 = this.a;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        v0_18.clAllGroup.setOnClickListener(this);
        android.widget.TextView v0_20 = this.a;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.clFriendGroup.setOnClickListener(this);
        android.widget.TextView v0_22 = this.a;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.clNoFriendLabel.setOnClickListener(this);
        android.widget.TextView v0_24 = this.a;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.settingLabel.setOnClickListener(this);
        android.widget.TextView v0_26 = this.a;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.clSleep.setOnClickListener(this);
        android.widget.TextView v0_28 = this.a;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.switchButton.setChecked(1);
        android.widget.TextView v0_30 = this.a;
        if (v0_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        v0_30.clIndex.setOnClickListener(new com.yunke.helper.ui.v1(this));
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clCount.setOnClickListener(new com.yunke.helper.ui.w1(this));
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.settingLabel.setVisibility(8);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 != null) {
            v2 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.tvVideo.setOnClickListener(new com.yunke.helper.ui.x1(this));
        return;
    }

    public void onClick(android.view.View p19)
    {
        int v3_7;
        java.util.ArrayList v2_0 = 0;
        if (p19 == null) {
            v3_7 = 0;
        } else {
            v3_7 = Integer.valueOf(p19.getId());
        }
        String v4_0 = this.a;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        String v4_2 = v4_0.settingLabel.getId();
        if ((v3_7 == 0) || (v3_7.intValue() != v4_2)) {
            String v4_7 = this.a;
            if (v4_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_7 = 0;
            }
            String v4_11 = v4_7.clAllGroup.getId();
            int v6_1 = 0;
            if ((v3_7 == 0) || (v3_7.intValue() != v4_11)) {
                String v4_12 = this.a;
                if (v4_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_12 = 0;
                }
                String v4_18 = v4_12.clFriendGroup.getId();
                if ((v3_7 == 0) || (v3_7.intValue() != v4_18)) {
                    String v4_19 = this.a;
                    if (v4_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_19 = 0;
                    }
                    String v4_21 = v4_19.clNoFriendLabel.getId();
                    if ((v3_7 == 0) || (v3_7.intValue() != v4_21)) {
                        int v1_31 = this.a;
                        if (v1_31 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_31 = 0;
                        }
                        int v1_33 = v1_31.clSleep.getId();
                        if ((v3_7 == 0) || (v3_7.intValue() != v1_33)) {
                            int v1_37 = this.a;
                            if (v1_37 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_37 = 0;
                            }
                            int v1_39 = v1_37.btn.getId();
                            if ((v3_7 != 0) && ((v3_7.intValue() == v1_39) && (com.yunke.helper.f0.a()))) {
                                if (!com.yunke.common.utils.b0.n()) {
                                    int v1_42 = this.c;
                                    if ((v1_42 != 1) || (this.d == 0)) {
                                        if (v1_42 != 2) {
                                            if ((v1_42 != 0) && (this.d != 0)) {
                                                return;
                                            } else {
                                                new com.yunke.helper.r0(this).show();
                                                return;
                                            }
                                        } else {
                                            new com.yunke.helper.s0(this, 0, 145).show();
                                            return;
                                        }
                                    }
                                }
                                com.yunke.common.utils.f.c(this);
                                int v1_43 = this.a;
                                if (v1_43 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_43 = 0;
                                }
                                int v1_46;
                                int v3_5;
                                if (!v1_43.switchButton.isChecked()) {
                                    v3_5 = 10;
                                    v1_46 = 1;
                                } else {
                                    v1_46 = this.e;
                                    if (v1_46 <= 0) {
                                        v1_46 = 1;
                                    }
                                    v3_5 = this.f;
                                }
                                int v7_2 = new StringBuilder();
                                v7_2.append("-----start");
                                v7_2.append(v1_46);
                                v7_2.append("--------end");
                                v7_2.append(v3_5);
                                com.yunke.util.LogUtils.a.c(v7_2.toString());
                                int v5_1 = v1_46;
                                int v1_47 = this.b0();
                                java.util.ArrayList v2_5 = new java.util.ArrayList();
                                if (v1_47 != 0) {
                                    switch (v1_47.hashCode()) {
                                        case 48:
                                            v1_47.equals("0");
                                        case 49:
                                            if (v1_47.equals("1")) {
                                                int v10_11 = this.a;
                                                if (v10_11 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v10_11 = 0;
                                                }
                                                v2_5.addAll(kotlin.text.StringsKt.split$default(v10_11.textView32.getText().toString(), new String[] {","}), 0, 0, 6, 0));
                                            }
                                            break;
                                        case 50:
                                            if (v1_47.equals("2")) {
                                                int v10_5 = this.a;
                                                if (v10_5 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v10_5 = 0;
                                                }
                                                v2_5.addAll(kotlin.text.StringsKt.split$default(v10_5.textView31.getText().toString(), new String[] {","}), 0, 0, 6, 0));
                                            }
                                            break;
                                        default:
                                    }
                                }
                                int v10_16 = this.a;
                                if (v10_16 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v10_16 = 0;
                                }
                                int v10_21;
                                if (Integer.parseInt(v10_16.tvIndex.getText().toString()) <= 0) {
                                    v10_21 = 0;
                                } else {
                                    int v10_22 = this.a;
                                    if (v10_22 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v10_22 = 0;
                                    }
                                    v10_21 = Integer.parseInt(v10_22.tvIndex.getText().toString());
                                }
                                int v11_1 = this.a;
                                if (v11_1 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v11_1 = 0;
                                }
                                if (Integer.parseInt(v11_1.tvCount.getText().toString()) > 0) {
                                    int v6_2 = this.a;
                                    if (v6_2 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v6_2 = 0;
                                    }
                                    v6_1 = Integer.parseInt(v6_2.tvCount.getText().toString());
                                }
                                String v4_16 = v6_1;
                                com.yunke.common.utils.f.a();
                                if (com.yunke.helper.task.m4.i3(this, v1_47, v2_5, v10_21, v4_16, v5_1, v3_5, 0)) {
                                    if ((!com.yunke.common.utils.b0.n()) && (this.c == 1)) {
                                        com.yunke.helper.task.data.b0.b(145, this.d);
                                    }
                                    this.finish();
                                }
                            }
                        } else {
                            new com.lxj.xpopup.XPopup$Builder(this).r(new com.yunke.helper.dialog.SelectorTimeDialog(this, this.e, this.f).Y(new com.yunke.helper.ui.DeleteGroupRemarkActivity$onClick$1(this))).P();
                            return;
                        }
                    } else {
                        int v3_8 = this.b;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_8);
                        int v3_10 = v3_8.iterator();
                        while (v3_10.hasNext()) {
                            String v4_4 = ((androidx.constraintlayout.widget.ConstraintLayout) v3_10.next());
                            v4_4.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v4_4, p19));
                        }
                        int v3_11 = p19.getId();
                        String v4_23 = this.a;
                        if (v4_23 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v4_23 = 0;
                        }
                        if (v3_11 != v4_23.clAllGroup.getId()) {
                            int v3_12 = p19.getId();
                            String v4_26 = this.a;
                            if (v4_26 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v4_26 = 0;
                            }
                            if (v3_12 != v4_26.clFriendGroup.getId()) {
                                int v1_57 = p19.getId();
                                int v3_13 = this.a;
                                if (v3_13 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v3_13 = 0;
                                }
                                if (v1_57 == v3_13.clNoFriendLabel.getId()) {
                                    int v1_58 = this.a;
                                    if (v1_58 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_58 = 0;
                                    }
                                    v1_58.settingLabel.setVisibility(0);
                                    int v1_1 = this.a;
                                    if (v1_1 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_1 = 0;
                                    }
                                    v1_1.textView31.setVisibility(0);
                                    int v1_3 = this.a;
                                    if (v1_3 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_3 = 0;
                                    }
                                    v1_3.textView32.setVisibility(8);
                                    int v1_5 = this.a;
                                    if (v1_5 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_5 = 0;
                                    }
                                    if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v1_5.textView31.getText().toString()).toString())) {
                                        int v1_12 = this.a;
                                        if (v1_12 != 0) {
                                            v2_0 = v1_12;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        v2_0.textView33.setVisibility(8);
                                        return;
                                    } else {
                                        this.d0();
                                        return;
                                    }
                                }
                            } else {
                                int v1_14 = this.a;
                                if (v1_14 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_14 = 0;
                                }
                                v1_14.settingLabel.setVisibility(0);
                                int v1_16 = this.a;
                                if (v1_16 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_16 = 0;
                                }
                                v1_16.textView32.setVisibility(0);
                                int v1_18 = this.a;
                                if (v1_18 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_18 = 0;
                                }
                                v1_18.textView31.setVisibility(8);
                                int v1_20 = this.a;
                                if (v1_20 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_20 = 0;
                                }
                                if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v1_20.textView32.getText().toString()).toString())) {
                                    int v1_27 = this.a;
                                    if (v1_27 != 0) {
                                        v2_0 = v1_27;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v2_0.textView33.setVisibility(8);
                                    return;
                                } else {
                                    this.d0();
                                    return;
                                }
                            }
                        } else {
                            int v1_29 = this.a;
                            if (v1_29 != 0) {
                                v2_0 = v1_29;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v2_0.settingLabel.setVisibility(8);
                            return;
                        }
                    }
                }
            }
            return;
        } else {
            this.d0();
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityDeleteGroupRemarkBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…leteGroupRemarkActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
