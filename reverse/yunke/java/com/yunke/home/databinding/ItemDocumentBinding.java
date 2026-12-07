package com.yunke.home.databinding;
public final class ItemDocumentBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout card;
    public final androidx.constraintlayout.widget.ConstraintLayout item;
    public final android.widget.ImageView ivIcon;
    public final android.widget.ImageView ivMore;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDate;
    public final android.widget.TextView tvTags;
    public final android.widget.TextView tvTitle;

    private ItemDocumentBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.card = p2;
        this.item = p3;
        this.ivIcon = p4;
        this.ivMore = p5;
        this.tvDate = p6;
        this.tvTags = p7;
        this.tvTitle = p8;
        return;
    }

    public static com.yunke.home.databinding.ItemDocumentBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.card;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_icon;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v6_1 != null) {
                v0_0 = com.yunke.home.R$id.iv_more;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v7_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_date;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v8_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_tags;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v9_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_title;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v10_1 != null) {
                                return new com.yunke.home.databinding.ItemDocumentBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, ((androidx.constraintlayout.widget.ConstraintLayout) p11), v6_1, v7_1, v8_1, v9_1, v10_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemDocumentBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemDocumentBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemDocumentBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemDocumentBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_document, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemDocumentBinding.bind(v2_1);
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
