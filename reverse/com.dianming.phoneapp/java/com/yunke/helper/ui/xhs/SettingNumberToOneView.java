package com.yunke.helper.ui.xhs;
public final class SettingNumberToOneView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int f = 8;
    private final java.util.List a;
    private com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding b;
    private int c;
    private boolean d;
    private android.view.ViewTreeObserver$OnGlobalLayoutListener e;

    static SettingNumberToOneView()
    {
        return;
    }

    public SettingNumberToOneView(android.content.Context p3, android.util.AttributeSet p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        super(p3, p4);
        super.a = kotlin.collections.CollectionsKt.listOf(new String[] {"500", "1000", "2000", "3000"}));
        super.c = -1;
        super.initView();
        return;
    }

    public synthetic SettingNumberToOneView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.xhs.SettingNumberToOneView p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.SettingNumberToOneView.o(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.xhs.SettingNumberToOneView p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.SettingNumberToOneView.n(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.xhs.SettingNumberToOneView p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.SettingNumberToOneView.p(p0, p1);
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.xhs.SettingNumberToOneView p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.SettingNumberToOneView.m(p0, p1);
        return;
    }

    public static synthetic void f(android.view.View p0, com.yunke.helper.ui.xhs.SettingNumberToOneView p1)
    {
        com.yunke.helper.ui.xhs.SettingNumberToOneView.r(p0, p1);
        return;
    }

    public static synthetic void g(com.yunke.helper.ui.xhs.SettingNumberToOneView p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.SettingNumberToOneView.l(p0, p1);
        return;
    }

    public static synthetic void h(com.yunke.helper.ui.xhs.SettingNumberToOneView p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.xhs.SettingNumberToOneView.q(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding i(com.yunke.helper.ui.xhs.SettingNumberToOneView p0)
    {
        return p0.b;
    }

    private final void initView()
    {
        android.widget.EditText v0_1 = com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(context), this, true)");
        this.b = v0_1;
        com.yunke.helper.ui.xhs.SettingNumberToOneView$initView$7 v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.cl01.setOnClickListener(new com.yunke.helper.ui.xhs.b(this));
        android.widget.EditText v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.cl02.setOnClickListener(new com.yunke.helper.ui.xhs.c(this));
        android.widget.EditText v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.cl03.setOnClickListener(new com.yunke.helper.ui.xhs.d(this));
        android.widget.EditText v0_8 = this.b;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.cl05.setOnClickListener(new com.yunke.helper.ui.xhs.e(this));
        android.widget.EditText v0_10 = this.b;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.cl04.setOnClickListener(new com.yunke.helper.ui.xhs.f(this));
        android.widget.EditText v0_12 = this.b;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.et04.setOnFocusChangeListener(new com.yunke.helper.ui.xhs.g(this));
        android.widget.EditText v0_14 = this.b;
        if (v0_14 != null) {
            v1_0 = v0_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.et04.addTextChangedListener(new com.yunke.helper.ui.xhs.SettingNumberToOneView$initView$7(this));
        return;
    }

    private final int j(int p2)
    {
        if (p2 == 500) {
            return 0;
        } else {
            if (p2 == 1000) {
                return 1;
            } else {
                if (p2 == 2000) {
                    return 2;
                } else {
                    if (p2 == 3000) {
                        return 3;
                    } else {
                        return 4;
                    }
                }
            }
        }
    }

    private final void k()
    {
        android.widget.EditText v0_4 = this.getContext().getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((android.view.inputmethod.InputMethodManager) v0_4).hideSoftInputFromWindow(this.getWindowToken(), 0);
        android.widget.EditText v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.et04.clearFocus();
        return;
    }

    private static final void l(com.yunke.helper.ui.xhs.SettingNumberToOneView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        void v0_1 = p0.k();
        int v1_2 = v0_1.b;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        v0_1.s(v1_2.cl01.getId());
        return;
    }

    private static final void m(com.yunke.helper.ui.xhs.SettingNumberToOneView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        void v0_1 = p0.k();
        int v1_2 = v0_1.b;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        v0_1.s(v1_2.cl02.getId());
        return;
    }

    private static final void n(com.yunke.helper.ui.xhs.SettingNumberToOneView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        void v0_1 = p0.k();
        int v1_2 = v0_1.b;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        v0_1.s(v1_2.cl03.getId());
        return;
    }

    private static final void o(com.yunke.helper.ui.xhs.SettingNumberToOneView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        void v0_1 = p0.k();
        int v1_2 = v0_1.b;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        v0_1.s(v1_2.cl05.getId());
        return;
    }

    private static final void p(com.yunke.helper.ui.xhs.SettingNumberToOneView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        android.widget.EditText v0_1 = p0.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.et04.requestFocus();
        return;
    }

    private static final void q(com.yunke.helper.ui.xhs.SettingNumberToOneView p5, android.view.View p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        int v6_2 = 0;
        if (p7 == null) {
            com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding v7_7 = p5.b;
            if (v7_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_7 = 0;
            }
            com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding v7_4 = v7_7.et04.getText().toString();
            if (android.text.TextUtils.isEmpty(v7_4)) {
                com.yunke.util.j.a("Setting", "输入框内容为空，不做处理");
                return;
            } else {
                int v1_2 = kotlin.text.StringsKt.toIntOrNull(v7_4);
                if (v1_2 == 0) {
                    String v5_3 = new StringBuilder();
                    v5_3.append("输入内容 \'");
                    v5_3.append(v7_4);
                    v5_3.append("\' 不是有效数字，不清空输入框");
                    com.yunke.util.j.a("Setting", v5_3.toString());
                    return;
                } else {
                    com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding v7_6 = p5.a.indexOf(v1_2.toString());
                    if (v7_6 == -1) {
                        String v5_6 = new StringBuilder();
                        v5_6.append("输入值 ");
                        v5_6.append(v1_2);
                        v5_6.append(" 不在预设列表中，不清空输入框");
                        com.yunke.util.j.a("Setting", v5_6.toString());
                        return;
                    } else {
                        StringBuilder v3_2 = p5.b;
                        if (v3_2 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_2 = 0;
                        }
                        v3_2.et04.setText("");
                        StringBuilder v3_5 = new StringBuilder();
                        v3_5.append("清空");
                        v3_5.append(v7_6);
                        com.yunke.util.j.a("Setting", v3_5.toString());
                        com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding v7_9 = v1_2.intValue();
                        if (v7_9 == 500) {
                            com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding v7_10 = p5.b;
                            if (v7_10 != null) {
                                v6_2 = v7_10;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            p5.s(v6_2.cl01.getId());
                            return;
                        } else {
                            if (v7_9 == 1000) {
                                com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding v7_11 = p5.b;
                                if (v7_11 != null) {
                                    v6_2 = v7_11;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                p5.s(v6_2.cl02.getId());
                                return;
                            } else {
                                if (v7_9 == 2000) {
                                    com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding v7_13 = p5.b;
                                    if (v7_13 != null) {
                                        v6_2 = v7_13;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    p5.s(v6_2.cl03.getId());
                                    return;
                                } else {
                                    if (v7_9 == 3000) {
                                        com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding v7_1 = p5.b;
                                        if (v7_1 != null) {
                                            v6_2 = v7_1;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        p5.s(v6_2.cl05.getId());
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding v7_3 = p5.b;
            if (v7_3 != null) {
                v6_2 = v7_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            p5.s(v6_2.cl04.getId());
            return;
        }
    }

    private static final void r(android.view.View p4, com.yunke.helper.ui.xhs.SettingNumberToOneView p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        String v0_4 = new android.graphics.Rect();
        p4.getWindowVisibleDisplayFrame(v0_4);
        int v2 = 1;
        if ((p4.getHeight() - v0_4.bottom) <= ((int) android.util.TypedValue.applyDimension(1, 1120403456, p5.getResources().getDisplayMetrics()))) {
            v2 = 0;
        }
        if ((p5.d) && (v2 == 0)) {
            com.yunke.util.j.a("Setting", "键盘已隐藏");
            android.widget.EditText v4_4 = p5.b;
            com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding v1_3 = 0;
            if (v4_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_4 = 0;
            }
            if (v4_4.et04.hasFocus()) {
                com.yunke.util.j.a("Setting", "et04 仍然有焦点，强制失去焦点");
                android.widget.EditText v4_8 = p5.b;
                if (v4_8 != null) {
                    v1_3 = v4_8;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v1_3.et04.clearFocus();
            }
        }
        p5.d = v2;
        return;
    }

    private final int s(int p12)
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
        int v7_5 = this.b;
        if (v7_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_5 = 0;
        }
        int v7_6 = v7_5.cl05;
        android.widget.ImageView v8_6 = this.b;
        if (v8_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_6 = 0;
        }
        java.util.List v2_2 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v2_3, v5_1, v6_2, v7_6, v8_6.cl04}));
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
        int v7_7 = this.b;
        if (v7_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_7 = 0;
        }
        int v7_8 = v7_7.tv03;
        android.widget.ImageView v8_8 = this.b;
        if (v8_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_8 = 0;
        }
        android.widget.ImageView v8_9 = v8_8.tv05;
        android.widget.ImageView v9_0 = this.b;
        if (v9_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_0 = 0;
        }
        android.widget.ImageView v9_1 = v9_0.et04;
        com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding v10_1 = new android.widget.TextView[5];
        v10_1[0] = v5_3;
        v10_1[1] = v6_4;
        v10_1[2] = v7_8;
        v10_1[3] = v8_9;
        v10_1[4] = v9_1;
        java.util.List v5_7 = kotlin.collections.CollectionsKt.listOf(v10_1);
        int v6_5 = this.b;
        if (v6_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_5 = 0;
        }
        int v6_6 = v6_5.iv01;
        int v7_9 = this.b;
        if (v7_9 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_9 = 0;
        }
        int v7_10 = v7_9.iv02;
        android.widget.ImageView v8_10 = this.b;
        if (v8_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_10 = 0;
        }
        android.widget.ImageView v8_11 = v8_10.iv03;
        android.widget.ImageView v9_2 = this.b;
        if (v9_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_2 = 0;
        }
        android.widget.ImageView v9_3 = v9_2.iv05;
        com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding v10_2 = this.b;
        if (v10_2 != null) {
            v3_0 = v10_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v3_3 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v6_6, v7_10, v8_11, v9_3, v3_0.iv04}));
        int v4_0 = v2_2.size();
        int v6_0 = 0;
        while (v6_0 < v4_0) {
            int v7_3;
            if (((androidx.constraintlayout.widget.ConstraintLayout) v2_2.get(v6_0)).getId() != p12) {
                v7_3 = 0;
            } else {
                this.c = v6_0;
                v7_3 = 1;
            }
            int v7_4;
            ((androidx.constraintlayout.widget.ConstraintLayout) v2_2.get(v6_0)).setSelected(v7_3);
            ((android.widget.TextView) v5_7.get(v6_0)).setSelected(v7_3);
            android.widget.ImageView v8_4 = v3_3.get(v6_0);
            if (v7_3 == 0) {
                v7_4 = 8;
            } else {
                v7_4 = 0;
            }
            ((android.widget.ImageView) v8_4).setVisibility(v7_4);
            v6_0++;
        }
        return this.c;
    }

    private final void u()
    {
        android.widget.EditText v0_0 = this.b;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvTitle.setText("单次执行上限");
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
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tv05.setText(((CharSequence) this.a.get(3)));
        android.widget.EditText v0_9 = this.b;
        if (v0_9 != null) {
            v1_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.et04.setText("");
        return;
    }

    public final int getChooseId()
    {
        int v2;
        Integer v0_0 = this.c;
        if (v0_0 == null) {
            v2 = 500;
        } else {
            if (v0_0 == 1) {
                v2 = 1000;
            } else {
                if (v0_0 == 2) {
                    v2 = 2000;
                } else {
                    if (v0_0 == 3) {
                        v2 = 3000;
                    } else {
                        v2 = -1;
                        if (v0_0 == 4) {
                            Integer v0_1 = this.b;
                            if (v0_1 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_1 = 0;
                            }
                            Integer v0_5 = v0_1.et04.getText().toString();
                            if (!android.text.TextUtils.isEmpty(v0_5)) {
                                Integer v0_6 = kotlin.text.StringsKt.toIntOrNull(v0_5);
                                if (v0_6 != null) {
                                    v2 = v0_6.intValue();
                                }
                            }
                        }
                    }
                }
            }
        }
        Integer v0_7 = this.c;
        boolean v1_4 = new StringBuilder();
        v1_4.append(v0_7);
        v1_4.append("----");
        v1_4.append(v2);
        com.yunke.util.j.a("getChooseId", v1_4.toString());
        return v2;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        android.view.ViewTreeObserver v0_0 = this.getRootView();
        this.e = new com.yunke.helper.ui.xhs.a(v0_0, this);
        v0_0.getViewTreeObserver().addOnGlobalLayoutListener(this.e);
        return;
    }

    protected void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        if (this.e != null) {
            this.getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.e);
            this.e = 0;
        }
        return;
    }

    public final void t(int p4, boolean p5)
    {
        if (p5 != null) {
            this.u();
        }
        android.widget.EditText v5_1 = this.j(p4);
        com.yunke.helper.ui.databinding.ViewSettingNumberToOneChooseItemBinding v0 = 0;
        if (v5_1 == null) {
            String v4_12 = this.b;
            if (v4_12 != null) {
                v0 = v4_12;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.s(v0.cl01.getId());
            return;
        } else {
            if (v5_1 == 1) {
                String v4_3 = this.b;
                if (v4_3 != null) {
                    v0 = v4_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                this.s(v0.cl02.getId());
                return;
            } else {
                if (v5_1 == 2) {
                    String v4_6 = this.b;
                    if (v4_6 != null) {
                        v0 = v4_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    this.s(v0.cl03.getId());
                    return;
                } else {
                    if (v5_1 == 3) {
                        String v4_9 = this.b;
                        if (v4_9 != null) {
                            v0 = v4_9;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        this.s(v0.cl05.getId());
                        return;
                    } else {
                        if (v5_1 == 4) {
                            android.widget.EditText v5_2 = this.b;
                            if (v5_2 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v5_2 = 0;
                            }
                            this.s(v5_2.cl04.getId());
                            android.widget.EditText v5_6 = new StringBuilder();
                            v5_6.append("赋值");
                            v5_6.append(p4);
                            com.yunke.util.j.a("Setting", v5_6.toString());
                            android.widget.EditText v5_8 = this.b;
                            if (v5_8 != null) {
                                v0 = v5_8;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v0.et04.setText(String.valueOf(p4));
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }
}
