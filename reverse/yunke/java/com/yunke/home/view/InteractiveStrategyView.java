package com.yunke.home.view;
public final class InteractiveStrategyView extends androidx.constraintlayout.widget.ConstraintLayout {
    public com.yunke.home.databinding.ViewInteractiveStrategyBinding a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public String f;
    public com.yunke.home.view.InteractiveStrategyView$a g;
    public final kotlin.c h;

    public InteractiveStrategyView(android.content.Context p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, 0, 0, 0, 14, 0);
        return;
    }

    public InteractiveStrategyView(android.content.Context p9, android.util.AttributeSet p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, 0, 0, 12, 0);
        return;
    }

    public InteractiveStrategyView(android.content.Context p9, android.util.AttributeSet p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, p11, 0, 8, 0);
        return;
    }

    public InteractiveStrategyView(android.content.Context p4, android.util.AttributeSet p5, int p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        super(p4, p5, p6, p7);
        int[] v0_5 = com.yunke.home.databinding.ViewInteractiveStrategyBinding.inflate(x.c.f(super), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "inflate(...)");
        super.a = v0_5;
        super.b = 1;
        super.c = 1;
        super.f = "";
        super.h = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.view.InteractiveStrategyView$imm$2(p4));
        androidx.appcompat.widget.AppCompatTextView v4_3 = super.getContext().obtainStyledAttributes(p5, com.yunke.home.R$styleable.InteractiveStrategyView, p6, p7);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "obtainStyledAttributes(...)");
        com.yunke.home.view.p v5_3 = v4_3.getString(com.yunke.home.R$styleable.InteractiveStrategyView_title);
        if (v5_3 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3);
        } else {
            v5_3 = super.f;
        }
        super.f = v5_3;
        v4_3.recycle();
        super.a.tvTitle.setText(super.f);
        super.a.btnSwitch.setOnCheckedChangeListener(new com.yunke.home.view.j(super));
        super.a.tvEnterEdit.setOnClickListener(new com.yunke.home.view.k(super));
        super.a.tvEditActionTime.setOnClickListener(new com.yunke.home.view.l(super));
        super.a.tvEdit.setOnClickListener(new com.yunke.home.view.m(super));
        super.a.tvCoolingTimeValue.setOnClickListener(new com.yunke.home.view.n(super));
        super.a.tvMultiValue.setOnClickListener(new com.yunke.home.view.o(super));
        super.a.tvMultiEdit.setOnClickListener(new com.yunke.home.view.p(super));
        return;
    }

    public synthetic InteractiveStrategyView(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic void a(com.yunke.home.view.InteractiveStrategyView p0, android.view.View p1)
    {
        com.yunke.home.view.InteractiveStrategyView.k(p0, p1);
        return;
    }

    public static synthetic void b(com.yunke.home.view.InteractiveStrategyView p0, android.view.View p1)
    {
        com.yunke.home.view.InteractiveStrategyView.l(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.home.view.InteractiveStrategyView p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.view.InteractiveStrategyView.h(p0, p1, p2);
        return;
    }

    public static synthetic void d(com.yunke.home.view.InteractiveStrategyView p0, android.view.View p1)
    {
        com.yunke.home.view.InteractiveStrategyView.i(p0, p1);
        return;
    }

    public static synthetic void e(com.yunke.home.view.InteractiveStrategyView p0, android.view.View p1)
    {
        com.yunke.home.view.InteractiveStrategyView.m(p0, p1);
        return;
    }

    public static synthetic void f(com.yunke.home.view.InteractiveStrategyView p0, android.view.View p1)
    {
        com.yunke.home.view.InteractiveStrategyView.n(p0, p1);
        return;
    }

    public static synthetic void g(com.yunke.home.view.InteractiveStrategyView p0, android.view.View p1)
    {
        com.yunke.home.view.InteractiveStrategyView.j(p0, p1);
        return;
    }

    private final android.view.inputmethod.InputMethodManager getImm()
    {
        return ((android.view.inputmethod.InputMethodManager) this.h.getValue());
    }

    public static final void h(com.yunke.home.view.InteractiveStrategyView p3, android.widget.CompoundButton p4, boolean p5)
    {
        String v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 0>");
        androidx.appcompat.widget.LinearLayoutCompat v4_6 = p3.a.layoutEnter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "layoutEnter");
        int v0_2 = 0;
        if ((!p5) || (!p3.b)) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        x.c.s(v4_6, v2_1);
        androidx.appcompat.widget.LinearLayoutCompat v4_2 = p3.a.layoutMulti;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "layoutMulti");
        x.c.s(v4_2, p5);
        androidx.appcompat.widget.LinearLayoutCompat v4_4 = p3.a.layoutActionTime;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "layoutActionTime");
        if ((p5) && (p3.d)) {
            v0_2 = 1;
        }
        x.c.s(v4_4, v0_2);
        return;
    }

    public static final void i(com.yunke.home.view.InteractiveStrategyView p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v2_6 = p1.a.etEventCount;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "etEventCount");
        p1.o(v2_6);
        int v2_1 = p1.a.etEventCount.getText();
        if ((v2_1 != 0) && (v2_1.length() != 0)) {
            int v2_5;
            androidx.appcompat.widget.AppCompatEditText v1_2 = p1.a.etEventCount;
            int v2_3 = v1_2.getText();
            if (v2_3 == 0) {
                v2_5 = 0;
            } else {
                v2_5 = v2_3.length();
            }
            v1_2.setSelection(v2_5);
        }
        return;
    }

    public static final void j(com.yunke.home.view.InteractiveStrategyView p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v2_6 = p1.a.etActionTimeValue;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "etActionTimeValue");
        p1.o(v2_6);
        int v2_1 = p1.a.etActionTimeValue.getText();
        if ((v2_1 != 0) && (v2_1.length() != 0)) {
            int v2_5;
            androidx.appcompat.widget.AppCompatEditText v1_2 = p1.a.etActionTimeValue;
            int v2_3 = v1_2.getText();
            if (v2_3 == 0) {
                v2_5 = 0;
            } else {
                v2_5 = v2_3.length();
            }
            v1_2.setSelection(v2_5);
        }
        return;
    }

    public static final void k(com.yunke.home.view.InteractiveStrategyView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.home.view.InteractiveStrategyView$a v1_1 = p0.g;
        if (v1_1 != null) {
            v1_1.m(p0);
        }
        return;
    }

    public static final void l(com.yunke.home.view.InteractiveStrategyView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.home.view.InteractiveStrategyView$a v1_1 = p0.g;
        if (v1_1 != null) {
            v1_1.m(p0);
        }
        return;
    }

    public static final void m(com.yunke.home.view.InteractiveStrategyView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.home.view.InteractiveStrategyView$a v1_1 = p0.g;
        if (v1_1 != null) {
            v1_1.t(p0);
        }
        return;
    }

    public static final void n(com.yunke.home.view.InteractiveStrategyView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.home.view.InteractiveStrategyView$a v1_1 = p0.g;
        if (v1_1 != null) {
            v1_1.t(p0);
        }
        return;
    }

    public static synthetic void r(com.yunke.home.view.InteractiveStrategyView p1, boolean p2, String p3, int p4, int p5, int p6, int p7, int p8, String p9, boolean p10, boolean p11, boolean p12, int p13, Object p14)
    {
        if ((p13 & 32) != 0) {
            p7 = 0;
        }
        if ((p13 & 64) != 0) {
            p8 = 5;
        }
        if ((p13 & 128) != 0) {
            p9 = "";
        }
        if ((p13 & 256) != 0) {
            p10 = 0;
        }
        if ((p13 & 512) != 0) {
            p11 = 1;
        }
        if ((p13 & 1024) != 0) {
            p12 = 1;
        }
        p1.q(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public final int getActionTime()
    {
        try {
            int v1_4 = this.a.etActionTimeValue.getText();
        } catch (Exception) {
            return 5;
        }
        if (v1_4 == 0) {
            return 5;
        } else {
            int v1_5 = v1_4.toString();
            if (v1_5 == 0) {
                return 5;
            } else {
                return Integer.parseInt(v1_5);
            }
        }
    }

    public final int getCoolingTime()
    {
        try {
            int v1_4 = this.a.tvCoolingTimeValue.getText();
        } catch (Exception) {
            return 60;
        }
        if (v1_4 == 0) {
            return 60;
        } else {
            int v1_5 = v1_4.toString();
            if (v1_5 == 0) {
                return 60;
            } else {
                return Integer.parseInt(v1_5);
            }
        }
    }

    public final int getEventMaxCount()
    {
        try {
            int v1_4 = this.a.etEventCountMax.getText();
        } catch (Exception) {
            return 5;
        }
        if (v1_4 == 0) {
            return 5;
        } else {
            int v1_5 = v1_4.toString();
            if (v1_5 == 0) {
                return 5;
            } else {
                return Integer.parseInt(v1_5);
            }
        }
    }

    public final int getEventMinCount()
    {
        try {
            int v1_4 = this.a.etEventCount.getText();
        } catch (Exception) {
            return 5;
        }
        if (v1_4 == 0) {
            return 5;
        } else {
            int v1_5 = v1_4.toString();
            if (v1_5 == 0) {
                return 5;
            } else {
                return Integer.parseInt(v1_5);
            }
        }
    }

    public final int getMultiType()
    {
        return this.e;
    }

    public final void o(android.view.View p2)
    {
        p2.requestFocus();
        this.getImm().showSoftInput(p2, 1);
        return;
    }

    public final boolean p()
    {
        return this.a.btnSwitch.isChecked();
    }

    public final void q(boolean p2, String p3, int p4, int p5, int p6, int p7, int p8, String p9, boolean p10, boolean p11, boolean p12)
    {
        int v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "coolingTimeLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "actionText");
        this.b = p11;
        this.c = p12;
        this.e = p7;
        this.d = p10;
        this.a.btnSwitch.setChecked(p2);
        this.a.tvCoolingTimeLabel.setText(p3);
        this.a.tvCoolingTimeValue.setText(String.valueOf(p4));
        if (p7 != 0) {
            v4_2 = com.yunke.home.R$string.cool_time_multi_sequence;
        } else {
            v4_2 = com.yunke.home.R$string.cool_time_multi_random;
        }
        int v6_1;
        this.a.tvMultiValue.setText(w.d.d(v4_2));
        this.a.etActionTimeValue.setText(String.valueOf(p8));
        this.a.etEventCount.setText(String.valueOf(p5));
        this.a.etEventCountMax.setText(String.valueOf(p6));
        this.a.tvActionTimeLabel.setText(p9);
        String v3_14 = this.a.layoutEnter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_14, "layoutEnter");
        int v4_8 = 0;
        if ((!p11) || (!p2)) {
            v6_1 = 0;
        } else {
            v6_1 = 1;
        }
        x.c.s(v3_14, v6_1);
        androidx.appcompat.widget.LinearLayoutCompat v1_2 = this.a.layoutActionTime;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "layoutActionTime");
        if ((p2) && (p10)) {
            v4_8 = 1;
        }
        x.c.s(v1_2, v4_8);
        return;
    }

    public final void setCoolingTime(int p1)
    {
        this.a.tvCoolingTimeValue.setText(String.valueOf(p1));
        return;
    }

    public final void setMultiType(int p1)
    {
        String v1_1;
        this.e = p1;
        if (p1 != null) {
            v1_1 = com.yunke.home.R$string.cool_time_multi_sequence;
        } else {
            v1_1 = com.yunke.home.R$string.cool_time_multi_random;
        }
        this.a.tvMultiValue.setText(w.d.d(v1_1));
        return;
    }

    public final void setOnCoolingTimeClick(com.yunke.home.view.InteractiveStrategyView$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.g = p2;
        return;
    }
}
