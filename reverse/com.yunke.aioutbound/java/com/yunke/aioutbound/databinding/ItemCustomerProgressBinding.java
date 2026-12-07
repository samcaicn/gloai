package com.yunke.aioutbound.databinding;
public final class ItemCustomerProgressBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivXuanze;
    public final android.widget.RelativeLayout llXiasohou;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvJindu;

    private ItemCustomerProgressBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2, android.widget.RelativeLayout p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivXuanze = p2;
        this.llXiasohou = p3;
        this.tvJindu = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerProgressBinding bind(android.view.View p4)
    {
        int v0_0 = jo3.iv_xuanze;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            int v2 = jo3.tv_jindu;
            android.widget.TextView v3_0 = ((android.widget.TextView) ww4.a(v2, p4));
            if (v3_0 == null) {
                v0_0 = v2;
            } else {
                return new com.yunke.aioutbound.databinding.ItemCustomerProgressBinding(((android.widget.RelativeLayout) p4), v1_1, ((android.widget.RelativeLayout) p4), v3_0);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerProgressBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerProgressBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerProgressBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerProgressBinding v2_1 = p2.inflate(ap3.item_customer_progress, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerProgressBinding.bind(v2_1);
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
