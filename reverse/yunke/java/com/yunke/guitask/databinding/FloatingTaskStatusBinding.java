package com.yunke.guitask.databinding;
public final class FloatingTaskStatusBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnStopTask;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvActionHistory;
    public final android.widget.TextView tvCurrentAction;
    public final android.widget.TextView tvRoundInfo;
    public final android.widget.TextView tvTaskDetail;
    public final android.widget.TextView tvTaskStatus;

    private FloatingTaskStatusBinding(android.widget.LinearLayout p1, android.widget.Button p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.btnStopTask = p2;
        this.tvActionHistory = p3;
        this.tvCurrentAction = p4;
        this.tvRoundInfo = p5;
        this.tvTaskDetail = p6;
        this.tvTaskStatus = p7;
        return;
    }

    public static com.yunke.guitask.databinding.FloatingTaskStatusBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.guitask.R$id.btnStopTask;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.guitask.R$id.tvActionHistory;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.guitask.R$id.tvCurrentAction;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.guitask.R$id.tvRoundInfo;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.guitask.R$id.tvTaskDetail;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.guitask.R$id.tvTaskStatus;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.guitask.databinding.FloatingTaskStatusBinding(((android.widget.LinearLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.guitask.databinding.FloatingTaskStatusBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.guitask.databinding.FloatingTaskStatusBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.guitask.databinding.FloatingTaskStatusBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.guitask.databinding.FloatingTaskStatusBinding v2_1 = p2.inflate(com.yunke.guitask.R$layout.floating_task_status, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.guitask.databinding.FloatingTaskStatusBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
