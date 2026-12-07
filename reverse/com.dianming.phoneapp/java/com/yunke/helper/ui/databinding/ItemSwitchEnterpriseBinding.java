package com.yunke.helper.ui.databinding;
public final class ItemSwitchEnterpriseBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    public final com.yunke.common.widget.CircleImageView circleImageView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;

    private ItemSwitchEnterpriseBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, com.yunke.common.widget.CircleImageView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.circleImageView = p3;
        this.tvName = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemSwitchEnterpriseBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ItemSwitchEnterpriseBinding v0_0 = 2131362078;
        String v1_2 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362078));
        if (v1_2 != null) {
            v0_0 = 2131362175;
            com.yunke.common.widget.CircleImageView v2_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362175));
            if (v2_1 != null) {
                v0_0 = 2131365595;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365595));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ItemSwitchEnterpriseBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemSwitchEnterpriseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemSwitchEnterpriseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemSwitchEnterpriseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemSwitchEnterpriseBinding v2_1 = p2.inflate(2131559702, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemSwitchEnterpriseBinding.bind(v2_1);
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
