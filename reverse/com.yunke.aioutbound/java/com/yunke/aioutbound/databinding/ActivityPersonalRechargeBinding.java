package com.yunke.aioutbound.databinding;
public final class ActivityPersonalRechargeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout bottomLayout;
    public final com.yunke.aioutbound.databinding.ItemRechargeCustomBinding customLayout;
    public final android.widget.ImageButton ibBack;
    public final android.widget.ImageView ivSubscription;
    public final androidx.core.widget.NestedScrollView nestedScrollView;
    public final androidx.recyclerview.widget.RecyclerView personalRv;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAmount;
    public final android.widget.TextView tvAmountSymbol;
    public final android.widget.TextView tvCustomBalance;
    public final android.widget.TextView tvCustomBalanceTag;
    public final android.widget.TextView tvDate;
    public final android.widget.TextView tvMinuteValue;
    public final android.widget.TextView tvMinutes;
    public final android.widget.TextView tvPackageBalance;
    public final android.widget.TextView tvPackageBalanceTag;
    public final android.widget.TextView tvPay;
    public final android.widget.TextView tvTitle;

    private ActivityPersonalRechargeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.yunke.aioutbound.databinding.ItemRechargeCustomBinding p3, android.widget.ImageButton p4, android.widget.ImageView p5, androidx.core.widget.NestedScrollView p6, androidx.recyclerview.widget.RecyclerView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18)
    {
        this.rootView = p1;
        this.bottomLayout = p2;
        this.customLayout = p3;
        this.ibBack = p4;
        this.ivSubscription = p5;
        this.nestedScrollView = p6;
        this.personalRv = p7;
        this.tvAmount = p8;
        this.tvAmountSymbol = p9;
        this.tvCustomBalance = p10;
        this.tvCustomBalanceTag = p11;
        this.tvDate = p12;
        this.tvMinuteValue = p13;
        this.tvMinutes = p14;
        this.tvPackageBalance = p15;
        this.tvPackageBalanceTag = p16;
        this.tvPay = p17;
        this.tvTitle = p18;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding bind(android.view.View p22)
    {
        int v1_0 = jo3.bottomLayout;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p22));
        if (v5_1 != null) {
            v1_0 = jo3.customLayout;
            android.view.View v2_14 = ww4.a(v1_0, p22);
            if (v2_14 != null) {
                com.yunke.aioutbound.databinding.ItemRechargeCustomBinding v6 = com.yunke.aioutbound.databinding.ItemRechargeCustomBinding.bind(v2_14);
                v1_0 = jo3.ibBack;
                android.widget.ImageButton v7_1 = ((android.widget.ImageButton) ww4.a(v1_0, p22));
                if (v7_1 != null) {
                    v1_0 = jo3.ivSubscription;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) ww4.a(v1_0, p22));
                    if (v8_1 != null) {
                        v1_0 = jo3.nestedScrollView;
                        androidx.core.widget.NestedScrollView v9_1 = ((androidx.core.widget.NestedScrollView) ww4.a(v1_0, p22));
                        if (v9_1 != null) {
                            v1_0 = jo3.personalRv;
                            androidx.recyclerview.widget.RecyclerView v10_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p22));
                            if (v10_1 != null) {
                                v1_0 = jo3.tvAmount;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v1_0, p22));
                                if (v11_1 != null) {
                                    v1_0 = jo3.tvAmountSymbol;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p22));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.tvCustomBalance;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p22));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.tvCustomBalanceTag;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p22));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tvDate;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p22));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tvMinuteValue;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p22));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.tvMinutes;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p22));
                                                        if (v17_1 != null) {
                                                            v1_0 = jo3.tvPackageBalance;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p22));
                                                            if (v18_1 != null) {
                                                                v1_0 = jo3.tvPackageBalanceTag;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p22));
                                                                if (v19_1 != null) {
                                                                    v1_0 = jo3.tvPay;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) ww4.a(v1_0, p22));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = jo3.tvTitle;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) ww4.a(v1_0, p22));
                                                                        if (v21_1 != null) {
                                                                            return new com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p22), v5_1, v6, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1);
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
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p22.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding v2_1 = p2.inflate(ap3.activity_personal_recharge, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding.bind(v2_1);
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
