package com.yunke.home.databinding;
public final class LiveCountDownWindowBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivClosed;
    public final com.yunke.base.widget.CountDownLoadingAnimImageView ivLoading;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvMsg;
    public final android.widget.TextView tvTime;

    private LiveCountDownWindowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, com.yunke.base.widget.CountDownLoadingAnimImageView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivClosed = p2;
        this.ivLoading = p3;
        this.tvMsg = p4;
        this.tvTime = p5;
        return;
    }

    public static com.yunke.home.databinding.LiveCountDownWindowBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.home.R$id.iv_closed;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivLoading;
            com.yunke.base.widget.CountDownLoadingAnimImageView v5_0 = ((com.yunke.base.widget.CountDownLoadingAnimImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tvMsg;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvTime;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.home.databinding.LiveCountDownWindowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.LiveCountDownWindowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.LiveCountDownWindowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.LiveCountDownWindowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.LiveCountDownWindowBinding v2_1 = p2.inflate(com.yunke.home.R$layout.live_count_down_window, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.LiveCountDownWindowBinding.bind(v2_1);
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
