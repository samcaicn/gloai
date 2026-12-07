package com.yunke.helper.ui.databinding;
public final class ItemCommodityCardBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView imageView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCommission;
    public final android.widget.TextView tvCommissionMoney;
    public final android.widget.TextView tvCommissionText;
    public final android.widget.TextView tvPrice;
    public final android.widget.TextView tvPriceMoney;
    public final android.widget.TextView tvPriceText;

    private ItemCommodityCardBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.imageView = p2;
        this.tvCommission = p3;
        this.tvCommissionMoney = p4;
        this.tvCommissionText = p5;
        this.tvPrice = p6;
        this.tvPriceMoney = p7;
        this.tvPriceText = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemCommodityCardBinding bind(android.view.View p11)
    {
        int v0_0 = 2131363363;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363363));
        if (v4_1 != null) {
            v0_0 = 2131365173;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365173));
            if (v5_0 != null) {
                v0_0 = 2131365174;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365174));
                if (v6_1 != null) {
                    v0_0 = 2131365175;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365175));
                    if (v7_1 != null) {
                        v0_0 = 2131365709;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365709));
                        if (v8_1 != null) {
                            v0_0 = 2131365710;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365710));
                            if (v9_1 != null) {
                                v0_0 = 2131365711;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365711));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ItemCommodityCardBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemCommodityCardBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemCommodityCardBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemCommodityCardBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemCommodityCardBinding v2_1 = p2.inflate(2131559571, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemCommodityCardBinding.bind(v2_1);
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
