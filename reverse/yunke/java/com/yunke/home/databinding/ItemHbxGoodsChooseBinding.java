package com.yunke.home.databinding;
public final class ItemHbxGoodsChooseBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivCheck;
    public final com.google.android.material.imageview.ShapeableImageView ivCover;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvGoodsId;
    public final android.widget.TextView tvGoodsName;
    public final android.widget.TextView tvGoodsOriginPrice;
    public final android.widget.TextView tvGoodsPrice;

    private ItemHbxGoodsChooseBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, com.google.android.material.imageview.ShapeableImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.ivCheck = p2;
        this.ivCover = p3;
        this.tvGoodsId = p4;
        this.tvGoodsName = p5;
        this.tvGoodsOriginPrice = p6;
        this.tvGoodsPrice = p7;
        return;
    }

    public static com.yunke.home.databinding.ItemHbxGoodsChooseBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.ivCheck;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivCover;
            com.google.android.material.imageview.ShapeableImageView v5_0 = ((com.google.android.material.imageview.ShapeableImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tvGoodsId;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvGoodsName;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvGoodsOriginPrice;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvGoodsPrice;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.home.databinding.ItemHbxGoodsChooseBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemHbxGoodsChooseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemHbxGoodsChooseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemHbxGoodsChooseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemHbxGoodsChooseBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_hbx_goods_choose, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemHbxGoodsChooseBinding.bind(v2_1);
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
