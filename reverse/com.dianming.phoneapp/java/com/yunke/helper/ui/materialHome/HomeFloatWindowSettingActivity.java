package com.yunke.helper.ui.materialHome;
public final class HomeFloatWindowSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityHomeFloatWindowSettingBinding a;
    private final kotlin.Lazy b;
    private final String c;

    static HomeFloatWindowSettingActivity()
    {
        return;
    }

    public HomeFloatWindowSettingActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.HomeFloatWindowSettingViewModel), new com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity$special$$inlined$viewModels$default$3(0, this));
        this.c = com.yunke.login.l0.C().companyCode;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.Y(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.Z(p0, p1, p2);
        return;
    }

    public static synthetic boolean L(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        return com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.c0(p0, p1, p2, p3);
    }

    public static synthetic void M(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.a0(p0, p1, p2);
        return;
    }

    public static synthetic void N(boolean p0, com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p1, android.view.View p2)
    {
        com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.k0(p0, p1, p2);
        return;
    }

    public static synthetic boolean O(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        return com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.b0(p0, p1, p2, p3);
    }

    public static synthetic void P(String p0, com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p1, android.widget.CompoundButton p2, boolean p3)
    {
        com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.m0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void Q(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.X(p0, p1);
        return;
    }

    public static synthetic void R(android.widget.EditText p0, com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p1)
    {
        com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.q0(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityHomeFloatWindowSettingBinding S(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p0)
    {
        return p0.a;
    }

    public static final synthetic String T(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeFloatWindowSettingViewModel U(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p0)
    {
        return p0.W();
    }

    private final com.yunke.helper.ui.materialHome.viewModel.HomeFloatWindowSettingViewModel W()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.HomeFloatWindowSettingViewModel) this.b.getValue());
    }

    private static final void X(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity.Companion.start(p0);
        return;
    }

    private static final void Y(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity.c.a(p0);
        return;
    }

    private static final void Z(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p0, android.view.View p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (!p2) {
            p0.h0();
        }
        return;
    }

    private static final void a0(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p2, android.view.View p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        String v0_1 = new StringBuilder();
        v0_1.append("--setOnFocusChangeListener--");
        v0_1.append(p4);
        com.yunke.util.LogUtils.a.c(v0_1.toString());
        if (!p4) {
            p2.g0();
        }
        return;
    }

    private static final boolean b0(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (p2 == 6) {
            p0.h0();
        }
        return 0;
    }

    private static final boolean c0(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p1, android.widget.TextView p2, int p3, android.view.KeyEvent p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        String v4_1 = new StringBuilder();
        v4_1.append("--actionId--");
        v4_1.append(p3);
        com.yunke.util.LogUtils.a.c(v4_1.toString());
        if (p3 == 6) {
            p1.g0();
        }
        return 0;
    }

    private final void i0(int p3, android.widget.RadioButton p4)
    {
        android.graphics.drawable.Drawable v3_1 = this.getResources().getDrawable(p3);
        v3_1.setBounds(0, 0, 50, 50);
        p4.setCompoundDrawables(v3_1, 0, 0, 0);
        return;
    }

    private final void j0(android.view.View p2, boolean p3)
    {
        p2.setOnClickListener(new com.yunke.helper.ui.materialHome.g(p3, this));
        return;
    }

    private static final void k0(boolean p2, com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.common.utils.b0.p("key_sns_forwarding_setting", p2);
        android.widget.RadioButton v4_3 = p3.a;
        com.yunke.helper.ui.databinding.ActivityHomeFloatWindowSettingBinding v0 = 0;
        if (v4_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_3 = 0;
        }
        v4_3.radioSend.setChecked(p2);
        android.widget.RadioButton v3_1 = p3.a;
        if (v3_1 != null) {
            v0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0.radioNotSend.setChecked((p2 ^ 1));
        return;
    }

    private final void l0(com.kyleduo.switchbutton.SwitchButton p2, String p3)
    {
        p2.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.f(p3, this));
        return;
    }

    private static final void m0(String p5, com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p6, android.widget.CompoundButton p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        int v0 = 8;
        com.yunke.helper.ui.databinding.ActivityHomeFloatWindowSettingBinding v2 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "key_sns_forwarding")) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p5, "fl_main_window")) {
                boolean v7_3 = p6.a;
                if (!v7_3) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v7_3 = 0;
                }
                String v4_0;
                if (!p8) {
                    v4_0 = 8;
                } else {
                    v4_0 = 0;
                }
                v7_3.clWindow.setVisibility(v4_0);
                boolean v7_7 = p6.W().b();
                if ((v7_7.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v7_7, "standard"))) {
                    androidx.constraintlayout.widget.ConstraintLayout v6_1 = p6.a;
                    if (v6_1 != null) {
                        v2 = v6_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    if (p8) {
                        v0 = 0;
                    }
                    v2.clAnalysis.setVisibility(v0);
                }
            }
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v6_3 = p6.a;
            if (v6_3 != null) {
                v2 = v6_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            if (p8) {
                v0 = 0;
            }
            v2.clSendSetting.setVisibility(v0);
        }
        com.yunke.common.utils.b0.p(p5, p8);
        return;
    }

    private static final void q0(android.widget.EditText p1, com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p1.requestFocus();
        p1.setSelection(p1.getText().length());
        android.view.inputmethod.InputMethodManager v2_1 = p2.getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((android.view.inputmethod.InputMethodManager) v2_1).showSoftInput(p1, 1);
        return;
    }

    public final java.util.List V(boolean p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        String v1_46 = new com.yunke.common.net.request.KeyValueBody().setKey("addFriendCountDay");
        String v2_7 = this.a;
        com.yunke.helper.ui.databinding.ActivityHomeFloatWindowSettingBinding v3 = 0;
        if (v2_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_7 = 0;
        }
        v0_1.add(v1_46.setValue(v2_7.editAddMax.getText().toString()));
        String v1_36 = new com.yunke.common.net.request.KeyValueBody().setKey("addFriendCountBatch");
        String v2_27 = this.a;
        if (v2_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_27 = 0;
        }
        v0_1.add(v1_36.setValue(v2_27.editAddBatch.getText().toString()));
        String v1_41 = new com.yunke.common.net.request.KeyValueBody().setKey("addFriendBatchSearchCount");
        String v2_33 = this.a;
        if (v2_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_33 = 0;
        }
        v0_1.add(v1_41.setValue(v2_33.editAddSearchBatch.getText().toString()));
        String v1_45 = new com.yunke.common.net.request.KeyValueBody().setKey("addFriendBatchIntervalLeft");
        String v2_38 = this.a;
        if (v2_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_38 = 0;
        }
        v0_1.add(v1_45.setValue(v2_38.editAddTimeLeft.getText().toString()));
        String v1_50 = new com.yunke.common.net.request.KeyValueBody().setKey("addFriendBatchIntervalRight");
        String v2_43 = this.a;
        if (v2_43 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_43 = 0;
        }
        v0_1.add(v1_50.setValue(v2_43.editAddTimeRight.getText().toString()));
        String v1_54 = new com.yunke.common.net.request.KeyValueBody().setKey("autoVerifyCountDay");
        String v2_48 = this.a;
        if (v2_48 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_48 = 0;
        }
        v0_1.add(v1_54.setValue(v2_48.editAutoAdd.getText().toString()));
        String v1_3 = new com.yunke.common.net.request.KeyValueBody().setKey("batchMsgCountDay");
        String v2_3 = this.a;
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        v0_1.add(v1_3.setValue(v2_3.editMessageMax.getText().toString()));
        String v1_7 = new com.yunke.common.net.request.KeyValueBody().setKey("batchMsgCountHour");
        String v2_9 = this.a;
        if (v2_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_9 = 0;
        }
        v0_1.add(v1_7.setValue(v2_9.editMessageBatch.getText().toString()));
        String v1_11 = new com.yunke.common.net.request.KeyValueBody().setKey("batchMsgIntervalLeft");
        String v2_15 = this.a;
        if (v2_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_15 = 0;
        }
        v0_1.add(v1_11.setValue(v2_15.editMessageTimeLeft.getText().toString()));
        String v1_15 = new com.yunke.common.net.request.KeyValueBody().setKey("batchMsgIntervalRight");
        String v2_21 = this.a;
        if (v2_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_21 = 0;
        }
        v0_1.add(v1_15.setValue(v2_21.editMessageTimeRight.getText().toString()));
        if (p6 == null) {
            com.yunke.common.net.request.KeyValueBody v6_3 = new com.yunke.common.net.request.KeyValueBody().setKey("assFriendCountHour");
            String v1_18 = this.a;
            if (v1_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_18 = 0;
            }
            v0_1.add(v6_3.setValue(v1_18.editAssfriendBatch.getText().toString()));
            com.yunke.common.net.request.KeyValueBody v6_7 = new com.yunke.common.net.request.KeyValueBody().setKey("assFriendIntervalLeft");
            String v1_24 = this.a;
            if (v1_24 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_24 = 0;
            }
            v0_1.add(v6_7.setValue(v1_24.editAssfriendTimeLeft.getText().toString()));
            com.yunke.common.net.request.KeyValueBody v6_11 = new com.yunke.common.net.request.KeyValueBody().setKey("assFriendIntervalRight");
            String v1_31 = this.a;
            if (v1_31 != null) {
                v3 = v1_31;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_1.add(v6_11.setValue(v3.editAssfriendTimeRight.getText().toString()));
        }
        return v0_1;
    }

    public final boolean d0(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "lefText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "rightText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        if ((!android.text.TextUtils.isEmpty(p2)) && ((!android.text.TextUtils.isEmpty(p3)) && ((Integer.parseInt(p2) > 0) && ((Integer.parseInt(p3) > 0) && (Integer.parseInt(p3) >= Integer.parseInt(p2)))))) {
            return 1;
        } else {
            int v2_4 = new StringBuilder();
            v2_4.append("*");
            v2_4.append(p4);
            v2_4.append("*内，请输入正确内容");
            com.yunke.common.util.a.b(this, v2_4.toString());
            return 0;
        }
    }

    public final boolean e0(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        if (!android.text.TextUtils.isEmpty(p3)) {
            int v3_1;
            int v3_6 = kotlin.text.StringsKt.toIntOrNull(p3);
            if (v3_6 == 0) {
                v3_1 = 0;
            } else {
                v3_1 = v3_6.intValue();
            }
            if (v3_1 > 0) {
                return 1;
            }
        }
        int v3_4 = new StringBuilder();
        v3_4.append("*");
        v3_4.append(p4);
        v3_4.append("*内，请输入正确内容");
        com.yunke.common.util.a.b(this, v3_4.toString());
        return 0;
    }

    public final boolean f0(String p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        if ((!android.text.TextUtils.isEmpty(p2)) && (Integer.parseInt(p2) <= p3)) {
            return 1;
        } else {
            int v2_3 = new StringBuilder();
            v2_3.append("*");
            v2_3.append(p4);
            v2_3.append("*内，超出最大范围");
            com.yunke.common.util.a.b(this, v2_3.toString());
            return 0;
        }
    }

    public final void g0()
    {
        String v0_0 = this.a;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v0_1 = v0_0.editAnalysisLeft.getText().toString();
        int v3_0 = this.a;
        if (v3_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        String v0_3;
        int v3_3 = v3_0.editAnalysisRight.getText().toString();
        String v0_2 = kotlin.text.StringsKt.toIntOrNull(v0_1);
        if (v0_2 == null) {
            v0_3 = 10;
        } else {
            v0_3 = v0_2.intValue();
        }
        int v3_5;
        int v3_4 = kotlin.text.StringsKt.toIntOrNull(v3_3);
        int v4 = 200;
        if (v3_4 == 0) {
            v3_5 = 200;
        } else {
            v3_5 = v3_4.intValue();
        }
        if (v3_5 <= 200) {
            v4 = v3_5;
        }
        int v8;
        if (v4 >= v0_3) {
            v8 = v4;
        } else {
            v8 = v0_3;
        }
        String v0_4 = this.a;
        if (v0_4 != null) {
            v1_0 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.editAnalysisRight.setText(String.valueOf(v8));
        com.yunke.common.utils.b0.s("key_chatting_analysis", com.yunke.util.GsonUtils.a.d(com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity.e(this.W().a(), 0, 0, v8, 3, 0)));
        return;
    }

    public final void h0()
    {
        String v0_0 = this.a;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v0_1 = v0_0.editAnalysisLeft.getText().toString();
        int v3_0 = this.a;
        if (v3_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        String v0_3;
        int v3_3 = v3_0.editAnalysisRight.getText().toString();
        String v0_2 = kotlin.text.StringsKt.toIntOrNull(v0_1);
        int v4 = 10;
        if (v0_2 == null) {
            v0_3 = 10;
        } else {
            v0_3 = v0_2.intValue();
        }
        int v3_5;
        int v3_4 = kotlin.text.StringsKt.toIntOrNull(v3_3);
        if (v3_4 == 0) {
            v3_5 = 100;
        } else {
            v3_5 = v3_4.intValue();
        }
        if (v0_3 >= 10) {
            v4 = v0_3;
        }
        int v7;
        if (v4 <= v3_5) {
            v7 = v4;
        } else {
            v7 = v3_5;
        }
        String v0_4 = this.a;
        if (v0_4 != null) {
            v1_0 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.editAnalysisLeft.setText(String.valueOf(v7));
        com.yunke.common.utils.b0.s("key_chatting_analysis", com.yunke.util.GsonUtils.a.d(com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity.e(this.W().a(), 0, v7, 0, 5, 0)));
        return;
    }

    public final void initLiveData()
    {
        this.W().d();
        this.W().e().observe(this, new com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity$initLiveData$1(this)));
        return;
    }

    protected void initView()
    {
        android.widget.EditText v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        v1_0.titleBar.D(new com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity$initView$1(this));
        android.widget.EditText v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v4_7;
        if (com.yunke.login.l0.A().x()) {
            v4_7 = 8;
        } else {
            v4_7 = 0;
        }
        v1_1.viewGroup.setVisibility(v4_7);
        android.widget.EditText v1_32 = this.a;
        if (v1_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_32 = 0;
        }
        android.widget.EditText v1_41 = v1_32.radioSend;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "binding.radioSend");
        void v0_10 = this.i0(2131232853, v1_41);
        android.widget.EditText v1_57 = v0_10.a;
        if (v1_57 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_57 = 0;
        }
        android.widget.EditText v1_72 = v1_57.radioNotSend;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_72, "binding.radioNotSend");
        void v0_11 = v0_10.i0(2131232853, v1_72);
        android.widget.EditText v1_80 = v0_11.a;
        if (v1_80 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_80 = 0;
        }
        android.widget.EditText v1_88 = v1_80.rbIsRepeat;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_88, "binding.rbIsRepeat");
        void v0_12 = v0_11.i0(2131232853, v1_88);
        android.widget.EditText v1_89 = v0_12.a;
        if (v1_89 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_89 = 0;
        }
        android.widget.EditText v1_90 = v1_89.rbNotRepeat;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_90, "binding.rbNotRepeat");
        void v0_13 = v0_12.i0(2131232853, v1_90);
        android.widget.EditText v1_91 = v0_13.a;
        if (v1_91 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_91 = 0;
        }
        android.widget.EditText v1_93 = v1_91.sbMain;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_93, "binding.sbMain");
        v0_13.n0("fl_main_window", v1_93);
        android.widget.EditText v1_94 = v0_13.a;
        if (v1_94 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_94 = 0;
        }
        android.widget.EditText v1_95 = v1_94.sbSnsLike;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_95, "binding.sbSnsLike");
        v0_13.n0("toggle_sns", v1_95);
        android.widget.EditText v1_96 = v0_13.a;
        if (v1_96 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_96 = 0;
        }
        android.widget.EditText v1_97 = v1_96.sbGroupAdd;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_97, "binding.sbGroupAdd");
        v0_13.n0("toggle_group_add_friend", v1_97);
        android.widget.EditText v1_98 = v0_13.a;
        if (v1_98 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_98 = 0;
        }
        android.widget.EditText v1_99 = v1_98.sbWordsArtLibrary;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_99, "binding.sbWordsArtLibrary");
        v0_13.n0("toggle_words_art_library", v1_99);
        android.widget.EditText v1_100 = v0_13.a;
        if (v1_100 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_100 = 0;
        }
        android.widget.EditText v1_101 = v1_100.sbSnsShare;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_101, "binding.sbSnsShare");
        v0_13.n0("key_sns_forwarding", v1_101);
        android.widget.EditText v1_2 = v0_13.a;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        android.widget.EditText v1_3 = v1_2.sbAddTime;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.sbAddTime");
        v0_13.n0("key_task_add_friend_interval_setting", v1_3);
        android.widget.EditText v1_4 = v0_13.a;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        android.widget.EditText v1_5 = v1_4.sbScriptLibrary;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "binding.sbScriptLibrary");
        v0_13.n0("key_script_library_window_setting", v1_5);
        android.widget.EditText v1_6 = v0_13.a;
        if (v1_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_6 = 0;
        }
        android.widget.EditText v1_7 = v1_6.sbMain;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "binding.sbMain");
        void v0_1 = v0_13.l0(v1_7, "fl_main_window");
        android.widget.EditText v1_8 = v0_1.a;
        if (v1_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_8 = 0;
        }
        android.widget.EditText v1_9 = v1_8.sbSnsLike;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "binding.sbSnsLike");
        void v0_2 = v0_1.l0(v1_9, "toggle_sns");
        android.widget.EditText v1_10 = v0_2.a;
        if (v1_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_10 = 0;
        }
        android.widget.EditText v1_11 = v1_10.sbGroupAdd;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_11, "binding.sbGroupAdd");
        void v0_3 = v0_2.l0(v1_11, "toggle_group_add_friend");
        android.widget.EditText v1_13 = v0_3.a;
        if (v1_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_13 = 0;
        }
        android.widget.EditText v1_14 = v1_13.sbWordsArtLibrary;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "binding.sbWordsArtLibrary");
        void v0_4 = v0_3.l0(v1_14, "toggle_words_art_library");
        android.widget.EditText v1_15 = v0_4.a;
        if (v1_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_15 = 0;
        }
        android.widget.EditText v1_16 = v1_15.sbSnsShare;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16, "binding.sbSnsShare");
        void v0_5 = v0_4.l0(v1_16, "key_sns_forwarding");
        android.widget.EditText v1_17 = v0_5.a;
        if (v1_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_17 = 0;
        }
        android.widget.EditText v1_18 = v1_17.sbAddTime;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_18, "binding.sbAddTime");
        void v0_6 = v0_5.l0(v1_18, "key_task_add_friend_interval_setting");
        android.widget.EditText v1_19 = v0_6.a;
        if (v1_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_19 = 0;
        }
        android.widget.EditText v1_20 = v1_19.sbScriptLibrary;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_20, "binding.sbScriptLibrary");
        void v0_7 = v0_6.l0(v1_20, "key_script_library_window_setting");
        android.widget.EditText v1_22 = v0_7.W().a();
        com.yunke.helper.ui.materialHome.m v2_1 = v0_7.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        v2_1.editAnalysisLeft.setText(String.valueOf(v1_22.g()));
        v2_1.editAnalysisRight.setText(String.valueOf(v1_22.f()));
        v2_1.rbIsRepeat.setChecked(v1_22.h());
        v2_1.rbNotRepeat.setChecked((v1_22.h() ^ 1));
        android.widget.EditText v1_26 = com.yunke.common.utils.b0.b("key_sns_forwarding_setting", 0);
        com.yunke.helper.ui.materialHome.m v2_4 = v0_7.a;
        if (v2_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_4 = 0;
        }
        v2_4.radioSend.setChecked(v1_26);
        com.yunke.helper.ui.materialHome.m v2_6 = v0_7.a;
        if (v2_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_6 = 0;
        }
        v2_6.radioNotSend.setChecked((v1_26 ^ 1));
        android.widget.EditText v1_28 = v0_7.a;
        if (v1_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_28 = 0;
        }
        android.widget.EditText v1_29 = v1_28.clNotSend;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_29, "binding.clNotSend");
        void v0_8 = v0_7.j0(v1_29, 0);
        android.widget.EditText v1_30 = v0_8.a;
        if (v1_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_30 = 0;
        }
        android.widget.EditText v1_31 = v1_30.clSend;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_31, "binding.clSend");
        void v0_9 = v0_8.j0(v1_31, 1);
        android.widget.EditText v1_33 = v0_9.a;
        if (v1_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_33 = 0;
        }
        int v3_8;
        if (android.text.TextUtils.isEmpty(v0_9.c)) {
            v3_8 = 8;
        } else {
            v3_8 = 0;
        }
        v1_33.groupEnterpriseFrequency.setVisibility(v3_8);
        android.widget.EditText v1_35 = v0_9.a;
        if (v1_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_35 = 0;
        }
        v1_35.slUpdate.setVisibility(8);
        android.widget.EditText v1_37 = v0_9.a;
        if (v1_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_37 = 0;
        }
        int v3_12;
        if (!com.yunke.helper.appwidget.glance.WidgetGate.INSTANCE.isSalesChampionChannel()) {
            v3_12 = 8;
        } else {
            v3_12 = 0;
        }
        v1_37.clWidgetEntry.setVisibility(v3_12);
        android.widget.EditText v1_39 = v0_9.a;
        if (v1_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_39 = 0;
        }
        v1_39.clWidgetEntry.setOnClickListener(new com.yunke.helper.ui.materialHome.h(v0_9));
        android.widget.EditText v1_42 = v0_9.a;
        if (v1_42 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_42 = 0;
        }
        int v3_17;
        v1_42.clAssistReplying.setOnClickListener(new com.yunke.helper.ui.materialHome.i(v0_9));
        v0_9.initLiveData();
        if (!com.yunke.common.net.PrivateDomainAddress.a.c()) {
            v3_17 = 8;
        } else {
            android.widget.EditText v1_46 = v0_9.a;
            if (v1_46 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_46 = 0;
            }
            v3_17 = 8;
            v1_46.clAssfriend.setVisibility(8);
        }
        android.widget.EditText v1_48 = v0_9.a;
        if (v1_48 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_48 = 0;
        }
        v1_48.tvAiEdit.setOnClickListener(v0_9);
        android.widget.EditText v1_50 = v0_9.a;
        if (v1_50 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_50 = 0;
        }
        v1_50.tvAddMaxEdit.setOnClickListener(v0_9);
        android.widget.EditText v1_52 = v0_9.a;
        if (v1_52 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_52 = 0;
        }
        v1_52.tvAddBatchEdit.setOnClickListener(v0_9);
        android.widget.EditText v1_54 = v0_9.a;
        if (v1_54 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_54 = 0;
        }
        v1_54.tvAddTimeEdit.setOnClickListener(v0_9);
        android.widget.EditText v1_56 = v0_9.a;
        if (v1_56 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_56 = 0;
        }
        v1_56.tvAutoAddEdit.setOnClickListener(v0_9);
        android.widget.EditText v1_59 = v0_9.a;
        if (v1_59 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_59 = 0;
        }
        v1_59.tvMessageMaxEdit.setOnClickListener(v0_9);
        android.widget.EditText v1_61 = v0_9.a;
        if (v1_61 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_61 = 0;
        }
        v1_61.tvMessageBatchEdit.setOnClickListener(v0_9);
        android.widget.EditText v1_63 = v0_9.a;
        if (v1_63 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_63 = 0;
        }
        v1_63.tvMessageTimeEdit.setOnClickListener(v0_9);
        android.widget.EditText v1_65 = v0_9.a;
        if (v1_65 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_65 = 0;
        }
        v1_65.tvAssfriendBatchEdit.setOnClickListener(v0_9);
        android.widget.EditText v1_67 = v0_9.a;
        if (v1_67 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_67 = 0;
        }
        v1_67.tvAssfriendTimeEdit.setOnClickListener(v0_9);
        android.widget.EditText v1_69 = v0_9.a;
        if (v1_69 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_69 = 0;
        }
        v1_69.slUpdate.setOnClickListener(v0_9);
        android.widget.EditText v1_71 = v0_9.a;
        if (v1_71 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_71 = 0;
        }
        v1_71.clIsRepeat.setOnClickListener(v0_9);
        android.widget.EditText v1_74 = v0_9.a;
        if (v1_74 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_74 = 0;
        }
        v1_74.clNotRepeat.setOnClickListener(v0_9);
        android.widget.EditText v1_77 = v0_9.W().b();
        androidx.constraintlayout.widget.ConstraintLayout v4_11 = v0_9.a;
        if (v4_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_11 = 0;
        }
        int v5_2;
        if (!android.text.TextUtils.isEmpty(v1_77)) {
            v5_2 = 0;
        } else {
            v5_2 = v3_17;
        }
        v4_11.clAssistReplying.setVisibility(v5_2);
        androidx.constraintlayout.widget.ConstraintLayout v4_13 = v0_9.a;
        if (v4_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_13 = 0;
        }
        int v5_3;
        if (!android.text.TextUtils.isEmpty(v1_77)) {
            v5_3 = 0;
        } else {
            v5_3 = v3_17;
        }
        v4_13.clAnalysis.setVisibility(v5_3);
        android.widget.EditText v1_79 = v0_9.a;
        if (v1_79 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_79 = 0;
        }
        v1_79.editAnalysisLeft.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.j(v0_9));
        android.widget.EditText v1_82 = v0_9.a;
        if (v1_82 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_82 = 0;
        }
        v1_82.editAnalysisRight.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.k(v0_9));
        android.widget.EditText v1_84 = v0_9.a;
        if (v1_84 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_84 = 0;
        }
        com.yunke.helper.ui.materialHome.m v2_16;
        v1_84.editAnalysisLeft.setOnEditorActionListener(new com.yunke.helper.ui.materialHome.l(v0_9));
        android.widget.EditText v1_86 = v0_9.a;
        if (v1_86 != null) {
            v2_16 = v1_86;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_16 = 0;
        }
        v2_16.editAnalysisRight.setOnEditorActionListener(new com.yunke.helper.ui.materialHome.m(v0_9));
        return;
    }

    public final void n0(String p7, com.kyleduo.switchbutton.SwitchButton p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        boolean v0_3 = com.yunke.common.utils.b0.b(p7, 1);
        int v2 = 8;
        com.yunke.helper.ui.databinding.ActivityHomeFloatWindowSettingBinding v4 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, "key_sns_forwarding")) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p7, "fl_main_window")) {
                androidx.constraintlayout.widget.ConstraintLayout v7_2 = this.a;
                if (v7_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v7_2 = 0;
                }
                String v1_1;
                if (!v0_3) {
                    v1_1 = 8;
                } else {
                    v1_1 = 0;
                }
                v7_2.clWindow.setVisibility(v1_1);
                androidx.constraintlayout.widget.ConstraintLayout v7_5 = this.W().b();
                if ((v7_5.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v7_5, "standard"))) {
                    androidx.constraintlayout.widget.ConstraintLayout v7_7 = this.a;
                    if (v7_7 != null) {
                        v4 = v7_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    if (v0_3) {
                        v2 = 0;
                    }
                    v4.clAnalysis.setVisibility(v2);
                }
            }
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v7_9 = this.a;
            if (v7_9 != null) {
                v4 = v7_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            if (v0_3) {
                v2 = 0;
            }
            v4.clSendSetting.setVisibility(v2);
        }
        p8.setChecked(v0_3);
        return;
    }

    public final void o0(boolean p4)
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityHomeFloatWindowSettingBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.editAddMax.setFocusable(p4);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvAddMaxEdit.setSelected(p4);
        android.widget.TextView v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.editAddBatch.setFocusable(p4);
        android.widget.TextView v0_21 = this.a;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.tvAddBatchEdit.setSelected(p4);
        android.widget.TextView v0_23 = this.a;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.editAssfriendBatch.setFocusable(p4);
        android.widget.TextView v0_25 = this.a;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.editAddSearchBatch.setFocusable(p4);
        android.widget.TextView v0_27 = this.a;
        if (v0_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_27 = 0;
        }
        v0_27.tvAddSearchBatchEdit.setSelected(p4);
        android.widget.TextView v0_29 = this.a;
        if (v0_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        v0_29.editAddTimeLeft.setFocusable(p4);
        android.widget.TextView v0_31 = this.a;
        if (v0_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_31 = 0;
        }
        v0_31.editAddTimeRight.setFocusable(p4);
        android.widget.TextView v0_33 = this.a;
        if (v0_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_33 = 0;
        }
        v0_33.tvAddTimeEdit.setSelected(p4);
        android.widget.TextView v0_36 = this.a;
        if (v0_36 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_36 = 0;
        }
        v0_36.editAutoAdd.setFocusable(p4);
        android.widget.TextView v0_38 = this.a;
        if (v0_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_38 = 0;
        }
        v0_38.tvAutoAddEdit.setSelected(p4);
        android.widget.TextView v0_40 = this.a;
        if (v0_40 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_40 = 0;
        }
        v0_40.editMessageTimeLeft.setFocusable(p4);
        android.widget.TextView v0_42 = this.a;
        if (v0_42 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_42 = 0;
        }
        v0_42.editMessageTimeRight.setFocusable(p4);
        android.widget.TextView v0_44 = this.a;
        if (v0_44 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_44 = 0;
        }
        v0_44.tvMessageTimeEdit.setSelected(p4);
        android.widget.TextView v0_46 = this.a;
        if (v0_46 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_46 = 0;
        }
        v0_46.editMessageBatch.setFocusable(p4);
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvMessageBatchEdit.setSelected(p4);
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.editMessageMax.setFocusable(p4);
        android.widget.TextView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.tvMessageMaxEdit.setSelected(p4);
        android.widget.TextView v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.editAssfriendBatch.setFocusable(p4);
        android.widget.TextView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvAssfriendBatchEdit.setSelected(p4);
        android.widget.TextView v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.editAssfriendTimeLeft.setFocusable(p4);
        android.widget.TextView v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.editAssfriendTimeRight.setFocusable(p4);
        android.widget.TextView v0_18 = this.a;
        if (v0_18 != null) {
            v1 = v0_18;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvAssfriendTimeEdit.setSelected(p4);
        return;
    }

    public void onClick(android.view.View p17)
    {
        android.widget.EditText v2_46;
        android.widget.EditText v1_0 = 0;
        if (p17 == null) {
            v2_46 = 0;
        } else {
            v2_46 = Integer.valueOf(p17.getId());
        }
        boolean v3_0 = this.a;
        if (!v3_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        boolean v3_6 = v3_0.slUpdate.getId();
        if ((v2_46 == null) || (v2_46.intValue() != v3_6)) {
            boolean v3_19 = this.a;
            if (!v3_19) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_19 = 0;
            }
            boolean v3_28 = v3_19.clIsRepeat.getId();
            if ((v2_46 == null) || (v2_46.intValue() != v3_28)) {
                boolean v3_29 = this.a;
                if (!v3_29) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_29 = 0;
                }
                boolean v3_31 = v3_29.clNotRepeat.getId();
                if ((v2_46 == null) || (v2_46.intValue() != v3_31)) {
                    android.widget.EditText v2_2 = this.a;
                    if (v2_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_2 = 0;
                    }
                    android.widget.EditText v2_5 = Integer.valueOf(v2_2.tvAiEdit.getId());
                    boolean v3_1 = this.a;
                    if (!v3_1) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_1 = 0;
                    }
                    int v6_0 = kotlin.TuplesKt.to(v2_5, v3_1.editAiContent);
                    android.widget.EditText v2_6 = this.a;
                    if (v2_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_6 = 0;
                    }
                    android.widget.EditText v2_9 = Integer.valueOf(v2_6.tvAddMaxEdit.getId());
                    boolean v3_4 = this.a;
                    if (!v3_4) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_4 = 0;
                    }
                    kotlin.TuplesKt.to(v2_9, v3_4.editAddMax);
                    android.widget.EditText v2_10 = this.a;
                    if (v2_10 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_10 = 0;
                    }
                    android.widget.EditText v2_13 = Integer.valueOf(v2_10.tvAddBatchEdit.getId());
                    boolean v3_7 = this.a;
                    if (!v3_7) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_7 = 0;
                    }
                    kotlin.TuplesKt.to(v2_13, v3_7.editAddBatch);
                    android.widget.EditText v2_14 = this.a;
                    if (v2_14 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_14 = 0;
                    }
                    android.widget.EditText v2_17 = Integer.valueOf(v2_14.tvAddTimeEdit.getId());
                    boolean v3_9 = this.a;
                    if (!v3_9) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_9 = 0;
                    }
                    kotlin.TuplesKt.to(v2_17, v3_9.editAddTimeLeft);
                    android.widget.EditText v2_18 = this.a;
                    if (v2_18 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_18 = 0;
                    }
                    android.widget.EditText v2_21 = Integer.valueOf(v2_18.tvAutoAddEdit.getId());
                    boolean v3_11 = this.a;
                    if (!v3_11) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_11 = 0;
                    }
                    kotlin.TuplesKt.to(v2_21, v3_11.editAutoAdd);
                    android.widget.EditText v2_22 = this.a;
                    if (v2_22 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_22 = 0;
                    }
                    android.widget.EditText v2_25 = Integer.valueOf(v2_22.tvMessageMaxEdit.getId());
                    boolean v3_13 = this.a;
                    if (!v3_13) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_13 = 0;
                    }
                    kotlin.TuplesKt.to(v2_25, v3_13.editMessageMax);
                    android.widget.EditText v2_26 = this.a;
                    if (v2_26 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_26 = 0;
                    }
                    android.widget.EditText v2_29 = Integer.valueOf(v2_26.tvMessageBatchEdit.getId());
                    boolean v3_15 = this.a;
                    if (!v3_15) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_15 = 0;
                    }
                    kotlin.TuplesKt.to(v2_29, v3_15.editMessageBatch);
                    android.widget.EditText v2_30 = this.a;
                    if (v2_30 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_30 = 0;
                    }
                    android.widget.EditText v2_33 = Integer.valueOf(v2_30.tvMessageTimeEdit.getId());
                    boolean v3_17 = this.a;
                    if (!v3_17) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_17 = 0;
                    }
                    kotlin.TuplesKt.to(v2_33, v3_17.editMessageTimeLeft);
                    android.widget.EditText v2_34 = this.a;
                    if (v2_34 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_34 = 0;
                    }
                    android.widget.EditText v2_37 = Integer.valueOf(v2_34.tvAssfriendBatchEdit.getId());
                    boolean v3_20 = this.a;
                    if (!v3_20) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_20 = 0;
                    }
                    kotlin.TuplesKt.to(v2_37, v3_20.editAssfriendBatch);
                    android.widget.EditText v2_38 = this.a;
                    if (v2_38 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_38 = 0;
                    }
                    android.widget.EditText v2_41 = Integer.valueOf(v2_38.tvAssfriendTimeEdit.getId());
                    boolean v3_22 = this.a;
                    if (!v3_22) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_22 = 0;
                    }
                    boolean v3_24;
                    android.widget.EditText v2_43 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v6_0, kotlin.TuplesKt.to(v2_41, v3_22.editAssfriendTimeLeft)}));
                    if (p17 == null) {
                        v3_24 = 0;
                    } else {
                        v3_24 = Integer.valueOf(p17.getId());
                    }
                    android.widget.EditText v2_45 = ((android.widget.EditText) v2_43.get(v3_24));
                    if ((v2_45 != null) && ((p17 != null) && (p17.isSelected() == 1))) {
                        v1_0 = v2_45;
                    }
                    if (v1_0 != null) {
                        this.p0(v1_0);
                    }
                    return;
                }
            }
            android.widget.EditText v2_48 = this.a;
            if (v2_48 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_48 = 0;
            }
            android.widget.EditText v2_50 = v2_48.rbIsRepeat;
            boolean v3_32 = p17.getId();
            int v6_2 = this.a;
            if (v6_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_2 = 0;
            }
            boolean v3_33;
            if (v3_32 != v6_2.clIsRepeat.getId()) {
                v3_33 = 0;
            } else {
                v3_33 = 1;
            }
            v2_50.setChecked(v3_33);
            android.widget.EditText v2_51 = this.a;
            if (v2_51 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_51 = 0;
            }
            android.widget.EditText v2_52 = v2_51.rbNotRepeat;
            boolean v3_34 = p17.getId();
            int v6_5 = this.a;
            if (v6_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_5 = 0;
            }
            boolean v3_35;
            if (v3_34 != v6_5.clNotRepeat.getId()) {
                v3_35 = 0;
            } else {
                v3_35 = 1;
            }
            v2_52.setChecked(v3_35);
            com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity v8 = this.W().a();
            android.widget.EditText v2_54 = p17.getId();
            boolean v3_36 = this.a;
            if (v3_36) {
                v1_0 = v3_36;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            kotlin.Pair v9;
            if (v2_54 != v1_0.clIsRepeat.getId()) {
                v9 = 0;
            } else {
                v9 = 1;
            }
            com.yunke.common.utils.b0.s("key_chatting_analysis", com.yunke.util.GsonUtils.a.d(com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity.e(v8, v9, 0, 0, 6, 0)));
            return;
        } else {
            this.r0(android.text.TextUtils.isEmpty(this.c));
            return;
        }
    }

    public final void p0(android.widget.EditText p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        p5.requestFocus();
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.ui.materialHome.e(p5, this), 200);
        return;
    }

    public final void r0(boolean p10)
    {
        try {
            java.util.ArrayList v3_1 = new java.util.ArrayList();
            String v4_2 = ((com.yunke.repository.db.table.FunctionalFrequencyModel) this.W().e().getValue());
        } catch (Exception) {
            com.yunke.common.util.a.b(this, "请输入正确内容");
            return;
        }
        if (v4_2 != null) {
            String v4_14 = v4_2.getFrequencyUnified();
            if (v4_14 != null) {
                if (v4_14.intValue() == 0) {
                    String v4_16 = this.a;
                    com.yunke.helper.ui.databinding.ActivityHomeFloatWindowSettingBinding v5 = 0;
                    if (v4_16 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_16 = 0;
                    }
                    if (this.e0(v4_16.editAddMax.getText().toString(), "主动加好友")) {
                        String v4_21 = this.a;
                        if (v4_21 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v4_21 = 0;
                        }
                        if (this.e0(v4_21.editAddBatch.getText().toString(), "主动加好友")) {
                            String v4_26 = this.a;
                            if (v4_26 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v4_26 = 0;
                            }
                            if (this.e0(v4_26.editAddSearchBatch.getText().toString(), "主动加好友")) {
                                String v4_31 = this.a;
                                if (v4_31 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v4_31 = 0;
                                }
                                String v4_35 = v4_31.editAddTimeLeft.getText().toString();
                                int v7_39 = this.a;
                                if (v7_39 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_39 = 0;
                                }
                                if (this.d0(v4_35, v7_39.editAddTimeRight.getText().toString(), "主动加好友")) {
                                    String v4_37 = this.a;
                                    if (v4_37 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v4_37 = 0;
                                    }
                                    if (this.e0(v4_37.editAutoAdd.getText().toString(), "自动验证好友")) {
                                        String v4_43 = this.a;
                                        if (v4_43 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v4_43 = 0;
                                        }
                                        String v4_46 = v4_43.editMessageTimeLeft.getText().toString();
                                        int v7_0 = this.a;
                                        if (v7_0 == 0) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v7_0 = 0;
                                        }
                                        if (this.d0(v4_46, v7_0.editMessageTimeRight.getText().toString(), "群发消息")) {
                                            String v4_3 = this.a;
                                            if (v4_3 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v4_3 = 0;
                                            }
                                            if (this.e0(v4_3.editMessageMax.getText().toString(), "群发消息")) {
                                                String v4_8 = this.a;
                                                if (v4_8 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v4_8 = 0;
                                                }
                                                if (this.e0(v4_8.editMessageBatch.getText().toString(), "群发消息")) {
                                                    if (p10 == null) {
                                                        int v7_4 = this.a;
                                                        if (v7_4 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v7_4 = 0;
                                                        }
                                                        if (this.e0(v7_4.editAssfriendBatch.getText().toString(), "关联好友")) {
                                                            int v7_9 = this.a;
                                                            if (v7_9 == 0) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                v7_9 = 0;
                                                            }
                                                            int v7_12 = v7_9.editAssfriendTimeLeft.getText().toString();
                                                            int v8_0 = this.a;
                                                            if (v8_0 == 0) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                v8_0 = 0;
                                                            }
                                                            if (!this.d0(v7_12, v8_0.editAssfriendTimeRight.getText().toString(), "关联好友")) {
                                                                return;
                                                            }
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    int v7_14 = this.a;
                                                    if (v7_14 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v7_14 = 0;
                                                    }
                                                    if (this.f0(v7_14.editAddMax.getText().toString(), 200, "主动加好友")) {
                                                        int v7_19 = this.a;
                                                        if (v7_19 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v7_19 = 0;
                                                        }
                                                        if (this.f0(v7_19.editAddBatch.getText().toString(), 30, "主动加好友")) {
                                                            int v7_24 = this.a;
                                                            if (v7_24 == 0) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                v7_24 = 0;
                                                            }
                                                            if (this.f0(v7_24.editAddSearchBatch.getText().toString(), 60, "主动加好友")) {
                                                                int v7_29 = this.a;
                                                                if (v7_29 == 0) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    v7_29 = 0;
                                                                }
                                                                if (this.f0(v7_29.editAddTimeLeft.getText().toString(), 9999, "主动加好友")) {
                                                                    int v7_34 = this.a;
                                                                    if (v7_34 == 0) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                        v7_34 = 0;
                                                                    }
                                                                    if (this.f0(v7_34.editAddTimeRight.getText().toString(), 9999, "主动加好友")) {
                                                                        int v2_2 = this.a;
                                                                        if (v2_2 == 0) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                            v2_2 = 0;
                                                                        }
                                                                        if (this.f0(v2_2.editAutoAdd.getText().toString(), 180, "自动验证好友")) {
                                                                            boolean v0_2 = this.a;
                                                                            if (!v0_2) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v0_2 = 0;
                                                                            }
                                                                            if (this.f0(v0_2.editMessageTimeLeft.getText().toString(), 9999, "群发消息")) {
                                                                                boolean v0_7 = this.a;
                                                                                if (!v0_7) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                    v0_7 = 0;
                                                                                }
                                                                                if (this.f0(v0_7.editMessageTimeRight.getText().toString(), 9999, "群发消息")) {
                                                                                    boolean v0_12 = this.a;
                                                                                    if (!v0_12) {
                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                        v0_12 = 0;
                                                                                    }
                                                                                    int v2_6;
                                                                                    String vtmp70 = v0_12.editMessageMax.getText().toString();
                                                                                    if (p10 == null) {
                                                                                        v2_6 = 5000;
                                                                                    } else {
                                                                                        v2_6 = 10000;
                                                                                    }
                                                                                    if (this.f0(vtmp70, v2_6, "群发消息")) {
                                                                                        boolean v0_17 = this.a;
                                                                                        if (!v0_17) {
                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                            v0_17 = 0;
                                                                                        }
                                                                                        int v2_7;
                                                                                        String vtmp73 = v0_17.editMessageBatch.getText().toString();
                                                                                        if (p10 == null) {
                                                                                            v2_7 = 800;
                                                                                        } else {
                                                                                            v2_7 = 2000;
                                                                                        }
                                                                                        if (this.f0(vtmp73, v2_7, "群发消息")) {
                                                                                            if (p10 == null) {
                                                                                                boolean v0_22 = this.a;
                                                                                                if (!v0_22) {
                                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                                    v0_22 = 0;
                                                                                                }
                                                                                                if (this.f0(v0_22.editAssfriendBatch.getText().toString(), 50, "关联好友")) {
                                                                                                    boolean v0_27 = this.a;
                                                                                                    if (!v0_27) {
                                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                                        v0_27 = 0;
                                                                                                    }
                                                                                                    if (this.f0(v0_27.editAssfriendTimeLeft.getText().toString(), 9999, "关联好友")) {
                                                                                                        boolean v0_32 = this.a;
                                                                                                        if (v0_32) {
                                                                                                            v5 = v0_32;
                                                                                                        } else {
                                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                                        }
                                                                                                        if (!this.f0(v5.editAssfriendTimeRight.getText().toString(), 9999, "关联好友")) {
                                                                                                            return;
                                                                                                        }
                                                                                                    } else {
                                                                                                        return;
                                                                                                    }
                                                                                                } else {
                                                                                                    return;
                                                                                                }
                                                                                            }
                                                                                            v3_1.addAll(this.V(p10));
                                                                                        } else {
                                                                                            return;
                                                                                        }
                                                                                    } else {
                                                                                        return;
                                                                                    }
                                                                                } else {
                                                                                    return;
                                                                                }
                                                                            } else {
                                                                                return;
                                                                            }
                                                                        } else {
                                                                            return;
                                                                        }
                                                                    } else {
                                                                        return;
                                                                    }
                                                                } else {
                                                                    return;
                                                                }
                                                            } else {
                                                                return;
                                                            }
                                                        } else {
                                                            return;
                                                        }
                                                    } else {
                                                        return;
                                                    }
                                                }
                                            } else {
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            } else {
            }
        }
        if (!v3_1.isEmpty()) {
            com.yunke.common.net.d.witchNewWxz().F2(v3_1).enqueue(new com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity$updateFunctionalFrequency$1(this));
            return;
        } else {
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityHomeFloatWindowSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…atWindowSettingActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
