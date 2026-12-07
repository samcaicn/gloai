package com.yunke.home.databinding;
public final class ItemImagePlaylistBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivDelete;
    public final android.widget.ImageView ivDrag;
    public final android.widget.LinearLayout llImageInfo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvImageName;
    public final android.widget.TextView tvIndex;
    public final android.view.View viewPlayingIndicator;

    private ItemImagePlaylistBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.LinearLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.view.View p7)
    {
        this.rootView = p1;
        this.ivDelete = p2;
        this.ivDrag = p3;
        this.llImageInfo = p4;
        this.tvImageName = p5;
        this.tvIndex = p6;
        this.viewPlayingIndicator = p7;
        return;
    }

    public static com.yunke.home.databinding.ItemImagePlaylistBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.ivDelete;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivDrag;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.llImageInfo;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvImageName;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvIndex;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.viewPlayingIndicator;
                            android.view.View v9 = androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0);
                            if (v9 != null) {
                                return new com.yunke.home.databinding.ItemImagePlaylistBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemImagePlaylistBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemImagePlaylistBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemImagePlaylistBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemImagePlaylistBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_image_playlist, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemImagePlaylistBinding.bind(v2_1);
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
