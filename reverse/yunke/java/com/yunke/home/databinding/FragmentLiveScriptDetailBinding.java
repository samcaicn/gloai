package com.yunke.home.databinding;
public final class FragmentLiveScriptDetailBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout cardGoods;
    public final com.google.android.material.imageview.ShapeableImageView ivGoodsPic;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvContentLabel;
    public final android.widget.TextView tvGoodsDesc;
    public final android.widget.TextView tvGoodsName;
    public final android.widget.TextView tvScriptContent;

    private FragmentLiveScriptDetailBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.google.android.material.imageview.ShapeableImageView p3, com.hjq.bar.TitleBar p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.cardGoods = p2;
        this.ivGoodsPic = p3;
        this.titleBar = p4;
        this.tvContentLabel = p5;
        this.tvGoodsDesc = p6;
        this.tvGoodsName = p7;
        this.tvScriptContent = p8;
        return;
    }

    public static com.yunke.home.databinding.FragmentLiveScriptDetailBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.card_goods;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_goods_pic;
            com.google.android.material.imageview.ShapeableImageView v5_0 = ((com.google.android.material.imageview.ShapeableImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.title_bar;
                com.hjq.bar.TitleBar v6_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_content_label;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_goods_desc;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_goods_name;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_script_content;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.home.databinding.FragmentLiveScriptDetailBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentLiveScriptDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentLiveScriptDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentLiveScriptDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentLiveScriptDetailBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_live_script_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentLiveScriptDetailBinding.bind(v2_1);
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
