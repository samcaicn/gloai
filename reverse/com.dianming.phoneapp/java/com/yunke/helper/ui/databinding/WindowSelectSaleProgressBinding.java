package com.yunke.helper.ui.databinding;
public final class WindowSelectSaleProgressBinding implements androidx.viewbinding.ViewBinding {
    public final com.liuguangqiang.swipeback.SwipeBackLayout container;
    public final android.widget.LinearLayout llAllContainer;
    public final android.widget.RelativeLayout rlOverlay;
    private final android.widget.RelativeLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;

    private WindowSelectSaleProgressBinding(android.widget.RelativeLayout p1, com.liuguangqiang.swipeback.SwipeBackLayout p2, android.widget.LinearLayout p3, android.widget.RelativeLayout p4, androidx.recyclerview.widget.RecyclerView p5)
    {
        this.rootView = p1;
        this.container = p2;
        this.llAllContainer = p3;
        this.rlOverlay = p4;
        this.rv = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowSelectSaleProgressBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362831;
        com.liuguangqiang.swipeback.SwipeBackLayout v4_1 = ((com.liuguangqiang.swipeback.SwipeBackLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362831));
        if (v4_1 != null) {
            v0_0 = 2131363933;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363933));
            if (v5_0 != null) {
                v0_0 = 2131364363;
                android.widget.RelativeLayout v6_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364363));
                if (v6_1 != null) {
                    v0_0 = 2131364389;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364389));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.WindowSelectSaleProgressBinding(((android.widget.RelativeLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowSelectSaleProgressBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowSelectSaleProgressBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowSelectSaleProgressBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowSelectSaleProgressBinding v2_1 = p2.inflate(2131560553, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowSelectSaleProgressBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
