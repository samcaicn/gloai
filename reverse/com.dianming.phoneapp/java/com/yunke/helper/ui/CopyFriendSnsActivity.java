package com.yunke.helper.ui;
public final class CopyFriendSnsActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final com.yunke.helper.ui.CopyFriendSnsActivity$Companion f;
    public static final int g;
    private com.yunke.helper.ui.databinding.ActivityCopyFriendSnsBinding a;
    private int b;
    private int c;
    private java.util.ArrayList d;
    private java.util.ArrayList e;

    static CopyFriendSnsActivity()
    {
        com.yunke.helper.ui.CopyFriendSnsActivity.f = new com.yunke.helper.ui.CopyFriendSnsActivity$Companion(0);
        com.yunke.helper.ui.CopyFriendSnsActivity.g = 8;
        return;
    }

    public CopyFriendSnsActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.CopyFriendSnsActivity p0, android.widget.TextView p1, java.util.Date p2, android.view.View p3)
    {
        com.yunke.helper.ui.CopyFriendSnsActivity.e0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.CopyFriendSnsActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.CopyFriendSnsActivity.Y(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.CopyFriendSnsActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.CopyFriendSnsActivity.W(p0, p1, p2);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.CopyFriendSnsActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.CopyFriendSnsActivity.a0(p0, p1);
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.CopyFriendSnsActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.CopyFriendSnsActivity.Z(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityCopyFriendSnsBinding O(com.yunke.helper.ui.CopyFriendSnsActivity p0)
    {
        return p0.a;
    }

    public static final synthetic void P(com.yunke.helper.ui.CopyFriendSnsActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void Q(com.yunke.helper.ui.CopyFriendSnsActivity p0, int p1)
    {
        p0.b = p1;
        return;
    }

    private final String R()
    {
        String v0_0 = this.d;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        String v0_3 = v0_0.iterator();
        while (v0_3.hasNext()) {
            android.widget.TextView v1_1 = ((android.widget.TextView) v0_3.next());
            if (v1_1.isSelected()) {
                return v1_1.getContentDescription().toString();
            }
        }
        return "";
    }

    private final String S(java.util.Date p3)
    {
        String v3_1 = new java.text.SimpleDateFormat("yyyy-MM-dd").format(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format.format(date)");
        return v3_1;
    }

    private final void T()
    {
        java.util.List v0_3 = com.yunke.common.utils.b0.h("key_clone_friend_sns_cache", "");
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            java.util.List v0_2 = ((com.yunke.common.net.entity.OperationCacheEntity) com.yunke.util.GsonUtils.a.a(v0_3, com.yunke.common.net.entity.OperationCacheEntity));
            if (v0_2 != null) {
                android.widget.TextView v2_0 = 0;
                if (!android.text.TextUtils.isEmpty(v0_2.getStartData())) {
                    java.util.ArrayList v1_3 = this.a;
                    if (v1_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_3 = 0;
                    }
                    v1_3.textStart.setText(v0_2.getStartData());
                }
                if (!android.text.TextUtils.isEmpty(v0_2.getEndData())) {
                    java.util.ArrayList v1_7 = this.a;
                    if (v1_7 != null) {
                        v2_0 = v1_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2_0.textEnd.setText(v0_2.getEndData());
                }
                if (!android.text.TextUtils.isEmpty(v0_2.getLabelType())) {
                    java.util.ArrayList v1_11 = this.d;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_11);
                    java.util.ArrayList v1_12 = v1_11.iterator();
                    while (v1_12.hasNext()) {
                        android.widget.TextView v2_4 = ((android.widget.TextView) v1_12.next());
                        v2_4.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v2_4.getContentDescription(), v0_2.getLabelType()));
                    }
                }
                if ((v0_2.getmSendList() != null) && (v0_2.getmSendList().size() > 0)) {
                    java.util.ArrayList v1_17 = this.e;
                    if (v1_17 != null) {
                        v1_17.addAll(v0_2.getmSendList());
                    }
                }
            }
        }
        return;
    }

    private final void U(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(40)).enqueue(new com.yunke.helper.ui.CopyFriendSnsActivity$initCount$1(this, p4));
        return;
    }

    private static final void W(com.yunke.helper.ui.CopyFriendSnsActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.getWindow();
        v0_2.addFlags(-2147483648);
        v0_2.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityCopyFriendSnsBinding v3 = 0;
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
        v0_2.setTitleClickListener(new com.yunke.helper.ui.CopyFriendSnsActivity$initTitleBar$1$1(this));
        return;
    }

    private static final void Y(com.yunke.helper.ui.CopyFriendSnsActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        android.widget.TextView v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        android.widget.TextView v2_3 = v2_1.tvOnlyLook;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "binding.tvOnlyLook");
        p1.c0(v2_3);
        return;
    }

    private static final void Z(com.yunke.helper.ui.CopyFriendSnsActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        android.widget.TextView v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        android.widget.TextView v2_3 = v2_1.tvFriend;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "binding.tvFriend");
        p1.c0(v2_3);
        return;
    }

    private static final void a0(com.yunke.helper.ui.CopyFriendSnsActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(p2, "克隆朋友圈", "40");
        return;
    }

    private final java.util.ArrayList b0()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        String v1_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        String v2_12 = this.a;
        com.yunke.helper.ui.databinding.ActivityCopyFriendSnsBinding v3 = 0;
        if (v2_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_12 = 0;
        }
        v1_1.setStartData(v2_12.textStart.getText().toString());
        String v2_3 = this.a;
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        v1_1.setEndData(v2_3.textEnd.getText().toString());
        v1_1.setLabelType(this.R());
        String v2_8 = this.a;
        if (v2_8 != null) {
            v3 = v2_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (!v3.switch2.isChecked()) {
            v1_1.setmSendList(v0_1);
        } else {
            String v2_11 = this.e;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_11);
            v0_1.addAll(v2_11);
        }
        com.yunke.common.utils.b0.s("key_clone_friend_sns_cache", com.yunke.util.GsonUtils.a.d(v1_1));
        return v0_1;
    }

    private final void c0(android.widget.TextView p12)
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        java.util.ArrayList v5_2 = p12.getText().toString();
        if (!android.text.TextUtils.isEmpty(v5_2)) {
            com.yunke.helper.ui.CopyFriendSnsActivity$showSelectLabel$2 v1_1 = new String[0];
            com.yunke.helper.ui.SelectLabel2Dialog v0_2 = ((String[]) kotlin.text.StringsKt.split$default(v5_2, new String[] {","}), 0, 0, 6, 0).toArray(v1_1));
            v4_1.addAll(kotlin.collections.CollectionsKt.listOf(java.util.Arrays.copyOf(v0_2, v0_2.length)));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_7 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_7, new com.yunke.helper.ui.CopyFriendSnsActivity$showSelectLabel$1().getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.CopyFriendSnsActivity$showSelectLabel$2(p12, this)).show();
        return;
    }

    private final void d0(android.widget.TextView p7)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        java.util.Calendar v1 = java.util.Calendar.getInstance();
        java.util.Calendar v2 = java.util.Calendar.getInstance();
        v1.set(1999, 0, 1);
        v2.set(v2.get(1), v2.get(2), v2.get(5));
        new m.b(this, new com.yunke.helper.ui.l1(this, p7)).G("选择日期").E(-16777216).x(-16776961).k(v0).v(v1, v2).b().x();
        return;
    }

    private static final void e0(com.yunke.helper.ui.CopyFriendSnsActivity p0, android.widget.TextView p1, java.util.Date p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "date");
        int v2_2 = p0.S(p2);
        if (!android.text.TextUtils.isEmpty(v2_2)) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(p1);
            p1.setText(v2_2);
            p1.setSelected(1);
            android.widget.TextView v0_1 = p0.a;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_1.timeCancel.setSelected(1);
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
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.k1(this));
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        String v0_9 = this.a;
        com.yunke.helper.ui.databinding.ActivityCopyFriendSnsBinding v2 = 0;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.titleBar.a(this, "克隆朋友圈");
        this.X();
        this.V();
        this.U(this);
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(40).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.CopyFriendSnsActivity$initView$1(this));
        }
        String v0_43 = new java.util.ArrayList();
        this.d = v0_43;
        String v4_16 = this.a;
        if (v4_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_16 = 0;
        }
        v0_43.add(v4_16.tvContent1);
        String v0_44 = this.d;
        if (v0_44 != null) {
            String v4_18 = this.a;
            if (v4_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_18 = 0;
            }
            v0_44.add(v4_18.tvContent2);
        }
        String v0_45 = this.d;
        if (v0_45 != null) {
            String v4_20 = this.a;
            if (v4_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_20 = 0;
            }
            v0_45.add(v4_20.tvContent3);
        }
        String v0_46 = this.d;
        if (v0_46 != null) {
            String v4_22 = this.a;
            if (v4_22 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_22 = 0;
            }
            v0_46.add(v4_22.tvContent4);
        }
        String v0_47 = this.d;
        if (v0_47 != null) {
            String v4_24 = this.a;
            if (v4_24 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_24 = 0;
            }
            v0_47.add(v4_24.tvContent5);
        }
        String v0_48 = this.d;
        if (v0_48 != null) {
            String v4_26 = this.a;
            if (v4_26 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_26 = 0;
            }
            v0_48.add(v4_26.tvContent6);
        }
        String v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvContent1.setSelected(1);
        String v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.switch1.setChecked(1);
        String v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvContent1.setOnClickListener(this);
        String v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvContent2.setOnClickListener(this);
        String v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.tvContent3.setOnClickListener(this);
        String v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.tvContent4.setOnClickListener(this);
        String v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.tvContent5.setOnClickListener(this);
        String v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.tvContent6.setOnClickListener(this);
        String v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.clStart.setOnClickListener(this);
        String v0_21 = this.a;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.clEnd.setOnClickListener(this);
        String v0_23 = this.a;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.btn.setOnClickListener(this);
        String v0_25 = this.a;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.timeCancel.setOnClickListener(this);
        String v0_27 = this.a;
        if (v0_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_27 = 0;
        }
        v0_27.tvOnlyLook.setOnClickListener(new com.yunke.helper.ui.m1(this));
        String v0_29 = this.a;
        if (v0_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        v0_29.tvFriend.setOnClickListener(new com.yunke.helper.ui.n1(this));
        this.e = new java.util.ArrayList();
        String v0_33 = this.a;
        if (v0_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_33 = 0;
        }
        v0_33.tvVideo.setOnClickListener(new com.yunke.helper.ui.o1(this));
        String v0_35 = java.util.Calendar.getInstance();
        String v4_7 = v0_35.get(1);
        int v5_2 = (v0_35.get(2) + 1);
        String v0_37 = v0_35.get(5);
        android.widget.TextView v1_3 = new StringBuilder();
        v1_3.append(v4_7);
        v1_3.append("-");
        v1_3.append(v5_2);
        v1_3.append("-");
        v1_3.append(v0_37);
        String v0_38 = v1_3.toString();
        android.widget.TextView v1_4 = this.a;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        v1_4.textStart.setText(v0_38);
        android.widget.TextView v1_6 = this.a;
        if (v1_6 != null) {
            v2 = v1_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.textEnd.setText(v0_38);
        this.T();
        return;
    }

    public void onClick(android.view.View p14)
    {
        String v2_1;
        com.yunke.helper.ui.databinding.ActivityCopyFriendSnsBinding v9 = 0;
        if (p14 == null) {
            v2_1 = 0;
        } else {
            v2_1 = Integer.valueOf(p14.getId());
        }
        StringBuilder v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        StringBuilder v3_4 = v3_0.tvContent1.getId();
        if ((v2_1 == null) || (v2_1.intValue() != v3_4)) {
            StringBuilder v3_5 = this.a;
            if (v3_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_5 = 0;
            }
            StringBuilder v3_7 = v3_5.tvContent2.getId();
            if ((v2_1 == null) || (v2_1.intValue() != v3_7)) {
                StringBuilder v3_9 = this.a;
                if (v3_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_9 = 0;
                }
                StringBuilder v3_22 = v3_9.tvContent3.getId();
                if ((v2_1 == null) || (v2_1.intValue() != v3_22)) {
                    StringBuilder v3_26 = this.a;
                    if (v3_26 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_26 = 0;
                    }
                    StringBuilder v3_28 = v3_26.tvContent4.getId();
                    if ((v2_1 == null) || (v2_1.intValue() != v3_28)) {
                        StringBuilder v3_29 = this.a;
                        if (v3_29 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_29 = 0;
                        }
                        StringBuilder v3_31 = v3_29.tvContent5.getId();
                        if ((v2_1 == null) || (v2_1.intValue() != v3_31)) {
                            StringBuilder v3_32 = this.a;
                            if (v3_32 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v3_32 = 0;
                            }
                            StringBuilder v3_34 = v3_32.tvContent6.getId();
                            if ((v2_1 == null) || (v2_1.intValue() != v3_34)) {
                                int v1_78 = this.a;
                                if (v1_78 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_78 = 0;
                                }
                                int v1_80 = v1_78.clStart.getId();
                                if ((v2_1 == null) || (v2_1.intValue() != v1_80)) {
                                    int v1_1 = this.a;
                                    if (v1_1 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_1 = 0;
                                    }
                                    int v1_3 = v1_1.clEnd.getId();
                                    if ((v2_1 == null) || (v2_1.intValue() != v1_3)) {
                                        int v1_6 = this.a;
                                        if (v1_6 == 0) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v1_6 = 0;
                                        }
                                        int v1_8 = v1_6.timeCancel.getId();
                                        if ((v2_1 == null) || (v2_1.intValue() != v1_8)) {
                                            int v1_19 = this.a;
                                            if (v1_19 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_19 = 0;
                                            }
                                            int v1_21 = v1_19.btn.getId();
                                            if ((v2_1 != null) && ((v2_1.intValue() == v1_21) && (com.yunke.helper.f0.a()))) {
                                                if (!com.yunke.common.utils.b0.n()) {
                                                    int v1_24 = this.b;
                                                    if (v1_24 != 1) {
                                                        if (v1_24 != 2) {
                                                            if (v1_24 == 0) {
                                                                new com.yunke.helper.r0(this).show();
                                                                return;
                                                            }
                                                        } else {
                                                            new com.yunke.helper.s0(this, 0, 40).show();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                }
                                                int v1_25 = this.a;
                                                if (v1_25 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_25 = 0;
                                                }
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual("选择", v1_25.textStart.getText().toString())) {
                                                    int v1_30 = this.a;
                                                    if (v1_30 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v1_30 = 0;
                                                    }
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual("选择", v1_30.textEnd.getText().toString())) {
                                                        int v1_35 = com.yunke.helper.ui.CopyFriendSnsActivity.f;
                                                        String v2_2 = this.a;
                                                        if (v2_2 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v2_2 = 0;
                                                        }
                                                        String v2_7 = v1_35.a(v2_2.textStart.getText().toString()).getTime();
                                                        String v5_1 = this.a;
                                                        if (v5_1 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v5_1 = 0;
                                                        }
                                                        if (v2_7 > v1_35.a(v5_1.textEnd.getText().toString()).getTime()) {
                                                            com.yunke.helper.util.f.a("开始时间不能大于结束时间");
                                                            return;
                                                        }
                                                    }
                                                }
                                                int v1_38 = this.a;
                                                if (v1_38 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_38 = 0;
                                                }
                                                if (kotlin.jvm.internal.Intrinsics.areEqual("选择", v1_38.textStart.getText().toString())) {
                                                    int v1_43 = this.a;
                                                    if (v1_43 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v1_43 = 0;
                                                    }
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual("选择", v1_43.textEnd.getText().toString())) {
                                                        com.yunke.helper.util.f.a("请填写开始时间");
                                                        return;
                                                    }
                                                }
                                                int v1_48 = this.a;
                                                if (v1_48 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_48 = 0;
                                                }
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual("选择", v1_48.textStart.getText().toString())) {
                                                    int v1_53 = this.a;
                                                    if (v1_53 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v1_53 = 0;
                                                    }
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual("选择", v1_53.textEnd.getText().toString())) {
                                                        com.yunke.helper.util.f.a("请填写结束时间");
                                                        return;
                                                    }
                                                }
                                                java.util.ArrayList v8 = this.b0();
                                                int v1_59 = com.yunke.util.GsonUtils.a.d(v8);
                                                String v2_9 = new StringBuilder();
                                                v2_9.append("缓存list===");
                                                v2_9.append(v1_59);
                                                com.yunke.util.j.a("ActionClickPictureFromClone", v2_9.toString());
                                                int v1_61 = this.R();
                                                String v2_11 = this.a;
                                                if (v2_11 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v2_11 = 0;
                                                }
                                                String v2_16;
                                                String v5_6 = 0;
                                                if (kotlin.jvm.internal.Intrinsics.areEqual("选择", v2_11.textStart.getText().toString())) {
                                                    v2_16 = 0;
                                                } else {
                                                    StringBuilder v3_10 = this.a;
                                                    if (v3_10 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v3_10 = 0;
                                                    }
                                                    v2_16 = com.yunke.helper.ui.CopyFriendSnsActivity.f.a(v3_10.textStart.getText().toString()).getTime();
                                                }
                                                String v2_19 = Long.valueOf(v2_16);
                                                StringBuilder v3_14 = this.a;
                                                if (v3_14 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v3_14 = 0;
                                                }
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual("选择", v3_14.textEnd.getText().toString())) {
                                                    String v4_3 = this.a;
                                                    if (v4_3 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v4_3 = 0;
                                                    }
                                                    v5_6 = com.yunke.helper.ui.CopyFriendSnsActivity.f.a(v4_3.textEnd.getText().toString()).getTime();
                                                }
                                                StringBuilder v3_23 = Long.valueOf(v5_6);
                                                String v4_7 = this.R();
                                                String v5_7 = this.a;
                                                if (v5_7 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v5_7 = 0;
                                                }
                                                String v5_10 = v5_7.tvFriend.getText().toString();
                                                String v6_0 = this.a;
                                                if (v6_0 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v6_0 = 0;
                                                }
                                                String v6_3 = v6_0.tvOnlyLook.getText().toString();
                                                boolean v7_0 = this.a;
                                                if (!v7_0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v7_0 = 0;
                                                }
                                                if (com.yunke.helper.task.m4.U2(this, v1_61, v2_19, v3_23, v4_7, v5_10, v6_3, v7_0.switch1.isChecked(), v8)) {
                                                    int v1_63 = this.a;
                                                    if (v1_63 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v1_63 = 0;
                                                    }
                                                    int v1_65 = v1_63.textStart.getText();
                                                    String v2_21 = this.a;
                                                    if (v2_21 != null) {
                                                        v9 = v2_21;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    }
                                                    String v2_23 = v9.textEnd.getText();
                                                    StringBuilder v3_25 = new StringBuilder();
                                                    v3_25.append("克隆朋友圈：  开始时间: ");
                                                    v3_25.append(v1_65);
                                                    v3_25.append("  结束时间:  ");
                                                    v3_25.append(v2_23);
                                                    com.yunke.util.j.c("wxz", v3_25.toString());
                                                    if ((!com.yunke.common.utils.b0.n()) && (this.b == 1)) {
                                                        com.yunke.helper.task.data.b0.b(40, this.c);
                                                    }
                                                    this.finish();
                                                }
                                            }
                                        } else {
                                            int v1_9 = this.a;
                                            if (v1_9 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_9 = 0;
                                            }
                                            v1_9.textStart.setText("选择");
                                            int v1_11 = this.a;
                                            if (v1_11 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_11 = 0;
                                            }
                                            v1_11.textEnd.setText("选择");
                                            int v1_13 = this.a;
                                            if (v1_13 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_13 = 0;
                                            }
                                            v1_13.textStart.setSelected(0);
                                            int v1_15 = this.a;
                                            if (v1_15 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_15 = 0;
                                            }
                                            v1_15.textEnd.setSelected(0);
                                            int v1_17 = this.a;
                                            if (v1_17 != 0) {
                                                v9 = v1_17;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            }
                                            v9.timeCancel.setSelected(0);
                                            return;
                                        }
                                    } else {
                                        int v1_4 = this.a;
                                        if (v1_4 != 0) {
                                            v9 = v1_4;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        this.d0(v9.textEnd);
                                        return;
                                    }
                                } else {
                                    int v1_81 = this.a;
                                    if (v1_81 != 0) {
                                        v9 = v1_81;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    this.d0(v9.textStart);
                                    return;
                                }
                            } else {
                                String v2_26 = this.d;
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_26);
                                String v2_27 = v2_26.iterator();
                                while (v2_27.hasNext()) {
                                    StringBuilder v3_37 = ((android.widget.TextView) v2_27.next());
                                    v3_37.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v3_37, p14));
                                }
                            }
                        }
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
        int v0_1 = com.yunke.helper.ui.databinding.ActivityCopyFriendSnsBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…s@CopyFriendSnsActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
