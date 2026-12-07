package com.yunke.material.databinding;
public final class ItemMaterialVideoProviderBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clHeard;
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final android.widget.ImageView ivVideo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvLable;
    public final android.widget.TextView tvTimeShare;
    public final androidx.constraintlayout.widget.ConstraintLayout videoContainer;

    private ItemMaterialVideoProviderBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6, androidx.constraintlayout.widget.ConstraintLayout p7)
    {
        this.rootView = p1;
        this.clHeard = p2;
        this.clLabel = p3;
        this.ivVideo = p4;
        this.tvLable = p5;
        this.tvTimeShare = p6;
        this.videoContainer = p7;
        return;
    }

    public static com.yunke.material.databinding.ItemMaterialVideoProviderBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.material.R$id.cl_heard;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.material.R$id.cl_label;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.material.R$id.iv_video;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.material.R$id.tv_lable;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.material.R$id.tv_time_share;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.material.R$id.video_container;
                            androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.material.databinding.ItemMaterialVideoProviderBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.ItemMaterialVideoProviderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ItemMaterialVideoProviderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ItemMaterialVideoProviderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ItemMaterialVideoProviderBinding v2_1 = p2.inflate(com.yunke.material.R$layout.item_material_video_provider, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ItemMaterialVideoProviderBinding.bind(v2_1);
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
