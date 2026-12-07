package com.yunke.helper.ui.databinding;
public final class ActivityHomeTaskListBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final androidx.swiperefreshlayout.widget.SwipeRefreshLayout rvSrl;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAll;
    public final android.widget.TextView tvBreak;
    public final android.widget.TextView tvNotStarted;
    public final android.widget.TextView tvSuccess;
    public final android.widget.TextView tvUnexecuted;

    private ActivityHomeTaskListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.recyclerview.widget.RecyclerView p3, androidx.swiperefreshlayout.widget.SwipeRefreshLayout p4, com.hjq.bar.TitleBar p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.clTitle = p2;
        this.rv = p3;
        this.rvSrl = p4;
        this.titleBar = p5;
        this.tvAll = p6;
        this.tvBreak = p7;
        this.tvNotStarted = p8;
        this.tvSuccess = p9;
        this.tvUnexecuted = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362703;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362703));
        if (v4_1 != null) {
            v0_0 = 2131364389;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364389));
            if (v5_0 != null) {
                v0_0 = 2131364431;
                androidx.swiperefreshlayout.widget.SwipeRefreshLayout v6_1 = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364431));
                if (v6_1 != null) {
                    v0_0 = 2131364887;
                    com.hjq.bar.TitleBar v7_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364887));
                    if (v7_1 != null) {
                        v0_0 = 2131365037;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365037));
                        if (v8_1 != null) {
                            v0_0 = 2131365100;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365100));
                            if (v9_1 != null) {
                                v0_0 = 2131365623;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365623));
                                if (v10_1 != null) {
                                    v0_0 = 2131365947;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365947));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366104;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366104));
                                        if (v12_1 != null) {
                                            return new com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding v2_1 = p2.inflate(2131558575, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding.bind(v2_1);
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
