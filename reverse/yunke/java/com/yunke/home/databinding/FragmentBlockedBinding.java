package com.yunke.home.databinding;
public final class FragmentBlockedBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivLogo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slRetry;
    public final android.widget.TextView tvLogout;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvRetry;
    public final android.widget.TextView tvTitle;

    private FragmentBlockedBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, com.lihang.ShadowLayout p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.ivLogo = p2;
        this.slRetry = p3;
        this.tvLogout = p4;
        this.tvMessage = p5;
        this.tvRetry = p6;
        this.tvTitle = p7;
        return;
    }

    public static com.yunke.home.databinding.FragmentBlockedBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.iv_logo;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.sl_retry;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tv_logout;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_message;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_retry;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_title;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.home.databinding.FragmentBlockedBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentBlockedBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentBlockedBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentBlockedBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentBlockedBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_blocked, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentBlockedBinding.bind(v2_1);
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
