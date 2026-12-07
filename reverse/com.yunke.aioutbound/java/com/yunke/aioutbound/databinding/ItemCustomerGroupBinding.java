package com.yunke.aioutbound.databinding;
public final class ItemCustomerGroupBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivIcon;
    public final android.widget.RelativeLayout rlZhengxu;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvGroptitle;

    private ItemCustomerGroupBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2, android.widget.RelativeLayout p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivIcon = p2;
        this.rlZhengxu = p3;
        this.tvGroptitle = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerGroupBinding bind(android.view.View p4)
    {
        int v0_0 = jo3.iv_icon;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            int v2 = jo3.tv_groptitle;
            android.widget.TextView v3_0 = ((android.widget.TextView) ww4.a(v2, p4));
            if (v3_0 == null) {
                v0_0 = v2;
            } else {
                return new com.yunke.aioutbound.databinding.ItemCustomerGroupBinding(((android.widget.RelativeLayout) p4), v1_1, ((android.widget.RelativeLayout) p4), v3_0);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerGroupBinding v2_1 = p2.inflate(ap3.item_customer_group, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerGroupBinding.bind(v2_1);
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
