package com.yunke.helper.ui.databinding;
public final class ItemAddressMoveLabelBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivCheck;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvLabelName;

    private ItemAddressMoveLabelBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.ivCheck = p2;
        this.tvLabelName = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAddressMoveLabelBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ItemAddressMoveLabelBinding v0_0 = 2131363478;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363478));
        if (v1_2 != null) {
            v0_0 = 2131365449;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131365449));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ItemAddressMoveLabelBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAddressMoveLabelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAddressMoveLabelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAddressMoveLabelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAddressMoveLabelBinding v2_1 = p2.inflate(2131559516, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAddressMoveLabelBinding.bind(v2_1);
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
