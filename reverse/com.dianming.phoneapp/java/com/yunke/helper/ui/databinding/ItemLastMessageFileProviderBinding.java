package com.yunke.helper.ui.databinding;
public final class ItemLastMessageFileProviderBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivImage;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvEditHint;
    public final android.widget.TextView tvFrom;
    public final android.widget.TextView tvMessage;

    private ItemLastMessageFileProviderBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivImage = p2;
        this.tvEditHint = p3;
        this.tvFrom = p4;
        this.tvMessage = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemLastMessageFileProviderBinding bind(android.view.View p8)
    {
        int v0_0 = 2131363584;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363584));
        if (v4_1 != null) {
            v0_0 = 2131365301;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365301));
            if (v5_0 != null) {
                v0_0 = 2131365359;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365359));
                if (v6_1 != null) {
                    v0_0 = 2131365517;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365517));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemLastMessageFileProviderBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemLastMessageFileProviderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemLastMessageFileProviderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemLastMessageFileProviderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemLastMessageFileProviderBinding v2_1 = p2.inflate(2131559638, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemLastMessageFileProviderBinding.bind(v2_1);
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
