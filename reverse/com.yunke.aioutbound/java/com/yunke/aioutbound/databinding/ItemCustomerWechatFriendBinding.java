package com.yunke.aioutbound.databinding;
public final class ItemCustomerWechatFriendBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivHead;
    public final android.widget.ImageView ivXuanze;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvWechatid;
    public final android.widget.TextView tvYbd;

    private ItemCustomerWechatFriendBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.ivHead = p2;
        this.ivXuanze = p3;
        this.tvName = p4;
        this.tvWechatid = p5;
        this.tvYbd = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerWechatFriendBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.iv_head;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.iv_xuanze;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.tv_name;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tv_wechatid;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tv_ybd;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ItemCustomerWechatFriendBinding(((android.widget.RelativeLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerWechatFriendBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerWechatFriendBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerWechatFriendBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerWechatFriendBinding v2_1 = p2.inflate(ap3.item_customer_wechat_friend, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerWechatFriendBinding.bind(v2_1);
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
