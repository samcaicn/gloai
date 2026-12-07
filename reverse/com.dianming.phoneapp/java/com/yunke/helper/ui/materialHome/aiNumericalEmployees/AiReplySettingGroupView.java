package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiReplySettingGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int d = 8;
    private final java.util.List a;
    private com.yunke.helper.ui.databinding.ViewAiReplyTimeChooseItemBinding b;
    private int c;

    static AiReplySettingGroupView()
    {
        return;
    }

    public AiReplySettingGroupView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        super.a = kotlin.collections.CollectionsKt.listOf(new String[] {"5分钟", "10分钟", "15分钟"}));
        super.c = -1;
        super.initView();
        return;
    }

    public synthetic AiReplySettingGroupView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView.m(p0, p1, p2);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView.j(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView.l(p0, p1);
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView.k(p0, p1);
        return;
    }

    public static synthetic void f(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView.i(p0, p1);
        return;
    }

    private final void g(boolean p10)
    {
        String v0_0 = this.b;
        android.widget.EditText v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.helper.ui.databinding.ViewAiReplyTimeChooseItemBinding v3_0 = v0_0.et04.getText().toString();
        if (!android.text.TextUtils.isEmpty(v3_0)) {
            String v0_2 = kotlin.text.StringsKt.replace$default(v3_0, "分钟", "", 0, 4, 0);
            com.yunke.helper.ui.databinding.ViewAiReplyTimeChooseItemBinding v3_1 = this.b;
            if (v3_1 != null) {
                v1_0 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.widget.EditText v1_1 = v1_0.et04;
            if (p10 != null) {
                StringBuilder v10_2 = new StringBuilder();
                v10_2.append(v0_2);
                v10_2.append("分钟");
                v0_2 = v10_2.toString();
            }
            v1_1.setText(v0_2);
            return;
        } else {
            return;
        }
    }

    private final int h(int p3)
    {
        if (p3 == 5) {
            return 0;
        } else {
            if (p3 == 10) {
                return 1;
            } else {
                if (p3 == 15) {
                    return 2;
                } else {
                    android.widget.EditText v0_1 = this.b;
                    if (v0_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_1 = 0;
                    }
                    android.widget.EditText v0_3 = v0_1.et04;
                    StringBuilder v1_1 = new StringBuilder();
                    v1_1.append(p3);
                    v1_1.append("分钟");
                    v0_3.setText(v1_1.toString());
                    return 3;
                }
            }
        }
    }

    private static final void i(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        int v3_4 = p2.b;
        com.yunke.helper.ui.databinding.ViewAiReplyTimeChooseItemBinding v0 = 0;
        if (v3_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        v3_4.et04.clearFocus();
        int v3_1 = p2.b;
        if (v3_1 != 0) {
            v0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        p2.n(v0.cl01.getId());
        return;
    }

    private final void initView()
    {
        android.widget.EditText v0_1 = com.yunke.helper.ui.databinding.ViewAiReplyTimeChooseItemBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(context), this, true)");
        this.b = v0_1;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.s0 v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.cl01.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.o0(this));
        android.widget.EditText v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.cl02.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.p0(this));
        android.widget.EditText v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.cl03.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.q0(this));
        android.widget.EditText v0_8 = this.b;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.cl04.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.r0(this));
        android.widget.EditText v0_10 = this.b;
        if (v0_10 != null) {
            v1_0 = v0_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.et04.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.s0(this));
        return;
    }

    private static final void j(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        int v3_5 = p2.b;
        com.yunke.helper.ui.databinding.ViewAiReplyTimeChooseItemBinding v0 = 0;
        if (v3_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.et04.clearFocus();
        void v2_1 = p2.g(1);
        int v3_2 = v2_1.b;
        if (v3_2 != 0) {
            v0 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_1.n(v0.cl02.getId());
        return;
    }

    private static final void k(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        int v3_5 = p2.b;
        com.yunke.helper.ui.databinding.ViewAiReplyTimeChooseItemBinding v0 = 0;
        if (v3_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.et04.clearFocus();
        void v2_1 = p2.g(1);
        int v3_2 = v2_1.b;
        if (v3_2 != 0) {
            v0 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_1.n(v0.cl03.getId());
        return;
    }

    private static final void l(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        int v3_5 = p2.b;
        com.yunke.helper.ui.databinding.ViewAiReplyTimeChooseItemBinding v0 = 0;
        if (v3_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.et04.requestFocus();
        void v2_1 = p2.g(1);
        int v3_2 = v2_1.b;
        if (v3_2 != 0) {
            v0 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_1.n(v0.cl04.getId());
        return;
    }

    private static final void m(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView p0, android.view.View p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (p2) {
            int v1_3 = p0.b;
            if (v1_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            p0.n(v1_3.cl04.getId());
            p0.g(0);
        }
        return;
    }

    private final int n(int p11)
    {
        java.util.List v2_0 = this.b;
        java.util.List v3_0 = 0;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        java.util.List v2_3 = v2_0.cl01;
        java.util.List v5_0 = this.b;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        java.util.List v5_1 = v5_0.cl02;
        int v6_1 = this.b;
        if (v6_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_1 = 0;
        }
        int v6_2 = v6_1.cl03;
        int v7_1 = this.b;
        if (v7_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_1 = 0;
        }
        java.util.List v2_2 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v2_3, v5_1, v6_2, v7_1.cl04}));
        java.util.List v5_2 = this.b;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        java.util.List v5_3 = v5_2.tv01;
        int v6_3 = this.b;
        if (v6_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_3 = 0;
        }
        int v6_4 = v6_3.tv02;
        int v7_3 = this.b;
        if (v7_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_3 = 0;
        }
        int v7_4 = v7_3.tv03;
        android.widget.ImageView v8_4 = this.b;
        if (v8_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_4 = 0;
        }
        android.widget.ImageView v8_5 = v8_4.et04;
        com.yunke.helper.ui.databinding.ViewAiReplyTimeChooseItemBinding v9_1 = new android.widget.TextView[4];
        v9_1[0] = v5_3;
        v9_1[1] = v6_4;
        v9_1[2] = v7_4;
        v9_1[3] = v8_5;
        java.util.List v5_6 = kotlin.collections.CollectionsKt.listOf(v9_1);
        int v6_5 = this.b;
        if (v6_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_5 = 0;
        }
        int v6_6 = v6_5.iv01;
        int v7_5 = this.b;
        if (v7_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_5 = 0;
        }
        int v7_6 = v7_5.iv02;
        android.widget.ImageView v8_6 = this.b;
        if (v8_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_6 = 0;
        }
        android.widget.ImageView v8_7 = v8_6.iv03;
        com.yunke.helper.ui.databinding.ViewAiReplyTimeChooseItemBinding v9_2 = this.b;
        if (v9_2 != null) {
            v3_0 = v9_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v3_3 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v6_6, v7_6, v8_7, v3_0.iv04}));
        int v4_1 = v2_2.size();
        int v6_0 = 0;
        while (v6_0 < v4_1) {
            int v7_10;
            if (((androidx.constraintlayout.widget.ConstraintLayout) v2_2.get(v6_0)).getId() != p11) {
                v7_10 = 0;
            } else {
                this.c = v6_0;
                v7_10 = 1;
            }
            int v7_0;
            ((androidx.constraintlayout.widget.ConstraintLayout) v2_2.get(v6_0)).setSelected(v7_10);
            ((android.widget.TextView) v5_6.get(v6_0)).setSelected(v7_10);
            android.widget.ImageView v8_2 = v3_3.get(v6_0);
            if (v7_10 == 0) {
                v7_0 = 8;
            } else {
                v7_0 = 0;
            }
            ((android.widget.ImageView) v8_2).setVisibility(v7_0);
            v6_0++;
        }
        return this.c;
    }

    private final void p()
    {
        android.widget.EditText v0_0 = this.b;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvTitle.setText("更新时间");
        android.widget.EditText v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tv01.setText(((CharSequence) this.a.get(0)));
        android.widget.EditText v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tv02.setText(((CharSequence) this.a.get(1)));
        android.widget.EditText v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tv03.setText(((CharSequence) this.a.get(2)));
        android.widget.EditText v0_7 = this.b;
        if (v0_7 != null) {
            v1_0 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.et04.setText("");
        return;
    }

    public final int getChooseId()
    {
        int v0_8;
        int v0_0 = this.c;
        if (v0_0 != 0) {
            if (v0_0 != 1) {
                if (v0_0 != 2) {
                    if (v0_0 == 3) {
                        int v0_2 = this.b;
                        if (v0_2 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_2 = 0;
                        }
                        String v3 = v0_2.et04.getText().toString();
                        if (!android.text.TextUtils.isEmpty(v3)) {
                            int v0_7 = kotlin.text.StringsKt.toIntOrNull(kotlin.text.StringsKt.replace$default(v3, "分钟", "", 0, 4, 0));
                            if (v0_7 != 0) {
                                v0_8 = v0_7.intValue();
                                int v1_1 = this.c;
                                int v2_1 = new StringBuilder();
                                v2_1.append(v1_1);
                                v2_1.append("----");
                                v2_1.append(v0_8);
                                com.yunke.util.j.a("getChooseId", v2_1.toString());
                                return v0_8;
                            }
                        }
                    }
                    v0_8 = -1;
                } else {
                    v0_8 = 15;
                }
            } else {
                v0_8 = 10;
            }
        } else {
            v0_8 = 5;
        }
        v1_1 = this.c;
        v2_1 = new StringBuilder();
        v2_1.append(v1_1);
        v2_1.append("----");
        v2_1.append(v0_8);
        com.yunke.util.j.a("getChooseId", v2_1.toString());
        return v0_8;
    }

    public final void o(int p3, boolean p4)
    {
        if (p4 != 0) {
            this.p();
        }
        int v3_7 = this.h(p3);
        int v4_1 = 0;
        if (v3_7 == 0) {
            int v3_13 = this.b;
            if (v3_13 != 0) {
                v4_1 = v3_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.n(v4_1.cl01.getId());
            return;
        } else {
            if (v3_7 == 1) {
                int v3_3 = this.b;
                if (v3_3 != 0) {
                    v4_1 = v3_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                this.n(v4_1.cl02.getId());
                return;
            } else {
                if (v3_7 == 2) {
                    int v3_6 = this.b;
                    if (v3_6 != 0) {
                        v4_1 = v3_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    this.n(v4_1.cl03.getId());
                    return;
                } else {
                    if (v3_7 == 3) {
                        int v3_10 = this.b;
                        if (v3_10 != 0) {
                            v4_1 = v3_10;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        this.n(v4_1.cl04.getId());
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }
}
