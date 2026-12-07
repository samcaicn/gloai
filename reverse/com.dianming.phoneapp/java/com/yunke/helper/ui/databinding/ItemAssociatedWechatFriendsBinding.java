package com.yunke.helper.ui.databinding;
public final class ItemAssociatedWechatFriendsBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.common.widget.CircleImageView ivAvatar;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPhone;
    public final android.widget.TextView tvWid;

    private ItemAssociatedWechatFriendsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.common.widget.CircleImageView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivAvatar = p2;
        this.tvName = p3;
        this.tvPhone = p4;
        this.tvWid = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAssociatedWechatFriendsBinding bind(android.view.View p8)
    {
        int v0_0 = 2131363452;
        com.yunke.common.widget.CircleImageView v4_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363452));
        if (v4_1 != null) {
            v0_0 = 2131365595;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365595));
            if (v5_0 != null) {
                v0_0 = 2131365688;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365688));
                if (v6_1 != null) {
                    v0_0 = 2131366162;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366162));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemAssociatedWechatFriendsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAssociatedWechatFriendsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAssociatedWechatFriendsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAssociatedWechatFriendsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAssociatedWechatFriendsBinding v2_1 = p2.inflate(2131559557, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAssociatedWechatFriendsBinding.bind(v2_1);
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
