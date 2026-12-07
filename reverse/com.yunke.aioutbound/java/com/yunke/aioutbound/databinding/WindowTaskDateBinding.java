package com.yunke.aioutbound.databinding;
public final class WindowTaskDateBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View bgView;
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.view.View lineView;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvEndTime;
    public final android.widget.TextView tvStartTime;

    private WindowTaskDateBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.view.View p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.view.View p4, androidx.recyclerview.widget.RecyclerView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.bgView = p2;
        this.contentLayout = p3;
        this.lineView = p4;
        this.recyclerView = p5;
        this.tvEndTime = p6;
        this.tvStartTime = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.WindowTaskDateBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.bgView;
        android.view.View v3 = ww4.a(v0_0, p9);
        if (v3 != null) {
            v0_0 = jo3.contentLayout;
            androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p9));
            if (v4_1 != null) {
                v0_0 = jo3.lineView;
                android.view.View v5 = ww4.a(v0_0, p9);
                if (v5 != null) {
                    v0_0 = jo3.recyclerView;
                    androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
                    if (v6_1 != null) {
                        v0_0 = jo3.tvEndTime;
                        android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v7_1 != null) {
                            v0_0 = jo3.tvStartTime;
                            android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                            if (v8_1 != null) {
                                return new com.yunke.aioutbound.databinding.WindowTaskDateBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v3, v4_1, v5, v6_1, v7_1, v8_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.WindowTaskDateBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.WindowTaskDateBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.WindowTaskDateBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.WindowTaskDateBinding v2_1 = p2.inflate(ap3.window_task_date, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.WindowTaskDateBinding.bind(v2_1);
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
