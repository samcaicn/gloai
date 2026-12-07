package com.yunke.aioutbound.databinding;
public final class ItemSkbCompanyBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox cbSelect;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvCompanyName;
    public final android.widget.TextView tvContactCount;
    public final android.widget.TextView tvCreateTime;
    public final android.widget.TextView tvIndustry;
    public final android.widget.TextView tvLegalPerson;
    public final android.widget.TextView tvRegAddress;
    public final android.widget.TextView tvRegCapital;

    private ItemSkbCompanyBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView_ = p1;
        this.cbSelect = p2;
        this.rootView = p3;
        this.tvCompanyName = p4;
        this.tvContactCount = p5;
        this.tvCreateTime = p6;
        this.tvIndustry = p7;
        this.tvLegalPerson = p8;
        this.tvRegAddress = p9;
        this.tvRegCapital = p10;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemSkbCompanyBinding bind(android.view.View p13)
    {
        int v0_0 = jo3.cbSelect;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) ww4.a(v0_0, p13));
        if (v4_1 != null) {
            v0_0 = jo3.tvCompanyName;
            android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
            if (v6_1 != null) {
                v0_0 = jo3.tvContactCount;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                if (v7_1 != null) {
                    v0_0 = jo3.tvCreateTime;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                    if (v8_1 != null) {
                        v0_0 = jo3.tvIndustry;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                        if (v9_1 != null) {
                            v0_0 = jo3.tvLegalPerson;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                            if (v10_1 != null) {
                                v0_0 = jo3.tvRegAddress;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                if (v11_1 != null) {
                                    v0_0 = jo3.tvRegCapital;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                    if (v12_1 != null) {
                                        return new com.yunke.aioutbound.databinding.ItemSkbCompanyBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, ((androidx.constraintlayout.widget.ConstraintLayout) p13), v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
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

    public static com.yunke.aioutbound.databinding.ItemSkbCompanyBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemSkbCompanyBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemSkbCompanyBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemSkbCompanyBinding v2_1 = p2.inflate(ap3.item_skb_company, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemSkbCompanyBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView_;
    }
}
