package com.yunke.module_call.databinding;
public final class WindowMessageBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.FrameLayout rootView;
    private final android.widget.FrameLayout rootView_;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvReset;
    public final android.widget.TextView tvTitle;

    private WindowMessageBinding(android.widget.FrameLayout p1, android.widget.FrameLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView_ = p1;
        this.rootView = p2;
        this.tvConfirm = p3;
        this.tvContent = p4;
        this.tvReset = p5;
        this.tvTitle = p6;
        return;
    }

    public static com.yunke.module_call.databinding.WindowMessageBinding bind(android.view.View p7)
    {
        com.yunke.module_call.databinding.WindowMessageBinding v0_0 = com.yunke.module_call.R$id.tvConfirm;
        android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p7));
        if (v3_1 != null) {
            v0_0 = com.yunke.module_call.R$id.tvContent;
            android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p7));
            if (v4_1 != null) {
                v0_0 = com.yunke.module_call.R$id.tvReset;
                android.widget.TextView v5_1 = ((android.widget.TextView) ww4.a(v0_0, p7));
                if (v5_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.tvTitle;
                    android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p7));
                    if (v6_1 != null) {
                        return new com.yunke.module_call.databinding.WindowMessageBinding(((android.widget.FrameLayout) p7), ((android.widget.FrameLayout) p7), v3_1, v4_1, v5_1, v6_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p7.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.WindowMessageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.WindowMessageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.WindowMessageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.WindowMessageBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.window_message, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.WindowMessageBinding.bind(v2_1);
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
