package com.yunke.helper.ui.databinding;
public final class ActivityResolventBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivWct;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvWMessage;

    private ActivityResolventBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, com.yunke.view.TitlebarUI p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivWct = p2;
        this.titleBar = p3;
        this.tvTitle = p4;
        this.tvWMessage = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityResolventBinding bind(android.view.View p8)
    {
        int v0_0 = 2131363830;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363830));
        if (v4_1 != null) {
            v0_0 = 2131364887;
            com.yunke.view.TitlebarUI v5_0 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364887));
            if (v5_0 != null) {
                v0_0 = 2131366050;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366050));
                if (v6_1 != null) {
                    v0_0 = 2131366133;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366133));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ActivityResolventBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityResolventBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityResolventBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityResolventBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityResolventBinding v2_1 = p2.inflate(2131558649, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityResolventBinding.bind(v2_1);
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
