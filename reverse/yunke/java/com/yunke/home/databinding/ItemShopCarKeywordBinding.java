package com.yunke.home.databinding;
public final class ItemShopCarKeywordBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivClose;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slRule;
    public final com.yunke.home.view.flow.TagFlowLayout tvCommentWords;
    public final androidx.appcompat.widget.AppCompatTextView tvModify;
    public final androidx.appcompat.widget.AppCompatTextView tvShowRule;

    private ItemShopCarKeywordBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, com.lihang.ShadowLayout p3, com.yunke.home.view.flow.TagFlowLayout p4, androidx.appcompat.widget.AppCompatTextView p5, androidx.appcompat.widget.AppCompatTextView p6)
    {
        this.rootView = p1;
        this.ivClose = p2;
        this.slRule = p3;
        this.tvCommentWords = p4;
        this.tvModify = p5;
        this.tvShowRule = p6;
        return;
    }

    public static com.yunke.home.databinding.ItemShopCarKeywordBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.home.R$id.ivClose;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.slRule;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tv_comment_words;
                com.yunke.home.view.flow.TagFlowLayout v6_1 = ((com.yunke.home.view.flow.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvModify;
                    androidx.appcompat.widget.AppCompatTextView v7_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvShowRule;
                        androidx.appcompat.widget.AppCompatTextView v8_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v8_1 != null) {
                            return new com.yunke.home.databinding.ItemShopCarKeywordBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemShopCarKeywordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemShopCarKeywordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemShopCarKeywordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemShopCarKeywordBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_shop_car_keyword, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemShopCarKeywordBinding.bind(v2_1);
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
