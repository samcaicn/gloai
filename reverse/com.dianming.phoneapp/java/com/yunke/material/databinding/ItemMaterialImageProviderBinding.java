package com.yunke.material.databinding;
public final class ItemMaterialImageProviderBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBot;
    public final androidx.constraintlayout.widget.ConstraintLayout clHeard;
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final com.yunke.common.view.NineGridImageView image;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvLable;
    public final android.widget.TextView tvTimeShare;

    private ItemMaterialImageProviderBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, com.yunke.common.view.NineGridImageView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.clBot = p2;
        this.clHeard = p3;
        this.clLabel = p4;
        this.image = p5;
        this.tvLable = p6;
        this.tvTimeShare = p7;
        return;
    }

    public static com.yunke.material.databinding.ItemMaterialImageProviderBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.material.R$id.cl_bot;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.material.R$id.cl_heard;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.material.R$id.cl_label;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.material.R$id.image;
                    com.yunke.common.view.NineGridImageView v7_1 = ((com.yunke.common.view.NineGridImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.material.R$id.tv_lable;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.material.R$id.tv_time_share;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.material.databinding.ItemMaterialImageProviderBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.ItemMaterialImageProviderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ItemMaterialImageProviderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ItemMaterialImageProviderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ItemMaterialImageProviderBinding v2_1 = p2.inflate(com.yunke.material.R$layout.item_material_image_provider, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ItemMaterialImageProviderBinding.bind(v2_1);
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
