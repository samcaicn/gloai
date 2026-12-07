package com.yunke.aioutbound.databinding;
public final class ItemMonthlySubscriptionBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvCycleTag;
    public final android.widget.TextView tvEffectiveStartValue;
    public final android.widget.TextView tvModelValue;
    public final android.widget.TextView tvPlanName;
    public final android.widget.TextView tvRemainingValue;
    public final android.widget.TextView tvScopeTag;
    public final android.widget.TextView tvSubscribeTimeValue;
    public final android.widget.TextView tvTimeLabel;
    public final android.widget.TextView tvTimeValue;

    private ItemMonthlySubscriptionBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.tvCycleTag = p2;
        this.tvEffectiveStartValue = p3;
        this.tvModelValue = p4;
        this.tvPlanName = p5;
        this.tvRemainingValue = p6;
        this.tvScopeTag = p7;
        this.tvSubscribeTimeValue = p8;
        this.tvTimeLabel = p9;
        this.tvTimeValue = p10;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemMonthlySubscriptionBinding bind(android.view.View p13)
    {
        int v0_0 = jo3.tvCycleTag;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
        if (v4_1 != null) {
            v0_0 = jo3.tvEffectiveStartValue;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p13));
            if (v5_0 != null) {
                v0_0 = jo3.tvModelValue;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                if (v6_1 != null) {
                    v0_0 = jo3.tvPlanName;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvRemainingValue;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvScopeTag;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvSubscribeTimeValue;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvTimeLabel;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tvTimeValue;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                        if (v12_1 != null) {
                                            return new com.yunke.aioutbound.databinding.ItemMonthlySubscriptionBinding(((android.widget.LinearLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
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

    public static com.yunke.aioutbound.databinding.ItemMonthlySubscriptionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemMonthlySubscriptionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemMonthlySubscriptionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemMonthlySubscriptionBinding v2_1 = p2.inflate(ap3.item_monthly_subscription, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemMonthlySubscriptionBinding.bind(v2_1);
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
