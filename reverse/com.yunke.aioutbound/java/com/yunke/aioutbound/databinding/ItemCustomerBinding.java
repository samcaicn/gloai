package com.yunke.aioutbound.databinding;
public final class ItemCustomerBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox cbSelect;
    public final android.widget.ImageButton ibAddWx;
    public final android.widget.ImageButton ibCall;
    public final android.widget.ImageButton ibSms;
    public final android.widget.ImageButton ibWhatsApp;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final android.widget.LinearLayout rootView_;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPersonnel;
    public final android.widget.TextView tvTime;

    private ItemCustomerBinding(android.widget.LinearLayout p1, android.widget.CheckBox p2, android.widget.ImageButton p3, android.widget.ImageButton p4, android.widget.ImageButton p5, android.widget.ImageButton p6, androidx.constraintlayout.widget.ConstraintLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView_ = p1;
        this.cbSelect = p2;
        this.ibAddWx = p3;
        this.ibCall = p4;
        this.ibSms = p5;
        this.ibWhatsApp = p6;
        this.rootView = p7;
        this.tvName = p8;
        this.tvPersonnel = p9;
        this.tvTime = p10;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerBinding bind(android.view.View p13)
    {
        int v0_0 = jo3.cbSelect;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) ww4.a(v0_0, p13));
        if (v4_1 != null) {
            v0_0 = jo3.ibAddWx;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) ww4.a(v0_0, p13));
            if (v5_0 != null) {
                v0_0 = jo3.ibCall;
                android.widget.ImageButton v6_1 = ((android.widget.ImageButton) ww4.a(v0_0, p13));
                if (v6_1 != null) {
                    v0_0 = jo3.ibSms;
                    android.widget.ImageButton v7_1 = ((android.widget.ImageButton) ww4.a(v0_0, p13));
                    if (v7_1 != null) {
                        v0_0 = jo3.ibWhatsApp;
                        android.widget.ImageButton v8_1 = ((android.widget.ImageButton) ww4.a(v0_0, p13));
                        if (v8_1 != null) {
                            v0_0 = jo3.rootView;
                            androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p13));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvName;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvPersonnel;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tvTime;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                        if (v12_1 != null) {
                                            return new com.yunke.aioutbound.databinding.ItemCustomerBinding(((android.widget.LinearLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerBinding v2_1 = p2.inflate(ap3.item_customer, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView_;
    }
}
