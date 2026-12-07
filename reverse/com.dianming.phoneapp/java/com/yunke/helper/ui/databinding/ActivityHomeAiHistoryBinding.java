package com.yunke.helper.ui.databinding;
public final class ActivityHomeAiHistoryBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBg;
    public final android.widget.ImageView ivAiMoney;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final androidx.swiperefreshlayout.widget.SwipeRefreshLayout rvSrl;
    public final com.yunke.helper.MyTitleBar titleBar;
    public final android.widget.TextView tvAiCount;

    private ActivityHomeAiHistoryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, androidx.recyclerview.widget.RecyclerView p4, androidx.swiperefreshlayout.widget.SwipeRefreshLayout p5, com.yunke.helper.MyTitleBar p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.clBg = p2;
        this.ivAiMoney = p3;
        this.rv = p4;
        this.rvSrl = p5;
        this.titleBar = p6;
        this.tvAiCount = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityHomeAiHistoryBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362261;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362261));
        if (v4_1 != null) {
            v0_0 = 2131363432;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363432));
            if (v5_0 != null) {
                v0_0 = 2131364389;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364389));
                if (v6_1 != null) {
                    v0_0 = 2131364431;
                    androidx.swiperefreshlayout.widget.SwipeRefreshLayout v7_1 = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364431));
                    if (v7_1 != null) {
                        v0_0 = 2131364887;
                        com.yunke.helper.MyTitleBar v8_1 = ((com.yunke.helper.MyTitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364887));
                        if (v8_1 != null) {
                            v0_0 = 2131365015;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365015));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ActivityHomeAiHistoryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityHomeAiHistoryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityHomeAiHistoryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityHomeAiHistoryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityHomeAiHistoryBinding v2_1 = p2.inflate(2131558570, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityHomeAiHistoryBinding.bind(v2_1);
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
