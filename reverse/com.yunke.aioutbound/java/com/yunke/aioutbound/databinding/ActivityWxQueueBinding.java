package com.yunke.aioutbound.databinding;
public final class ActivityWxQueueBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnExecute;
    public final android.widget.ImageButton ibBack;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvQueue;
    public final android.widget.TextView tvProgress;
    public final android.widget.TextView tvStatus;
    public final android.widget.TextView tvTitle;

    private ActivityWxQueueBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.ImageButton p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.btnExecute = p2;
        this.ibBack = p3;
        this.rvQueue = p4;
        this.tvProgress = p5;
        this.tvStatus = p6;
        this.tvTitle = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityWxQueueBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.btnExecute;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.ibBack;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.rvQueue;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.tvProgress;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvStatus;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvTitle;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.ActivityWxQueueBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityWxQueueBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityWxQueueBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityWxQueueBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityWxQueueBinding v2_1 = p2.inflate(ap3.activity_wx_queue, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityWxQueueBinding.bind(v2_1);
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
