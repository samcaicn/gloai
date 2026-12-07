package com.yunke.module_call.databinding;
public final class WindowIdleGroupBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final androidx.recyclerview.widget.RecyclerView groupRv;
    public final android.widget.FrameLayout rootView;
    private final android.widget.FrameLayout rootView_;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvGroup;

    private WindowIdleGroupBinding(android.widget.FrameLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.FrameLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView_ = p1;
        this.contentLayout = p2;
        this.groupRv = p3;
        this.rootView = p4;
        this.tvCancel = p5;
        this.tvConfirm = p6;
        this.tvGroup = p7;
        return;
    }

    public static com.yunke.module_call.databinding.WindowIdleGroupBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.module_call.R$id.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.groupRv;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.tvCancel;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                if (v7_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.tvConfirm;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v8_1 != null) {
                        v0_0 = com.yunke.module_call.R$id.tvGroup;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v9_1 != null) {
                            return new com.yunke.module_call.databinding.WindowIdleGroupBinding(((android.widget.FrameLayout) p10), v4_1, v5_0, ((android.widget.FrameLayout) p10), v7_1, v8_1, v9_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.WindowIdleGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.WindowIdleGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.WindowIdleGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.WindowIdleGroupBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.window_idle_group, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.WindowIdleGroupBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView_;
    }
}
