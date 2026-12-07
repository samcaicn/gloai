package com.yunke.module_call.databinding;
public final class WindowCloneBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.SeekBar progressBar;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvGone;
    public final android.widget.TextView tvTips;

    private WindowCloneBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.SeekBar p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView_ = p1;
        this.contentLayout = p2;
        this.progressBar = p3;
        this.rootView = p4;
        this.tvGone = p5;
        this.tvTips = p6;
        return;
    }

    public static com.yunke.module_call.databinding.WindowCloneBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.module_call.R$id.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.progressBar;
            android.widget.SeekBar v5_0 = ((android.widget.SeekBar) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.tvGone;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v7_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.tvTips;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v8_1 != null) {
                        return new com.yunke.module_call.databinding.WindowCloneBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p9), v7_1, v8_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.WindowCloneBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.WindowCloneBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.WindowCloneBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.WindowCloneBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.window_clone, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.WindowCloneBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView_;
    }
}
