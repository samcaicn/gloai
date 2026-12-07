package com.yunke.aioutbound.databinding;
public final class ActivitySkbCompanyDetailBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.core.widget.NestedScrollView rootView;
    public final androidx.recyclerview.widget.RecyclerView rvContactList;
    public final android.widget.TextView tvClueCount;
    public final android.widget.TextView tvCreationTime;
    public final android.widget.TextView tvLegalPerson;
    public final android.widget.TextView tvLoadMore;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvNull;
    public final android.widget.TextView tvProfession;
    public final android.widget.TextView tvRegAddress;
    public final android.widget.TextView tvRegCapital;

    private ActivitySkbCompanyDetailBinding(androidx.core.widget.NestedScrollView p1, androidx.recyclerview.widget.RecyclerView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.rvContactList = p2;
        this.tvClueCount = p3;
        this.tvCreationTime = p4;
        this.tvLegalPerson = p5;
        this.tvLoadMore = p6;
        this.tvName = p7;
        this.tvNull = p8;
        this.tvProfession = p9;
        this.tvRegAddress = p10;
        this.tvRegCapital = p11;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding bind(android.view.View p14)
    {
        int v0_0 = jo3.rv_contact_list;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p14));
        if (v4_1 != null) {
            v0_0 = jo3.tv_clue_count;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p14));
            if (v5_0 != null) {
                v0_0 = jo3.tv_creation_time;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                if (v6_1 != null) {
                    v0_0 = jo3.tv_legal_person;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                    if (v7_1 != null) {
                        v0_0 = jo3.tv_load_more;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                        if (v8_1 != null) {
                            v0_0 = jo3.tv_name;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                            if (v9_1 != null) {
                                v0_0 = jo3.tv_null;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tv_profession;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tv_reg_address;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                        if (v12_1 != null) {
                                            v0_0 = jo3.tv_reg_capital;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                            if (v13_1 != null) {
                                                return new com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding(((androidx.core.widget.NestedScrollView) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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
        mv4.b("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding v2_1 = p2.inflate(ap3.activity_skb_company_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding.bind(v2_1);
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
