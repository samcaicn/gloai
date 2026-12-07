package com.yunke.helper.ui.databinding;
public final class ContentWeekCalendarBinding implements androidx.viewbinding.ViewBinding {
    public final com.haibin.calendarview.CalendarLayout calendarLayout;
    public final com.haibin.calendarview.CalendarView calendarView;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvMonthYear;

    private ContentWeekCalendarBinding(android.widget.LinearLayout p1, com.haibin.calendarview.CalendarLayout p2, com.haibin.calendarview.CalendarView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.calendarLayout = p2;
        this.calendarView = p3;
        this.tvMonthYear = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ContentWeekCalendarBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ContentWeekCalendarBinding v0_0 = 2131362033;
        String v1_2 = ((com.haibin.calendarview.CalendarLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362033));
        if (v1_2 != null) {
            v0_0 = 2131362034;
            com.haibin.calendarview.CalendarView v2_1 = ((com.haibin.calendarview.CalendarView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362034));
            if (v2_1 != null) {
                v0_0 = 2131365571;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365571));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ContentWeekCalendarBinding(((android.widget.LinearLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ContentWeekCalendarBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ContentWeekCalendarBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ContentWeekCalendarBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ContentWeekCalendarBinding v2_1 = p2.inflate(2131559049, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ContentWeekCalendarBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
