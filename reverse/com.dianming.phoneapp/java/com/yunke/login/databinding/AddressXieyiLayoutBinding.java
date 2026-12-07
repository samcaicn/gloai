package com.yunke.login.databinding;
public final class AddressXieyiLayoutBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    public final android.widget.LinearLayout llBox;
    public final android.widget.LinearLayout llXy;
    public final android.widget.RelativeLayout rlRemind;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvPrivacy;
    public final android.view.View viewLine;
    public final android.widget.TextView xieyi;

    private AddressXieyiLayoutBinding(android.widget.LinearLayout p1, android.widget.CheckBox p2, android.widget.LinearLayout p3, android.widget.LinearLayout p4, android.widget.RelativeLayout p5, android.widget.TextView p6, android.view.View p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.llBox = p3;
        this.llXy = p4;
        this.rlRemind = p5;
        this.tvPrivacy = p6;
        this.viewLine = p7;
        this.xieyi = p8;
        return;
    }

    public static com.yunke.login.databinding.AddressXieyiLayoutBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.login.R$id.checkbox;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.login.R$id.ll_box;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.login.R$id.ll_xy;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.login.R$id.rl_remind;
                    android.widget.RelativeLayout v7_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.login.R$id.tv_privacy;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.login.R$id.view_line;
                            android.view.View v9 = androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0);
                            if (v9 != null) {
                                v0_0 = com.yunke.login.R$id.xieyi;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.login.databinding.AddressXieyiLayoutBinding(((android.widget.LinearLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.login.databinding.AddressXieyiLayoutBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.AddressXieyiLayoutBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.AddressXieyiLayoutBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.AddressXieyiLayoutBinding v2_1 = p2.inflate(com.yunke.login.R$layout.address_xieyi_layout, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.AddressXieyiLayoutBinding.bind(v2_1);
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
