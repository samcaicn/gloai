package com.yunke.helper.ui.logsummary.view;
public final class DayTimeSelectorView extends com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView implements com.haibin.calendarview.CalendarView$l, com.haibin.calendarview.CalendarView$r {
    public static final int p = 8;
    private com.haibin.calendarview.CalendarLayout l;
    private com.haibin.calendarview.CalendarView m;
    private android.widget.TextView n;
    private com.yunke.helper.ui.databinding.ContentCalendarBinding o;

    static DayTimeSelectorView()
    {
        return;
    }

    public DayTimeSelectorView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public DayTimeSelectorView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public DayTimeSelectorView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        return;
    }

    public synthetic DayTimeSelectorView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static synthetic void Q(com.yunke.helper.ui.logsummary.view.DayTimeSelectorView p0, int p1, int p2)
    {
        com.yunke.helper.ui.logsummary.view.DayTimeSelectorView.S(p0, p1, p2);
        return;
    }

    private final void R()
    {
        int v0_0 = this.n;
        com.haibin.calendarview.CalendarView v1 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvMonthYear");
            v0_0 = 0;
        }
        int v2_0 = this.getCurrentCalendar().get(1);
        int v4_2 = (this.getCurrentCalendar().get(2) + 1);
        com.haibin.calendarview.CalendarView v6_1 = new StringBuilder();
        v6_1.append(v2_0);
        v6_1.append("年");
        v6_1.append(v4_2);
        v6_1.append("月");
        v0_0.setText(v6_1.toString());
        int v0_1 = this.m;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v0_1 = 0;
        }
        v0_1.z();
        int v0_3 = this.l;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarLayout");
            v0_3 = 0;
        }
        v0_3.B();
        int v0_5 = this.m;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v0_5 = 0;
        }
        v0_5.setOnCalendarSelectListener(this);
        int v0_6 = this.m;
        if (v0_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v0_6 = 0;
        }
        v0_6.setOnYearChangeListener(this);
        int v0_7 = this.m;
        if (v0_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v0_7 = 0;
        }
        com.haibin.calendarview.CalendarView v6_2;
        v0_7.setOnMonthChangeListener(new com.yunke.helper.ui.logsummary.view.e(this));
        int v0_8 = java.util.Calendar.getInstance();
        int v4_5 = this.m;
        if (v4_5 != 0) {
            v6_2 = v4_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v6_2 = 0;
        }
        v6_2.Q(1900, 1, 1, v0_8.get(1), (v0_8.get(2) + 1), v0_8.get(5));
        int v0_9 = this.m;
        if (v0_9 != 0) {
            v1 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
        }
        v1.w(this.getCurrentCalendar().get(1), (this.getCurrentCalendar().get(2) + 1), this.getCurrentCalendar().get(5));
        return;
    }

    private static final void S(com.yunke.helper.ui.logsummary.view.DayTimeSelectorView p1, int p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v1_1 = p1.n;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvMonthYear");
            v1_1 = 0;
        }
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append(p2);
        v0_2.append("年");
        v0_2.append(p3);
        v0_2.append("月");
        v1_1.setText(v0_2.toString());
        return;
    }

    private final void T()
    {
        String v0_4 = this.getCurrentCalendar().get(1);
        int v2_0 = (this.getCurrentCalendar().get(2) + 1);
        StringBuilder v1_1 = this.getCurrentCalendar().get(5);
        int v3_1 = this.m;
        String v4 = 0;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarView");
            v3_1 = 0;
        }
        v3_1.w(v0_4, v2_0, v1_1);
        StringBuilder v1_3 = this.n;
        if (v1_3 != null) {
            v4 = v1_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvMonthYear");
        }
        StringBuilder v1_6 = new StringBuilder();
        v1_6.append(v0_4);
        v1_6.append("年");
        v1_6.append(v2_0);
        v1_6.append("月");
        v4.setText(v1_6.toString());
        return;
    }

    private final void U()
    {
        String v0_5;
        String v0_0 = java.util.Calendar.getInstance();
        if ((this.getCurrentCalendar().get(1) != v0_0.get(1)) || (this.getCurrentCalendar().get(6) != v0_0.get(6))) {
            String v0_3 = this.getCurrentCalendar().get(1);
            int v1_5 = (this.getCurrentCalendar().get(2) + 1);
            int v2_1 = this.getCurrentCalendar().get(5);
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append(v0_3);
            v3_2.append("年");
            v3_2.append(v1_5);
            v3_2.append("月");
            v3_2.append(v2_1);
            v3_2.append("日");
            v0_5 = v3_2.toString();
        } else {
            String v0_7 = this.getCurrentCalendar().get(1);
            int v1_8 = (this.getCurrentCalendar().get(2) + 1);
            int v2_4 = this.getCurrentCalendar().get(5);
            StringBuilder v3_4 = new StringBuilder();
            v3_4.append(v0_7);
            v3_4.append("年");
            v3_4.append(v1_8);
            v3_4.append("月");
            v3_4.append(v2_4);
            v3_4.append("日/今天");
            v0_5 = v3_4.toString();
        }
        this.O(v0_5);
        return;
    }

    protected void D()
    {
        this.U();
        this.T();
        return;
    }

    protected void M()
    {
        this.getTvPrev().setText("前一天");
        this.getTvNext().setText("后一天");
        return;
    }

    protected boolean N()
    {
        return 1;
    }

    public void e(int p1)
    {
        return;
    }

    public void g(com.haibin.calendarview.c p5, boolean p6)
    {
        if ((p5 != 0) && (p6 != 0)) {
            int v6_2 = java.util.Calendar.getInstance();
            v6_2.set(p5.C(), (p5.t() - 1), p5.j());
            int v0_0 = java.util.Calendar.getInstance();
            if ((v6_2.get(1) <= v0_0.get(1)) && ((v6_2.get(1) != v0_0.get(1)) || (v6_2.get(6) <= v0_0.get(6)))) {
                this.I(p5.C(), p5.t(), p5.j());
            }
        }
        return;
    }

    protected String getCurrentTimeValue()
    {
        String v0_3 = this.getCurrentCalendar().get(1);
        int v2_0 = (this.getCurrentCalendar().get(2) + 1);
        int v1_1 = this.getCurrentCalendar().get(5);
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append(v0_3);
        v3_2.append("-");
        v3_2.append(v2_0);
        v3_2.append("-");
        v3_2.append(v1_1);
        return v3_2.toString();
    }

    protected String getInitialTimeText()
    {
        String v0_0 = java.util.Calendar.getInstance();
        if ((this.getCurrentCalendar().get(1) != v0_0.get(1)) || (this.getCurrentCalendar().get(6) != v0_0.get(6))) {
            String v0_3 = this.getCurrentCalendar().get(1);
            int v1_5 = (this.getCurrentCalendar().get(2) + 1);
            int v2_1 = this.getCurrentCalendar().get(5);
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append(v0_3);
            v3_2.append("年");
            v3_2.append(v1_5);
            v3_2.append("月");
            v3_2.append(v2_1);
            v3_2.append("日");
            return v3_2.toString();
        } else {
            String v0_7 = this.getCurrentCalendar().get(1);
            int v1_8 = (this.getCurrentCalendar().get(2) + 1);
            int v2_4 = this.getCurrentCalendar().get(5);
            StringBuilder v3_4 = new StringBuilder();
            v3_4.append(v0_7);
            v3_4.append("年");
            v3_4.append(v1_8);
            v3_4.append("月");
            v3_4.append(v2_4);
            v3_4.append("日/今天");
            return v3_4.toString();
        }
    }

    protected int getTimeType()
    {
        return 0;
    }

    public void i(com.haibin.calendarview.c p1)
    {
        return;
    }

    protected void s()
    {
        android.widget.TextView v0_9 = com.yunke.helper.ui.databinding.ContentCalendarBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this.getFlTimeContent(), 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "inflate(LayoutInflater.f…t), flTimeContent, false)");
        this.o = v0_9;
        android.widget.TextView v0_1 = this.getFlTimeContent();
        String v1_0 = this.o;
        com.yunke.helper.ui.databinding.ContentCalendarBinding v2_0 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarBinding");
            v1_0 = 0;
        }
        v0_1.addView(v1_0.getRoot());
        android.widget.TextView v0_2 = this.o;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarBinding");
            v0_2 = 0;
        }
        android.widget.TextView v0_3 = v0_2.calendarLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "calendarBinding.calendarLayout");
        this.l = v0_3;
        android.widget.TextView v0_5 = this.o;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarBinding");
            v0_5 = 0;
        }
        android.widget.TextView v0_6 = v0_5.calendarView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "calendarBinding.calendarView");
        this.m = v0_6;
        android.widget.TextView v0_7 = this.o;
        if (v0_7 != null) {
            v2_0 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("calendarBinding");
        }
        android.widget.TextView v0_8 = v2_0.tvMonthYear;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "calendarBinding.tvMonthYear");
        this.n = v0_8;
        this.R();
        return;
    }
}
