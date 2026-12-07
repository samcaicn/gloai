package com.yunke.home.databinding;
public final class ItemLiveScriptBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivArrow;
    public final com.google.android.material.imageview.ShapeableImageView ivGoodsPic;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvGoodsName;
    public final android.widget.TextView tvGoodsPicEmpty;

    private ItemLiveScriptBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, com.google.android.material.imageview.ShapeableImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.ivArrow = p2;
        this.ivGoodsPic = p3;
        this.tvContent = p4;
        this.tvGoodsName = p5;
        this.tvGoodsPicEmpty = p6;
        return;
    }

    public static com.yunke.home.databinding.ItemLiveScriptBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.home.R$id.iv_arrow;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_goods_pic;
            com.google.android.material.imageview.ShapeableImageView v5_0 = ((com.google.android.material.imageview.ShapeableImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tv_content;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_goods_name;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_goods_pic_empty;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v8_1 != null) {
                            return new com.yunke.home.databinding.ItemLiveScriptBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemLiveScriptBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemLiveScriptBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemLiveScriptBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemLiveScriptBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_live_script, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemLiveScriptBinding.bind(v2_1);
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
