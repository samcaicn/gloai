package com.yunke.aioutbound.databinding;
public final class ActivityClueDetailBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llContactTitle;
    private final androidx.core.widget.NestedScrollView rootView;
    public final androidx.recyclerview.widget.RecyclerView rvContacts;
    public final android.widget.TextView tvBusinessStatus;
    public final android.widget.TextView tvCompanyName;
    public final android.widget.TextView tvCompanySize;
    public final android.widget.TextView tvContactAddress;
    public final android.widget.TextView tvContactTitle;
    public final android.widget.TextView tvCreditCode;
    public final android.widget.TextView tvFoundingDate;
    public final android.widget.TextView tvIndustry;
    public final android.widget.TextView tvLegalRepresentative;
    public final android.widget.TextView tvRegisteredAddress;
    public final android.widget.TextView tvRegisteredCapital;

    private ActivityClueDetailBinding(androidx.core.widget.NestedScrollView p1, android.widget.LinearLayout p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14)
    {
        this.rootView = p1;
        this.llContactTitle = p2;
        this.rvContacts = p3;
        this.tvBusinessStatus = p4;
        this.tvCompanyName = p5;
        this.tvCompanySize = p6;
        this.tvContactAddress = p7;
        this.tvContactTitle = p8;
        this.tvCreditCode = p9;
        this.tvFoundingDate = p10;
        this.tvIndustry = p11;
        this.tvLegalRepresentative = p12;
        this.tvRegisteredAddress = p13;
        this.tvRegisteredCapital = p14;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityClueDetailBinding bind(android.view.View p18)
    {
        int v1_0 = jo3.ll_contact_title;
        android.widget.LinearLayout v5_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p18));
        if (v5_1 != null) {
            v1_0 = jo3.rv_contacts;
            androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p18));
            if (v6_1 != null) {
                v1_0 = jo3.tv_business_status;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                if (v7_1 != null) {
                    v1_0 = jo3.tv_company_name;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                    if (v8_1 != null) {
                        v1_0 = jo3.tv_company_size;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                        if (v9_1 != null) {
                            v1_0 = jo3.tv_contact_address;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                            if (v10_1 != null) {
                                v1_0 = jo3.tv_contact_title;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                if (v11_1 != null) {
                                    v1_0 = jo3.tv_credit_code;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.tv_founding_date;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.tv_industry;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tv_legal_representative;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tv_registered_address;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.tv_registered_capital;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.aioutbound.databinding.ActivityClueDetailBinding(((androidx.core.widget.NestedScrollView) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityClueDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityClueDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityClueDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityClueDetailBinding v2_1 = p2.inflate(ap3.activity_clue_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityClueDetailBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.core.widget.NestedScrollView getRoot()
    {
        return this.rootView;
    }
}
