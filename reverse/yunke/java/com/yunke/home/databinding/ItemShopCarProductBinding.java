package com.yunke.home.databinding;
public final class ItemShopCarProductBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivVideoCover;
    public final androidx.appcompat.widget.AppCompatImageView ivVideoPlay;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slRule;
    public final androidx.appcompat.widget.AppCompatTextView tvDuration;
    public final androidx.appcompat.widget.AppCompatTextView tvModify;
    public final androidx.appcompat.widget.AppCompatTextView tvName;
    public final androidx.appcompat.widget.AppCompatTextView tvShowRule;

    private ItemShopCarProductBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatImageView p2, androidx.appcompat.widget.AppCompatImageView p3, com.lihang.ShadowLayout p4, androidx.appcompat.widget.AppCompatTextView p5, androidx.appcompat.widget.AppCompatTextView p6, androidx.appcompat.widget.AppCompatTextView p7, androidx.appcompat.widget.AppCompatTextView p8)
    {
        this.rootView = p1;
        this.ivVideoCover = p2;
        this.ivVideoPlay = p3;
        this.slRule = p4;
        this.tvDuration = p5;
        this.tvModify = p6;
        this.tvName = p7;
        this.tvShowRule = p8;
        return;
    }

    public static com.yunke.home.databinding.ItemShopCarProductBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.ivVideoCover;
        androidx.appcompat.widget.AppCompatImageView v4_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivVideoPlay;
            androidx.appcompat.widget.AppCompatImageView v5_0 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.slRule;
                com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvDuration;
                    androidx.appcompat.widget.AppCompatTextView v7_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvModify;
                        androidx.appcompat.widget.AppCompatTextView v8_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvName;
                            androidx.appcompat.widget.AppCompatTextView v9_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tvShowRule;
                                androidx.appcompat.widget.AppCompatTextView v10_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.home.databinding.ItemShopCarProductBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemShopCarProductBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemShopCarProductBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemShopCarProductBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemShopCarProductBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_shop_car_product, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemShopCarProductBinding.bind(v2_1);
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
