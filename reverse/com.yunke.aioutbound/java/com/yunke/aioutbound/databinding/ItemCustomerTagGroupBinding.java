package com.yunke.aioutbound.databinding;
public final class ItemCustomerTagGroupBinding implements androidx.viewbinding.ViewBinding {
    public final com.google.android.material.chip.ChipGroup cgTags;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvGroupName;

    private ItemCustomerTagGroupBinding(android.widget.LinearLayout p1, com.google.android.material.chip.ChipGroup p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.cgTags = p2;
        this.tvGroupName = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerTagGroupBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.ItemCustomerTagGroupBinding v0_0 = jo3.cg_tags;
        com.google.android.material.chip.ChipGroup v1_1 = ((com.google.android.material.chip.ChipGroup) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.tv_group_name;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.ItemCustomerTagGroupBinding(((android.widget.LinearLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerTagGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerTagGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerTagGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerTagGroupBinding v2_1 = p2.inflate(ap3.item_customer_tag_group, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerTagGroupBinding.bind(v2_1);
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
