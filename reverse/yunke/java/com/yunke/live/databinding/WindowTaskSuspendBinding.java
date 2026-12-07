package com.yunke.live.databinding;
public final class WindowTaskSuspendBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView img;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvSuspendByai;
    public final android.widget.TextView tvSuspendCancel;
    public final android.widget.TextView tvSuspendClosed;
    public final android.widget.TextView tvTaskMsg;
    public final android.widget.TextView tvTaskName;

    private WindowTaskSuspendBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.img = p2;
        this.tvSuspendByai = p3;
        this.tvSuspendCancel = p4;
        this.tvSuspendClosed = p5;
        this.tvTaskMsg = p6;
        this.tvTaskName = p7;
        return;
    }

    public static com.yunke.live.databinding.WindowTaskSuspendBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.live.R$id.img;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.live.R$id.tv_suspend_byai;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.live.R$id.tv_suspend_cancel;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.live.R$id.tv_suspend_closed;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.live.R$id.tv_task_msg;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.live.R$id.tv_task_name;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.live.databinding.WindowTaskSuspendBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.live.databinding.WindowTaskSuspendBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.live.databinding.WindowTaskSuspendBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.live.databinding.WindowTaskSuspendBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.live.databinding.WindowTaskSuspendBinding v2_1 = p2.inflate(com.yunke.live.R$layout.window_task_suspend, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.live.databinding.WindowTaskSuspendBinding.bind(v2_1);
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
