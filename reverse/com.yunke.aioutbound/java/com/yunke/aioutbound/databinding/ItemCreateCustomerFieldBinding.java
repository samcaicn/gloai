package com.yunke.aioutbound.databinding;
public final class ItemCreateCustomerFieldBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.AutoCompleteTextView actvCompany;
    public final android.widget.EditText etInput;
    public final android.widget.ImageView ivArrow;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvChoose;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvRequired;

    private ItemCreateCustomerFieldBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.AutoCompleteTextView p2, android.widget.EditText p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.actvCompany = p2;
        this.etInput = p3;
        this.ivArrow = p4;
        this.tvChoose = p5;
        this.tvName = p6;
        this.tvRequired = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCreateCustomerFieldBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.actvCompany;
        android.widget.AutoCompleteTextView v4_1 = ((android.widget.AutoCompleteTextView) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.etInput;
            android.widget.EditText v5_0 = ((android.widget.EditText) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.ivArrow;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.tvChoose;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvName;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvRequired;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.ItemCreateCustomerFieldBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCreateCustomerFieldBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCreateCustomerFieldBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCreateCustomerFieldBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCreateCustomerFieldBinding v2_1 = p2.inflate(ap3.item_create_customer_field, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCreateCustomerFieldBinding.bind(v2_1);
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
