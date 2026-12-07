package com.yunke.lib_common.databinding;
public final class ViewCalendarBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibLeft;
    public final android.widget.ImageButton ibRight;
    public final android.view.View lineView;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTitle;
    public final android.widget.LinearLayout weekLayout;

    private ViewCalendarBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.ImageButton p3, android.view.View p4, androidx.recyclerview.widget.RecyclerView p5, android.widget.TextView p6, android.widget.LinearLayout p7)
    {
        this.rootView = p1;
        this.ibLeft = p2;
        this.ibRight = p3;
        this.lineView = p4;
        this.recyclerView = p5;
        this.tvTitle = p6;
        this.weekLayout = p7;
        return;
    }

    public static com.yunke.lib_common.databinding.ViewCalendarBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.lib_common.R$id.ibLeft;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = com.yunke.lib_common.R$id.ibRight;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = com.yunke.lib_common.R$id.lineView;
                android.view.View v6 = ww4.a(v0_0, p10);
                if (v6 != null) {
                    v0_0 = com.yunke.lib_common.R$id.recyclerView;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.lib_common.R$id.tvTitle;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.lib_common.R$id.weekLayout;
                            android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.lib_common.databinding.ViewCalendarBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.lib_common.databinding.ViewCalendarBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.lib_common.databinding.ViewCalendarBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.lib_common.databinding.ViewCalendarBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.lib_common.databinding.ViewCalendarBinding v2_1 = p2.inflate(com.yunke.lib_common.R$layout.view_calendar, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.lib_common.databinding.ViewCalendarBinding.bind(v2_1);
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
