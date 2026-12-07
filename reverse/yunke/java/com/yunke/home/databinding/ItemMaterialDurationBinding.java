package com.yunke.home.databinding;
public final class ItemMaterialDurationBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivCheck;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvMaterialDuration;
    public final android.widget.TextView tvMaterialName;

    private ItemMaterialDurationBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivCheck = p2;
        this.tvMaterialDuration = p3;
        this.tvMaterialName = p4;
        return;
    }

    public static com.yunke.home.databinding.ItemMaterialDurationBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.ItemMaterialDurationBinding v0_0 = com.yunke.home.R$id.iv_check;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tv_material_duration;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.tv_material_name;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.ItemMaterialDurationBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemMaterialDurationBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemMaterialDurationBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemMaterialDurationBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemMaterialDurationBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_material_duration, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemMaterialDurationBinding.bind(v2_1);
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
