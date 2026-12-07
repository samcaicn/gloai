package com.yunke.aioutbound.databinding;
public final class ActivityStatisticsReportBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.FrameLayout calendarLayout;
    public final com.yunke.lib_common.calendar.CalendarView calendarView;
    private final android.widget.FrameLayout rootView;
    public final android.webkit.WebView webView;

    private ActivityStatisticsReportBinding(android.widget.FrameLayout p1, android.widget.FrameLayout p2, com.yunke.lib_common.calendar.CalendarView p3, android.webkit.WebView p4)
    {
        this.rootView = p1;
        this.calendarLayout = p2;
        this.calendarView = p3;
        this.webView = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding v0_0 = jo3.calendarLayout;
        android.widget.FrameLayout v1_1 = ((android.widget.FrameLayout) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.calendarView;
            com.yunke.lib_common.calendar.CalendarView v2_1 = ((com.yunke.lib_common.calendar.CalendarView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.webView;
                android.webkit.WebView v3_1 = ((android.webkit.WebView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding(((android.widget.FrameLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding v2_1 = p2.inflate(ap3.activity_statistics_report, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
