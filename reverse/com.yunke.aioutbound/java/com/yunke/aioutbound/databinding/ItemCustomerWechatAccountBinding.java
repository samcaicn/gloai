package com.yunke.aioutbound.databinding;
public final class ItemCustomerWechatAccountBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivCheck;
    public final android.widget.ImageView ivHead;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvCropname;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvWechatid;

    private ItemCustomerWechatAccountBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.ivCheck = p2;
        this.ivHead = p3;
        this.tvCropname = p4;
        this.tvName = p5;
        this.tvWechatid = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerWechatAccountBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.iv_check;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.iv_head;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.tv_cropname;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tv_name;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tv_wechatid;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ItemCustomerWechatAccountBinding(((android.widget.RelativeLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerWechatAccountBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerWechatAccountBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerWechatAccountBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerWechatAccountBinding v2_1 = p2.inflate(ap3.item_customer_wechat_account, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerWechatAccountBinding.bind(v2_1);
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
