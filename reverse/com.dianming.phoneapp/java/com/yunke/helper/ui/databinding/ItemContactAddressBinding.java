package com.yunke.helper.ui.databinding;
public final class ItemContactAddressBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvNumber;
    public final android.widget.TextView tvState;

    private ItemContactAddressBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.tvName = p3;
        this.tvNumber = p4;
        this.tvState = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemContactAddressBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362078;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362078));
        if (v4_1 != null) {
            v0_0 = 2131365595;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365595));
            if (v5_0 != null) {
                v0_0 = 2131365642;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365642));
                if (v6_1 != null) {
                    v0_0 = 2131365941;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365941));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemContactAddressBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemContactAddressBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemContactAddressBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemContactAddressBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemContactAddressBinding v2_1 = p2.inflate(2131559573, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemContactAddressBinding.bind(v2_1);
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
