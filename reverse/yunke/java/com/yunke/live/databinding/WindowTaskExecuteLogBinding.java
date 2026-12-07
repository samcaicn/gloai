package com.yunke.live.databinding;
public final class WindowTaskExecuteLogBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTaskExecute;
    public final androidx.constraintlayout.widget.ConstraintLayout clTaskTitle;
    public final android.widget.TextView ivExecuteLogTitle;
    public final android.widget.ImageView ivTaskExecuteLogLogo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvTaskExecuteLog;

    private WindowTaskExecuteLogBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.TextView p4, android.widget.ImageView p5, androidx.recyclerview.widget.RecyclerView p6)
    {
        this.rootView = p1;
        this.clTaskExecute = p2;
        this.clTaskTitle = p3;
        this.ivExecuteLogTitle = p4;
        this.ivTaskExecuteLogLogo = p5;
        this.rvTaskExecuteLog = p6;
        return;
    }

    public static com.yunke.live.databinding.WindowTaskExecuteLogBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.live.R$id.cl_task_execute;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.live.R$id.cl_task_title;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.live.R$id.iv_execute_log_title;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.live.R$id.iv_task_execute_log_logo;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.live.R$id.rv_task_execute_log;
                        androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v8_1 != null) {
                            return new com.yunke.live.databinding.WindowTaskExecuteLogBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.live.databinding.WindowTaskExecuteLogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.live.databinding.WindowTaskExecuteLogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.live.databinding.WindowTaskExecuteLogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.live.databinding.WindowTaskExecuteLogBinding v2_1 = p2.inflate(com.yunke.live.R$layout.window_task_execute_log, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.live.databinding.WindowTaskExecuteLogBinding.bind(v2_1);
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
