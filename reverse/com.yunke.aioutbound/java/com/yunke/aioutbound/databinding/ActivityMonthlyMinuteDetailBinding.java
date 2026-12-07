package com.yunke.aioutbound.databinding;
public final class ActivityMonthlyMinuteDetailBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout emptyState;
    private final androidx.core.widget.NestedScrollView rootView;
    public final androidx.recyclerview.widget.RecyclerView rvSubscriptions;
    public final android.widget.LinearLayout tabAvailable;
    public final android.widget.LinearLayout tabExpired;
    public final android.widget.LinearLayout tabPending;
    public final android.widget.LinearLayout tabStatusBar;
    public final android.widget.TextView tvAvailableCount;
    public final android.widget.TextView tvExpiredCount;
    public final android.widget.TextView tvHeaderTitle;
    public final android.widget.TextView tvHint1;
    public final android.widget.TextView tvHint2;
    public final android.widget.TextView tvPendingCount;
    public final android.widget.TextView tvSortHint;

    private ActivityMonthlyMinuteDetailBinding(androidx.core.widget.NestedScrollView p1, android.widget.LinearLayout p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.LinearLayout p4, android.widget.LinearLayout p5, android.widget.LinearLayout p6, android.widget.LinearLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14)
    {
        this.rootView = p1;
        this.emptyState = p2;
        this.rvSubscriptions = p3;
        this.tabAvailable = p4;
        this.tabExpired = p5;
        this.tabPending = p6;
        this.tabStatusBar = p7;
        this.tvAvailableCount = p8;
        this.tvExpiredCount = p9;
        this.tvHeaderTitle = p10;
        this.tvHint1 = p11;
        this.tvHint2 = p12;
        this.tvPendingCount = p13;
        this.tvSortHint = p14;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityMonthlyMinuteDetailBinding bind(android.view.View p18)
    {
        int v1_0 = jo3.emptyState;
        android.widget.LinearLayout v5_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p18));
        if (v5_1 != null) {
            v1_0 = jo3.rvSubscriptions;
            androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p18));
            if (v6_1 != null) {
                v1_0 = jo3.tabAvailable;
                android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p18));
                if (v7_1 != null) {
                    v1_0 = jo3.tabExpired;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p18));
                    if (v8_1 != null) {
                        v1_0 = jo3.tabPending;
                        android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p18));
                        if (v9_1 != null) {
                            v1_0 = jo3.tabStatusBar;
                            android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p18));
                            if (v10_1 != null) {
                                v1_0 = jo3.tvAvailableCount;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                if (v11_1 != null) {
                                    v1_0 = jo3.tvExpiredCount;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.tvHeaderTitle;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.tvHint1;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tvHint2;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tvPendingCount;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.tvSortHint;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.aioutbound.databinding.ActivityMonthlyMinuteDetailBinding(((androidx.core.widget.NestedScrollView) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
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
        mv4.b("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityMonthlyMinuteDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityMonthlyMinuteDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityMonthlyMinuteDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityMonthlyMinuteDetailBinding v2_1 = p2.inflate(ap3.activity_monthly_minute_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityMonthlyMinuteDetailBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.core.widget.NestedScrollView getRoot()
    {
        return this.rootView;
    }
}
