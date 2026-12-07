package com.yunke.home.databinding;
public final class ItemShopcarChildKeywordAddBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clItem;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTitle;

    private ItemShopcarChildKeywordAddBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.clItem = p2;
        this.tvTitle = p3;
        return;
    }

    public static com.yunke.home.databinding.ItemShopcarChildKeywordAddBinding bind(android.view.View p3)
    {
        String v1_1 = com.yunke.home.R$id.tv_title;
        android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v1_1));
        if (v2_1 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v1_1)));
        } else {
            return new com.yunke.home.databinding.ItemShopcarChildKeywordAddBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), ((androidx.constraintlayout.widget.ConstraintLayout) p3), v2_1);
        }
    }

    public static com.yunke.home.databinding.ItemShopcarChildKeywordAddBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemShopcarChildKeywordAddBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemShopcarChildKeywordAddBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemShopcarChildKeywordAddBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_shopcar_child_keyword_add, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemShopcarChildKeywordAddBinding.bind(v2_1);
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
