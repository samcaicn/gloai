package com.yunke.helper.ui.logsummary.view;
public final class TimeTypeSelectorView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int e = 8;
    private final java.util.List a;
    private com.yunke.helper.ui.databinding.ViewTimeTypeSelectorBinding b;
    private int c;
    private com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView$OnTimeTypeSelectedListener d;

    static TimeTypeSelectorView()
    {
        return;
    }

    public TimeTypeSelectorView(android.content.Context p4, android.util.AttributeSet p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        super(p4, p5);
        super.a = kotlin.collections.CollectionsKt.listOf(new String[] {"日", "周", "月", "年", "总"}));
        super.initView();
        return;
    }

    public synthetic TimeTypeSelectorView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView.h(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView.l(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView.i(p0, p1);
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView.k(p0, p1);
        return;
    }

    public static synthetic void f(com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView.j(p0, p1);
        return;
    }

    private static final void h(com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.m(0);
        return;
    }

    private static final void i(com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.m(1);
        return;
    }

    private final void initView()
    {
        android.widget.TextView v0_2 = com.yunke.helper.ui.databinding.ViewTimeTypeSelectorBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.b = v0_2;
        com.yunke.helper.ui.databinding.ViewTimeTypeSelectorBinding v2_0 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvDay.setText(((CharSequence) this.a.get(0)));
        android.widget.TextView v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvWeek.setText(((CharSequence) this.a.get(1)));
        android.widget.TextView v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvMonth.setText(((CharSequence) this.a.get(2)));
        android.widget.TextView v0_9 = this.b;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvYear.setText(((CharSequence) this.a.get(3)));
        android.widget.TextView v0_11 = this.b;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvTotal.setText(((CharSequence) this.a.get(4)));
        android.widget.TextView v0_13 = this.b;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.tvDay.setOnClickListener(new com.yunke.helper.ui.logsummary.view.h(this));
        android.widget.TextView v0_15 = this.b;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.tvWeek.setOnClickListener(new com.yunke.helper.ui.logsummary.view.i(this));
        android.widget.TextView v0_17 = this.b;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.tvMonth.setOnClickListener(new com.yunke.helper.ui.logsummary.view.j(this));
        android.widget.TextView v0_19 = this.b;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.tvYear.setOnClickListener(new com.yunke.helper.ui.logsummary.view.k(this));
        android.widget.TextView v0_21 = this.b;
        if (v0_21 != null) {
            v2_0 = v0_21;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_0.tvTotal.setOnClickListener(new com.yunke.helper.ui.logsummary.view.l(this));
        this.m(0);
        return;
    }

    private static final void j(com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.m(2);
        return;
    }

    private static final void k(com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.m(3);
        return;
    }

    private static final void l(com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.m(4);
        return;
    }

    public final String g(int p2)
    {
        if ((p2 < null) || (p2 >= this.a.size())) {
            return "";
        } else {
            return ((String) this.a.get(p2));
        }
    }

    public final int getSelectedTimeType()
    {
        return this.c;
    }

    public final void m(int p8)
    {
        if ((p8 >= 0) && (p8 < this.a.size())) {
            this.c = p8;
            com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView$OnTimeTypeSelectedListener v0_1 = this.b;
            int v1_0 = 0;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView$OnTimeTypeSelectedListener v0_2 = v0_1.tvDay;
            int v3_0 = this.b;
            if (v3_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_0 = 0;
            }
            int v3_1 = v3_0.tvWeek;
            int v4_0 = this.b;
            if (v4_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_0 = 0;
            }
            int v4_1 = v4_0.tvMonth;
            android.widget.TextView v5_0 = this.b;
            if (v5_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_0 = 0;
            }
            android.widget.TextView v5_1 = v5_0.tvYear;
            com.yunke.helper.ui.databinding.ViewTimeTypeSelectorBinding v6 = this.b;
            if (v6 != null) {
                v1_0 = v6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView$OnTimeTypeSelectedListener v0_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v0_2, v3_1, v4_1, v5_1, v1_0.tvTotal}));
            int v1_2 = v0_5.iterator();
            while (v1_2.hasNext()) {
                int v2_4 = ((android.widget.TextView) v1_2.next());
                v2_4.setBackgroundResource(2131100677);
                v2_4.setTextColor(this.getContext().getResources().getColor(2131100612));
            }
            ((android.widget.TextView) v0_5.get(p8)).setBackgroundResource(2131232479);
            ((android.widget.TextView) v0_5.get(p8)).setTextColor(this.getContext().getResources().getColor(2131100671));
            com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView$OnTimeTypeSelectedListener v0_8 = this.d;
            if (v0_8 != null) {
                v0_8.a(p8);
            }
        }
        return;
    }

    public final void setOnTimeTypeSelectedListener(com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView$OnTimeTypeSelectedListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.d = p2;
        return;
    }

    public final void setSelectedTimeTypeQuietly(int p8)
    {
        if ((p8 >= null) && (p8 < this.a.size())) {
            this.c = p8;
            int v0_1 = this.b;
            int v1_0 = 0;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            int v0_2 = v0_1.tvDay;
            int v3_0 = this.b;
            if (v3_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_0 = 0;
            }
            int v3_1 = v3_0.tvWeek;
            int v4_0 = this.b;
            if (v4_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_0 = 0;
            }
            int v4_1 = v4_0.tvMonth;
            android.widget.TextView v5_0 = this.b;
            if (v5_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_0 = 0;
            }
            android.widget.TextView v5_1 = v5_0.tvYear;
            com.yunke.helper.ui.databinding.ViewTimeTypeSelectorBinding v6 = this.b;
            if (v6 != null) {
                v1_0 = v6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            int v0_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v0_2, v3_1, v4_1, v5_1, v1_0.tvTotal}));
            int v1_2 = v0_5.iterator();
            while (v1_2.hasNext()) {
                int v2_3 = ((android.widget.TextView) v1_2.next());
                v2_3.setBackgroundResource(2131230881);
                v2_3.setTextColor(this.getContext().getResources().getColor(2131100612));
            }
            ((android.widget.TextView) v0_5.get(p8)).setBackgroundResource(2131230858);
            ((android.widget.TextView) v0_5.get(p8)).setTextColor(this.getContext().getResources().getColor(17170443));
        }
        return;
    }
}
