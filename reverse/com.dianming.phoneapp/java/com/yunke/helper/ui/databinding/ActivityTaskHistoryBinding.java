package com.yunke.helper.ui.databinding;
public final class ActivityTaskHistoryBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvTaskHistory;
    public final com.yunke.view.PTRefresh srlTaskHistory;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvTips;

    private ActivityTaskHistoryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.yunke.view.PTRefresh p3, com.yunke.view.TitlebarUI p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.rvTaskHistory = p2;
        this.srlTaskHistory = p3;
        this.titlebar = p4;
        this.tvTips = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskHistoryBinding bind(android.view.View p8)
    {
        int v0_0 = 2131364435;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364435));
        if (v4_1 != null) {
            v0_0 = 2131364706;
            com.yunke.view.PTRefresh v5_0 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364706));
            if (v5_0 != null) {
                v0_0 = 2131364893;
                com.yunke.view.TitlebarUI v6_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364893));
                if (v6_1 != null) {
                    v0_0 = 2131366047;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366047));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ActivityTaskHistoryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskHistoryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityTaskHistoryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskHistoryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityTaskHistoryBinding v2_1 = p2.inflate(2131558672, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityTaskHistoryBinding.bind(v2_1);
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
