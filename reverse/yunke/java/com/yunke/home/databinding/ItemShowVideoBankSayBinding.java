package com.yunke.home.databinding;
public final class ItemShowVideoBankSayBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBase;
    public final android.widget.ImageView ivNameImg;
    public final android.widget.ImageView ivShowChange;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDetails;
    public final android.widget.TextView tvName;

    private ItemShowVideoBankSayBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.clBase = p2;
        this.ivNameImg = p3;
        this.ivShowChange = p4;
        this.tvDetails = p5;
        this.tvName = p6;
        return;
    }

    public static com.yunke.home.databinding.ItemShowVideoBankSayBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.home.R$id.cl_base;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_name_img;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_show_change;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_details;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_name;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v8_1 != null) {
                            return new com.yunke.home.databinding.ItemShowVideoBankSayBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemShowVideoBankSayBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemShowVideoBankSayBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemShowVideoBankSayBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemShowVideoBankSayBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_show_video_bank_say, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemShowVideoBankSayBinding.bind(v2_1);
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
