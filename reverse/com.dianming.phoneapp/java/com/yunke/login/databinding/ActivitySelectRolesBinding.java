package com.yunke.login.databinding;
public final class ActivitySelectRolesBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout centent;
    public final android.widget.ImageView ivLoginLogo;
    public final android.widget.Button registeredEnterprise;
    public final android.widget.Button registeredSale;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView titleBar;

    private ActivitySelectRolesBinding(android.widget.RelativeLayout p1, android.widget.LinearLayout p2, android.widget.ImageView p3, android.widget.Button p4, android.widget.Button p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.centent = p2;
        this.ivLoginLogo = p3;
        this.registeredEnterprise = p4;
        this.registeredSale = p5;
        this.titleBar = p6;
        return;
    }

    public static com.yunke.login.databinding.ActivitySelectRolesBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.login.R$id.centent;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.login.R$id.iv_login_logo;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.login.R$id.registered_enterprise;
                android.widget.Button v6_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.login.R$id.registered_sale;
                    android.widget.Button v7_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.login.R$id.title_bar;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v8_1 != null) {
                            return new com.yunke.login.databinding.ActivitySelectRolesBinding(((android.widget.RelativeLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.login.databinding.ActivitySelectRolesBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.ActivitySelectRolesBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.ActivitySelectRolesBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.ActivitySelectRolesBinding v2_1 = p2.inflate(com.yunke.login.R$layout.activity_select_roles, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.ActivitySelectRolesBinding.bind(v2_1);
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
