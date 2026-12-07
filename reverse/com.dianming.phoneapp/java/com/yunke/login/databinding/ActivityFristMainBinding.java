package com.yunke.login.databinding;
public final class ActivityFristMainBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivTop;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvBtn;
    public final android.widget.TextView tvLogin;

    private ActivityFristMainBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivTop = p2;
        this.tvBtn = p3;
        this.tvLogin = p4;
        return;
    }

    public static com.yunke.login.databinding.ActivityFristMainBinding bind(android.view.View p4)
    {
        com.yunke.login.databinding.ActivityFristMainBinding v0_0 = com.yunke.login.R$id.iv_top;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.login.R$id.tv_btn;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.login.R$id.tv_login;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.login.databinding.ActivityFristMainBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.login.databinding.ActivityFristMainBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.ActivityFristMainBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.ActivityFristMainBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.ActivityFristMainBinding v2_1 = p2.inflate(com.yunke.login.R$layout.activity_frist_main, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.ActivityFristMainBinding.bind(v2_1);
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
