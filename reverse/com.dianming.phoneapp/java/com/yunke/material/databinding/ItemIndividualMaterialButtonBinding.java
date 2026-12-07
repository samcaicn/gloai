package com.yunke.material.databinding;
public final class ItemIndividualMaterialButtonBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivGroup;
    public final android.widget.ImageView ivShare;
    public final androidx.constraintlayout.widget.ConstraintLayout llShare;
    public final androidx.constraintlayout.widget.ConstraintLayout more;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.constraintlayout.widget.ConstraintLayout sendGroup;
    public final android.widget.TextView textVIew;
    public final android.widget.TextView tvLine;

    private ItemIndividualMaterialButtonBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.ivGroup = p2;
        this.ivShare = p3;
        this.llShare = p4;
        this.more = p5;
        this.sendGroup = p6;
        this.textVIew = p7;
        this.tvLine = p8;
        return;
    }

    public static com.yunke.material.databinding.ItemIndividualMaterialButtonBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.material.R$id.iv_group;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.material.R$id.iv_share;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.material.R$id.ll_share;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.material.R$id.more;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.material.R$id.send_group;
                        androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.material.R$id.textVIew;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.material.R$id.tv_line;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.material.databinding.ItemIndividualMaterialButtonBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.ItemIndividualMaterialButtonBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ItemIndividualMaterialButtonBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ItemIndividualMaterialButtonBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ItemIndividualMaterialButtonBinding v2_1 = p2.inflate(com.yunke.material.R$layout.item_individual_material_button, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ItemIndividualMaterialButtonBinding.bind(v2_1);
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
