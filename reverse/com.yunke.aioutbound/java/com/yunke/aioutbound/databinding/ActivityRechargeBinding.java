package com.yunke.aioutbound.databinding;
public final class ActivityRechargeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout bottomLayout;
    public final android.widget.LinearLayout cardAssetLayout;
    public final androidx.constraintlayout.widget.ConstraintLayout cardMonthly;
    public final androidx.constraintlayout.widget.ConstraintLayout cardUnlimited;
    public final com.yunke.aioutbound.databinding.ItemRechargeCustomBinding customLayout;
    public final android.widget.LinearLayout effSeg;
    public final androidx.constraintlayout.widget.ConstraintLayout effectiveTimeLayout;
    public final android.widget.ImageButton ibBack;
    public final android.widget.ImageView ivTopBg;
    public final androidx.core.widget.NestedScrollView nestedScrollView;
    public final com.yunke.aioutbound.databinding.ItemRechargeBinding pkLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvAnnualPackages;
    public final androidx.recyclerview.widget.RecyclerView rvMonthlyPackages;
    public final android.widget.LinearLayout segModelCategory;
    public final android.widget.LinearLayout stepperLayout;
    public final android.widget.LinearLayout tabAnnualLayout;
    public final android.widget.LinearLayout tabMonthlyLayout;
    public final com.yunke.lib_common.tablayout.LTabLayout tabRecharge;
    public final android.widget.LinearLayout tabUnlimitedLayout;
    public final android.widget.LinearLayout tipAccountLayout;
    public final android.widget.TextView tvAccountTip;
    public final android.widget.TextView tvAmount;
    public final android.widget.TextView tvAmountSymbol;
    public final android.widget.TextView tvAnnualPackageTitle;
    public final android.widget.TextView tvAnnualTip;
    public final android.widget.TextView tvCategoryDesc;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvCountLabel;
    public final android.widget.TextView tvEffCurrentMonth;
    public final android.widget.TextView tvEffHint;
    public final android.widget.TextView tvEffNextMonth;
    public final android.widget.TextView tvMinus;
    public final android.widget.TextView tvMinuteValue;
    public final android.widget.TextView tvMinutes;
    public final android.widget.TextView tvMonthlyAll;
    public final android.widget.TextView tvMonthlyBadge;
    public final android.widget.TextView tvMonthlyMinutes;
    public final android.widget.TextView tvMonthlyPackageTitle;
    public final android.widget.TextView tvMonthlyTitle;
    public final android.widget.TextView tvMonthlyWarning;
    public final android.widget.TextView tvPay;
    public final android.widget.TextView tvPlus;
    public final android.widget.TextView tvSegAllModels;
    public final android.widget.TextView tvSegPremiumModels;
    public final android.widget.TextView tvUnlimitedMinutes;
    public final android.widget.TextView tvUnlimitedTitle;

    private ActivityRechargeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, android.widget.LinearLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, com.yunke.aioutbound.databinding.ItemRechargeCustomBinding p6, android.widget.LinearLayout p7, androidx.constraintlayout.widget.ConstraintLayout p8, android.widget.ImageButton p9, android.widget.ImageView p10, androidx.core.widget.NestedScrollView p11, com.yunke.aioutbound.databinding.ItemRechargeBinding p12, androidx.recyclerview.widget.RecyclerView p13, androidx.recyclerview.widget.RecyclerView p14, android.widget.LinearLayout p15, android.widget.LinearLayout p16, android.widget.LinearLayout p17, android.widget.LinearLayout p18, com.yunke.lib_common.tablayout.LTabLayout p19, android.widget.LinearLayout p20, android.widget.LinearLayout p21, android.widget.TextView p22, android.widget.TextView p23, android.widget.TextView p24, android.widget.TextView p25, android.widget.TextView p26, android.widget.TextView p27, android.widget.TextView p28, android.widget.TextView p29, android.widget.TextView p30, android.widget.TextView p31, android.widget.TextView p32, android.widget.TextView p33, android.widget.TextView p34, android.widget.TextView p35, android.widget.TextView p36, android.widget.TextView p37, android.widget.TextView p38, android.widget.TextView p39, android.widget.TextView p40, android.widget.TextView p41, android.widget.TextView p42, android.widget.TextView p43, android.widget.TextView p44, android.widget.TextView p45, android.widget.TextView p46, android.widget.TextView p47)
    {
        this.rootView = p1;
        this.bottomLayout = p2;
        this.cardAssetLayout = p3;
        this.cardMonthly = p4;
        this.cardUnlimited = p5;
        this.customLayout = p6;
        this.effSeg = p7;
        this.effectiveTimeLayout = p8;
        this.ibBack = p9;
        this.ivTopBg = p10;
        this.nestedScrollView = p11;
        this.pkLayout = p12;
        this.rvAnnualPackages = p13;
        this.rvMonthlyPackages = p14;
        this.segModelCategory = p15;
        this.stepperLayout = p16;
        this.tabAnnualLayout = p17;
        this.tabMonthlyLayout = p18;
        this.tabRecharge = p19;
        this.tabUnlimitedLayout = p20;
        this.tipAccountLayout = p21;
        this.tvAccountTip = p22;
        this.tvAmount = p23;
        this.tvAmountSymbol = p24;
        this.tvAnnualPackageTitle = p25;
        this.tvAnnualTip = p26;
        this.tvCategoryDesc = p27;
        this.tvCount = p28;
        this.tvCountLabel = p29;
        this.tvEffCurrentMonth = p30;
        this.tvEffHint = p31;
        this.tvEffNextMonth = p32;
        this.tvMinus = p33;
        this.tvMinuteValue = p34;
        this.tvMinutes = p35;
        this.tvMonthlyAll = p36;
        this.tvMonthlyBadge = p37;
        this.tvMonthlyMinutes = p38;
        this.tvMonthlyPackageTitle = p39;
        this.tvMonthlyTitle = p40;
        this.tvMonthlyWarning = p41;
        this.tvPay = p42;
        this.tvPlus = p43;
        this.tvSegAllModels = p44;
        this.tvSegPremiumModels = p45;
        this.tvUnlimitedMinutes = p46;
        this.tvUnlimitedTitle = p47;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityRechargeBinding bind(android.view.View p51)
    {
        int v1_0 = jo3.bottomLayout;
        android.widget.LinearLayout v5_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p51));
        if (v5_1 != null) {
            v1_0 = jo3.cardAssetLayout;
            android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p51));
            if (v6_1 != null) {
                v1_0 = jo3.cardMonthly;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p51));
                if (v7_1 != null) {
                    v1_0 = jo3.cardUnlimited;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p51));
                    if (v8_1 != null) {
                        v1_0 = jo3.customLayout;
                        android.view.View v2_30 = ww4.a(v1_0, p51);
                        if (v2_30 != null) {
                            com.yunke.aioutbound.databinding.ItemRechargeCustomBinding v9 = com.yunke.aioutbound.databinding.ItemRechargeCustomBinding.bind(v2_30);
                            v1_0 = jo3.effSeg;
                            android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p51));
                            if (v10_1 != null) {
                                v1_0 = jo3.effectiveTimeLayout;
                                androidx.constraintlayout.widget.ConstraintLayout v11_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p51));
                                if (v11_1 != null) {
                                    v1_0 = jo3.ibBack;
                                    android.widget.ImageButton v12_1 = ((android.widget.ImageButton) ww4.a(v1_0, p51));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.ivTopBg;
                                        android.widget.ImageView v13_1 = ((android.widget.ImageView) ww4.a(v1_0, p51));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.nestedScrollView;
                                            androidx.core.widget.NestedScrollView v14_1 = ((androidx.core.widget.NestedScrollView) ww4.a(v1_0, p51));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.pkLayout;
                                                android.view.View v2_38 = ww4.a(v1_0, p51);
                                                if (v2_38 != null) {
                                                    com.yunke.aioutbound.databinding.ItemRechargeBinding v15 = com.yunke.aioutbound.databinding.ItemRechargeBinding.bind(v2_38);
                                                    v1_0 = jo3.rvAnnualPackages;
                                                    androidx.recyclerview.widget.RecyclerView v16_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p51));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.rvMonthlyPackages;
                                                        androidx.recyclerview.widget.RecyclerView v17_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p51));
                                                        if (v17_1 != null) {
                                                            v1_0 = jo3.segModelCategory;
                                                            android.widget.LinearLayout v18_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p51));
                                                            if (v18_1 != null) {
                                                                v1_0 = jo3.stepperLayout;
                                                                android.widget.LinearLayout v19_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p51));
                                                                if (v19_1 != null) {
                                                                    v1_0 = jo3.tabAnnualLayout;
                                                                    android.widget.LinearLayout v20_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p51));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = jo3.tabMonthlyLayout;
                                                                        android.widget.LinearLayout v21_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p51));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = jo3.tabRecharge;
                                                                            com.yunke.lib_common.tablayout.LTabLayout v22_1 = ((com.yunke.lib_common.tablayout.LTabLayout) ww4.a(v1_0, p51));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = jo3.tabUnlimitedLayout;
                                                                                android.widget.LinearLayout v23_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p51));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = jo3.tipAccountLayout;
                                                                                    android.widget.LinearLayout v24_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p51));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = jo3.tvAccountTip;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = jo3.tvAmount;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = jo3.tvAmountSymbol;
                                                                                                android.widget.TextView v27_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = jo3.tvAnnualPackageTitle;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = jo3.tvAnnualTip;
                                                                                                        android.widget.TextView v29_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = jo3.tvCategoryDesc;
                                                                                                            android.widget.TextView v30_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = jo3.tvCount;
                                                                                                                android.widget.TextView v31_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = jo3.tvCountLabel;
                                                                                                                    android.widget.TextView v32_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = jo3.tvEffCurrentMonth;
                                                                                                                        android.widget.TextView v33_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                        if (v33_1 != null) {
                                                                                                                            v1_0 = jo3.tvEffHint;
                                                                                                                            android.widget.TextView v34_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                            if (v34_1 != null) {
                                                                                                                                v1_0 = jo3.tvEffNextMonth;
                                                                                                                                android.widget.TextView v35_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                if (v35_1 != null) {
                                                                                                                                    v1_0 = jo3.tvMinus;
                                                                                                                                    android.widget.TextView v36_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                    if (v36_1 != null) {
                                                                                                                                        v1_0 = jo3.tvMinuteValue;
                                                                                                                                        android.widget.TextView v37_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                        if (v37_1 != null) {
                                                                                                                                            v1_0 = jo3.tvMinutes;
                                                                                                                                            android.widget.TextView v38_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                            if (v38_1 != null) {
                                                                                                                                                v1_0 = jo3.tvMonthlyAll;
                                                                                                                                                android.widget.TextView v39_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                                if (v39_1 != null) {
                                                                                                                                                    v1_0 = jo3.tvMonthlyBadge;
                                                                                                                                                    android.widget.TextView v40_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                                    if (v40_1 != null) {
                                                                                                                                                        v1_0 = jo3.tvMonthlyMinutes;
                                                                                                                                                        android.widget.TextView v41_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                                        if (v41_1 != null) {
                                                                                                                                                            v1_0 = jo3.tvMonthlyPackageTitle;
                                                                                                                                                            android.widget.TextView v42_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                                            if (v42_1 != null) {
                                                                                                                                                                v1_0 = jo3.tvMonthlyTitle;
                                                                                                                                                                android.widget.TextView v43_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                                                if (v43_1 != null) {
                                                                                                                                                                    v1_0 = jo3.tvMonthlyWarning;
                                                                                                                                                                    android.widget.TextView v44_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                                                    if (v44_1 != null) {
                                                                                                                                                                        v1_0 = jo3.tvPay;
                                                                                                                                                                        android.widget.TextView v45_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                                                        if (v45_1 != null) {
                                                                                                                                                                            v1_0 = jo3.tvPlus;
                                                                                                                                                                            android.widget.TextView v46_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                                                            if (v46_1 != null) {
                                                                                                                                                                                v1_0 = jo3.tvSegAllModels;
                                                                                                                                                                                android.widget.TextView v47_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                                                                if (v47_1 != null) {
                                                                                                                                                                                    v1_0 = jo3.tvSegPremiumModels;
                                                                                                                                                                                    android.widget.TextView v48_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                                                                    if (v48_1 != null) {
                                                                                                                                                                                        v1_0 = jo3.tvUnlimitedMinutes;
                                                                                                                                                                                        android.widget.TextView v49_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                                                                        if (v49_1 != null) {
                                                                                                                                                                                            v1_0 = jo3.tvUnlimitedTitle;
                                                                                                                                                                                            android.widget.TextView v50_1 = ((android.widget.TextView) ww4.a(v1_0, p51));
                                                                                                                                                                                            if (v50_1 != null) {
                                                                                                                                                                                                return new com.yunke.aioutbound.databinding.ActivityRechargeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p51), v5_1, v6_1, v7_1, v8_1, v9, v10_1, v11_1, v12_1, v13_1, v14_1, v15, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1, v36_1, v37_1, v38_1, v39_1, v40_1, v41_1, v42_1, v43_1, v44_1, v45_1, v46_1, v47_1, v48_1, v49_1, v50_1);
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
        mv4.b("Missing required view with ID: ".concat(p51.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityRechargeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityRechargeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityRechargeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityRechargeBinding v2_1 = p2.inflate(ap3.activity_recharge, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityRechargeBinding.bind(v2_1);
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
