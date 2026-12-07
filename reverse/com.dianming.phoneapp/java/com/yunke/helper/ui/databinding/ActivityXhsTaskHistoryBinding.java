package com.yunke.helper.ui.databinding;
public final class ActivityXhsTaskHistoryBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivBackground;
    public final android.widget.ImageView ivDelete;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final androidx.swiperefreshlayout.widget.SwipeRefreshLayout rvSrl;
    public final com.hjq.bar.TitleBar titleBar;

    private ActivityXhsTaskHistoryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, androidx.recyclerview.widget.RecyclerView p4, androidx.swiperefreshlayout.widget.SwipeRefreshLayout p5, com.hjq.bar.TitleBar p6)
    {
        this.rootView = p1;
        this.ivBackground = p2;
        this.ivDelete = p3;
        this.rv = p4;
        this.rvSrl = p5;
        this.titleBar = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityXhsTaskHistoryBinding bind(android.view.View p9)
    {
        int v0_0 = 2131363455;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363455));
        if (v4_1 != null) {
            v0_0 = 2131363534;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363534));
            if (v5_0 != null) {
                v0_0 = 2131364389;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364389));
                if (v6_1 != null) {
                    v0_0 = 2131364431;
                    androidx.swiperefreshlayout.widget.SwipeRefreshLayout v7_1 = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364431));
                    if (v7_1 != null) {
                        v0_0 = 2131364887;
                        com.hjq.bar.TitleBar v8_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364887));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ActivityXhsTaskHistoryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityXhsTaskHistoryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityXhsTaskHistoryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityXhsTaskHistoryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityXhsTaskHistoryBinding v2_1 = p2.inflate(2131558718, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityXhsTaskHistoryBinding.bind(v2_1);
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
