package com.yunke.helper.ui.databinding;
public final class ItemHomeFunctionItemBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivIcon;
    public final android.widget.ImageView ivNew;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;

    private ItemHomeFunctionItemBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivIcon = p2;
        this.ivNew = p3;
        this.tvName = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeFunctionItemBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeFunctionItemBinding v0_0 = 2131363583;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363583));
        if (v1_2 != null) {
            v0_0 = 2131363650;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363650));
            if (v2_1 != null) {
                v0_0 = 2131365595;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365595));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ItemHomeFunctionItemBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeFunctionItemBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeFunctionItemBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeFunctionItemBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeFunctionItemBinding v2_1 = p2.inflate(2131559605, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeFunctionItemBinding.bind(v2_1);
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
