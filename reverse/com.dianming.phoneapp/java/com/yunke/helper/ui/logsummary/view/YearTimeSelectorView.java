package com.yunke.helper.ui.logsummary.view;
public final class YearTimeSelectorView extends com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView {
    public static final int q = 8;
    private int l;
    private java.util.List m;
    private java.util.List n;
    private com.yunke.helper.ui.databinding.ItemYearSelectorBinding o;
    private boolean p;

    static YearTimeSelectorView()
    {
        return;
    }

    public YearTimeSelectorView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public YearTimeSelectorView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public YearTimeSelectorView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        super.l = 2025;
        super.m = kotlin.collections.CollectionsKt.emptyList();
        super.n = kotlin.collections.CollectionsKt.mutableListOf(new Integer[] {Integer.valueOf(2022), Integer.valueOf(2023), Integer.valueOf(2024), Integer.valueOf(2025)}));
        return;
    }

    public synthetic YearTimeSelectorView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static synthetic void Q(com.yunke.helper.ui.logsummary.view.YearTimeSelectorView p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.YearTimeSelectorView.Z(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.helper.ui.logsummary.view.YearTimeSelectorView p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.YearTimeSelectorView.Y(p0, p1);
        return;
    }

    public static synthetic void S(com.yunke.helper.ui.logsummary.view.YearTimeSelectorView p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.YearTimeSelectorView.h0(p0, p1);
        return;
    }

    public static synthetic void T(com.yunke.helper.ui.logsummary.view.YearTimeSelectorView p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.YearTimeSelectorView.g0(p0, p1);
        return;
    }

    public static synthetic void U(com.yunke.helper.ui.logsummary.view.YearTimeSelectorView p0, int p1, android.view.View p2)
    {
        com.yunke.helper.ui.logsummary.view.YearTimeSelectorView.f0(p0, p1, p2);
        return;
    }

    public static synthetic void V(com.yunke.helper.ui.logsummary.view.YearTimeSelectorView p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.YearTimeSelectorView.a0(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.ui.logsummary.view.YearTimeSelectorView p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.YearTimeSelectorView.b0(p0, p1);
        return;
    }

    private final void X(int p4)
    {
        java.util.Calendar v1_1;
        if (p4 <= 0) {
            v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        this.p = v1_1;
        java.util.Calendar v1_3 = java.util.Calendar.getInstance();
        v1_3.setTime(this.getCurrentCalendar().getTime());
        v1_3.add(1, p4);
        int v2_1 = java.util.Calendar.getInstance();
        if ((p4 <= 0) || (v1_3.get(1) <= v2_1.get(1))) {
            this.getCurrentCalendar().add(1, p4);
            this.G();
            return;
        } else {
            return;
        }
    }

    private static final void Y(com.yunke.helper.ui.logsummary.view.YearTimeSelectorView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d0(2022);
        return;
    }

    private static final void Z(com.yunke.helper.ui.logsummary.view.YearTimeSelectorView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d0(2023);
        return;
    }

    private static final void a0(com.yunke.helper.ui.logsummary.view.YearTimeSelectorView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d0(2024);
        return;
    }

    private static final void b0(com.yunke.helper.ui.logsummary.view.YearTimeSelectorView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d0(2025);
        return;
    }

    private final void c0()
    {
        try {
            int v0_9 = this.getCurrentCalendar().get(1);
            this.l = v0_9;
        } catch (Exception) {
            return;
        }
        if (this.o != null) {
            this.n = kotlin.collections.CollectionsKt.mutableListOf(new Integer[] {Integer.valueOf((v0_9 - 3)), Integer.valueOf((v0_9 - 2)), Integer.valueOf((v0_9 - 1)), Integer.valueOf(v0_9)}));
            int v0_6 = this.m;
            if ((v0_6 == 0) || (!v0_6.isEmpty())) {
                int v0_7 = v0_6.iterator();
                while (v0_7.hasNext()) {
                    if (((android.widget.TextView) v0_7.next()) == null) {
                        return;
                    }
                }
            } else {
            }
            int v0_10 = this.m.iterator();
            Object v1_5 = 0;
            while (v0_10.hasNext()) {
                int v2_0 = v0_10.next();
                boolean v3_0 = (v1_5 + 1);
                if (v1_5 < null) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                if (v1_5 < this.n.size()) {
                    ((android.widget.TextView) v2_0).setText(String.valueOf(((Number) this.n.get(v1_5)).intValue()));
                }
                v1_5 = v3_0;
            }
            this.e0();
            this.i0();
            if (!this.n.contains(Integer.valueOf(this.l))) {
                int v0_15;
                int v0_14 = this.n.iterator();
                if (v0_14.hasNext()) {
                    Object v1_15 = v0_14.next();
                    if (v0_14.hasNext()) {
                        int v2_10 = Math.abs((((Number) v1_15).intValue() - this.l));
                        do {
                            boolean v3_4 = v0_14.next();
                            int v4_7 = Math.abs((((Number) v3_4).intValue() - this.l));
                            if (v2_10 > v4_7) {
                                v1_15 = v3_4;
                                v2_10 = v4_7;
                            }
                        } while(v0_14.hasNext());
                    }
                    v0_15 = v1_15;
                } else {
                    v0_15 = 0;
                }
                int v0_1;
                int v0_16 = ((Integer) v0_15);
                if (v0_16 == 0) {
                    v0_1 = ((Number) kotlin.collections.CollectionsKt.last(this.n)).intValue();
                } else {
                    v0_1 = v0_16.intValue();
                }
                this.d0(v0_1);
                return;
            } else {
                this.d0(this.l);
                return;
            }
        } else {
            return;
        }
    }

    private final void d0(int p7)
    {
        try {
            if (!this.m.isEmpty()) {
                if (p7 <= java.util.Calendar.getInstance().get(1)) {
                    if (this.n.contains(Integer.valueOf(p7))) {
                        this.l = p7;
                        java.util.List v0_11 = this.n.indexOf(Integer.valueOf(p7));
                        if ((v0_11 >= null) && (v0_11 < this.m.size())) {
                            this.setYear(p7);
                        }
                    } else {
                    }
                } else {
                }
            } else {
                java.util.List v0_1 = this.o;
                if (v0_1 != null) {
                    android.widget.TextView v1_0 = 0;
                    if (v0_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
                        v0_1 = 0;
                    }
                    java.util.List v0_2 = v0_1.tvYear2021;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "yearBinding.tvYear2021");
                    android.widget.TextView v3_1 = this.o;
                    if (v3_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
                        v3_1 = 0;
                    }
                    android.widget.TextView v3_2 = v3_1.tvYear2022;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "yearBinding.tvYear2022");
                    android.widget.TextView v4_1 = this.o;
                    if (v4_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
                        v4_1 = 0;
                    }
                    android.widget.TextView v4_2 = v4_1.tvYear2023;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "yearBinding.tvYear2023");
                    com.yunke.helper.ui.databinding.ItemYearSelectorBinding v5_1 = this.o;
                    if (v5_1 != null) {
                        v1_0 = v5_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
                    }
                    android.widget.TextView v1_1 = v1_0.tvYear2024;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "yearBinding.tvYear2024");
                    this.m = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v0_2, v3_2, v4_2, v1_1}));
                }
            }
        } catch (Exception) {
        }
        return;
    }

    private final void e0()
    {
        try {
            java.util.Iterator v0_1 = this.m.iterator();
            int v1_3 = 0;
        } catch (Exception) {
            return;
        }
        while (v0_1.hasNext()) {
            android.widget.TextView v2_2 = v0_1.next();
            int v3 = (v1_3 + 1);
            if (v1_3 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            android.widget.TextView v2_0 = ((android.widget.TextView) v2_2);
            if (v1_3 < this.n.size()) {
                int v1_2 = ((Number) this.n.get(v1_3)).intValue();
                if (v2_0 != null) {
                    v2_0.setOnClickListener(new com.yunke.helper.ui.logsummary.view.o(this, v1_2));
                }
            }
            v1_3 = v3;
        }
        return;
    }

    private static final void f0(com.yunke.helper.ui.logsummary.view.YearTimeSelectorView p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d0(p1);
        return;
    }

    private static final void g0(com.yunke.helper.ui.logsummary.view.YearTimeSelectorView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.X(-1);
        return;
    }

    private static final void h0(com.yunke.helper.ui.logsummary.view.YearTimeSelectorView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.X(1);
        return;
    }

    private final void i0()
    {
        try {
            if (!this.m.isEmpty()) {
                if (!this.n.isEmpty()) {
                    int v0_1 = java.util.Calendar.getInstance().get(1);
                    java.util.Iterator v1_2 = this.m.iterator();
                    int v2_0 = 0;
                    while (v1_2.hasNext()) {
                        android.widget.TextView v3_1 = v1_2.next();
                        int v4 = (v2_0 + 1);
                        if (v2_0 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        android.widget.TextView v3_2 = ((android.widget.TextView) v3_1);
                        if ((v2_0 < this.n.size()) && (v3_2 != null)) {
                            int v2_4;
                            if (((Number) this.n.get(v2_0)).intValue() > v0_1) {
                                v2_4 = 1050253722;
                            } else {
                                v2_4 = 1065353216;
                            }
                            v3_2.setAlpha(v2_4);
                        }
                        v2_0 = v4;
                    }
                } else {
                }
            } else {
            }
        } catch (Exception) {
        }
        return;
    }

    private final void j0()
    {
        try {
            if (!this.m.isEmpty()) {
                java.util.List v0_7 = this.getCurrentCalendar().get(1);
                if ((this.n.contains(Integer.valueOf(v0_7))) && (!this.m.isEmpty())) {
                    this.l = v0_7;
                    this.H(this.n.indexOf(Integer.valueOf(v0_7)), this.m);
                }
            } else {
                java.util.List v0_1 = this.o;
                if (v0_1 != null) {
                    android.widget.TextView v1_0 = 0;
                    if (v0_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
                        v0_1 = 0;
                    }
                    java.util.List v0_2 = v0_1.tvYear2021;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "yearBinding.tvYear2021");
                    android.widget.TextView v3_1 = this.o;
                    if (v3_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
                        v3_1 = 0;
                    }
                    android.widget.TextView v3_2 = v3_1.tvYear2022;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "yearBinding.tvYear2022");
                    android.widget.TextView v4_1 = this.o;
                    if (v4_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
                        v4_1 = 0;
                    }
                    android.widget.TextView v4_2 = v4_1.tvYear2023;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "yearBinding.tvYear2023");
                    com.yunke.helper.ui.databinding.ItemYearSelectorBinding v5_1 = this.o;
                    if (v5_1 != null) {
                        v1_0 = v5_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
                    }
                    android.widget.TextView v1_1 = v1_0.tvYear2024;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "yearBinding.tvYear2024");
                    this.m = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v0_2, v3_2, v4_2, v1_1}));
                }
            }
        } catch (Exception) {
        }
        return;
    }

    private final void k0()
    {
        try {
            String v0_2 = this.getCurrentCalendar().get(1);
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append(v0_2);
            v1_2.append("年");
            this.O(v1_2.toString());
        } catch (Exception) {
        }
        return;
    }

    private final void l0()
    {
        try {
            java.util.Iterator v0_7 = this.getCurrentCalendar().get(1);
        } catch (Exception) {
            return;
        }
        if (!this.n.contains(Integer.valueOf(v0_7))) {
            this.n = kotlin.collections.CollectionsKt.mutableListOf(new Integer[] {Integer.valueOf((v0_7 - 1)), Integer.valueOf(v0_7), Integer.valueOf((v0_7 + 1)), Integer.valueOf((v0_7 + 2))}));
            java.util.Iterator v0_6 = this.m.iterator();
            int v1_3 = 0;
            while (v0_6.hasNext()) {
                android.widget.TextView v2_2 = v0_6.next();
                int v3_2 = (v1_3 + 1);
                if (v1_3 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                if (v1_3 < this.n.size()) {
                    ((android.widget.TextView) v2_2).setText(String.valueOf(((Number) this.n.get(v1_3)).intValue()));
                }
                v1_3 = v3_2;
            }
            this.e0();
        }
        this.i0();
        return;
    }

    private final void m0()
    {
        try {
            java.util.Iterator v0_1 = this.getCurrentCalendar().get(1);
        } catch (Exception) {
            return;
        }
        if (this.m.isEmpty()) {
            int v1_5 = this.o;
            if (v1_5 == 0) {
                return;
            } else {
                android.widget.TextView v2_0 = 0;
                if (v1_5 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
                    v1_5 = 0;
                }
                int v1_6 = v1_5.tvYear2021;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "yearBinding.tvYear2021");
                int v4_2 = this.o;
                if (v4_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
                    v4_2 = 0;
                }
                int v4_3 = v4_2.tvYear2022;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "yearBinding.tvYear2022");
                java.util.List v5_4 = this.o;
                if (v5_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
                    v5_4 = 0;
                }
                java.util.List v5_5 = v5_4.tvYear2023;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "yearBinding.tvYear2023");
                com.yunke.helper.ui.databinding.ItemYearSelectorBinding v6_1 = this.o;
                if (v6_1 != null) {
                    v2_0 = v6_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
                }
                android.widget.TextView v2_1 = v2_0.tvYear2024;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "yearBinding.tvYear2024");
                this.m = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v1_6, v4_3, v5_5, v2_1}));
            }
        }
        if (!this.n.contains(Integer.valueOf(v0_1))) {
            java.util.Iterator v0_4;
            if (!this.p) {
                v0_4 = kotlin.collections.CollectionsKt.mutableListOf(new Integer[] {Integer.valueOf((v0_1 - 3)), Integer.valueOf((v0_1 - 2)), Integer.valueOf((v0_1 - 1)), Integer.valueOf(v0_1)}));
            } else {
                v0_4 = kotlin.collections.CollectionsKt.mutableListOf(new Integer[] {Integer.valueOf(v0_1), Integer.valueOf((v0_1 + 1)), Integer.valueOf((v0_1 + 2)), Integer.valueOf((v0_1 + 3))}));
            }
            this.n = v0_4;
            if (!this.m.isEmpty()) {
                java.util.Iterator v0_11 = this.m.iterator();
                int v1_4 = 0;
                while (v0_11.hasNext()) {
                    android.widget.TextView v3_0 = v0_11.next();
                    int v4_0 = (v1_4 + 1);
                    if (v1_4 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    if (v1_4 < this.n.size()) {
                        ((android.widget.TextView) v3_0).setText(String.valueOf(((Number) this.n.get(v1_4)).intValue()));
                    }
                    v1_4 = v4_0;
                }
                this.e0();
            }
        }
        this.p = 0;
        this.i0();
        return;
    }

    protected void G()
    {
        this.k0();
        this.m0();
        this.j0();
        return;
    }

    protected void M()
    {
        this.getTvPrev().setText("前一年");
        this.getTvNext().setText("后一年");
        this.getTvPrev().setOnClickListener(new com.yunke.helper.ui.logsummary.view.p(this));
        this.getTvNext().setOnClickListener(new com.yunke.helper.ui.logsummary.view.q(this));
        return;
    }

    protected boolean N()
    {
        return 1;
    }

    protected String getCurrentTimeValue()
    {
        return String.valueOf(this.getCurrentCalendar().get(1));
    }

    protected String getInitialTimeText()
    {
        String v0_2 = this.getCurrentCalendar().get(1);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append(v0_2);
        v1_2.append("年");
        return v1_2.toString();
    }

    protected int getTimeType()
    {
        return 3;
    }

    protected void s()
    {
        try {
            android.widget.TextView v0_13 = com.yunke.helper.ui.databinding.ItemYearSelectorBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this.getFlTimeContent(), 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "inflate(LayoutInflater.f…t), flTimeContent, false)");
            this.o = v0_13;
            android.widget.TextView v0_1 = this.getFlTimeContent();
            com.yunke.helper.ui.logsummary.view.u v1_0 = this.o;
            com.yunke.helper.ui.databinding.ItemYearSelectorBinding v2_0 = 0;
        } catch (Exception) {
            return;
        }
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
            v1_0 = 0;
        }
        v0_1.addView(v1_0.getRoot());
        android.widget.TextView v0_2 = this.o;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
            v0_2 = 0;
        }
        android.widget.TextView v0_3 = v0_2.tvYear2021;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "yearBinding.tvYear2021");
        com.yunke.helper.ui.logsummary.view.u v1_3 = this.o;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
            v1_3 = 0;
        }
        com.yunke.helper.ui.logsummary.view.u v1_4 = v1_3.tvYear2022;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "yearBinding.tvYear2022");
        android.widget.TextView v4_1 = this.o;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
            v4_1 = 0;
        }
        android.widget.TextView v4_2 = v4_1.tvYear2023;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "yearBinding.tvYear2023");
        android.widget.TextView v5_1 = this.o;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
            v5_1 = 0;
        }
        android.widget.TextView v5_2 = v5_1.tvYear2024;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "yearBinding.tvYear2024");
        this.m = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v0_3, v1_4, v4_2, v5_2}));
        android.widget.TextView v0_7 = this.o;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
            v0_7 = 0;
        }
        v0_7.tvYear2021.setOnClickListener(new com.yunke.helper.ui.logsummary.view.r(this));
        android.widget.TextView v0_9 = this.o;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
            v0_9 = 0;
        }
        v0_9.tvYear2022.setOnClickListener(new com.yunke.helper.ui.logsummary.view.s(this));
        android.widget.TextView v0_11 = this.o;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
            v0_11 = 0;
        }
        v0_11.tvYear2023.setOnClickListener(new com.yunke.helper.ui.logsummary.view.t(this));
        android.widget.TextView v0_14 = this.o;
        if (v0_14 != null) {
            v2_0 = v0_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearBinding");
        }
        v2_0.tvYear2024.setOnClickListener(new com.yunke.helper.ui.logsummary.view.u(this));
        this.c0();
        return;
    }
}
