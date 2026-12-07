package com.yunke.helper.ui.databinding;
public final class ItemMonthSelectorBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvCurrentYear;
    public final android.widget.TextView tvMonth1;
    public final android.widget.TextView tvMonth10;
    public final android.widget.TextView tvMonth11;
    public final android.widget.TextView tvMonth12;
    public final android.widget.TextView tvMonth2;
    public final android.widget.TextView tvMonth3;
    public final android.widget.TextView tvMonth4;
    public final android.widget.TextView tvMonth5;
    public final android.widget.TextView tvMonth6;
    public final android.widget.TextView tvMonth7;
    public final android.widget.TextView tvMonth8;
    public final android.widget.TextView tvMonth9;

    private ItemMonthSelectorBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14)
    {
        this.rootView = p1;
        this.tvCurrentYear = p2;
        this.tvMonth1 = p3;
        this.tvMonth10 = p4;
        this.tvMonth11 = p5;
        this.tvMonth12 = p6;
        this.tvMonth2 = p7;
        this.tvMonth3 = p8;
        this.tvMonth4 = p9;
        this.tvMonth5 = p10;
        this.tvMonth6 = p11;
        this.tvMonth7 = p12;
        this.tvMonth8 = p13;
        this.tvMonth9 = p14;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemMonthSelectorBinding bind(android.view.View p18)
    {
        int v1_0 = 2131365261;
        android.widget.TextView v5_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365261));
        if (v5_1 != null) {
            v1_0 = 2131365559;
            android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365559));
            if (v6_1 != null) {
                v1_0 = 2131365560;
                android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365560));
                if (v7_1 != null) {
                    v1_0 = 2131365561;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365561));
                    if (v8_1 != null) {
                        v1_0 = 2131365562;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365562));
                        if (v9_1 != null) {
                            v1_0 = 2131365563;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365563));
                            if (v10_1 != null) {
                                v1_0 = 2131365564;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365564));
                                if (v11_1 != null) {
                                    v1_0 = 2131365565;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365565));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365566;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365566));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365567;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365567));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365568;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365568));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131365569;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365569));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131365570;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365570));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.helper.ui.databinding.ItemMonthSelectorBinding(((android.widget.LinearLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemMonthSelectorBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemMonthSelectorBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemMonthSelectorBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemMonthSelectorBinding v2_1 = p2.inflate(2131559682, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemMonthSelectorBinding.bind(v2_1);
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
