package com.yunke.helper.ui.databinding;
public final class ItemHomeBannerAdBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivImage;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemHomeBannerAdBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2)
    {
        this.rootView = p1;
        this.ivImage = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeBannerAdBinding bind(android.view.View p2)
    {
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131363584));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131363584)));
        } else {
            return new com.yunke.helper.ui.databinding.ItemHomeBannerAdBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.ItemHomeBannerAdBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeBannerAdBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeBannerAdBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeBannerAdBinding v2_1 = p2.inflate(2131559603, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeBannerAdBinding.bind(v2_1);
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
