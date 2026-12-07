package com.yunke.aioutbound.databinding;
public final class ItemCustomerTagBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.FrameLayout rootView;
    public final android.widget.TextView tvAi;
    public final android.widget.TextView tvTag;

    private ItemCustomerTagBinding(android.widget.FrameLayout p1, android.widget.TextView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.tvAi = p2;
        this.tvTag = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerTagBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.ItemCustomerTagBinding v0_0 = jo3.tvAi;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.tvTag;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.ItemCustomerTagBinding(((android.widget.FrameLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerTagBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerTagBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerTagBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerTagBinding v2_1 = p2.inflate(ap3.item_customer_tag, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerTagBinding.bind(v2_1);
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
