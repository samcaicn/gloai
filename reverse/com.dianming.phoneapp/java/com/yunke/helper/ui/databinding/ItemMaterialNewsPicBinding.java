package com.yunke.helper.ui.databinding;
public final class ItemMaterialNewsPicBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout item;
    public final android.widget.ImageView ivHead;
    public final android.widget.ImageView ivPic;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemMaterialNewsPicBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, android.widget.ImageView p3, android.widget.ImageView p4)
    {
        this.rootView = p1;
        this.item = p2;
        this.ivHead = p3;
        this.ivPic = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsPicBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ItemMaterialNewsPicBinding v0_0 = 2131363389;
        String v1_2 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363389));
        if (v1_2 != null) {
            v0_0 = 2131363571;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363571));
            if (v2_1 != null) {
                v0_0 = 2131363681;
                android.widget.ImageView v3_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363681));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ItemMaterialNewsPicBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsPicBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemMaterialNewsPicBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsPicBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemMaterialNewsPicBinding v2_1 = p2.inflate(2131559666, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemMaterialNewsPicBinding.bind(v2_1);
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
