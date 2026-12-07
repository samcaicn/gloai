package com.yunke.aioutbound.databinding;
public final class ItemScheduledTimePeriodBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibAction;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvEndTime;
    public final android.widget.TextView tvSeparator;
    public final android.widget.TextView tvStartTime;

    private ItemScheduledTimePeriodBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ibAction = p2;
        this.tvEndTime = p3;
        this.tvSeparator = p4;
        this.tvStartTime = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemScheduledTimePeriodBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.ibAction;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.tvEndTime;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tvSeparator;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvStartTime;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ItemScheduledTimePeriodBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemScheduledTimePeriodBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemScheduledTimePeriodBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemScheduledTimePeriodBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemScheduledTimePeriodBinding v2_1 = p2.inflate(ap3.item_scheduled_time_period, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemScheduledTimePeriodBinding.bind(v2_1);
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
