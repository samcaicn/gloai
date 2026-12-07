package com.yunke.aioutbound.databinding;
public final class ItemCustomerRegionPathBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivIcon;
    public final android.view.View lineView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAdress;

    private ItemCustomerRegionPathBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.view.View p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivIcon = p2;
        this.lineView = p3;
        this.tvAdress = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerRegionPathBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerRegionPathBinding v0_0 = jo3.iv_icon;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.line_view;
            android.view.View v2 = ww4.a(v0_0, p4);
            if (v2 != null) {
                v0_0 = jo3.tv_adress;
                android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.ItemCustomerRegionPathBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_1, v2, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerRegionPathBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerRegionPathBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerRegionPathBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerRegionPathBinding v2_1 = p2.inflate(ap3.item_customer_region_path, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerRegionPathBinding.bind(v2_1);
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
