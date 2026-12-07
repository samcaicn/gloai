package com.yunke.helper.ui.databinding;
public final class ActivityContactAddressHomeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    public final androidx.constraintlayout.widget.ConstraintLayout clAll;
    public final androidx.constraintlayout.widget.ConstraintLayout clBo;
    public final androidx.constraintlayout.widget.ConstraintLayout clTopContent;
    public final net.lucode.hackware.magicindicator.MagicIndicator magicIndicator;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvAllText;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvNext;
    public final android.widget.TextView tvPer;
    public final android.widget.TextView tvRefresh;
    public final androidx.viewpager2.widget.ViewPager2 viewPager;

    private ActivityContactAddressHomeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, net.lucode.hackware.magicindicator.MagicIndicator p6, com.yunke.view.TitlebarUI p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, androidx.viewpager2.widget.ViewPager2 p13)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.clAll = p3;
        this.clBo = p4;
        this.clTopContent = p5;
        this.magicIndicator = p6;
        this.titleBar = p7;
        this.tvAllText = p8;
        this.tvCount = p9;
        this.tvNext = p10;
        this.tvPer = p11;
        this.tvRefresh = p12;
        this.viewPager = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding bind(android.view.View p17)
    {
        int v1_0 = 2131362078;
        android.widget.CheckBox v5_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362078));
        if (v5_1 != null) {
            v1_0 = 2131362243;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362243));
            if (v6_1 != null) {
                v1_0 = 2131362267;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362267));
                if (v7_1 != null) {
                    v1_0 = 2131362720;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362720));
                    if (v8_1 != null) {
                        v1_0 = 2131364063;
                        net.lucode.hackware.magicindicator.MagicIndicator v9_1 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364063));
                        if (v9_1 != null) {
                            v1_0 = 2131364887;
                            com.yunke.view.TitlebarUI v10_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364887));
                            if (v10_1 != null) {
                                v1_0 = 2131365040;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365040));
                                if (v11_1 != null) {
                                    v1_0 = 2131365225;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365225));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365607;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365607));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365679;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365679));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365758;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365758));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366345;
                                                    androidx.viewpager2.widget.ViewPager2 v16_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366345));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding v2_1 = p2.inflate(2131558540, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding.bind(v2_1);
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
