package com.yunke.home.databinding;
public final class ItemChooseCompanyBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llItem;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvCompanyName;
    public final android.widget.TextView tvCompanyStatus;

    private ItemChooseCompanyBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.llItem = p2;
        this.tvCompanyName = p3;
        this.tvCompanyStatus = p4;
        return;
    }

    public static com.yunke.home.databinding.ItemChooseCompanyBinding bind(android.view.View p4)
    {
        String v1_1 = com.yunke.home.R$id.tv_company_name;
        android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v1_1));
        if (v2_1 != null) {
            v1_1 = com.yunke.home.R$id.tv_company_status;
            android.widget.TextView v3_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v1_1));
            if (v3_0 != null) {
                return new com.yunke.home.databinding.ItemChooseCompanyBinding(((android.widget.LinearLayout) p4), ((android.widget.LinearLayout) p4), v2_1, v3_0);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v1_1)));
    }

    public static com.yunke.home.databinding.ItemChooseCompanyBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemChooseCompanyBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemChooseCompanyBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemChooseCompanyBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_choose_company, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemChooseCompanyBinding.bind(v2_1);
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
