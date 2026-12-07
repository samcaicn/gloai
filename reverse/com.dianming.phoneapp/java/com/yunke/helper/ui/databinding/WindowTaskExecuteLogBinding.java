package com.yunke.helper.ui.databinding;
public final class WindowTaskExecuteLogBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTaskExecute;
    public final androidx.constraintlayout.widget.ConstraintLayout clTaskTitle;
    public final android.widget.TextView ivExecuteLogTitle;
    public final android.widget.ImageView ivTaskExecuteLogLogo;
    public final com.google.android.material.progressindicator.LinearProgressIndicator lpiTaskExecuteLog;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvTaskExecuteLog;

    private WindowTaskExecuteLogBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.TextView p4, android.widget.ImageView p5, com.google.android.material.progressindicator.LinearProgressIndicator p6, androidx.recyclerview.widget.RecyclerView p7)
    {
        this.rootView = p1;
        this.clTaskExecute = p2;
        this.clTaskTitle = p3;
        this.ivExecuteLogTitle = p4;
        this.ivTaskExecuteLogLogo = p5;
        this.lpiTaskExecuteLog = p6;
        this.rvTaskExecuteLog = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowTaskExecuteLogBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362668;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362668));
        if (v4_1 != null) {
            v0_0 = 2131362675;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362675));
            if (v5_0 != null) {
                v0_0 = 2131363544;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363544));
                if (v6_1 != null) {
                    v0_0 = 2131363785;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363785));
                    if (v7_1 != null) {
                        v0_0 = 2131364048;
                        com.google.android.material.progressindicator.LinearProgressIndicator v8_1 = ((com.google.android.material.progressindicator.LinearProgressIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364048));
                        if (v8_1 != null) {
                            v0_0 = 2131364434;
                            androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364434));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.WindowTaskExecuteLogBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowTaskExecuteLogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowTaskExecuteLogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowTaskExecuteLogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowTaskExecuteLogBinding v2_1 = p2.inflate(2131560557, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowTaskExecuteLogBinding.bind(v2_1);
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
