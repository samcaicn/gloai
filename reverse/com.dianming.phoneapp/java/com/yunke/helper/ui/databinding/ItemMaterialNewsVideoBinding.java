package com.yunke.helper.ui.databinding;
public final class ItemMaterialNewsVideoBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout item;
    public final android.widget.ImageView ivHead;
    public final android.widget.ImageView ivPlay;
    public final android.widget.ImageView ivVideo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemMaterialNewsVideoBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5)
    {
        this.rootView = p1;
        this.item = p2;
        this.ivHead = p3;
        this.ivPlay = p4;
        this.ivVideo = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsVideoBinding bind(android.view.View p8)
    {
        int v0_0 = 2131363389;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363389));
        if (v4_1 != null) {
            v0_0 = 2131363571;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363571));
            if (v5_0 != null) {
                v0_0 = 2131363692;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363692));
                if (v6_1 != null) {
                    v0_0 = 2131363820;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363820));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemMaterialNewsVideoBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsVideoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemMaterialNewsVideoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsVideoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemMaterialNewsVideoBinding v2_1 = p2.inflate(2131559670, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemMaterialNewsVideoBinding.bind(v2_1);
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
