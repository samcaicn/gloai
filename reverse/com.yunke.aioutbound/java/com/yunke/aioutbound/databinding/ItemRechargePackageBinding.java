package com.yunke.aioutbound.databinding;
public final class ItemRechargePackageBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.ImageView ivSelect;
    private final android.widget.FrameLayout rootView;
    public final android.widget.TextView tvAmount;
    public final android.widget.TextView tvDiscount;
    public final android.widget.TextView tvMinutes;
    public final android.widget.TextView tvPoints;

    private ItemRechargePackageBinding(android.widget.FrameLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.contentLayout = p2;
        this.ivSelect = p3;
        this.tvAmount = p4;
        this.tvDiscount = p5;
        this.tvMinutes = p6;
        this.tvPoints = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemRechargePackageBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.ivSelect;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.tvAmount;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.tvDiscount;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvMinutes;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvPoints;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.ItemRechargePackageBinding(((android.widget.FrameLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemRechargePackageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemRechargePackageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemRechargePackageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemRechargePackageBinding v2_1 = p2.inflate(ap3.item_recharge_package, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemRechargePackageBinding.bind(v2_1);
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
