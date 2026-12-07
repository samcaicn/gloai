package com.yunke.aioutbound.databinding;
public final class ItemCustomerFollowImageBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivIcon;
    private final android.widget.FrameLayout rootView;

    private ItemCustomerFollowImageBinding(android.widget.FrameLayout p1, android.widget.ImageView p2)
    {
        this.rootView = p1;
        this.ivIcon = p2;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerFollowImageBinding bind(android.view.View p2)
    {
        String v0_0 = jo3.iv_icon;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p2));
        if (v1_1 == null) {
            mv4.b("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.ItemCustomerFollowImageBinding(((android.widget.FrameLayout) p2), v1_1);
        }
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerFollowImageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerFollowImageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerFollowImageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerFollowImageBinding v2_1 = p2.inflate(ap3.item_customer_follow_image, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerFollowImageBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
