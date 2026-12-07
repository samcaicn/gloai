package com.yunke.aioutbound.databinding;
public final class ItemCustomerQywechatFriendBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivHead;
    public final android.widget.ImageView ivXuanze;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvWechatid;

    private ItemCustomerQywechatFriendBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivHead = p2;
        this.ivXuanze = p3;
        this.tvName = p4;
        this.tvWechatid = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerQywechatFriendBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.iv_head;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.iv_xuanze;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tv_name;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tv_wechatid;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ItemCustomerQywechatFriendBinding(((android.widget.RelativeLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerQywechatFriendBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerQywechatFriendBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerQywechatFriendBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerQywechatFriendBinding v2_1 = p2.inflate(ap3.item_customer_qywechat_friend, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerQywechatFriendBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
