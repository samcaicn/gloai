package com.yunke.helper.ui.logsummary.view;
public final class MonthTimeSelectorView extends com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView {
    public static final int o = 8;
    private int l;
    private java.util.List m;
    private com.yunke.helper.ui.databinding.ItemMonthSelectorBinding n;

    static MonthTimeSelectorView()
    {
        return;
    }

    public MonthTimeSelectorView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public MonthTimeSelectorView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public MonthTimeSelectorView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        super.l = 1;
        super.m = kotlin.collections.CollectionsKt.emptyList();
        return;
    }

    public synthetic MonthTimeSelectorView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static synthetic void Q(com.yunke.helper.ui.logsummary.view.MonthTimeSelectorView p0, int p1, android.view.View p2)
    {
        com.yunke.helper.ui.logsummary.view.MonthTimeSelectorView.W(p0, p1, p2);
        return;
    }

    public static synthetic void R(com.yunke.helper.ui.logsummary.view.MonthTimeSelectorView p0, int p1, android.view.View p2)
    {
        com.yunke.helper.ui.logsummary.view.MonthTimeSelectorView.T(p0, p1, p2);
        return;
    }

    private final void S()
    {
        try {
            this.l = (this.getCurrentCalendar().get(2) + 1);
        } catch (Exception) {
            return;
        }
        if (this.n != null) {
            int v0_6 = this.m;
            if ((v0_6 == 0) || (!v0_6.isEmpty())) {
                int v0_1 = v0_6.iterator();
                while (v0_1.hasNext()) {
                    if (((android.widget.TextView) v0_1.next()) == null) {
                        return;
                    }
                }
            } else {
            }
            this.X();
            this.Y();
            this.U(this.l);
            return;
        } else {
            return;
        }
    }

    private static final void T(com.yunke.helper.ui.logsummary.view.MonthTimeSelectorView p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.U(p1);
        return;
    }

    private final void U(int p18)
    {
        try {
            if (!this.m.isEmpty()) {
                if (p18 >= 1) {
                    if (p18 <= 12) {
                        String v3_1 = java.util.Calendar.getInstance();
                        int v5_0 = (p18 - 1);
                        v3_1.set(this.getCurrentCalendar().get(java.util.List v2_29), v5_0, 1);
                        int v4_2 = java.util.Calendar.getInstance();
                        if (v3_1.get(1) <= v4_2.get(1)) {
                            if ((v3_1.get(1) != v4_2.get(1)) || (v3_1.get(2) <= v4_2.get(2))) {
                                this.l = p18;
                                if ((v5_0 >= 0) && (v5_0 < this.m.size())) {
                                    this.H(v5_0, this.m);
                                    this.K(this.getCurrentCalendar().get(1), p18);
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                }
            } else {
                java.util.List v2_0 = this.n;
                if (v2_0 != null) {
                    String v3_7 = 0;
                    if (v2_0 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v2_0 = 0;
                    }
                    int v5_1 = v2_0.tvMonth1;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "monthBinding.tvMonth1");
                    java.util.List v2_3 = this.n;
                    if (v2_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v2_3 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3.tvMonth2, "monthBinding.tvMonth2");
                    java.util.List v2_6 = this.n;
                    if (v2_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v2_6 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6.tvMonth3, "monthBinding.tvMonth3");
                    java.util.List v2_8 = this.n;
                    if (v2_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v2_8 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8.tvMonth4, "monthBinding.tvMonth4");
                    java.util.List v2_10 = this.n;
                    if (v2_10 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v2_10 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10.tvMonth5, "monthBinding.tvMonth5");
                    java.util.List v2_13 = this.n;
                    if (v2_13 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v2_13 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_13.tvMonth6, "monthBinding.tvMonth6");
                    java.util.List v2_15 = this.n;
                    if (v2_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v2_15 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_15.tvMonth7, "monthBinding.tvMonth7");
                    java.util.List v2_17 = this.n;
                    if (v2_17 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v2_17 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_17.tvMonth8, "monthBinding.tvMonth8");
                    java.util.List v2_19 = this.n;
                    if (v2_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v2_19 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_19.tvMonth9, "monthBinding.tvMonth9");
                    java.util.List v2_21 = this.n;
                    if (v2_21 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v2_21 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_21.tvMonth10, "monthBinding.tvMonth10");
                    java.util.List v2_23 = this.n;
                    if (v2_23 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v2_23 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_23.tvMonth11, "monthBinding.tvMonth11");
                    java.util.List v2_25 = this.n;
                    if (v2_25 != null) {
                        v3_7 = v2_25;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                    }
                    java.util.List v2_26 = v3_7.tvMonth12;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_26, "monthBinding.tvMonth12");
                    this.m = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v5_1, v2_26}));
                }
            }
        } catch (Exception) {
        }
        return;
    }

    private final void V()
    {
        try {
            java.util.Iterator v0_1 = this.m.iterator();
            int v1_2 = 0;
        } catch (Exception) {
            return;
        }
        while (v0_1.hasNext()) {
            android.widget.TextView v2_2 = v0_1.next();
            int v3 = (v1_2 + 1);
            if (v1_2 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            ((android.widget.TextView) v2_2).setOnClickListener(new com.yunke.helper.ui.logsummary.view.f(this, v3));
            v1_2 = v3;
        }
        return;
    }

    private static final void W(com.yunke.helper.ui.logsummary.view.MonthTimeSelectorView p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.U(p1);
        return;
    }

    private final void X()
    {
        try {
            if (!this.m.isEmpty()) {
                java.util.Calendar v0_2 = java.util.Calendar.getInstance();
                int v1_0 = this.getCurrentCalendar().get(1);
                java.util.Iterator v3_1 = this.m.iterator();
                int v4_0 = 0;
                while (v3_1.hasNext()) {
                    android.widget.TextView v5_1 = v3_1.next();
                    int v6 = (v4_0 + 1);
                    if (v4_0 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    int v4_5;
                    android.widget.TextView v5_2 = ((android.widget.TextView) v5_1);
                    int v7_0 = java.util.Calendar.getInstance();
                    v7_0.set(v1_0, v4_0, 1);
                    if ((v7_0.get(1) > v0_2.get(1)) || ((v7_0.get(1) == v0_2.get(1)) && (v7_0.get(2) > v0_2.get(2)))) {
                        v4_5 = 1050253722;
                    } else {
                        v4_5 = 1065353216;
                    }
                    v5_2.setAlpha(v4_5);
                    v4_0 = v6;
                }
            } else {
            }
        } catch (Exception) {
        }
        return;
    }

    private final void Y()
    {
        try {
            android.widget.TextView v0_0 = this.n;
        } catch (Exception) {
            return;
        }
        if (v0_0 == null) {
            return;
        } else {
            if (v0_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                v0_0 = 0;
            }
            android.widget.TextView v0_2 = v0_0.tvCurrentYear;
            String v1_0 = this.getCurrentCalendar().get(1);
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(v1_0);
            v2_1.append("年");
            v0_2.setText(v2_1.toString());
            return;
        }
    }

    private final void Z()
    {
        try {
            if (!this.m.isEmpty()) {
                java.util.List v0_2 = this.getCurrentCalendar().get(2);
                com.yunke.helper.ui.databinding.ItemMonthSelectorBinding v1_0 = (v0_2 + 1);
                if ((v1_0 >= 1) && ((v1_0 <= 12) && (!this.m.isEmpty()))) {
                    this.l = v1_0;
                    this.H(v0_2, this.m);
                }
                this.Y();
            } else {
                java.util.List v0_1 = this.n;
                if (v0_1 != null) {
                    com.yunke.helper.ui.databinding.ItemMonthSelectorBinding v1_2 = 0;
                    if (v0_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v0_1 = 0;
                    }
                    android.widget.TextView v3 = v0_1.tvMonth1;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "monthBinding.tvMonth1");
                    java.util.List v0_4 = this.n;
                    if (v0_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v0_4 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4.tvMonth2, "monthBinding.tvMonth2");
                    java.util.List v0_7 = this.n;
                    if (v0_7 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v0_7 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7.tvMonth3, "monthBinding.tvMonth3");
                    java.util.List v0_9 = this.n;
                    if (v0_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v0_9 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9.tvMonth4, "monthBinding.tvMonth4");
                    java.util.List v0_11 = this.n;
                    if (v0_11 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v0_11 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11.tvMonth5, "monthBinding.tvMonth5");
                    java.util.List v0_13 = this.n;
                    if (v0_13 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v0_13 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13.tvMonth6, "monthBinding.tvMonth6");
                    java.util.List v0_15 = this.n;
                    if (v0_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v0_15 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15.tvMonth7, "monthBinding.tvMonth7");
                    java.util.List v0_17 = this.n;
                    if (v0_17 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v0_17 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_17.tvMonth8, "monthBinding.tvMonth8");
                    java.util.List v0_19 = this.n;
                    if (v0_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v0_19 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_19.tvMonth9, "monthBinding.tvMonth9");
                    java.util.List v0_21 = this.n;
                    if (v0_21 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v0_21 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_21.tvMonth10, "monthBinding.tvMonth10");
                    java.util.List v0_23 = this.n;
                    if (v0_23 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                        v0_23 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_23.tvMonth11, "monthBinding.tvMonth11");
                    java.util.List v0_25 = this.n;
                    if (v0_25 != null) {
                        v1_2 = v0_25;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
                    }
                    android.widget.TextView v14 = v1_2.tvMonth12;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14, "monthBinding.tvMonth12");
                    this.m = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v3, v14}));
                }
            }
        } catch (Exception) {
        }
        return;
    }

    private final void a0()
    {
        try {
            String v0_4 = this.getCurrentCalendar().get(1);
            int v2_0 = (this.getCurrentCalendar().get(2) + 1);
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append(v0_4);
            v1_1.append("年");
            v1_1.append(v2_0);
            v1_1.append("月");
            this.O(v1_1.toString());
        } catch (Exception) {
        }
        return;
    }

    protected void E()
    {
        this.a0();
        this.X();
        this.Z();
        return;
    }

    protected void M()
    {
        this.getTvPrev().setText("前一月");
        this.getTvNext().setText("后一月");
        return;
    }

    protected boolean N()
    {
        return 1;
    }

    protected String getCurrentTimeValue()
    {
        String v0_3 = this.getCurrentCalendar().get(1);
        int v2_0 = (this.getCurrentCalendar().get(2) + 1);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_3);
        v1_1.append("-");
        v1_1.append(v2_0);
        return v1_1.toString();
    }

    protected String getInitialTimeText()
    {
        String v0_4 = this.getCurrentCalendar().get(1);
        int v2_0 = (this.getCurrentCalendar().get(2) + 1);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_4);
        v1_1.append("年");
        v1_1.append(v2_0);
        v1_1.append("月");
        return v1_1.toString();
    }

    protected int getTimeType()
    {
        return 2;
    }

    protected void s()
    {
        try {
            int v3_2 = 0;
            java.util.Iterator v1_25 = com.yunke.helper.ui.databinding.ItemMonthSelectorBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this.getFlTimeContent(), 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_25, "inflate(LayoutInflater.f…t), flTimeContent, false)");
            this.n = v1_25;
            java.util.Iterator v1_3 = this.getFlTimeContent();
            android.widget.TextView v2_6 = this.n;
            int v4_0 = 0;
        } catch (Exception) {
            return;
        }
        if (v2_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
            v2_6 = 0;
        }
        v1_3.addView(v2_6.getRoot());
        java.util.Iterator v1_5 = this.n;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
            v1_5 = 0;
        }
        android.widget.TextView v6 = v1_5.tvMonth1;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6, "monthBinding.tvMonth1");
        java.util.Iterator v1_7 = this.n;
        if (v1_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
            v1_7 = 0;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7.tvMonth2, "monthBinding.tvMonth2");
        java.util.Iterator v1_9 = this.n;
        if (v1_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
            v1_9 = 0;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9.tvMonth3, "monthBinding.tvMonth3");
        java.util.Iterator v1_12 = this.n;
        if (v1_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
            v1_12 = 0;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_12.tvMonth4, "monthBinding.tvMonth4");
        java.util.Iterator v1_14 = this.n;
        if (v1_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
            v1_14 = 0;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14.tvMonth5, "monthBinding.tvMonth5");
        java.util.Iterator v1_16 = this.n;
        if (v1_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
            v1_16 = 0;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16.tvMonth6, "monthBinding.tvMonth6");
        java.util.Iterator v1_18 = this.n;
        if (v1_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
            v1_18 = 0;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_18.tvMonth7, "monthBinding.tvMonth7");
        java.util.Iterator v1_20 = this.n;
        if (v1_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
            v1_20 = 0;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_20.tvMonth8, "monthBinding.tvMonth8");
        java.util.Iterator v1_22 = this.n;
        if (v1_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
            v1_22 = 0;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_22.tvMonth9, "monthBinding.tvMonth9");
        java.util.Iterator v1_24 = this.n;
        if (v1_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
            v1_24 = 0;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_24.tvMonth10, "monthBinding.tvMonth10");
        java.util.Iterator v1_27 = this.n;
        if (v1_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
            v1_27 = 0;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_27.tvMonth11, "monthBinding.tvMonth11");
        android.widget.TextView v2_1 = this.n;
        if (v2_1 != null) {
            v4_0 = v2_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthBinding");
        }
        android.widget.TextView v2_2 = v4_0.tvMonth12;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "monthBinding.tvMonth12");
        java.util.Iterator v1_1 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v6, v2_2}));
        this.m = v1_1;
        java.util.Iterator v1_2 = v1_1.iterator();
        while (v1_2.hasNext()) {
            android.widget.TextView v2_4 = v1_2.next();
            int v4_2 = (v3_2 + 1);
            if (v3_2 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            ((android.widget.TextView) v2_4).setOnClickListener(new com.yunke.helper.ui.logsummary.view.g(this, v4_2));
            v3_2 = v4_2;
        }
        this.S();
        return;
    }
}
