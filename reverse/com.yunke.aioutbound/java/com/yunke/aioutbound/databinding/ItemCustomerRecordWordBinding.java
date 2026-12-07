package com.yunke.aioutbound.databinding;
public final class ItemCustomerRecordWordBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivCustomer;
    public final android.widget.ImageView ivStaff;
    public final android.widget.RelativeLayout layoutCustomer;
    public final android.widget.RelativeLayout layoutStaff;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvCustomerText;
    public final android.widget.TextView tvCustomerTime;
    public final android.widget.TextView tvStaffText;
    public final android.widget.TextView tvStaffTime;

    private ItemCustomerRecordWordBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.RelativeLayout p4, android.widget.RelativeLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.ivCustomer = p2;
        this.ivStaff = p3;
        this.layoutCustomer = p4;
        this.layoutStaff = p5;
        this.tvCustomerText = p6;
        this.tvCustomerTime = p7;
        this.tvStaffText = p8;
        this.tvStaffTime = p9;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerRecordWordBinding bind(android.view.View p12)
    {
        int v0_0 = jo3.ivCustomer;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p12));
        if (v4_1 != null) {
            v0_0 = jo3.ivStaff;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p12));
            if (v5_0 != null) {
                v0_0 = jo3.layoutCustomer;
                android.widget.RelativeLayout v6_1 = ((android.widget.RelativeLayout) ww4.a(v0_0, p12));
                if (v6_1 != null) {
                    v0_0 = jo3.layoutStaff;
                    android.widget.RelativeLayout v7_1 = ((android.widget.RelativeLayout) ww4.a(v0_0, p12));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvCustomerText;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvCustomerTime;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvStaffText;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvStaffTime;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                    if (v11_1 != null) {
                                        return new com.yunke.aioutbound.databinding.ItemCustomerRecordWordBinding(((android.widget.RelativeLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerRecordWordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerRecordWordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerRecordWordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerRecordWordBinding v2_1 = p2.inflate(ap3.item_customer_record_word, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerRecordWordBinding.bind(v2_1);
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
