package com.yunke.helper.ui.databinding;
public final class ItemLoginEnterpriseBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    public final com.yunke.common.widget.CircleImageView civHeader;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvCompany;
    public final android.widget.TextView tvCompanyCode;

    private ItemLoginEnterpriseBinding(android.widget.RelativeLayout p1, android.widget.CheckBox p2, com.yunke.common.widget.CircleImageView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.civHeader = p3;
        this.tvCompany = p4;
        this.tvCompanyCode = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemLoginEnterpriseBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362078;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362078));
        if (v4_1 != null) {
            v0_0 = 2131362181;
            com.yunke.common.widget.CircleImageView v5_0 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362181));
            if (v5_0 != null) {
                v0_0 = 2131365188;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365188));
                if (v6_1 != null) {
                    v0_0 = 2131365190;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365190));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemLoginEnterpriseBinding(((android.widget.RelativeLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemLoginEnterpriseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemLoginEnterpriseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemLoginEnterpriseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemLoginEnterpriseBinding v2_1 = p2.inflate(2131559642, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemLoginEnterpriseBinding.bind(v2_1);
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
