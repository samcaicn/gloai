package com.yunke.helper.ui.databinding;
public final class ItemLastMessagePhotoOrVideoProviderBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivImage;
    public final android.widget.ImageView ivType;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slImage;
    public final android.widget.TextView tvEditHint;
    public final android.widget.TextView tvFrom;
    public final android.widget.TextView tvMessage;

    private ItemLastMessagePhotoOrVideoProviderBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, com.lihang.ShadowLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.ivImage = p2;
        this.ivType = p3;
        this.slImage = p4;
        this.tvEditHint = p5;
        this.tvFrom = p6;
        this.tvMessage = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemLastMessagePhotoOrVideoProviderBinding bind(android.view.View p10)
    {
        int v0_0 = 2131363584;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363584));
        if (v4_1 != null) {
            v0_0 = 2131363816;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363816));
            if (v5_0 != null) {
                v0_0 = 2131364607;
                com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364607));
                if (v6_1 != null) {
                    v0_0 = 2131365301;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365301));
                    if (v7_1 != null) {
                        v0_0 = 2131365359;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365359));
                        if (v8_1 != null) {
                            v0_0 = 2131365517;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365517));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ItemLastMessagePhotoOrVideoProviderBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemLastMessagePhotoOrVideoProviderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemLastMessagePhotoOrVideoProviderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemLastMessagePhotoOrVideoProviderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemLastMessagePhotoOrVideoProviderBinding v2_1 = p2.inflate(2131559639, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemLastMessagePhotoOrVideoProviderBinding.bind(v2_1);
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
