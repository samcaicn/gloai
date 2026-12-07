package com.yunke.helper.ui;
public final class InviteFriendIntoGroupSettingActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    public static final com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity$Companion g;
    public static final int h;
    private com.yunke.helper.ui.databinding.ActivityInviteFriendIntoGroupSettingBinding a;
    private int b;
    private java.util.ArrayList c;
    private int d;
    private String e;
    private int f;

    static InviteFriendIntoGroupSettingActivity()
    {
        com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.g = new com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity$Companion(0);
        com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.h = 8;
        return;
    }

    public InviteFriendIntoGroupSettingActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.Y(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.Z(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p0, android.app.Activity p1, com.google.android.material.appbar.AppBarLayout p2, int p3)
    {
        com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.W(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityInviteFriendIntoGroupSettingBinding M(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p0)
    {
        return p0.a;
    }

    public static final synthetic String N(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p0)
    {
        return p0.e;
    }

    public static final synthetic int O(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p0)
    {
        return p0.b;
    }

    public static final synthetic String P(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p0)
    {
        return p0.a0();
    }

    public static final synthetic void Q(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p0, String p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p0, int p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p0, int p1)
    {
        p0.b = p1;
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    private final void U(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(26)).enqueue(new com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity$initCount$1(this, p4));
        return;
    }

    private final void V(android.app.Activity p3)
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.q4(this, p3));
        return;
    }

    private static final void W(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p4, android.app.Activity p5, com.google.android.material.appbar.AppBarLayout p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$activity");
        int v0_3 = p4.getWindow();
        v0_3.addFlags(-2147483648);
        v0_3.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityInviteFriendIntoGroupSettingBinding v3 = 0;
        if (Math.abs(p7) != p6.getTotalScrollRange()) {
            v0_3.setStatusBarColor(p4.getResources().getColor(2131099981, 0));
            v0_3.getDecorView().setSystemUiVisibility(256);
            com.yunke.view.TitlebarUI v6_5 = p4.a;
            if (v6_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_5 = 0;
            }
            v6_5.titlebar.setBackground(androidx.core.content.ContextCompat.getColor(p5, 2131099981));
            com.yunke.view.TitlebarUI v6_7 = p4.a;
            if (v6_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_7 = 0;
            }
            v6_7.titlebar.setRightColor(androidx.core.content.ContextCompat.getColor(p5, 2131100721));
            com.yunke.view.TitlebarUI v6_9 = p4.a;
            if (v6_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_9 = 0;
            }
            v6_9.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(p5, 2131100721));
            com.yunke.view.TitlebarUI v4_1 = p4.a;
            if (v4_1 != null) {
                v3 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titlebar.setLeftIvResId(2131231967);
            return;
        } else {
            v0_3.setStatusBarColor(p4.getResources().getColor(2131100721, 0));
            v0_3.getDecorView().setSystemUiVisibility(8192);
            com.yunke.view.TitlebarUI v6_14 = p4.a;
            if (v6_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_14 = 0;
            }
            v6_14.titlebar.setRightColor(androidx.core.content.ContextCompat.getColor(p5, 2131100671));
            com.yunke.view.TitlebarUI v6_16 = p4.a;
            if (v6_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_16 = 0;
            }
            v6_16.titlebar.setBackground(androidx.core.content.ContextCompat.getColor(p5, 2131100721));
            com.yunke.view.TitlebarUI v6_18 = p4.a;
            if (v6_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_18 = 0;
            }
            v6_18.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(p5, 2131100671));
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

    private final void X()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity$initTitleBar$1 v1_0 = 0;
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
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity$initTitleBar$1(this));
        return;
    }

    private static final void Y(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.b0();
        return;
    }

    private static final void Z(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(p2, "拉人进群", "26");
        return;
    }

    private final String a0()
    {
        String v0_0 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        String v0_3 = v0_0.iterator();
        while (v0_3.hasNext()) {
            android.widget.LinearLayout v1_1 = ((android.widget.LinearLayout) v0_3.next());
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            if (v1_1.isSelected()) {
                return v1_1.getContentDescription().toString();
            }
        }
        return 0;
    }

    private final void b0()
    {
        java.util.List v0_4;
        java.util.HashSet v4_1 = new java.util.HashSet();
        int v1_0 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", this.a0())) {
            java.util.List v0_0 = this.a;
            if (v0_0 != null) {
                v1_0 = v0_0;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_4 = v1_0.textView31.getText().toString();
        } else {
            java.util.List v0_5 = this.a;
            if (v0_5 != null) {
                v1_0 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_4 = v1_0.textView32.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_4)) {
            java.util.List v0_10;
            java.util.List v0_9 = new kotlin.text.Regex(",").split(v0_4, 0);
            if (v0_9.isEmpty()) {
                v0_10 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                int v1_7 = v0_9.listIterator(v0_9.size());
                while (v1_7.hasPrevious()) {
                    if (((String) v1_7.previous()).length() != 0) {
                        v0_10 = kotlin.collections.CollectionsKt.take(v0_9, (v1_7.nextIndex() + 1));
                    }
                }
            }
            int v1_10 = new String[0];
            java.util.List v0_13 = ((String[]) v0_10.toArray(v1_10));
            java.util.List v0_15 = java.util.Arrays.asList(java.util.Arrays.copyOf(v0_13, v0_13.length));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "asList(*s.split(\",\".toRe…         .toTypedArray())");
            v4_1.addAll(v0_15);
        }
        java.util.List v0_17 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_17)) {
            java.util.List v0_18 = new com.google.gson.Gson().fromJson(v0_17, new com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity$showSelectLabel$2().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_18, "Gson().fromJson(labelStr…abelEntity?>?>() {}.type)");
            v5_1.addAll(((java.util.Collection) v0_18));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity$showSelectLabel$3(this)).show();
        return;
    }

    protected void initView()
    {
        android.view.View v0_14 = this.findViewById(2131364893);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_14, "null cannot be cast to non-null type com.yunke.view.TitlebarUI");
        ((com.yunke.view.TitlebarUI) v0_14).a(this, "拉人进群");
        android.view.View v0_37 = new java.util.ArrayList();
        this.c = v0_37;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_37);
        com.yunke.helper.ui.s4 v1_1 = this.a;
        com.yunke.helper.ui.databinding.ActivityInviteFriendIntoGroupSettingBinding v2 = 0;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v0_37.add(v1_1.tvFriendAll);
        android.view.View v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.tvFriendAll.setSelected(1);
        android.view.View v0_17 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_17);
        String v4_7 = this.a;
        if (v4_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_7 = 0;
        }
        v0_17.add(v4_7.tvFriendLabel);
        android.view.View v0_18 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_18);
        String v4_9 = this.a;
        if (v4_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_9 = 0;
        }
        v0_18.add(v4_9.tvNoFriendLabel);
        android.view.View v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.btn.setOnClickListener(this);
        android.view.View v0_21 = this.a;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.editText.setOnClickListener(this);
        android.view.View v0_24 = this.a;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.addStart.setOnClickListener(this);
        android.view.View v0_26 = this.a;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.llAddCount.setOnClickListener(this);
        android.view.View v0_28 = this.a;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.llAddStart.setOnClickListener(this);
        android.view.View v0_30 = this.a;
        if (v0_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        v0_30.image1.setOnClickListener(this);
        android.view.View v0_32 = this.a;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.image2.setOnClickListener(this);
        android.view.View v0_35 = this.a;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.tvFriendAll.setOnClickListener(this);
        android.view.View v0_38 = this.a;
        if (v0_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_38 = 0;
        }
        v0_38.tvFriendLabel.setOnClickListener(this);
        android.view.View v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvNoFriendLabel.setOnClickListener(this);
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.X();
        this.V(this);
        this.U(this);
        android.view.View v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.settingLabel.setVisibility(8);
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(26).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity$initView$1(this));
        }
        android.view.View v0_10 = this.a;
        if (v0_10 != null) {
            v2 = v0_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.settingLabel.setOnClickListener(new com.yunke.helper.ui.r4(this));
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.s4(this));
        return;
    }

    public void onClick(android.view.View p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "v");
        int v2 = 0;
        com.yunke.helper.ui.databinding.ActivityInviteFriendIntoGroupSettingBinding v4 = 0;
        switch (p12.getId()) {
            case 2131361890:
            case 2131363353:
            case 2131363930:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "拉人起点", "拉人起点设置").f(new com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity$onClick$3(this)).show();
                return;
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if (!com.yunke.common.utils.b0.n()) {
                        android.widget.TextView v12_14 = this.d;
                        if (v12_14 != 1) {
                            if (v12_14 != 2) {
                                if (v12_14 == null) {
                                    new com.yunke.helper.r0(this).show();
                                }
                            } else {
                                new com.yunke.helper.s0(this, 0, 26).show();
                            }
                        }
                    }
                    int v9_1 = this.a0();
                    android.widget.TextView v12_19 = this.a;
                    if (v12_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_19 = 0;
                    }
                    int v6_2;
                    if (kotlin.jvm.internal.Intrinsics.areEqual("所有好友", v12_19.editText.getText().toString())) {
                        v6_2 = 0;
                    } else {
                        v6_2 = this.e;
                    }
                    android.widget.TextView v12_25 = this.a;
                    if (v12_25 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_25 = 0;
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual("从第1个微信好友开始邀请", v12_25.addStart.getText().toString())) {
                        v2 = (this.b - 1);
                    }
                    android.widget.TextView v12_39;
                    int v8_4 = v2;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v9_1)) {
                        android.widget.TextView v12_36;
                        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v9_1)) {
                            android.widget.TextView v12_35 = this.a;
                            if (v12_35 != null) {
                                v4 = v12_35;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v12_36 = v4.textView31;
                        } else {
                            android.widget.TextView v12_37 = this.a;
                            if (v12_37 != null) {
                                v4 = v12_37;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v12_36 = v4.textView32;
                        }
                        v12_39 = v12_36.getText().toString();
                    } else {
                        v12_39 = "";
                    }
                    if (!com.yunke.helper.task.m4.I3(this, v6_2, "", v8_4, v9_1, v12_39)) {
                    } else {
                        if ((!com.yunke.common.utils.b0.n()) && (this.d == 1)) {
                            com.yunke.helper.task.data.b0.b(26, this.f);
                        }
                        this.finish();
                    }
                }
                break;
            case 2131362947:
            case 2131363352:
            case 2131363928:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "拉人数量", "拉人数量设置").f(new com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity$onClick$2(this)).show();
                return;
            case 2131365354:
            case 2131365356:
            case 2131365613:
                int v0_19 = this.c;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_19);
                int v0_3 = v0_19.iterator();
                while (v0_3.hasNext()) {
                    int v6_1;
                    com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity v5_2 = ((android.widget.LinearLayout) v0_3.next());
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5_2);
                    if (v5_2 != p12) {
                        v6_1 = 0;
                    } else {
                        v6_1 = 1;
                    }
                    v5_2.setSelected(v6_1);
                }
                int v0_6 = this.a;
                if (v0_6 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_6 = 0;
                }
                if (p12 != v0_6.tvFriendAll) {
                    int v0_11 = this.a;
                    if (v0_11 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_11 = 0;
                    }
                    if (p12 != v0_11.tvFriendLabel) {
                        int v0_16 = this.a;
                        if (v0_16 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_16 = 0;
                        }
                        if (p12 != v0_16.tvNoFriendLabel) {
                        } else {
                            android.widget.TextView v12_47 = this.a;
                            if (v12_47 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v12_47 = 0;
                            }
                            v12_47.settingLabel.setVisibility(0);
                            android.widget.TextView v12_49 = this.a;
                            if (v12_49 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v12_49 = 0;
                            }
                            v12_49.textView31.setVisibility(0);
                            android.widget.TextView v12_51 = this.a;
                            if (v12_51 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v12_51 = 0;
                            }
                            v12_51.textView32.setVisibility(8);
                            android.widget.TextView v12_53 = this.a;
                            if (v12_53 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v12_53 = 0;
                            }
                            if (!android.text.TextUtils.isEmpty(v12_53.textView31.getText().toString())) {
                                android.widget.TextView v12_58 = this.a;
                                if (v12_58 != null) {
                                    v4 = v12_58;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                v4.textView33.setVisibility(8);
                                return;
                            } else {
                                this.b0();
                                return;
                            }
                        }
                    } else {
                        android.widget.TextView v12_60 = this.a;
                        if (v12_60 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v12_60 = 0;
                        }
                        v12_60.settingLabel.setVisibility(0);
                        android.widget.TextView v12_62 = this.a;
                        if (v12_62 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v12_62 = 0;
                        }
                        v12_62.textView32.setVisibility(0);
                        android.widget.TextView v12_64 = this.a;
                        if (v12_64 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v12_64 = 0;
                        }
                        v12_64.textView31.setVisibility(8);
                        android.widget.TextView v12_66 = this.a;
                        if (v12_66 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v12_66 = 0;
                        }
                        android.widget.TextView v12_1 = v12_66.textView32.getText().toString();
                        int v0_2 = (v12_1.length() - 1);
                        int v6_0 = 0;
                        String v7_0 = 0;
                        while (v6_0 <= v0_2) {
                            int v8_0;
                            if (v7_0 != null) {
                                v8_0 = v0_2;
                            } else {
                                v8_0 = v6_0;
                            }
                            int v8_3;
                            if (kotlin.jvm.internal.Intrinsics.compare(v12_1.charAt(v8_0), 32) > 0) {
                                v8_3 = 0;
                            } else {
                                v8_3 = 1;
                            }
                            if (v7_0 != null) {
                                if (v8_3 == 0) {
                                    break;
                                }
                                v0_2--;
                            } else {
                                if (v8_3 != 0) {
                                    v6_0++;
                                } else {
                                    v7_0 = 1;
                                }
                            }
                        }
                        if (!android.text.TextUtils.isEmpty(v12_1.subSequence(v6_0, (v0_2 + 1)).toString())) {
                            android.widget.TextView v12_5 = this.a;
                            if (v12_5 != null) {
                                v4 = v12_5;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v4.textView33.setVisibility(8);
                            return;
                        } else {
                            this.b0();
                            return;
                        }
                    }
                } else {
                    android.widget.TextView v12_7 = this.a;
                    if (v12_7 != null) {
                        v4 = v12_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v4.settingLabel.setVisibility(8);
                    return;
                }
            default:
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityInviteFriendIntoGroupSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…ntoGroupSettingActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
