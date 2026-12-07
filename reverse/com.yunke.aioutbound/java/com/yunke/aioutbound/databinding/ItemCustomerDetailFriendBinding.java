package com.yunke.aioutbound.databinding;
public final class ItemCustomerDetailFriendBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivAvatar;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvAccount;
    public final android.widget.TextView tvName;

    private ItemCustomerDetailFriendBinding(android.widget.LinearLayout p1, android.widget.ImageView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivAvatar = p2;
        this.tvAccount = p3;
        this.tvName = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding v0_0 = jo3.ivAvatar;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.tvAccount;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.tvName;
                android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding(((android.widget.LinearLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding v2_1 = p2.inflate(ap3.item_customer_detail_friend, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
