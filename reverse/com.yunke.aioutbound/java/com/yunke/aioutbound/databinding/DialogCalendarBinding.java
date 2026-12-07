package com.yunke.aioutbound.databinding;
public final class DialogCalendarBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.lib_common.calendar.CalendarView calendarView;
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.ImageButton ibClose;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTitle;

    private DialogCalendarBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.lib_common.calendar.CalendarView p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageButton p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.calendarView = p2;
        this.contentLayout = p3;
        this.ibClose = p4;
        this.tvTitle = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogCalendarBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.calendarView;
        com.yunke.lib_common.calendar.CalendarView v4_1 = ((com.yunke.lib_common.calendar.CalendarView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.contentLayout;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.ibClose;
                android.widget.ImageButton v6_1 = ((android.widget.ImageButton) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvTitle;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.DialogCalendarBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogCalendarBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogCalendarBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogCalendarBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogCalendarBinding v2_1 = p2.inflate(ap3.dialog_calendar, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogCalendarBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
