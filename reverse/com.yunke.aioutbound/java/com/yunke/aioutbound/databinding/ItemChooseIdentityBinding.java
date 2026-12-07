package com.yunke.aioutbound.databinding;
public final class ItemChooseIdentityBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView checkbox;
    public final com.yunke.lib_common.view.CircleImageView civHeader;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvCompany;
    public final android.widget.TextView tvCompanyCode;

    private ItemChooseIdentityBinding(android.widget.RelativeLayout p1, android.widget.TextView p2, com.yunke.lib_common.view.CircleImageView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.civHeader = p3;
        this.tvCompany = p4;
        this.tvCompanyCode = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemChooseIdentityBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.checkbox;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.civ_header;
            com.yunke.lib_common.view.CircleImageView v5_0 = ((com.yunke.lib_common.view.CircleImageView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tv_company;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tv_company_code;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ItemChooseIdentityBinding(((android.widget.RelativeLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemChooseIdentityBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemChooseIdentityBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemChooseIdentityBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemChooseIdentityBinding v2_1 = p2.inflate(ap3.item_choose_identity, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemChooseIdentityBinding.bind(v2_1);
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
