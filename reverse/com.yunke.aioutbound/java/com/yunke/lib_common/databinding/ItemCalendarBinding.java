package com.yunke.lib_common.databinding;
public final class ItemCalendarBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDate;
    public final android.widget.TextView tvDateCN;

    private ItemCalendarBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.tvDate = p2;
        this.tvDateCN = p3;
        return;
    }

    public static com.yunke.lib_common.databinding.ItemCalendarBinding bind(android.view.View p3)
    {
        com.yunke.lib_common.databinding.ItemCalendarBinding v0_0 = com.yunke.lib_common.R$id.tvDate;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = com.yunke.lib_common.R$id.tvDateCN;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.lib_common.databinding.ItemCalendarBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.lib_common.databinding.ItemCalendarBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.lib_common.databinding.ItemCalendarBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.lib_common.databinding.ItemCalendarBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.lib_common.databinding.ItemCalendarBinding v2_1 = p2.inflate(com.yunke.lib_common.R$layout.item_calendar, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.lib_common.databinding.ItemCalendarBinding.bind(v2_1);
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
