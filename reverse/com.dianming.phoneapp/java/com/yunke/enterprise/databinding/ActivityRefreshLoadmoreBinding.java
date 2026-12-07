package com.yunke.enterprise.databinding;
public final class ActivityRefreshLoadmoreBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout container;
    public final android.widget.RelativeLayout rlEmptyContainer;
    public final android.widget.FrameLayout rlTitleContainer;
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.yunke.view.PTRefresh srl;

    private ActivityRefreshLoadmoreBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.RelativeLayout p3, android.widget.FrameLayout p4, androidx.recyclerview.widget.RecyclerView p5, com.yunke.view.PTRefresh p6)
    {
        this.rootView = p1;
        this.container = p2;
        this.rlEmptyContainer = p3;
        this.rlTitleContainer = p4;
        this.rv = p5;
        this.srl = p6;
        return;
    }

    public static com.yunke.enterprise.databinding.ActivityRefreshLoadmoreBinding bind(android.view.View p7)
    {
        com.yunke.enterprise.databinding.ActivityRefreshLoadmoreBinding v0_0 = com.yunke.enterprise.R$id.rl_empty_container;
        android.widget.RelativeLayout v3_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p7, v0_0));
        if (v3_1 != null) {
            v0_0 = com.yunke.enterprise.R$id.rl_title_container;
            android.widget.FrameLayout v4_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p7, v0_0));
            if (v4_1 != null) {
                v0_0 = com.yunke.enterprise.R$id.rv;
                androidx.recyclerview.widget.RecyclerView v5_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p7, v0_0));
                if (v5_1 != null) {
                    v0_0 = com.yunke.enterprise.R$id.srl;
                    com.yunke.view.PTRefresh v6_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p7, v0_0));
                    if (v6_1 != null) {
                        return new com.yunke.enterprise.databinding.ActivityRefreshLoadmoreBinding(((android.widget.LinearLayout) p7), ((android.widget.LinearLayout) p7), v3_1, v4_1, v5_1, v6_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p7.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.enterprise.databinding.ActivityRefreshLoadmoreBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.ActivityRefreshLoadmoreBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.ActivityRefreshLoadmoreBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.ActivityRefreshLoadmoreBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.activity_refresh_loadmore, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.ActivityRefreshLoadmoreBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
