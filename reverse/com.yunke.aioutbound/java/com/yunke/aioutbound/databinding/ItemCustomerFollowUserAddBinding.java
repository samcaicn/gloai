package com.yunke.aioutbound.databinding;
public final class ItemCustomerFollowUserAddBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;

    private ItemCustomerFollowUserAddBinding(android.widget.LinearLayout p1)
    {
        this.rootView = p1;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerFollowUserAddBinding bind(android.view.View p1)
    {
        if (p1 == 0) {
            mv4.b("rootView");
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.ItemCustomerFollowUserAddBinding(((android.widget.LinearLayout) p1));
        }
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerFollowUserAddBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerFollowUserAddBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerFollowUserAddBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerFollowUserAddBinding v2_1 = p2.inflate(ap3.item_customer_follow_user_add, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerFollowUserAddBinding.bind(v2_1);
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
