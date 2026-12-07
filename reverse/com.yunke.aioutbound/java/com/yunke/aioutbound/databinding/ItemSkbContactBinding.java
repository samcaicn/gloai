package com.yunke.aioutbound.databinding;
public final class ItemSkbContactBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox cbSelect;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAiCallTaskTime;
    public final android.widget.TextView tvCompany;
    public final android.widget.TextView tvContactName;
    public final android.widget.TextView tvPhone;
    public final android.widget.TextView tvPosition;

    private ItemSkbContactBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.cbSelect = p2;
        this.tvAiCallTaskTime = p3;
        this.tvCompany = p4;
        this.tvContactName = p5;
        this.tvPhone = p6;
        this.tvPosition = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemSkbContactBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.cbSelect;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.tvAiCallTaskTime;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.tvCompany;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.tvContactName;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvPhone;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvPosition;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.ItemSkbContactBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemSkbContactBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemSkbContactBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemSkbContactBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemSkbContactBinding v2_1 = p2.inflate(ap3.item_skb_contact, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemSkbContactBinding.bind(v2_1);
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
