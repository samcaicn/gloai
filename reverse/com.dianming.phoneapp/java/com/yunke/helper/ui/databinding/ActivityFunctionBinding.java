package com.yunke.helper.ui.databinding;
public final class ActivityFunctionBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.FrameLayout fragment;
    public final android.widget.ImageView ivBgTop;
    public final android.widget.ImageView ivTop;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvTopHint;
    public final android.widget.TextView tvTopText;

    private ActivityFunctionBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.FrameLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, com.hjq.bar.TitleBar p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.fragment = p2;
        this.ivBgTop = p3;
        this.ivTop = p4;
        this.titleBar = p5;
        this.tvTopHint = p6;
        this.tvTopText = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityFunctionBinding bind(android.view.View p10)
    {
        int v0_0 = 2131363227;
        android.widget.FrameLayout v4_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363227));
        if (v4_1 != null) {
            v0_0 = 2131363460;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363460));
            if (v5_0 != null) {
                v0_0 = 2131363808;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363808));
                if (v6_1 != null) {
                    v0_0 = 2131364887;
                    com.hjq.bar.TitleBar v7_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364887));
                    if (v7_1 != null) {
                        v0_0 = 2131366079;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366079));
                        if (v8_1 != null) {
                            v0_0 = 2131366081;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366081));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ActivityFunctionBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityFunctionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityFunctionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityFunctionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityFunctionBinding v2_1 = p2.inflate(2131558557, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityFunctionBinding.bind(v2_1);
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
