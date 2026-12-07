package com.yunke.aioutbound.databinding;
public final class WindowPpTaskListBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View editView;
    public final android.view.View endView;
    private final android.widget.FrameLayout rootView;
    public final android.widget.TextView tvEditTask;
    public final android.widget.TextView tvEndTask;
    public final android.widget.TextView tvTaskConfig;

    private WindowPpTaskListBinding(android.widget.FrameLayout p1, android.view.View p2, android.view.View p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.editView = p2;
        this.endView = p3;
        this.tvEditTask = p4;
        this.tvEndTask = p5;
        this.tvTaskConfig = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.WindowPpTaskListBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.editView;
        android.view.View v3 = ww4.a(v0_0, p8);
        if (v3 != null) {
            v0_0 = jo3.endView;
            android.view.View v4 = ww4.a(v0_0, p8);
            if (v4 != null) {
                v0_0 = jo3.tvEditTask;
                android.widget.TextView v5_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v5_1 != null) {
                    v0_0 = jo3.tvEndTask;
                    android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v6_1 != null) {
                        v0_0 = jo3.tvTaskConfig;
                        android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                        if (v7_1 != null) {
                            return new com.yunke.aioutbound.databinding.WindowPpTaskListBinding(((android.widget.FrameLayout) p8), v3, v4, v5_1, v6_1, v7_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.WindowPpTaskListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.WindowPpTaskListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.WindowPpTaskListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.WindowPpTaskListBinding v2_1 = p2.inflate(ap3.window_pp_task_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.WindowPpTaskListBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
