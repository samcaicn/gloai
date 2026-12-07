package com.yunke.live.databinding;
public final class WindowTaskManualBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTaskExecute;
    public final androidx.constraintlayout.widget.ConstraintLayout clTaskTitle;
    public final android.widget.ImageView ivTaskExecuteLogLogo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvExecuteLog;
    public final android.widget.TextView tvExecuteLogTitle;
    public final android.widget.TextView tvExecuteTimer;
    public final android.widget.TextView tvExecuteTimerTips;
    public final android.widget.TextView tvStop;

    private WindowTaskManualBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.clTaskExecute = p2;
        this.clTaskTitle = p3;
        this.ivTaskExecuteLogLogo = p4;
        this.tvExecuteLog = p5;
        this.tvExecuteLogTitle = p6;
        this.tvExecuteTimer = p7;
        this.tvExecuteTimerTips = p8;
        this.tvStop = p9;
        return;
    }

    public static com.yunke.live.databinding.WindowTaskManualBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.live.R$id.cl_task_execute;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.live.R$id.cl_task_title;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.live.R$id.iv_task_execute_log_logo;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.live.R$id.tv_execute_log;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.live.R$id.tv_execute_log_title;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.live.R$id.tv_execute_timer;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.live.R$id.tv_execute_timer_tips;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.live.R$id.tv_stop;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                    if (v11_1 != null) {
                                        return new com.yunke.live.databinding.WindowTaskManualBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.live.databinding.WindowTaskManualBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.live.databinding.WindowTaskManualBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.live.databinding.WindowTaskManualBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.live.databinding.WindowTaskManualBinding v2_1 = p2.inflate(com.yunke.live.R$layout.window_task_manual, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.live.databinding.WindowTaskManualBinding.bind(v2_1);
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
