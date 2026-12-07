package com.yunke.aioutbound.databinding;
public final class ItemRechargeMonthlyPackageBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.ImageView ivSelect;
    private final android.widget.FrameLayout rootView;
    public final android.widget.TextView tvApplicableModel;
    public final android.widget.TextView tvMinutes;
    public final android.widget.TextView tvMinutesUnit;
    public final android.widget.TextView tvOriginPrice;
    public final android.widget.TextView tvPrice;
    public final android.widget.TextView tvPriceSymbol;
    public final android.widget.TextView tvUnitPrice;

    private ItemRechargeMonthlyPackageBinding(android.widget.FrameLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.contentLayout = p2;
        this.ivSelect = p3;
        this.tvApplicableModel = p4;
        this.tvMinutes = p5;
        this.tvMinutesUnit = p6;
        this.tvOriginPrice = p7;
        this.tvPrice = p8;
        this.tvPriceSymbol = p9;
        this.tvUnitPrice = p10;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemRechargeMonthlyPackageBinding bind(android.view.View p13)
    {
        int v0_0 = jo3.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p13));
        if (v4_1 != null) {
            v0_0 = jo3.ivSelect;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p13));
            if (v5_0 != null) {
                v0_0 = jo3.tvApplicableModel;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                if (v6_1 != null) {
                    v0_0 = jo3.tvMinutes;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvMinutesUnit;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvOriginPrice;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvPrice;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvPriceSymbol;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tvUnitPrice;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                        if (v12_1 != null) {
                                            return new com.yunke.aioutbound.databinding.ItemRechargeMonthlyPackageBinding(((android.widget.FrameLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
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

    public static com.yunke.aioutbound.databinding.ItemRechargeMonthlyPackageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemRechargeMonthlyPackageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemRechargeMonthlyPackageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemRechargeMonthlyPackageBinding v2_1 = p2.inflate(ap3.item_recharge_monthly_package, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemRechargeMonthlyPackageBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
