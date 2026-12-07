package com.yunke.helper.ui.inputAdd;
public final class ManualInputAddFriendActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.ActivityManualInputAddFriendBinding a;
    private int b;
    private int c;
    private int d;
    private int e;
    private java.util.ArrayList f;

    static ManualInputAddFriendActivity()
    {
        return;
    }

    public ManualInputAddFriendActivity()
    {
        this.e = 10;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity.e0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity.b0(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity.d0(p0, p1);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity.f0(p0, p1);
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity.Y(p0, p1, p2);
        return;
    }

    public static synthetic void O(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity.c0(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityManualInputAddFriendBinding P(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p0)
    {
        return p0.a;
    }

    public static final synthetic void Q(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p0, int p1)
    {
        p0.b = p1;
        return;
    }

    private final boolean U()
    {
        int v0_0 = this.f;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        if (v0_0.size() != 0) {
            int v0_1 = this.a;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            int v0_5 = Integer.parseInt(v0_1.tvIndex.getText().toString());
            int v2_0 = this.f;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
            if (v0_5 <= v2_0.size()) {
                return 1;
            } else {
                com.yunke.helper.util.f.a("开始数量不能少于添加总数");
                return 0;
            }
        } else {
            com.yunke.helper.util.f.a("至少需要一个手机号/微信号/QQ号");
            return 0;
        }
    }

    private final void V(com.yunke.common.net.entity.OperationCacheEntity p8)
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityManualInputAddFriendBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvAddCount.setText(p8.getAddCount());
        if (!android.text.TextUtils.isEmpty(p8.getLabel())) {
            android.widget.TextView v0_5 = this.a;
            if (v0_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_5 = 0;
            }
            v0_5.tvLabel.setText(p8.getLabel());
            android.widget.TextView v0_7 = this.a;
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            v0_7.tvLabel.setSelected(1);
        }
        android.widget.TextView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.etVerify.setText(p8.getSendMessage());
        android.widget.TextView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        int v4_3;
        String v5_0 = 0;
        if (p8.getNoteType() < 0) {
            v4_3 = 0;
        } else {
            v4_3 = 1;
        }
        v0_11.switchRemark.setChecked(v4_3);
        android.widget.TextView v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.etRemark.setText(p8.getRemark());
        if (p8.getNoteType() > 0) {
            android.widget.TextView v0_17 = this.a;
            if (v0_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_17 = 0;
            }
            int v4_6;
            if (p8.getNoteType() != 1) {
                v4_6 = 0;
            } else {
                v4_6 = 1;
            }
            v0_17.tvPrefix1.setSelected(v4_6);
            android.widget.TextView v0_19 = this.a;
            if (v0_19 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_19 = 0;
            }
            if (p8.getNoteType() == 2) {
                v5_0 = 1;
            }
            v0_19.tvPrefix2.setSelected(v5_0);
        }
        this.d = Integer.max(p8.getStart(), 1);
        this.e = p8.getEnd();
        android.widget.TextView v0_24 = this.a;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        android.widget.TextView v0_25 = v0_24.tvSleep;
        String v3_5 = this.d;
        int v4_8 = this.e;
        String v5_2 = new StringBuilder();
        v5_2.append("[");
        v5_2.append(v3_5);
        v5_2.append("-");
        v5_2.append(v4_8);
        v5_2.append("]");
        v0_25.setText(v5_2.toString());
        android.widget.TextView v0_2 = this.a;
        if (v0_2 != null) {
            v1 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.switchPer.setChecked(p8.isOnlyChatting());
        return;
    }

    private final void W(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(143)).enqueue(new com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$initCount$1(this, p4));
        return;
    }

    private static final void Y(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.getWindow();
        v0_2.addFlags(-2147483648);
        v0_2.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityManualInputAddFriendBinding v3 = 0;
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

    private final void Z()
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
        v0_2.setTitleClickListener(new com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$initTitleBar$1$1(this));
        return;
    }

    private final void a0()
    {
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(143).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$initType$1(this));
        }
        return;
    }

    private static final void b0(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p5, android.widget.CompoundButton p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        androidx.constraintlayout.widget.ConstraintLayout v6_1 = p5.a;
        com.yunke.helper.ui.databinding.ActivityManualInputAddFriendBinding v0 = 0;
        if (v6_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_1 = 0;
        }
        int v4;
        int v2 = 8;
        if (!p7) {
            v4 = 8;
        } else {
            v4 = 0;
        }
        v6_1.clEditRemark.setVisibility(v4);
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = p5.a;
        if (v5_1 != null) {
            v0 = v5_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (p7) {
            v2 = 0;
        }
        v0.clPrefix.setVisibility(v2);
        return;
    }

    private static final void c0(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        android.widget.TextView v4_1 = p3.a;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        android.widget.TextView v4_3 = v4_1.tvAddCount;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "binding.tvAddCount");
        p3.h0(v4_3, "加人数量", "设置加人数量", 1);
        return;
    }

    private static final void d0(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        android.widget.TextView v4_1 = p3.a;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        android.widget.TextView v4_3 = v4_1.tvIndex;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "binding.tvIndex");
        p3.h0(v4_3, "加人起点", "设置加人起点", 0);
        return;
    }

    private static final void e0(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        android.widget.TextView v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        android.widget.TextView v2_3 = v2_1.tvLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "binding.tvLabel");
        p1.i0(v2_3);
        return;
    }

    private static final void f0(com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(p2, "手动输入添加好友", "143");
        return;
    }

    private final void g0()
    {
        String v0_5;
        String v1_0 = 1;
        boolean v2 = 0;
        if ((com.yunke.common.utils.b0.n()) || (this.b != 1)) {
            String v0_1 = this.a;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_5 = Integer.parseInt(v0_1.tvAddCount.getText().toString());
        } else {
            v0_5 = this.c;
        }
        com.yunke.common.net.entity.OperationCacheEntity v4_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v4_1.setAddCount(String.valueOf(v0_5));
        String v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v4_1.setLabel(v0_7.tvLabel.getText().toString());
        String v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v4_1.setSendMessage(v0_11.etVerify.getText().toString());
        String v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v4_1.setRemark(v0_15.etRemark.getText().toString());
        v4_1.setStart(this.d);
        v4_1.setEnd(this.e);
        String v0_21 = this.a;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        if (v0_21.switchRemark.isChecked()) {
            String v0_25 = this.a;
            if (v0_25 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_25 = 0;
            }
            if (!v0_25.tvPrefix1.isSelected()) {
                v1_0 = 2;
            }
            v4_1.setNoteType(v1_0);
        } else {
            v4_1.setNoteType(-1);
        }
        String v0_29 = this.a;
        if (v0_29 != null) {
            v2 = v0_29;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4_1.setOnlyChatting(v2.switchPer.isChecked());
        com.yunke.common.utils.b0.s("key_input_add_setting", com.yunke.util.GsonUtils.a.d(v4_1));
        return;
    }

    private final void h0(android.widget.TextView p2, String p3, String p4, boolean p5)
    {
        new com.yunke.helper.ui.SelectAddCountDialog(this, p3, p4).f(new com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$setCountView$1(p2, p5)).show();
        return;
    }

    private final void i0(android.widget.TextView p12)
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        java.util.ArrayList v5_2 = p12.getText().toString();
        if (!android.text.TextUtils.isEmpty(v5_2)) {
            com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$showSelectLabel$2 v1_1 = new String[0];
            com.yunke.helper.ui.SelectLabel2Dialog v0_2 = ((String[]) kotlin.text.StringsKt.split$default(v5_2, new String[] {","}), 0, 0, 6, 0).toArray(v1_1));
            v4_1.addAll(kotlin.collections.CollectionsKt.listOf(java.util.Arrays.copyOf(v0_2, v0_2.length)));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_7 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_7, new com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$showSelectLabel$1().getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$showSelectLabel$2(p12, this)).show();
        return;
    }

    private final void j0()
    {
        int v1_9;
        com.yunke.common.utils.f.c(this);
        String v3_0 = 0;
        if ((com.yunke.common.utils.b0.n()) || (this.b != 1)) {
            int v1_0 = this.a;
            if (v1_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_0 = 0;
            }
            v1_9 = Integer.parseInt(v1_0.tvAddCount.getText().toString());
        } else {
            v1_9 = this.c;
        }
        int v4 = v1_9;
        int v1_10 = this.a;
        if (v1_10 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_10 = 0;
        }
        java.util.List v7_1;
        if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v1_10.tvLabel.getText().toString()).toString())) {
            int v1_18 = this.a;
            if (v1_18 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_18 = 0;
            }
            v7_1 = kotlin.text.StringsKt.split$default(kotlin.text.StringsKt.trim(v1_18.tvLabel.getText().toString()).toString(), new String[] {","}), 0, 0, 6, 0);
        } else {
            v7_1 = 0;
        }
        int v1_26;
        int v1_25 = this.f;
        if (v1_25 == 0) {
            v1_26 = 0;
        } else {
            v1_26 = Integer.valueOf(v1_25.size());
        }
        int v1_30;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_26);
        if (v1_26.intValue() <= v4) {
            int v1_29 = this.f;
            if (v1_29 == 0) {
                v1_30 = 0;
            } else {
                v1_30 = Integer.valueOf(v1_29.size());
            }
        } else {
            v1_30 = Integer.valueOf(v4);
        }
        int v5_2 = this.f;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_2);
        boolean v6_2 = this.a;
        if (!v6_2) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        boolean v6_5 = v6_2.etVerify.getText().toString();
        boolean v8_7 = this.a;
        if (!v8_7) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_7 = 0;
        }
        boolean v8_1;
        if (!v8_7.switchRemark.isChecked()) {
            v8_1 = "";
        } else {
            boolean v8_2 = this.a;
            if (!v8_2) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_2 = 0;
            }
            v8_1 = v8_2.etRemark.getText().toString();
        }
        int v9_0 = this.a;
        if (v9_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_0 = 0;
        }
        int v9_4 = Integer.parseInt(v9_0.tvIndex.getText().toString());
        int v10_0 = this.a;
        if (v10_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v10_0 = 0;
        }
        int v10_2 = v10_0.switchPer.isChecked();
        String v11_0 = this.a;
        if (v11_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v11_0 = 0;
        }
        String v11_2 = v11_0.switchButton.isChecked();
        String v12_0 = v1_30;
        int v1_1 = v5_2;
        int v5_0 = v9_4;
        int v9_5 = this.d;
        int v2_0 = v6_5;
        boolean v6_0 = v10_2;
        int v10_3 = this.e;
        com.yunke.helper.ui.databinding.ActivityManualInputAddFriendBinding v15 = this.a;
        if (v15 != null) {
            v3_0 = v15;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v3_3;
        if (!v3_0.tvPrefix1.isSelected()) {
            v3_3 = "1";
        } else {
            v3_3 = "0";
        }
        if (!com.yunke.helper.task.m4.G3(this, v1_1, v2_0, v8_1, v4, v5_0, v6_0, v7_1, v11_2, v9_5, v10_3, v3_3, String.valueOf(v12_0))) {
            com.yunke.common.utils.f.a();
            return;
        } else {
            if ((!com.yunke.common.utils.b0.n()) && (this.b == 1)) {
                com.yunke.helper.task.data.b0.b(143, this.c);
            }
            com.yunke.common.utils.f.a();
            this.finish();
            return;
        }
    }

    public final void X()
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.inputAdd.k(this));
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.inputAdd.j v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "手动输入添加好友");
        this.f = new java.util.ArrayList();
        android.widget.TextView v0_11 = this.getIntent();
        if (v0_11 != null) {
            android.widget.TextView v0_23 = v0_11.getStringArrayListExtra("number");
            if (v0_23 != null) {
                String v3_16 = this.f;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_16);
                v3_16.addAll(v0_23);
            }
        }
        com.yunke.util.LogUtils.a.c(this.f);
        this.Z();
        this.X();
        this.a0();
        this.W(this);
        android.widget.TextView v0_33 = this.a;
        if (v0_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_33 = 0;
        }
        v0_33.tvMessage1.setOnClickListener(this);
        android.widget.TextView v0_35 = this.a;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.tvMessage2.setOnClickListener(this);
        android.widget.TextView v0_37 = this.a;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        v0_37.tvMessage3.setOnClickListener(this);
        android.widget.TextView v0_39 = this.a;
        if (v0_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_39 = 0;
        }
        v0_39.tvMessage4.setOnClickListener(this);
        android.widget.TextView v0_41 = this.a;
        if (v0_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_41 = 0;
        }
        v0_41.tvMessage5.setOnClickListener(this);
        android.widget.TextView v0_43 = this.a;
        if (v0_43 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_43 = 0;
        }
        v0_43.tvMessage6.setOnClickListener(this);
        android.widget.TextView v0_46 = this.a;
        if (v0_46 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_46 = 0;
        }
        v0_46.tvRemark1.setOnClickListener(this);
        android.widget.TextView v0_48 = this.a;
        if (v0_48 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_48 = 0;
        }
        v0_48.tvRemark2.setOnClickListener(this);
        android.widget.TextView v0_50 = this.a;
        if (v0_50 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_50 = 0;
        }
        v0_50.tvRemark3.setOnClickListener(this);
        android.widget.TextView v0_52 = this.a;
        if (v0_52 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_52 = 0;
        }
        v0_52.tvRemark4.setOnClickListener(this);
        android.widget.TextView v0_54 = this.a;
        if (v0_54 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_54 = 0;
        }
        v0_54.btn.setOnClickListener(this);
        android.widget.TextView v0_57 = this.a;
        if (v0_57 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_57 = 0;
        }
        v0_57.tvPrefix1.setOnClickListener(this);
        android.widget.TextView v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvPrefix2.setOnClickListener(this);
        android.widget.TextView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.switchRemark.setChecked(0);
        android.widget.TextView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.switchButton.setChecked(1);
        android.widget.TextView v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.tvPrefix1.setSelected(1);
        android.widget.TextView v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.clEditRemark.setVisibility(8);
        android.widget.TextView v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.clPrefix.setVisibility(8);
        android.widget.TextView v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.switchRemark.setOnCheckedChangeListener(new com.yunke.helper.ui.inputAdd.f(this));
        android.widget.TextView v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.tvAddCount.setOnClickListener(new com.yunke.helper.ui.inputAdd.g(this));
        android.widget.TextView v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.clIndex.setOnClickListener(new com.yunke.helper.ui.inputAdd.h(this));
        android.widget.TextView v0_21 = this.a;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.tvLabel.setOnClickListener(new com.yunke.helper.ui.inputAdd.i(this));
        android.widget.TextView v0_24 = this.a;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.clSleep.setOnClickListener(this);
        android.widget.TextView v0_27 = com.yunke.common.utils.b0.h("key_input_add_setting", "");
        if (!android.text.TextUtils.isEmpty(v0_27)) {
            android.widget.TextView v0_28 = com.yunke.util.GsonUtils.a.a(v0_27, com.yunke.common.net.entity.OperationCacheEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_28, "null cannot be cast to non-null type com.yunke.common.net.entity.OperationCacheEntity");
            this.V(((com.yunke.common.net.entity.OperationCacheEntity) v0_28));
        }
        android.widget.TextView v0_30 = this.a;
        if (v0_30 != null) {
            v1_0 = v0_30;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvVideo.setOnClickListener(new com.yunke.helper.ui.inputAdd.j(this));
        return;
    }

    public void onClick(android.view.View p7)
    {
        com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$onClick$1 v1_2;
        com.yunke.helper.dialog.SelectorTimeDialog v0_0 = 0;
        if (p7 == null) {
            v1_2 = 0;
        } else {
            v1_2 = Integer.valueOf(p7.getId());
        }
        int v2_3 = this.a;
        if (v2_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        int v2_11 = v2_3.tvMessage1.getId();
        if ((v1_2 == null) || (v1_2.intValue() != v2_11)) {
            int v2_19 = this.a;
            if (v2_19 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_19 = 0;
            }
            int v2_28 = v2_19.tvMessage2.getId();
            if ((v1_2 == null) || (v1_2.intValue() != v2_28)) {
                int v2_29 = this.a;
                if (v2_29 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_29 = 0;
                }
                int v2_31 = v2_29.tvMessage3.getId();
                if ((v1_2 == null) || (v1_2.intValue() != v2_31)) {
                    int v2_32 = this.a;
                    if (v2_32 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_32 = 0;
                    }
                    int v2_34 = v2_32.tvMessage4.getId();
                    if ((v1_2 == null) || (v1_2.intValue() != v2_34)) {
                        int v2_35 = this.a;
                        if (v2_35 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_35 = 0;
                        }
                        int v2_37 = v2_35.tvMessage5.getId();
                        if ((v1_2 == null) || (v1_2.intValue() != v2_37)) {
                            int v2_38 = this.a;
                            if (v2_38 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_38 = 0;
                            }
                            int v2_40 = v2_38.tvMessage6.getId();
                            if ((v1_2 == null) || (v1_2.intValue() != v2_40)) {
                                int v2_41 = this.a;
                                if (v2_41 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_41 = 0;
                                }
                                int v2_43 = v2_41.tvRemark1.getId();
                                if ((v1_2 == null) || (v1_2.intValue() != v2_43)) {
                                    int v2_0 = this.a;
                                    if (v2_0 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v2_0 = 0;
                                    }
                                    int v2_2 = v2_0.tvRemark2.getId();
                                    if ((v1_2 == null) || (v1_2.intValue() != v2_2)) {
                                        int v2_4 = this.a;
                                        if (v2_4 == 0) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v2_4 = 0;
                                        }
                                        int v2_6 = v2_4.tvRemark3.getId();
                                        if ((v1_2 == null) || (v1_2.intValue() != v2_6)) {
                                            int v2_8 = this.a;
                                            if (v2_8 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v2_8 = 0;
                                            }
                                            int v2_10 = v2_8.tvRemark4.getId();
                                            if ((v1_2 == null) || (v1_2.intValue() != v2_10)) {
                                                int v2_12 = this.a;
                                                if (v2_12 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v2_12 = 0;
                                                }
                                                int v2_14 = v2_12.btn.getId();
                                                if ((v1_2 == null) || (v1_2.intValue() != v2_14)) {
                                                    int v2_15 = this.a;
                                                    if (v2_15 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v2_15 = 0;
                                                    }
                                                    int v2_17 = v2_15.tvPrefix1.getId();
                                                    if ((v1_2 == null) || (v1_2.intValue() != v2_17)) {
                                                        int v2_18 = this.a;
                                                        if (v2_18 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v2_18 = 0;
                                                        }
                                                        int v2_21 = v2_18.tvPrefix2.getId();
                                                        if ((v1_2 == null) || (v1_2.intValue() != v2_21)) {
                                                            com.lxj.xpopup.core.BasePopupView v7_14 = this.a;
                                                            if (v7_14 != null) {
                                                                v0_0 = v7_14;
                                                            } else {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            }
                                                            com.lxj.xpopup.core.BasePopupView v7_16 = v0_0.clSleep.getId();
                                                            if ((v1_2 == null) || (v1_2.intValue() != v7_16)) {
                                                                return;
                                                            } else {
                                                                new com.lxj.xpopup.XPopup$Builder(this).r(new com.yunke.helper.dialog.SelectorTimeDialog(this, this.d, this.e).Y(new com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$onClick$1(this))).P();
                                                                return;
                                                            }
                                                        }
                                                    }
                                                    com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$onClick$1 v1_3 = this.a;
                                                    if (v1_3 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v1_3 = 0;
                                                    }
                                                    com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$onClick$1 v1_4 = v1_3.tvPrefix1;
                                                    int v2_22 = this.a;
                                                    if (v2_22 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v2_22 = 0;
                                                    }
                                                    v1_4.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p7, v2_22.tvPrefix1));
                                                    com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$onClick$1 v1_5 = this.a;
                                                    if (v1_5 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v1_5 = 0;
                                                    }
                                                    com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$onClick$1 v1_6 = v1_5.tvPrefix2;
                                                    int v2_25 = this.a;
                                                    if (v2_25 != 0) {
                                                        v0_0 = v2_25;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    }
                                                    v1_6.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p7, v0_0.tvPrefix2));
                                                    return;
                                                } else {
                                                    if (com.yunke.helper.f0.a()) {
                                                        if (!com.yunke.common.utils.b0.n()) {
                                                            com.lxj.xpopup.core.BasePopupView v7_6 = this.b;
                                                            if ((v7_6 != 1) || (this.c == 0)) {
                                                                if (v7_6 != 2) {
                                                                    if ((v7_6 != null) && (this.c != 0)) {
                                                                        return;
                                                                    } else {
                                                                        new com.yunke.helper.r0(this).show();
                                                                        return;
                                                                    }
                                                                } else {
                                                                    new com.yunke.helper.s0(this, 0, 143).show();
                                                                    return;
                                                                }
                                                            }
                                                        }
                                                        if (this.U()) {
                                                            this.g0();
                                                            this.j0();
                                                            return;
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                        }
                                    }
                                }
                                com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$onClick$1 v1_0 = this.a;
                                if (v1_0 != null) {
                                    v0_0 = v1_0;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                com.yunke.helper.dialog.SelectorTimeDialog v0_1 = v0_0.etRemark;
                                kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type android.widget.TextView");
                                v0_1.setText(((android.widget.TextView) p7).getText().toString());
                                return;
                            }
                        }
                    }
                }
            }
        }
        com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity$onClick$1 v1_11 = this.a;
        if (v1_11 != null) {
            v0_0 = v1_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.yunke.helper.dialog.SelectorTimeDialog v0_11 = v0_0.etVerify;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type android.widget.TextView");
        v0_11.setText(((android.widget.TextView) p7).getText().toString());
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityManualInputAddFriendBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…lInputAddFriendActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
