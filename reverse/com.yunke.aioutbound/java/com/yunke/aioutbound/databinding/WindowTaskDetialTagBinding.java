package com.yunke.aioutbound.databinding;
public final class WindowTaskDetialTagBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View bgView;
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final android.widget.FrameLayout rootView;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvReset;

    private WindowTaskDetialTagBinding(android.widget.FrameLayout p1, android.view.View p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.bgView = p2;
        this.contentLayout = p3;
        this.recyclerView = p4;
        this.tvConfirm = p5;
        this.tvReset = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.WindowTaskDetialTagBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.bgView;
        android.view.View v3 = ww4.a(v0_0, p8);
        if (v3 != null) {
            v0_0 = jo3.contentLayout;
            androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p8));
            if (v4_1 != null) {
                v0_0 = jo3.recyclerView;
                androidx.recyclerview.widget.RecyclerView v5_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p8));
                if (v5_1 != null) {
                    v0_0 = jo3.tvConfirm;
                    android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v6_1 != null) {
                        v0_0 = jo3.tvReset;
                        android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                        if (v7_1 != null) {
                            return new com.yunke.aioutbound.databinding.WindowTaskDetialTagBinding(((android.widget.FrameLayout) p8), v3, v4_1, v5_1, v6_1, v7_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.WindowTaskDetialTagBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.WindowTaskDetialTagBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.WindowTaskDetialTagBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.WindowTaskDetialTagBinding v2_1 = p2.inflate(ap3.window_task_detial_tag, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.WindowTaskDetialTagBinding.bind(v2_1);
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
