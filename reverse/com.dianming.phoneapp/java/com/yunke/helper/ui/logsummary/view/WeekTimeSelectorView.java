package com.yunke.helper.ui.logsummary.view;
public final class WeekTimeSelectorView extends com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView implements com.haibin.calendarview.CalendarView$l, com.haibin.calendarview.CalendarView$r, com.haibin.calendarview.CalendarView$j {
    public static final int v = 8;
    private com.haibin.calendarview.CalendarLayout l;
    private com.haibin.calendarview.CalendarView m;
    private android.widget.TextView n;
    private com.yunke.helper.ui.databinding.ContentWeekCalendarBinding o;
    private final java.text.SimpleDateFormat p;
    private boolean q;
    private final java.util.Set r;
    private final java.util.Map s;
    private String t;
    private com.yunke.helper.ui.logsummary.view.WeekTimeSelectorView$OnMultiWeekSelectedListener u;

    static WeekTimeSelectorView()
    {
        return;
    }

    public WeekTimeSelectorView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public WeekTimeSelectorView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public WeekTimeSelectorView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        super.p = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault());
        super.r = new java.util.LinkedHashSet();
        super.s = new java.util.LinkedHashMap();
        return;
    }

    public synthetic WeekTimeSelectorView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static synthetic void Q(com.yunke.helper.ui.logsummary.view.WeekTimeSelectorView p0, int p1, int p2)
    {
        com.yunke.helper.ui.logsummary.view.WeekTimeSelectorView.V(p0, p1, p2);
        return;
    }

    public static synthetic void R(com.yunke.helper.ui.logsummary.view.WeekTimeSelectorView p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.WeekTimeSelectorView.a0(p0, p1);
        return;
    }

    private final void T(com.haibin.calendarview.c p7)
    {
        java.util.Calendar v0_0 = p7.C();
        String v1_1 = p7.t();
        String v2_2 = p7.j();
        java.util.Calendar v3_6 = new StringBuilder();
        v3_6.append("handleDateClick called - date: ");
        v3_6.append(v0_0);
        v3_6.append("-");
        v3_6.append(v1_1);
        v3_6.append("-");
        v3_6.append(v2_2);
        com.yunke.util.j.a("WeekTimeSelectorView", v3_6.toString());
        java.util.Calendar v0_3 = java.util.Calendar.getInstance();
        v0_3.set(p7.C(), (p7.t() - 1), p7.j());
        String v7_2 = java.util.Calendar.getInstance();
        String v2_1 = java.util.Calendar.getInstance();
        v2_1.setTime(v0_3.getTime());
        v2_1.setFirstDayOfWeek(2);
        v2_1.setMinimalDaysInFirstWeek(4);
        while (v2_1.get(7) != 2) {
            v2_1.add(5, -1);
        }
        java.util.Calendar v3_4 = java.util.Calendar.getInstance();
        v3_4.setTime(v2_1.getTime());
        v3_4.add(5, 6);
        if (!v2_1.after(v7_2)) {
            this.r.clear();
            this.s.clear();
            String v7_6 = 0;
            this.t = 0;
            String v2_3 = this.m;
            if (v2_3 != null) {
                v7_6 = v2_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            }
            v7_6.i();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "selectedCalendar");
            this.X(v0_3);
            com.yunke.util.j.a("WeekTimeSelectorView", "handleDateClick completed");
            return;
        } else {
            com.yunke.util.j.a("WeekTimeSelectorView", "Selected week starts after today, not selecting");
            return;
        }
    }

    private final void U()
    {
        com.yunke.util.j.a("WeekTimeSelectorView", "initCalendar called");
        this.d0();
        String v0_8 = this.m;
        com.haibin.calendarview.CalendarView v3 = 0;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v0_8 = 0;
        }
        v0_8.z();
        String v0_1 = this.l;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarLayout");
            v0_1 = 0;
        }
        v0_1.B();
        String v0_3 = this.m;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v0_3 = 0;
        }
        v0_3.setWeekView(com.yunke.helper.ui.logsummary.view.CircleWeekView);
        String v0_4 = this.m;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v0_4 = 0;
        }
        v0_4.setMonthView(com.yunke.helper.ui.logsummary.view.CircleMonthView);
        String v0_5 = this.m;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v0_5 = 0;
        }
        v0_5.setOnCalendarSelectListener(this);
        com.yunke.util.j.a("WeekTimeSelectorView", "Calendar select listener set");
        String v0_7 = this.m;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v0_7 = 0;
        }
        v0_7.setOnYearChangeListener(this);
        String v0_9 = this.m;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v0_9 = 0;
        }
        com.haibin.calendarview.CalendarView v5;
        v0_9.setOnMonthChangeListener(new com.yunke.helper.ui.logsummary.view.n(this));
        String v0_10 = java.util.Calendar.getInstance();
        int v4_4 = this.m;
        if (v4_4 != 0) {
            v5 = v4_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v5 = 0;
        }
        v5.Q(1900, 1, 1, v0_10.get(1), (v0_10.get(2) + 1), v0_10.get(5));
        this.c0();
        String v0_11 = this.m;
        if (v0_11 != null) {
            v3 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
        }
        v3.w(this.getCurrentCalendar().get(1), (this.getCurrentCalendar().get(2) + 1), this.getCurrentCalendar().get(5));
        com.yunke.util.j.a("WeekTimeSelectorView", "Calendar initialized successfully");
        return;
    }

    private static final void V(com.yunke.helper.ui.logsummary.view.WeekTimeSelectorView p0, int p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d0();
        return;
    }

    private final void W()
    {
        if (this.q) {
            com.yunke.util.j.a("WeekTimeSelectorView", "selectCurrentWeek called");
            String v0_6 = java.util.Calendar.getInstance();
            if (this.getCurrentCalendar().after(v0_6)) {
                this.getCurrentCalendar().setTime(v0_6.getTime());
            }
            String v0_3 = new com.haibin.calendarview.c();
            v0_3.b0(this.getCurrentCalendar().get(1));
            v0_3.T((this.getCurrentCalendar().get(2) + 1));
            v0_3.N(this.getCurrentCalendar().get(5));
            this.T(v0_3);
            com.yunke.util.j.a("WeekTimeSelectorView", "selectCurrentWeek completed");
            return;
        } else {
            return;
        }
    }

    private final void X(java.util.Calendar p14)
    {
        java.util.Map v1_9 = p14.get(1);
        String v3_5 = (p14.get(2) + 1);
        String v5_1 = p14.get(5);
        int v6_1 = new StringBuilder();
        v6_1.append("selectWeekRangeByDate called - date: ");
        v6_1.append(v1_9);
        v6_1.append("-");
        v6_1.append(v3_5);
        v6_1.append("-");
        v6_1.append(v5_1);
        com.yunke.util.j.a("WeekTimeSelectorView", v6_1.toString());
        String v3_1 = java.util.Calendar.getInstance();
        int v6_4 = java.util.Calendar.getInstance();
        v6_4.setTime(p14.getTime());
        v6_4.setFirstDayOfWeek(2);
        v6_4.setMinimalDaysInFirstWeek(4);
        while (v6_4.get(7) != 2) {
            v6_4.add(5, -1);
        }
        java.util.Calendar v8_3 = java.util.Calendar.getInstance();
        v8_3.setTime(v6_4.getTime());
        v8_3.add(5, 6);
        if (v8_3.after(v3_1)) {
            v8_3 = java.util.Calendar.getInstance();
            v8_3.setTime(v3_1.getTime());
        }
        v6_4.setFirstDayOfWeek(2);
        v6_4.setMinimalDaysInFirstWeek(4);
        String v3_4 = v6_4.get(1);
        com.haibin.calendarview.c[] v7_16 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v6_4.get(3))}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_16, "format(format, *args)");
        int v9_14 = new StringBuilder();
        v9_14.append(v3_4);
        v9_14.append("-W");
        v9_14.append(v7_16);
        String v3_7 = v9_14.toString();
        com.haibin.calendarview.c[] v7_18 = new StringBuilder();
        v7_18.append("Week range - weekKey: ");
        v7_18.append(v3_7);
        com.yunke.util.j.a("WeekTimeSelectorView", v7_18.toString());
        com.haibin.calendarview.c[] v7_20 = v6_4.get(1);
        int v9_17 = (v6_4.get(2) + 1);
        int v10_1 = v6_4.get(5);
        StringBuilder v11_3 = new StringBuilder();
        v11_3.append("Week start (Monday): ");
        v11_3.append(v7_20);
        v11_3.append("-");
        v11_3.append(v9_17);
        v11_3.append("-");
        v11_3.append(v10_1);
        com.yunke.util.j.a("WeekTimeSelectorView", v11_3.toString());
        com.haibin.calendarview.c[] v7_1 = v8_3.get(1);
        int v9_1 = (v8_3.get(2) + 1);
        int v10_0 = v8_3.get(5);
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("Week end (actual): ");
        v11_1.append(v7_1);
        v11_1.append("-");
        v11_1.append(v9_1);
        v11_1.append("-");
        v11_1.append(v10_0);
        com.yunke.util.j.a("WeekTimeSelectorView", v11_1.toString());
        this.r.add(v3_7);
        this.t = v3_7;
        this.s.put(v3_7, new kotlin.Pair(v6_4, v8_3));
        java.util.Map v1_3 = java.util.Calendar.getInstance();
        v1_3.setTime(v6_4.getTime());
        int v6_3 = 0;
        while (!v1_3.after(v8_3)) {
            com.haibin.calendarview.c[] v7_7 = new com.haibin.calendarview.c();
            v7_7.b0(v1_3.get(1));
            v7_7.T((v1_3.get(2) + 1));
            v7_7.N(v1_3.get(5));
            int v9_6 = this.m;
            if (v9_6 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
                v9_6 = 0;
            }
            v9_6.t(new com.haibin.calendarview.c[] {v7_7}));
            v1_3.add(5, 1);
            v6_3++;
        }
        String v0_2 = new StringBuilder();
        v0_2.append("Added ");
        v0_2.append(v6_3);
        v0_2.append(" days to multi-select for week: ");
        v0_2.append(v3_7);
        com.yunke.util.j.a("WeekTimeSelectorView", v0_2.toString());
        this.getCurrentCalendar().setTime(p14.getTime());
        this.h0();
        this.c0();
        String v14_2 = this.u;
        if (v14_2 != null) {
            v14_2.a(kotlin.collections.CollectionsKt.toList(this.r), kotlin.collections.MapsKt.toMap(this.s));
        }
        String v14_4 = new StringBuilder();
        v14_4.append("selectWeekRangeByDate completed - selected week: ");
        v14_4.append(v3_7);
        com.yunke.util.j.a("WeekTimeSelectorView", v14_4.toString());
        return;
    }

    private final void Y(int p3, int p4, int p5)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("setWeekByDate called with: ");
        v0_1.append(p3);
        v0_1.append("-");
        v0_1.append(p4);
        v0_1.append("-");
        v0_1.append(p5);
        com.yunke.util.j.a("WeekTimeSelectorView", v0_1.toString());
        String v0_3 = java.util.Calendar.getInstance();
        v0_3.set(p3, (p4 - 1), p5);
        int v4_3 = v0_3.get(3);
        StringBuilder v5_2 = new StringBuilder();
        v5_2.append("Calculated week of year: ");
        v5_2.append(v4_3);
        com.yunke.util.j.a("WeekTimeSelectorView", v5_2.toString());
        this.L(p3, v4_3);
        StringBuilder v5_5 = new StringBuilder();
        v5_5.append("setWeek called with year: ");
        v5_5.append(p3);
        v5_5.append(", week: ");
        v5_5.append(v4_3);
        com.yunke.util.j.a("WeekTimeSelectorView", v5_5.toString());
        return;
    }

    private final void Z()
    {
        this.getBinding().clTopShowTime.setOnClickListener(new com.yunke.helper.ui.logsummary.view.m(this));
        return;
    }

    private static final void a0(com.yunke.helper.ui.logsummary.view.WeekTimeSelectorView p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p1.getFlTimeContent().getVisibility() != 0) {
            p1.getFlTimeContent().setVisibility(0);
            p1.getBinding().llBottomCollapse.setVisibility(0);
            p1.b0();
            return;
        } else {
            p1.getFlTimeContent().setVisibility(8);
            p1.getBinding().llBottomCollapse.setVisibility(8);
            return;
        }
    }

    private final void b0()
    {
        com.yunke.util.j.a("WeekTimeSelectorView", "syncCalendarToCurrentMonth called");
        int v0_1 = this.m;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v0_1 = 0;
        }
        v0_1.w(this.getCurrentCalendar().get(1), (this.getCurrentCalendar().get(2) + 1), this.getCurrentCalendar().get(5));
        this.d0();
        return;
    }

    private final void c0()
    {
        if (!this.q) {
            this.g0();
            return;
        } else {
            this.e0();
            return;
        }
    }

    private final void d0()
    {
        String v0_2 = this.getCurrentCalendar().get(1);
        int v2_0 = (this.getCurrentCalendar().get(2) + 1);
        String v3_1 = new com.haibin.calendarview.c();
        v3_1.b0(v0_2);
        v3_1.T(v2_0);
        v3_1.N(1);
        String v1_0 = this.n;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvMonthYear");
            v1_0 = 0;
        }
        String v3_3 = new StringBuilder();
        v3_3.append(v0_2);
        v3_3.append("年");
        v3_3.append(v2_0);
        v3_3.append("月");
        v1_0.setText(v3_3.toString());
        String v1_4 = new StringBuilder();
        v1_4.append("Updated month year display: ");
        v1_4.append(v0_2);
        v1_4.append("年");
        v1_4.append(v2_0);
        v1_4.append("月 ");
        com.yunke.util.j.a("WeekTimeSelectorView", v1_4.toString());
        return;
    }

    private final void e0()
    {
        String v0_1 = new java.util.LinkedHashMap();
        String v1_7 = this.s.entrySet().iterator();
        while (v1_7.hasNext()) {
            String v2_2 = ((java.util.Map$Entry) v1_7.next());
            v2_2.getKey();
            String v2_4 = ((kotlin.Pair) v2_2.getValue());
            int v3_2 = ((java.util.Calendar) v2_4.component1());
            v2_4.component2();
            String v2_6 = java.util.Calendar.getInstance();
            v2_6.setTime(v3_2.getTime());
            int v3_4 = 0;
            while (v3_4 < 7) {
                com.haibin.calendarview.c v4_2 = new com.haibin.calendarview.c();
                v4_2.b0(v2_6.get(1));
                v4_2.T((v2_6.get(2) + 1));
                v4_2.N(v2_6.get(5));
                v4_2.U("选中");
                String v7_2 = v4_2.C();
                int v8 = v4_2.t();
                int v9 = v4_2.j();
                StringBuilder v10_1 = new StringBuilder();
                v10_1.append(v7_2);
                v10_1.append("-");
                v10_1.append(v8);
                v10_1.append("-");
                v10_1.append(v9);
                v0_1.put(v10_1.toString(), v4_2);
                v2_6.add(5, 1);
                v3_4++;
            }
        }
        String v1_0 = this.m;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v1_0 = 0;
        }
        v1_0.setSchemeDate(v0_1);
        String v0_3 = this.r.size();
        String v1_4 = new StringBuilder();
        v1_4.append("updateMultiWeekScheme completed, marked ");
        v1_4.append(v0_3);
        v1_4.append(" weeks");
        com.yunke.util.j.a("WeekTimeSelectorView", v1_4.toString());
        return;
    }

    private final void f0()
    {
        if (this.q) {
            com.yunke.util.j.a("WeekTimeSelectorView", "updateSelectedWeekFromCurrentCalendar called");
            if (!this.getCurrentCalendar().after(java.util.Calendar.getInstance())) {
                com.haibin.calendarview.c v0_3 = new com.haibin.calendarview.c();
                v0_3.b0(this.getCurrentCalendar().get(1));
                v0_3.T((this.getCurrentCalendar().get(2) + 1));
                v0_3.N(this.getCurrentCalendar().get(5));
                this.T(v0_3);
                return;
            } else {
                com.yunke.util.j.a("WeekTimeSelectorView", "Current calendar is after today, not updating selection");
                return;
            }
        } else {
            return;
        }
    }

    private final void g0()
    {
        String v0_1 = new java.util.LinkedHashMap();
        String v1_3 = java.util.Calendar.getInstance();
        v1_3.setTime(this.getCurrentCalendar().getTime());
        v1_3.setFirstDayOfWeek(2);
        v1_3.setMinimalDaysInFirstWeek(4);
        while (v1_3.get(7) != 2) {
            v1_3.add(5, -1);
        }
        String v4_1 = java.util.Calendar.getInstance();
        v4_1.setTime(v1_3.getTime());
        String v1_1 = 0;
        while (v1_1 < 7) {
            com.haibin.calendarview.c v7_1 = new com.haibin.calendarview.c();
            v7_1.b0(v4_1.get(1));
            v7_1.T((v4_1.get(2) + 1));
            v7_1.N(v4_1.get(5));
            v7_1.U("周");
            String v8_5 = v7_1.C();
            int v9 = v7_1.t();
            int v10 = v7_1.j();
            StringBuilder v11_1 = new StringBuilder();
            v11_1.append(v8_5);
            v11_1.append("-");
            v11_1.append(v9);
            v11_1.append("-");
            v11_1.append(v10);
            v0_1.put(v11_1.toString(), v7_1);
            v4_1.add(5, 1);
            v1_1++;
        }
        String v1_2 = this.m;
        com.haibin.calendarview.CalendarView v3_2 = 0;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v1_2 = 0;
        }
        v1_2.setSchemeDate(v0_1);
        String v0_2 = this.m;
        if (v0_2 != null) {
            v3_2 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
        }
        v3_2.w(this.getCurrentCalendar().get(1), (this.getCurrentCalendar().get(2) + 1), this.getCurrentCalendar().get(5));
        com.yunke.util.j.a("WeekTimeSelectorView", "updateSingleWeekScheme completed");
        return;
    }

    private final void h0()
    {
        String v0_2;
        if (!this.q) {
            String v0_17 = java.util.Calendar.getInstance();
            v0_17.setTime(this.getCurrentCalendar().getTime());
            v0_17.setFirstDayOfWeek(2);
            v0_17.setMinimalDaysInFirstWeek(4);
            int v3_0 = v0_17.get(1);
            String v0_1 = v0_17.get(3);
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append(v3_0);
            v2_2.append("年第");
            v2_2.append(v0_1);
            v2_2.append("周");
            v0_2 = v2_2.toString();
        } else {
            if (!this.r.isEmpty()) {
                if (this.r.size() != 1) {
                    String v0_8 = this.r.size();
                    StringBuilder v1_2 = new StringBuilder();
                    v1_2.append("已选择");
                    v1_2.append(v0_8);
                    v1_2.append("周");
                    v0_2 = v1_2.toString();
                } else {
                    String v0_13 = ((kotlin.Pair) this.s.get(((String) kotlin.collections.CollectionsKt.first(this.r))));
                    if (v0_13 == null) {
                        v0_2 = "已选择1周";
                    } else {
                        String v0_15 = ((java.util.Calendar) v0_13.getFirst());
                        v0_15.setFirstDayOfWeek(2);
                        v0_15.setMinimalDaysInFirstWeek(4);
                        int v3_2 = v0_15.get(1);
                        String v0_16 = v0_15.get(3);
                        StringBuilder v2_5 = new StringBuilder();
                        v2_5.append(v3_2);
                        v2_5.append("年第");
                        v2_5.append(v0_16);
                        v2_5.append("周");
                        v0_2 = v2_5.toString();
                    }
                }
            } else {
                v0_2 = "请选择周";
            }
        }
        StringBuilder v1_4 = new StringBuilder();
        v1_4.append("updateWeekDisplay: ");
        v1_4.append(v0_2);
        com.yunke.util.j.a("WeekTimeSelectorView", v1_4.toString());
        this.O(v0_2);
        return;
    }

    protected void F()
    {
        com.yunke.util.j.a("WeekTimeSelectorView", "onWeekChanged called");
        if (!this.q) {
            this.h0();
            this.c0();
        }
        return;
    }

    protected void M()
    {
        this.getTvPrev().setText("前一周");
        this.getTvNext().setText("后一周");
        return;
    }

    protected boolean N()
    {
        return 1;
    }

    public final void S()
    {
        this.r.clear();
        this.s.clear();
        String v0_1 = 0;
        this.t = 0;
        if (this.q) {
            java.util.List v1_4 = this.m;
            if (v1_4 != null) {
                v0_1 = v1_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            }
            v0_1.i();
        }
        this.h0();
        this.c0();
        String v0_2 = this.u;
        if (v0_2 != null) {
            v0_2.a(kotlin.collections.CollectionsKt.toList(this.r), kotlin.collections.MapsKt.toMap(this.s));
        }
        return;
    }

    public void a(com.haibin.calendarview.c p3, int p4, int p5)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("onCalendarMultiSelect called - curSize: ");
        v0_1.append(p4);
        v0_1.append(", maxSize: ");
        v0_1.append(p5);
        com.yunke.util.j.a("WeekTimeSelectorView", v0_1.toString());
        if (p3 != null) {
            this.T(p3);
        }
        return;
    }

    public void b(com.haibin.calendarview.c p2, int p3)
    {
        String v2_1 = new StringBuilder();
        v2_1.append("onMultiSelectOutOfSize called - maxSize: ");
        v2_1.append(p3);
        com.yunke.util.j.a("WeekTimeSelectorView", v2_1.toString());
        return;
    }

    public void c(com.haibin.calendarview.c p3)
    {
        com.yunke.util.j.a("WeekTimeSelectorView", "onCalendarMultiSelectOutOfRange called");
        if (p3 != null) {
            this.T(p3);
        }
        return;
    }

    public void e(int p3)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("onYearChange called with year: ");
        v0_1.append(p3);
        com.yunke.util.j.a("WeekTimeSelectorView", v0_1.toString());
        return;
    }

    public void g(com.haibin.calendarview.c p10, boolean p11)
    {
        String v1_0;
        int v0_0 = 0;
        if (p10 == 0) {
            v1_0 = 0;
        } else {
            v1_0 = Integer.valueOf(p10.C());
        }
        String v2_1;
        if (p10 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = Integer.valueOf(p10.t());
        }
        if (p10 != 0) {
            v0_0 = Integer.valueOf(p10.j());
        }
        int v3_2 = new StringBuilder();
        v3_2.append("onCalendarSelect called - isClick: ");
        v3_2.append(p11);
        v3_2.append(", calendar: ");
        v3_2.append(v1_0);
        v3_2.append("-");
        v3_2.append(v2_1);
        v3_2.append("-");
        v3_2.append(v0_0);
        com.yunke.util.j.a("WeekTimeSelectorView", v3_2.toString());
        if ((p10 != 0) && (p11 != 0)) {
            if (!this.q) {
                int v11_6 = java.util.Calendar.getInstance();
                v11_6.set(p10.C(), (p10.t() - 1), p10.j());
                int v0_7 = java.util.Calendar.getInstance();
                int v3_5 = p10.C();
                String v5_2 = p10.t();
                int v6_0 = p10.j();
                String v7_1 = new StringBuilder();
                v7_1.append("Selected date: ");
                v7_1.append(v3_5);
                v7_1.append("-");
                v7_1.append(v5_2);
                v7_1.append("-");
                v7_1.append(v6_0);
                com.yunke.util.j.a("WeekTimeSelectorView", v7_1.toString());
                String v5_3 = v11_6.get(3);
                int v6_2 = new StringBuilder();
                v6_2.append("Selected week: ");
                v6_2.append(v5_3);
                com.yunke.util.j.a("WeekTimeSelectorView", v6_2.toString());
                String v5_5 = v0_7.get(3);
                int v6_4 = new StringBuilder();
                v6_4.append("Current week: ");
                v6_4.append(v5_5);
                com.yunke.util.j.a("WeekTimeSelectorView", v6_4.toString());
                if ((v11_6.get(1) <= v0_7.get(1)) && ((v11_6.get(1) != v0_7.get(1)) || (v11_6.get(3) <= v0_7.get(3)))) {
                    int v11_2 = p10.C();
                    int v0_2 = p10.t();
                    int v3_0 = p10.j();
                    StringBuilder v4_1 = new StringBuilder();
                    v4_1.append("Setting week by date: ");
                    v4_1.append(v11_2);
                    v4_1.append("-");
                    v4_1.append(v0_2);
                    v4_1.append("-");
                    v4_1.append(v3_0);
                    com.yunke.util.j.a("WeekTimeSelectorView", v4_1.toString());
                    this.Y(p10.C(), p10.t(), p10.j());
                    return;
                } else {
                    com.yunke.util.j.a("WeekTimeSelectorView", "Selected date exceeds current time limit");
                }
            } else {
                com.yunke.util.j.a("WeekTimeSelectorView", "Multi-select mode: selection will be handled in onCalendarMultiSelect");
                return;
            }
        }
        return;
    }

    protected String getCurrentTimeValue()
    {
        if ((!this.q) || (this.r.isEmpty())) {
            String v0_6 = java.util.Calendar.getInstance();
            v0_6.setTime(this.getCurrentCalendar().getTime());
            v0_6.setFirstDayOfWeek(2);
            v0_6.setMinimalDaysInFirstWeek(4);
            java.util.Set v1_4 = v0_6.get(1);
            String v0_2 = v0_6.get(3);
            String v2_2 = new StringBuilder();
            v2_2.append(v1_4);
            v2_2.append("-W");
            v2_2.append(v0_2);
            return v2_2.toString();
        } else {
            return kotlin.collections.CollectionsKt.joinToString$default(this.r, ",", 0, 0, 0, 0, 0, 62, 0);
        }
    }

    protected String getInitialTimeText()
    {
        if ((!this.q) || (this.r.isEmpty())) {
            String v0_2 = java.util.Calendar.getInstance();
            v0_2.setTime(this.getCurrentCalendar().getTime());
            v0_2.setFirstDayOfWeek(2);
            v0_2.setMinimalDaysInFirstWeek(4);
            int v3_0 = v0_2.get(1);
            String v0_3 = v0_2.get(3);
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append(v3_0);
            v2_2.append("年第");
            v2_2.append(v0_3);
            v2_2.append("周");
            return v2_2.toString();
        } else {
            if (this.r.size() != 1) {
                String v0_8 = this.r.size();
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("已选择");
                v1_2.append(v0_8);
                v1_2.append("周");
                return v1_2.toString();
            } else {
                String v0_14 = ((kotlin.Pair) this.s.get(((String) kotlin.collections.CollectionsKt.first(this.r))));
                if (v0_14 == null) {
                    return "已选择1周";
                } else {
                    String v0_17 = ((java.util.Calendar) v0_14.getFirst());
                    v0_17.setFirstDayOfWeek(2);
                    v0_17.setMinimalDaysInFirstWeek(4);
                    int v3_2 = v0_17.get(1);
                    String v0_18 = v0_17.get(3);
                    StringBuilder v2_5 = new StringBuilder();
                    v2_5.append(v3_2);
                    v2_5.append("年第");
                    v2_5.append(v0_18);
                    v2_5.append("周");
                    return v2_5.toString();
                }
            }
        }
    }

    public final java.util.Map getSelectedWeekRanges()
    {
        return kotlin.collections.MapsKt.toMap(this.s);
    }

    public final java.util.List getSelectedWeeks()
    {
        return kotlin.collections.CollectionsKt.toList(this.r);
    }

    protected int getTimeType()
    {
        return 1;
    }

    public void i(com.haibin.calendarview.c p2)
    {
        com.yunke.util.j.a("WeekTimeSelectorView", "onCalendarOutOfRange called");
        return;
    }

    protected String m()
    {
        if ((!this.q) || (this.s.isEmpty())) {
            java.util.Calendar.getInstance();
            String v0_9 = java.util.Calendar.getInstance();
            v0_9.setTime(this.getCurrentCalendar().getTime());
            v0_9.setFirstDayOfWeek(2);
            v0_9.setMinimalDaysInFirstWeek(4);
            while (v0_9.get(7) != 2) {
                v0_9.add(5, -1);
            }
            Object v7_8 = java.util.Calendar.getInstance();
            v7_8.setTime(v0_9.getTime());
            v7_8.add(5, 6);
            String v0_14 = java.util.Calendar.getInstance();
            v0_14.set(11, 0);
            v0_14.set(12, 0);
            v0_14.set(13, 0);
            v0_14.set(14, 0);
            v7_8.set(11, 0);
            v7_8.set(12, 0);
            v7_8.set(13, 0);
            v7_8.set(14, 0);
            if (v7_8.after(v0_14)) {
                v7_8 = v0_14;
            }
            String v0_15 = v7_8.get(1);
            int v5_6 = (v7_8.get(2) + 1);
            StringBuilder v4_5 = v7_8.get(5);
            StringBuilder v6_2 = new StringBuilder();
            v6_2.append(v0_15);
            v6_2.append("年");
            v6_2.append(v5_6);
            v6_2.append("月");
            v6_2.append(v4_5);
            v6_2.append("日23:59:59");
            return v6_2.toString();
        } else {
            String v0_2;
            String v0_19 = this.s.values().iterator();
            if (v0_19.hasNext()) {
                Object v7_0 = v0_19.next();
                if (v0_19.hasNext()) {
                    long v8_0 = ((java.util.Calendar) ((kotlin.Pair) v7_0).getSecond()).getTimeInMillis();
                    do {
                        boolean v10_2 = v0_19.next();
                        long v11_0 = ((java.util.Calendar) ((kotlin.Pair) v10_2).getSecond()).getTimeInMillis();
                        if (v8_0 < v11_0) {
                            v7_0 = v10_2;
                            v8_0 = v11_0;
                        }
                    } while(v0_19.hasNext());
                }
                v0_2 = v7_0;
            } else {
                v0_2 = 0;
            }
            String v0_3 = ((kotlin.Pair) v0_2);
            if (v0_3 == null) {
                String v0_4 = java.util.Calendar.getInstance();
                Object v7_1 = v0_4.get(1);
                int v5_1 = (v0_4.get(2) + 1);
                String v0_5 = v0_4.get(5);
                StringBuilder v4_1 = new StringBuilder();
                v4_1.append(v7_1);
                v4_1.append("年");
                v4_1.append(v5_1);
                v4_1.append("月");
                v4_1.append(v0_5);
                v4_1.append("日23:59:59");
                return v4_1.toString();
            } else {
                String v0_8 = ((java.util.Calendar) v0_3.getSecond());
                Object v7_2 = v0_8.get(1);
                int v5_3 = (v0_8.get(2) + 1);
                String v0_10 = v0_8.get(5);
                StringBuilder v4_3 = new StringBuilder();
                v4_3.append(v7_2);
                v4_3.append("年");
                v4_3.append(v5_3);
                v4_3.append("月");
                v4_3.append(v0_10);
                v4_3.append("日23:59:59");
                return v4_3.toString();
            }
        }
    }

    protected void s()
    {
        com.yunke.util.j.a("WeekTimeSelectorView", "initSpecificContent called");
        String v0_1 = com.yunke.helper.ui.databinding.ContentWeekCalendarBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this.getFlTimeContent(), 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…t), flTimeContent, false)");
        this.o = v0_1;
        String v0_2 = this.getFlTimeContent();
        String v2_1 = this.o;
        com.yunke.helper.ui.databinding.ContentWeekCalendarBinding v3_0 = 0;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarBinding");
            v2_1 = 0;
        }
        v0_2.addView(v2_1.getRoot());
        String v0_3 = this.o;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarBinding");
            v0_3 = 0;
        }
        String v0_4 = v0_3.calendarLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "calendarBinding.calendarLayout");
        this.l = v0_4;
        String v0_5 = this.o;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarBinding");
            v0_5 = 0;
        }
        String v0_6 = v0_5.calendarView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "calendarBinding.calendarView");
        this.m = v0_6;
        String v0_8 = this.o;
        if (v0_8 != null) {
            v3_0 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarBinding");
        }
        String v0_9 = v3_0.tvMonthYear;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "calendarBinding.tvMonthYear");
        this.n = v0_9;
        com.yunke.util.j.a("WeekTimeSelectorView", "Calendar controls initialized");
        this.U();
        this.Z();
        return;
    }

    public final void setMultiSelectMode(boolean p4)
    {
        this.q = p4;
        com.haibin.calendarview.CalendarView v1 = 0;
        if (p4 == null) {
            String v4_8 = this.m;
            if (v4_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
                v4_8 = 0;
            }
            v4_8.setWeekView(com.yunke.helper.ui.logsummary.view.CircleWeekView);
            String v4_1 = this.m;
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
                v4_1 = 0;
            }
            v4_1.setMonthView(com.yunke.helper.ui.logsummary.view.CircleMonthView);
            String v4_2 = this.m;
            if (v4_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
                v4_2 = 0;
            }
            v4_2.setOnCalendarMultiSelectListener(0);
            String v4_3 = this.m;
            if (v4_3 != null) {
                v1 = v4_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            }
            v1.i();
        } else {
            this.r.clear();
            this.s.clear();
            this.t = 0;
            String v4_6 = this.m;
            if (v4_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
                v4_6 = 0;
            }
            v4_6.setWeekView(com.yunke.helper.ui.logsummary.view.CustomMultiWeekView);
            String v4_7 = this.m;
            if (v4_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
                v4_7 = 0;
            }
            v4_7.setMonthView(com.yunke.helper.ui.logsummary.view.CustomMultiMonthView);
            String v4_9 = this.m;
            if (v4_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
                v4_9 = 0;
            }
            v4_9.setOnCalendarMultiSelectListener(this);
            String v4_10 = this.m;
            if (v4_10 != null) {
                v1 = v4_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            }
            v1.setMaxMultiSelectSize(52);
            com.yunke.util.j.a("WeekTimeSelectorView", "Multi-select mode enabled");
            this.W();
        }
        this.M();
        this.h0();
        this.c0();
        return;
    }

    public final void setOnMultiWeekSelectedListener(com.yunke.helper.ui.logsummary.view.WeekTimeSelectorView$OnMultiWeekSelectedListener p1)
    {
        this.u = p1;
        return;
    }

    public void y()
    {
        super.y();
        this.b0();
        if (this.q) {
            this.f0();
        }
        return;
    }

    public void z()
    {
        super.z();
        this.b0();
        if (this.q) {
            this.f0();
        }
        return;
    }
}
