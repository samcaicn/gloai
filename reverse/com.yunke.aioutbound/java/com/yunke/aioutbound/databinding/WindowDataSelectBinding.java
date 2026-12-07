package com.yunke.aioutbound.databinding;
public final class WindowDataSelectBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvTitle;

    private WindowDataSelectBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.recyclerview.widget.RecyclerView p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView_ = p1;
        this.contentLayout = p2;
        this.recyclerView = p3;
        this.rootView = p4;
        this.tvCancel = p5;
        this.tvTitle = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.WindowDataSelectBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.recyclerView;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.tvCancel;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v7_1 != null) {
                    v0_0 = jo3.tvTitle;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v8_1 != null) {
                        return new com.yunke.aioutbound.databinding.WindowDataSelectBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p9), v7_1, v8_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.WindowDataSelectBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.WindowDataSelectBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.WindowDataSelectBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.WindowDataSelectBinding v2_1 = p2.inflate(ap3.window_data_select, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.WindowDataSelectBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView_;
    }
}
