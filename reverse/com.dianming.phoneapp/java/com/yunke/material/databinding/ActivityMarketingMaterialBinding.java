package com.yunke.material.databinding;
public final class ActivityMarketingMaterialBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clSearch;
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final net.lucode.hackware.magicindicator.MagicIndicator magicIndicator;
    public final androidx.constraintlayout.widget.ConstraintLayout rlAdd;
    public final androidx.constraintlayout.widget.ConstraintLayout rlBack;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvSearch;
    public final android.widget.TextView tvTitle;
    public final androidx.viewpager2.widget.ViewPager2 vpMaterial;

    private ActivityMarketingMaterialBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, net.lucode.hackware.magicindicator.MagicIndicator p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.TextView p7, android.widget.TextView p8, androidx.viewpager2.widget.ViewPager2 p9)
    {
        this.rootView = p1;
        this.clSearch = p2;
        this.clTitle = p3;
        this.magicIndicator = p4;
        this.rlAdd = p5;
        this.rlBack = p6;
        this.tvSearch = p7;
        this.tvTitle = p8;
        this.vpMaterial = p9;
        return;
    }

    public static com.yunke.material.databinding.ActivityMarketingMaterialBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.material.R$id.cl_search;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.material.R$id.cl_title;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.material.R$id.magic_indicator;
                net.lucode.hackware.magicindicator.MagicIndicator v6_1 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.material.R$id.rl_add;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.material.R$id.rl_back;
                        androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.material.R$id.tv_search;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.material.R$id.tv_title;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.material.R$id.vp_material;
                                    androidx.viewpager2.widget.ViewPager2 v11_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                    if (v11_1 != null) {
                                        return new com.yunke.material.databinding.ActivityMarketingMaterialBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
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

    public static com.yunke.material.databinding.ActivityMarketingMaterialBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ActivityMarketingMaterialBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ActivityMarketingMaterialBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ActivityMarketingMaterialBinding v2_1 = p2.inflate(com.yunke.material.R$layout.activity_marketing_material, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ActivityMarketingMaterialBinding.bind(v2_1);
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
