package com.yunke.helper.ui.followersWork.view;
public final class TypeFrequencyChooseGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int g = 8;
    private final java.util.List a;
    private int b;
    private int c;
    private int d;
    private String e;
    private com.yunke.helper.ui.databinding.ViewTypeFrequencyChooseGroupBinding f;

    static TypeFrequencyChooseGroupView()
    {
        return;
    }

    public TypeFrequencyChooseGroupView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public TypeFrequencyChooseGroupView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public TypeFrequencyChooseGroupView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        super.a = kotlin.collections.CollectionsKt.listOf(new String[] {"按分钟", "按小时", "按天"}));
        super.c = 5;
        super.d = 1;
        super.e = "09:00";
        super.initView();
        return;
    }

    public synthetic TypeFrequencyChooseGroupView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    private static final boolean A(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (p2 != 6) {
            return 0;
        } else {
            p0.s();
            return 1;
        }
    }

    private static final void B(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.view.View p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (!p2) {
            p0.r();
        }
        return;
    }

    private static final boolean C(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (p2 != 6) {
            return 0;
        } else {
            p0.r();
            return 1;
        }
    }

    private static final void D(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private final int E(int p12)
    {
        int v0_0 = this.f;
        int v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v0_3 = v0_0.cl01;
        java.util.List v3_0 = this.f;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        java.util.List v3_1 = v3_0.cl02;
        java.util.List v4_0 = this.f;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        int v0_2 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_3, v3_1, v4_0.cl03}));
        java.util.List v3_2 = this.f;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        java.util.List v3_3 = v3_2.tv01;
        java.util.List v4_2 = this.f;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        java.util.List v4_3 = v4_2.tv02;
        int v5_0 = this.f;
        if (v5_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        java.util.List v3_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v3_3, v4_3, v5_0.tv03}));
        java.util.List v4_4 = this.f;
        if (v4_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        java.util.List v4_5 = v4_4.iv01;
        int v5_2 = this.f;
        if (v5_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        int v5_3 = v5_2.iv02;
        int v6_0 = this.f;
        if (v6_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        java.util.List v4_7 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v4_5, v5_3, v6_0.iv03}));
        int v5_4 = v0_2.size();
        int v6_2 = 0;
        int v7 = 0;
        while(true) {
            int v8 = 1;
            int v9 = 8;
            if (v7 >= v5_4) {
                break;
            }
            if (((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v7)).getId() != p12) {
                v8 = 0;
            }
            if (v8 != 0) {
                this.b = v7;
            }
            ((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v7)).setSelected(v8);
            ((android.widget.TextView) v3_5.get(v7)).setSelected(v8);
            android.widget.ImageView v10_6 = v4_7.get(v7);
            if (v8 != 0) {
                v9 = 0;
            }
            ((android.widget.ImageView) v10_6).setVisibility(v9);
            v7++;
        }
        int v12_1 = this.f;
        if (v12_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v12_1 = 0;
        }
        int v0_5;
        if (this.b != 0) {
            v0_5 = 8;
        } else {
            v0_5 = 0;
        }
        v12_1.layoutMinute.setVisibility(v0_5);
        int v12_3 = this.f;
        if (v12_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v12_3 = 0;
        }
        int v0_7;
        if (this.b != 1) {
            v0_7 = 8;
        } else {
            v0_7 = 0;
        }
        v12_3.layoutHour.setVisibility(v0_7);
        int v12_5 = this.f;
        if (v12_5 != 0) {
            v1_0 = v12_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (this.b != 2) {
            v6_2 = 8;
        }
        v1_0.layoutDay.setVisibility(v6_2);
        return this.b;
    }

    public static synthetic void G(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p1, int p2, boolean p3, Integer p4, Integer p5, String p6, int p7, Object p8)
    {
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        p1.F(p2, p3, p4, p5, p6);
        return;
    }

    private final void H(android.widget.EditText p5)
    {
        p5.requestFocus();
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.ui.followersWork.view.o(p5, this), 200);
        return;
    }

    private static final void I(android.widget.EditText p1, com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p1.requestFocus();
        p1.setSelection(p1.getText().length());
        android.view.inputmethod.InputMethodManager v2_2 = p2.getContext().getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((android.view.inputmethod.InputMethodManager) v2_2).showSoftInput(p1, 1);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.x(p0, p1);
        return;
    }

    public static synthetic void c(android.widget.EditText p0, com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.I(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.y(p0, p1);
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.z(p0, p1, p2);
        return;
    }

    public static synthetic void f(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.v(p0, p1);
        return;
    }

    public static synthetic boolean g(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        return com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.A(p0, p1, p2, p3);
    }

    public static synthetic boolean h(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        return com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.C(p0, p1, p2, p3);
    }

    public static synthetic void i(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.B(p0, p1, p2);
        return;
    }

    private final void initView()
    {
        android.widget.TextView v0_9 = com.yunke.helper.ui.databinding.ViewTypeFrequencyChooseGroupBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "inflate(LayoutInflater.from(context), this, true)");
        this.f = v0_9;
        com.yunke.helper.ui.databinding.ViewTypeFrequencyChooseGroupBinding v2_0 = 0;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvTitle.setText("互动频率设定");
        android.widget.TextView v0_19 = this.f;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        int v5 = 0;
        v0_19.tv01.setText(((CharSequence) this.a.get(0)));
        android.widget.TextView v0_28 = this.f;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.tv02.setText(((CharSequence) this.a.get(1)));
        android.widget.TextView v0_31 = this.f;
        if (v0_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_31 = 0;
        }
        v0_31.tv03.setText(((CharSequence) this.a.get(2)));
        android.widget.TextView v0_33 = this.f;
        if (v0_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_33 = 0;
        }
        v0_33.cl01.setOnClickListener(new com.yunke.helper.ui.followersWork.view.p(this));
        android.widget.TextView v0_35 = this.f;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.cl02.setOnClickListener(new com.yunke.helper.ui.followersWork.view.q(this));
        android.widget.TextView v0_37 = this.f;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        v0_37.cl03.setOnClickListener(new com.yunke.helper.ui.followersWork.view.r(this));
        android.widget.TextView v0_39 = this.f;
        if (v0_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_39 = 0;
        }
        v0_39.tvModify.setOnClickListener(new com.yunke.helper.ui.followersWork.view.s(this));
        android.widget.TextView v0_41 = this.f;
        if (v0_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_41 = 0;
        }
        v0_41.etMinuteInput.setText(String.valueOf(this.c));
        android.widget.TextView v0_43 = this.f;
        if (v0_43 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_43 = 0;
        }
        android.widget.TextView v0_44 = v0_43.etMinuteInput;
        com.yunke.helper.ui.followersWork.view.x v1_39 = this.f;
        if (v1_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_39 = 0;
        }
        com.yunke.helper.ui.followersWork.view.x v1_2;
        com.yunke.helper.ui.followersWork.view.x v1_1 = v1_39.etMinuteInput.getText();
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.length();
        }
        v0_44.setSelection(v1_2);
        android.widget.TextView v0_1 = this.f;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.etMinuteInput.setOnFocusChangeListener(new com.yunke.helper.ui.followersWork.view.t(this));
        android.widget.TextView v0_3 = this.f;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.etMinuteInput.addTextChangedListener(new com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView$initView$6(this));
        android.widget.TextView v0_5 = this.f;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.etMinuteInput.setOnEditorActionListener(new com.yunke.helper.ui.followersWork.view.u(this));
        android.widget.TextView v0_7 = this.f;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.etHourInput.setText(String.valueOf(this.d));
        android.widget.TextView v0_10 = this.f;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        android.widget.TextView v0_11 = v0_10.etHourInput;
        com.yunke.helper.ui.followersWork.view.x v1_11 = this.f;
        if (v1_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_11 = 0;
        }
        com.yunke.helper.ui.followersWork.view.x v1_13 = v1_11.etHourInput.getText();
        if (v1_13 != null) {
            v5 = v1_13.length();
        }
        v0_11.setSelection(v5);
        android.widget.TextView v0_13 = this.f;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.etHourInput.setOnFocusChangeListener(new com.yunke.helper.ui.followersWork.view.v(this));
        android.widget.TextView v0_15 = this.f;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.etHourInput.addTextChangedListener(new com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView$initView$9(this));
        android.widget.TextView v0_17 = this.f;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.etHourInput.setOnEditorActionListener(new com.yunke.helper.ui.followersWork.view.w(this));
        android.widget.TextView v0_20 = this.f;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        this.E(v0_20.cl01.getId());
        android.widget.TextView v0_23 = this.f;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        android.widget.TextView v0_24 = v0_23.tvDayTime;
        if (v0_24 != null) {
            v0_24.setText(this.e);
        }
        android.widget.TextView v0_25 = this.f;
        if (v0_25 != null) {
            v2_0 = v0_25;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.TextView v0_26 = v2_0.tvDayTime;
        if (v0_26 != null) {
            v0_26.setOnClickListener(new com.yunke.helper.ui.followersWork.view.x(this));
        }
        return;
    }

    public static synthetic void j(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.w(p0, p1);
        return;
    }

    public static synthetic void k(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.D(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ViewTypeFrequencyChooseGroupBinding l(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0)
    {
        return p0.f;
    }

    public static final synthetic int m(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0)
    {
        return p0.d;
    }

    public static final synthetic int n(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0)
    {
        return p0.c;
    }

    public static final synthetic void o(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, String p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void p(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void q(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, int p1)
    {
        p0.c = p1;
        return;
    }

    private final void r()
    {
        android.widget.EditText v0_0 = this.f;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.EditText v0_3;
        android.widget.EditText v0_9 = v0_0.etHourInput.getText();
        if (v0_9 == null) {
            v0_3 = 1;
        } else {
            android.widget.EditText v0_1 = v0_9.toString();
            if (v0_1 == null) {
            } else {
                android.widget.EditText v0_2 = kotlin.text.StringsKt.toIntOrNull(v0_1);
                if (v0_2 == null) {
                } else {
                    v0_3 = v0_2.intValue();
                }
            }
        }
        int v3_0 = kotlin.ranges.RangesKt.coerceIn(v0_3, 1, 12);
        if (v0_3 != v3_0) {
            android.widget.EditText v0_4 = this.f;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v0_4.etHourInput.setText(String.valueOf(v3_0));
            android.widget.EditText v0_6 = this.f;
            if (v0_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_6 = 0;
            }
            android.widget.EditText v0_7 = v0_6.etHourInput;
            com.yunke.helper.ui.databinding.ViewTypeFrequencyChooseGroupBinding v4_2 = this.f;
            if (v4_2 != null) {
                v1_0 = v4_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            int v1_3;
            int v1_2 = v1_0.etHourInput.getText();
            if (v1_2 == 0) {
                v1_3 = 0;
            } else {
                v1_3 = v1_2.length();
            }
            v0_7.setSelection(v1_3);
        }
        this.d = v3_0;
        return;
    }

    private final void s()
    {
        android.widget.EditText v0_0 = this.f;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.EditText v0_3;
        android.widget.EditText v0_9 = v0_0.etMinuteInput.getText();
        if (v0_9 == null) {
            v0_3 = 10;
        } else {
            android.widget.EditText v0_1 = v0_9.toString();
            if (v0_1 == null) {
            } else {
                android.widget.EditText v0_2 = kotlin.text.StringsKt.toIntOrNull(v0_1);
                if (v0_2 == null) {
                } else {
                    v0_3 = v0_2.intValue();
                }
            }
        }
        int v3_1 = kotlin.ranges.RangesKt.coerceIn(v0_3, 5, 30);
        if (v0_3 != v3_1) {
            android.widget.EditText v0_4 = this.f;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v0_4.etMinuteInput.setText(String.valueOf(v3_1));
            android.widget.EditText v0_6 = this.f;
            if (v0_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_6 = 0;
            }
            android.widget.EditText v0_7 = v0_6.etMinuteInput;
            com.yunke.helper.ui.databinding.ViewTypeFrequencyChooseGroupBinding v4_2 = this.f;
            if (v4_2 != null) {
                v1_0 = v4_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            int v1_3;
            int v1_2 = v1_0.etMinuteInput.getText();
            if (v1_2 == 0) {
                v1_3 = 0;
            } else {
                v1_3 = v1_2.length();
            }
            v0_7.setSelection(v1_3);
        }
        this.c = v3_1;
        return;
    }

    private final void t()
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog v1_3 = Boolean.FALSE;
        com.lxj.xpopup.core.BasePopupView v0_4 = new com.lxj.xpopup.XPopup$Builder(this.getContext()).M(v1_3).N(v1_3);
        com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView$chooseTime$1 v2_0 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "context");
        v0_4.r(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog(v2_0, this.e).e0(new com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView$chooseTime$1(this))).P();
        return;
    }

    private final void u()
    {
        android.widget.EditText v0_0 = this.b;
        String v1_0 = 0;
        if (v0_0 == null) {
            android.widget.EditText v0_10 = this.f;
            if (v0_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_10 = 0;
            }
            v0_10.etMinuteInput.requestFocus();
            android.widget.EditText v0_1 = this.f;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_1.etMinuteInput.selectAll();
            android.widget.EditText v0_3 = this.f;
            if (v0_3 != null) {
                v1_0 = v0_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.widget.EditText v0_4 = v1_0.etMinuteInput;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "binding.etMinuteInput");
            this.H(v0_4);
            return;
        } else {
            if (v0_0 == 1) {
                android.widget.EditText v0_5 = this.f;
                if (v0_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_5 = 0;
                }
                v0_5.etHourInput.requestFocus();
                android.widget.EditText v0_7 = this.f;
                if (v0_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_7 = 0;
                }
                v0_7.etHourInput.selectAll();
                android.widget.EditText v0_9 = this.f;
                if (v0_9 != null) {
                    v1_0 = v0_9;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                android.widget.EditText v0_11 = v1_0.etHourInput;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "binding.etHourInput");
                this.H(v0_11);
                return;
            } else {
                if (v0_0 == 2) {
                    this.t();
                    return;
                } else {
                    return;
                }
            }
        }
    }

    private static final void v(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.f;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.E(v1_1.cl01.getId());
        return;
    }

    private static final void w(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.f;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.E(v1_1.cl02.getId());
        return;
    }

    private static final void x(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.f;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.E(v1_1.cl03.getId());
        return;
    }

    private static final void y(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.u();
        return;
    }

    private static final void z(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p0, android.view.View p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (!p2) {
            p0.s();
        }
        return;
    }

    public final void F(int p2, boolean p3, Integer p4, Integer p5, String p6)
    {
        if (p3 != 0) {
            int v3_3;
            if (p4 == null) {
                v3_3 = 10;
            } else {
                v3_3 = p4.intValue();
            }
            int v3_1;
            this.setMinute(v3_3);
            if (p5 == 0) {
                v3_1 = 1;
            } else {
                v3_1 = p5.intValue();
            }
            this.setHour(v3_1);
            if (p6 == null) {
                p6 = "09:00";
            }
            this.setDayTime(p6);
        }
        int v3_2 = 0;
        if (p2 == 0) {
            int v2_1 = this.f;
            if (v2_1 != 0) {
                v3_2 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.E(v3_2.cl01.getId());
            return;
        } else {
            if (p2 == 1) {
                int v2_4 = this.f;
                if (v2_4 != 0) {
                    v3_2 = v2_4;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                this.E(v3_2.cl02.getId());
                return;
            } else {
                if (p2 == 2) {
                    int v2_7 = this.f;
                    if (v2_7 != 0) {
                        v3_2 = v2_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    this.E(v3_2.cl03.getId());
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public final String getDayTime()
    {
        return this.e;
    }

    public final int getHour()
    {
        int v0_0 = this.f;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v0_7 = v0_0.etHourInput.getText();
        if (v0_7 != 0) {
            int v0_1 = v0_7.toString();
            if (v0_1 != 0) {
                int v0_2 = kotlin.text.StringsKt.toIntOrNull(v0_1);
                if (v0_2 != 0) {
                    return kotlin.ranges.RangesKt.coerceIn(v0_2.intValue(), 1, 12);
                }
            }
        }
        return 1;
    }

    public final int getMinute()
    {
        int v0_0 = this.f;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v0_8 = v0_0.etMinuteInput.getText();
        if (v0_8 != 0) {
            int v0_1 = v0_8.toString();
            if (v0_1 != 0) {
                int v0_2 = kotlin.text.StringsKt.toIntOrNull(v0_1);
                if (v0_2 != 0) {
                    return kotlin.ranges.RangesKt.coerceIn(v0_2.intValue(), 5, 30);
                }
            }
        }
        return 10;
    }

    public final int getType()
    {
        return this.b;
    }

    public final void setDayTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "value");
        this.e = p2;
        android.widget.TextView v2_1 = this.f;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        v2_1.tvDayTime.setText(this.e.toString());
        return;
    }

    public final void setHour(int p4)
    {
        this.d = kotlin.ranges.RangesKt.coerceIn(p4, 1, 12);
        android.widget.EditText v4_1 = this.f;
        int v0_1 = 0;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        v4_1.etHourInput.setText(String.valueOf(this.d));
        android.widget.EditText v4_3 = this.f;
        if (v4_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_3 = 0;
        }
        android.widget.EditText v4_4 = v4_3.etHourInput;
        com.yunke.helper.ui.databinding.ViewTypeFrequencyChooseGroupBinding v2_2 = this.f;
        if (v2_2 != null) {
            v0_1 = v2_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v0_4;
        int v0_3 = v0_1.etHourInput.getText();
        if (v0_3 == 0) {
            v0_4 = 0;
        } else {
            v0_4 = v0_3.length();
        }
        v4_4.setSelection(v0_4);
        return;
    }

    public final void setMinute(int p4)
    {
        this.c = kotlin.ranges.RangesKt.coerceIn(p4, 5, 30);
        android.widget.EditText v4_1 = this.f;
        int v0_1 = 0;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        v4_1.etMinuteInput.setText(String.valueOf(this.c));
        android.widget.EditText v4_3 = this.f;
        if (v4_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_3 = 0;
        }
        android.widget.EditText v4_4 = v4_3.etMinuteInput;
        com.yunke.helper.ui.databinding.ViewTypeFrequencyChooseGroupBinding v2_2 = this.f;
        if (v2_2 != null) {
            v0_1 = v2_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v0_4;
        int v0_3 = v0_1.etMinuteInput.getText();
        if (v0_3 == 0) {
            v0_4 = 0;
        } else {
            v0_4 = v0_3.length();
        }
        v4_4.setSelection(v0_4);
        return;
    }

    public final void setType(int p4)
    {
        int v0 = 0;
        if (p4 == 0) {
            int v4_6 = this.f;
            if (v4_6 != 0) {
                v0 = v4_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.E(v0.cl01.getId());
            return;
        } else {
            if (p4 == 1) {
                int v4_1 = this.f;
                if (v4_1 != 0) {
                    v0 = v4_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                this.E(v0.cl02.getId());
                return;
            } else {
                if (p4 == 2) {
                    int v4_4 = this.f;
                    if (v4_4 != 0) {
                        v0 = v4_4;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    this.E(v0.cl03.getId());
                    return;
                } else {
                    return;
                }
            }
        }
    }
}
