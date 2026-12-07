package com.yunke.home.databinding;
public final class ItemGoodsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivCheck;
    public final android.widget.ImageView ivGoodsMore;
    public final com.google.android.material.imageview.ShapeableImageView ivGoodsPic;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvBadgeId;
    public final android.widget.TextView tvGoodsName;
    public final android.widget.TextView tvGoodsOriginPrice;
    public final android.widget.TextView tvGoodsPrice;

    private ItemGoodsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, com.google.android.material.imageview.ShapeableImageView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.ivCheck = p2;
        this.ivGoodsMore = p3;
        this.ivGoodsPic = p4;
        this.tvBadgeId = p5;
        this.tvGoodsName = p6;
        this.tvGoodsOriginPrice = p7;
        this.tvGoodsPrice = p8;
        return;
    }

    public static com.yunke.home.databinding.ItemGoodsBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.iv_check;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_goods_more;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_goods_pic;
                com.google.android.material.imageview.ShapeableImageView v6_1 = ((com.google.android.material.imageview.ShapeableImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_badge_id;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_goods_name;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_goods_origin_price;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_goods_price;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.home.databinding.ItemGoodsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemGoodsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemGoodsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemGoodsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemGoodsBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_goods, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemGoodsBinding.bind(v2_1);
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
