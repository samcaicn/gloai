package com.yunke.enterprise.databinding;
public final class ViewTitleBarBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivLeft;
    public final android.widget.ImageView ivRight;
    public final android.view.View line;
    public final android.widget.RelativeLayout rlLeft;
    public final android.widget.RelativeLayout rlRightIvContainer;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvRight;
    public final android.widget.TextView tvTitle;
    public final android.widget.RelativeLayout uiRelativeLayout;

    private ViewTitleBarBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.view.View p4, android.widget.RelativeLayout p5, android.widget.RelativeLayout p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.RelativeLayout p9)
    {
        this.rootView = p1;
        this.ivLeft = p2;
        this.ivRight = p3;
        this.line = p4;
        this.rlLeft = p5;
        this.rlRightIvContainer = p6;
        this.tvRight = p7;
        this.tvTitle = p8;
        this.uiRelativeLayout = p9;
        return;
    }

    public static com.yunke.enterprise.databinding.ViewTitleBarBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.enterprise.R$id.iv_left;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.enterprise.R$id.iv_right;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.enterprise.R$id.line;
                android.view.View v6 = androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0);
                if (v6 != null) {
                    v0_0 = com.yunke.enterprise.R$id.rl_left;
                    android.widget.RelativeLayout v7_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.enterprise.R$id.rl_right_iv_container;
                        android.widget.RelativeLayout v8_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.enterprise.R$id.tv_right;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.enterprise.R$id.tv_title;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.enterprise.databinding.ViewTitleBarBinding(((android.widget.RelativeLayout) p12), v4_1, v5_0, v6, v7_1, v8_1, v9_1, v10_1, ((android.widget.RelativeLayout) p12));
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.enterprise.databinding.ViewTitleBarBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.ViewTitleBarBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.ViewTitleBarBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.ViewTitleBarBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.view_title_bar, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.ViewTitleBarBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
