package com.yunke.material.databinding;
public final class ItemMaterialLinkProviderBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clHeard;
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final android.widget.ImageView ivLinkThumb;
    public final androidx.constraintlayout.widget.ConstraintLayout llLinkContainer;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContentLink;
    public final android.widget.TextView tvLable;
    public final android.widget.TextView tvTimeShare;

    private ItemMaterialLinkProviderBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.clHeard = p2;
        this.clLabel = p3;
        this.ivLinkThumb = p4;
        this.llLinkContainer = p5;
        this.tvContentLink = p6;
        this.tvLable = p7;
        this.tvTimeShare = p8;
        return;
    }

    public static com.yunke.material.databinding.ItemMaterialLinkProviderBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.material.R$id.cl_heard;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.material.R$id.cl_label;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.material.R$id.iv_link_thumb;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.material.R$id.ll_link_container;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.material.R$id.tv_content_link;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.material.R$id.tv_lable;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.material.R$id.tv_time_share;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.material.databinding.ItemMaterialLinkProviderBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.ItemMaterialLinkProviderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ItemMaterialLinkProviderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ItemMaterialLinkProviderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ItemMaterialLinkProviderBinding v2_1 = p2.inflate(com.yunke.material.R$layout.item_material_link_provider, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ItemMaterialLinkProviderBinding.bind(v2_1);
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
