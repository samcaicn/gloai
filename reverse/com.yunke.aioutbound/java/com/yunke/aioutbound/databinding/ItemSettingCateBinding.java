package com.yunke.aioutbound.databinding;
public final class ItemSettingCateBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivIcon;
    public final android.widget.Switch mSwitch;
    public final android.widget.LinearLayout metricOptions;
    public final android.widget.LinearLayout metricTypeRow;
    public final android.widget.LinearLayout metricValueRow;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvMetricType;
    public final android.widget.TextView tvMetricValue;
    public final android.widget.TextView tvMore;
    public final android.widget.TextView tvSection;
    public final android.widget.TextView tvSubtitle;
    public final android.widget.TextView tvTitle;

    private ItemSettingCateBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.Switch p3, android.widget.LinearLayout p4, android.widget.LinearLayout p5, android.widget.LinearLayout p6, androidx.recyclerview.widget.RecyclerView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14)
    {
        this.rootView = p1;
        this.ivIcon = p2;
        this.mSwitch = p3;
        this.metricOptions = p4;
        this.metricTypeRow = p5;
        this.metricValueRow = p6;
        this.recyclerView = p7;
        this.tvDesc = p8;
        this.tvMetricType = p9;
        this.tvMetricValue = p10;
        this.tvMore = p11;
        this.tvSection = p12;
        this.tvSubtitle = p13;
        this.tvTitle = p14;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemSettingCateBinding bind(android.view.View p18)
    {
        int v1_0 = jo3.ivIcon;
        android.widget.ImageView v5_1 = ((android.widget.ImageView) ww4.a(v1_0, p18));
        if (v5_1 != null) {
            v1_0 = jo3.mSwitch;
            android.widget.Switch v6_1 = ((android.widget.Switch) ww4.a(v1_0, p18));
            if (v6_1 != null) {
                v1_0 = jo3.metricOptions;
                android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p18));
                if (v7_1 != null) {
                    v1_0 = jo3.metricTypeRow;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p18));
                    if (v8_1 != null) {
                        v1_0 = jo3.metricValueRow;
                        android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p18));
                        if (v9_1 != null) {
                            v1_0 = jo3.recyclerView;
                            androidx.recyclerview.widget.RecyclerView v10_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p18));
                            if (v10_1 != null) {
                                v1_0 = jo3.tvDesc;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                if (v11_1 != null) {
                                    v1_0 = jo3.tvMetricType;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.tvMetricValue;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.tvMore;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tvSection;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tvSubtitle;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.tvTitle;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.aioutbound.databinding.ItemSettingCateBinding(((androidx.constraintlayout.widget.ConstraintLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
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

    public static com.yunke.aioutbound.databinding.ItemSettingCateBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemSettingCateBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemSettingCateBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemSettingCateBinding v2_1 = p2.inflate(ap3.item_setting_cate, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemSettingCateBinding.bind(v2_1);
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
