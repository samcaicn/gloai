package com.yunke.aioutbound.databinding;
public final class ItemCustomerDetailRowBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivCall;
    public final android.widget.ImageView ivSms;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvLabel;
    public final android.widget.TextView tvValue;

    private ItemCustomerDetailRowBinding(android.widget.LinearLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivCall = p2;
        this.ivSms = p3;
        this.tvLabel = p4;
        this.tvValue = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerDetailRowBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.ivCall;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.ivSms;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tvLabel;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvValue;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ItemCustomerDetailRowBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerDetailRowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerDetailRowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerDetailRowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerDetailRowBinding v2_1 = p2.inflate(ap3.item_customer_detail_row, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerDetailRowBinding.bind(v2_1);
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
