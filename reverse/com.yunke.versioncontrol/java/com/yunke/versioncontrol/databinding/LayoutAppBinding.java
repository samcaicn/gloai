package com.yunke.versioncontrol.databinding;
public final class LayoutAppBinding {
    public final com.yunke.versioncontrol.widget.YunkeListView listviewAllApp;
    public final com.yunke.versioncontrol.widget.YunkeListView listviewCenterApp;
    public final android.widget.RelativeLayout recommendLayout;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvAppCheck;
    public final android.widget.TextView tvCoreApp;
    public final android.widget.TextView tvCoreAppTip;
    public final android.widget.TextView tvRecommend;
    public final android.widget.TextView tvRecommendAll;

    private LayoutAppBinding(android.widget.RelativeLayout p1, com.yunke.versioncontrol.widget.YunkeListView p2, com.yunke.versioncontrol.widget.YunkeListView p3, android.widget.RelativeLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.listviewAllApp = p2;
        this.listviewCenterApp = p3;
        this.recommendLayout = p4;
        this.tvAppCheck = p5;
        this.tvCoreApp = p6;
        this.tvCoreAppTip = p7;
        this.tvRecommend = p8;
        this.tvRecommendAll = p9;
        return;
    }

    public static com.yunke.versioncontrol.databinding.LayoutAppBinding bind(android.view.View p12)
    {
        int v0_0 = 2131231030;
        com.yunke.versioncontrol.widget.YunkeListView v4_1 = ((com.yunke.versioncontrol.widget.YunkeListView) o2.i.e(p12, 2131231030));
        if (v4_1 != null) {
            v0_0 = 2131231031;
            com.yunke.versioncontrol.widget.YunkeListView v5_0 = ((com.yunke.versioncontrol.widget.YunkeListView) o2.i.e(p12, 2131231031));
            if (v5_0 != null) {
                v0_0 = 2131231142;
                android.widget.RelativeLayout v6_1 = ((android.widget.RelativeLayout) o2.i.e(p12, 2131231142));
                if (v6_1 != null) {
                    v0_0 = 2131231290;
                    android.widget.TextView v7_1 = ((android.widget.TextView) o2.i.e(p12, 2131231290));
                    if (v7_1 != null) {
                        v0_0 = 2131231293;
                        android.widget.TextView v8_1 = ((android.widget.TextView) o2.i.e(p12, 2131231293));
                        if (v8_1 != null) {
                            v0_0 = 2131231294;
                            android.widget.TextView v9_1 = ((android.widget.TextView) o2.i.e(p12, 2131231294));
                            if (v9_1 != null) {
                                v0_0 = 2131231325;
                                android.widget.TextView v10_1 = ((android.widget.TextView) o2.i.e(p12, 2131231325));
                                if (v10_1 != null) {
                                    v0_0 = 2131231326;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) o2.i.e(p12, 2131231326));
                                    if (v11_1 != null) {
                                        return new com.yunke.versioncontrol.databinding.LayoutAppBinding(((android.widget.RelativeLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.LayoutAppBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.LayoutAppBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.LayoutAppBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.LayoutAppBinding v2_1 = p2.inflate(2131427393, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.LayoutAppBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
