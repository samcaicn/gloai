package com.yunke.aioutbound.databinding;
public final class ItemCustomerDetailSectionBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivSection;
    public final android.widget.ImageView ivSectionAction;
    public final android.widget.LinearLayout layoutSectionAction;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvSection;
    public final android.widget.TextView tvSectionAction;

    private ItemCustomerDetailSectionBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.LinearLayout p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.ivSection = p2;
        this.ivSectionAction = p3;
        this.layoutSectionAction = p4;
        this.tvSection = p5;
        this.tvSectionAction = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerDetailSectionBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.ivSection;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.ivSectionAction;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.layoutSectionAction;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvSection;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvSectionAction;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ItemCustomerDetailSectionBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerDetailSectionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerDetailSectionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerDetailSectionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerDetailSectionBinding v2_1 = p2.inflate(ap3.item_customer_detail_section, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerDetailSectionBinding.bind(v2_1);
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
