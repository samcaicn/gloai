package com.yunke.aioutbound.databinding;
public final class ActivityRechargeDetailBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivStatus;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final android.widget.FrameLayout rootView;
    public final android.widget.TextView tvAmount;
    public final android.widget.TextView tvReceived;
    public final android.widget.TextView tvStatus;

    private ActivityRechargeDetailBinding(android.widget.FrameLayout p1, android.widget.ImageView p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.ivStatus = p2;
        this.recyclerView = p3;
        this.tvAmount = p4;
        this.tvReceived = p5;
        this.tvStatus = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.ivStatus;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.recyclerView;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.tvAmount;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvReceived;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvStatus;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding(((android.widget.FrameLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding v2_1 = p2.inflate(ap3.activity_recharge_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding.bind(v2_1);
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
