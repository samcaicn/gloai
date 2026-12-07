package com.yunke.home.databinding;
public final class ItemStudioLiveConfigBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.cardview.widget.CardView cardViewCover;
    public final android.widget.ImageView ivCover;
    public final android.widget.ImageView ivCoverMask;
    public final android.widget.TextView ivMore;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAdd;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveCorner;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPlatform;

    private ItemStudioLiveConfigBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.cardview.widget.CardView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6, androidx.appcompat.widget.AppCompatTextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.cardViewCover = p2;
        this.ivCover = p3;
        this.ivCoverMask = p4;
        this.ivMore = p5;
        this.tvAdd = p6;
        this.tvLiveCorner = p7;
        this.tvName = p8;
        this.tvPlatform = p9;
        return;
    }

    public static com.yunke.home.databinding.ItemStudioLiveConfigBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.home.R$id.cardViewCover;
        androidx.cardview.widget.CardView v4_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivCover;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.ivCoverMask;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.ivMore;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvAdd;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvLiveCorner;
                            androidx.appcompat.widget.AppCompatTextView v9_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tvName;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tvPlatform;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                    if (v11_1 != null) {
                                        return new com.yunke.home.databinding.ItemStudioLiveConfigBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemStudioLiveConfigBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemStudioLiveConfigBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemStudioLiveConfigBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemStudioLiveConfigBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_studio_live_config, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemStudioLiveConfigBinding.bind(v2_1);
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
