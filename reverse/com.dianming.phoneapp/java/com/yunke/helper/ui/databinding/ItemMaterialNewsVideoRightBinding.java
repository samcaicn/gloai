package com.yunke.helper.ui.databinding;
public final class ItemMaterialNewsVideoRightBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout item;
    public final android.widget.ImageView ivHead;
    public final android.widget.ImageView ivPlay;
    public final android.widget.ImageView ivType;
    public final android.widget.ImageView ivVideo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemMaterialNewsVideoRightBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.ImageView p6)
    {
        this.rootView = p1;
        this.item = p2;
        this.ivHead = p3;
        this.ivPlay = p4;
        this.ivType = p5;
        this.ivVideo = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsVideoRightBinding bind(android.view.View p9)
    {
        int v0_0 = 2131363389;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363389));
        if (v4_1 != null) {
            v0_0 = 2131363571;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363571));
            if (v5_0 != null) {
                v0_0 = 2131363692;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363692));
                if (v6_1 != null) {
                    v0_0 = 2131363816;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363816));
                    if (v7_1 != null) {
                        v0_0 = 2131363820;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363820));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ItemMaterialNewsVideoRightBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsVideoRightBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemMaterialNewsVideoRightBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsVideoRightBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemMaterialNewsVideoRightBinding v2_1 = p2.inflate(2131559671, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemMaterialNewsVideoRightBinding.bind(v2_1);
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
