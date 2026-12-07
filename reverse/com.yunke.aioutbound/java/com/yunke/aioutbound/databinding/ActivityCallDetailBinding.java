package com.yunke.aioutbound.databinding;
public final class ActivityCallDetailBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibBack;
    public final android.widget.ImageView ivWorker;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvExecutor;
    public final android.widget.TextView tvNull;
    public final android.widget.TextView tvTitle;

    private ActivityCallDetailBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.ImageView p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.ibBack = p2;
        this.ivWorker = p3;
        this.recyclerView = p4;
        this.tvExecutor = p5;
        this.tvNull = p6;
        this.tvTitle = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityCallDetailBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.ibBack;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.ivWorker;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.recyclerView;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.tvExecutor;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvNull;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvTitle;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.ActivityCallDetailBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityCallDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityCallDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityCallDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityCallDetailBinding v2_1 = p2.inflate(ap3.activity_call_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityCallDetailBinding.bind(v2_1);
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
