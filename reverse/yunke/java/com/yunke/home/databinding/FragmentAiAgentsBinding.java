package com.yunke.home.databinding;
public final class FragmentAiAgentsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clEnterprise;
    public final androidx.constraintlayout.widget.ConstraintLayout clMy;
    public final androidx.constraintlayout.widget.ConstraintLayout clMyTitle;
    public final androidx.constraintlayout.widget.ConstraintLayout clTable;
    public final android.widget.ImageView ivChooseEnterprise;
    public final android.widget.ImageView ivChooseMyTitle;
    public final android.widget.ImageView ivCreate;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvEnterprise;
    public final android.widget.TextView tvMyTitle;
    public final androidx.viewpager2.widget.ViewPager2 vp;

    private FragmentAiAgentsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, com.hjq.bar.TitleBar p9, android.widget.TextView p10, android.widget.TextView p11, androidx.viewpager2.widget.ViewPager2 p12)
    {
        this.rootView = p1;
        this.clEnterprise = p2;
        this.clMy = p3;
        this.clMyTitle = p4;
        this.clTable = p5;
        this.ivChooseEnterprise = p6;
        this.ivChooseMyTitle = p7;
        this.ivCreate = p8;
        this.titleBar = p9;
        this.tvEnterprise = p10;
        this.tvMyTitle = p11;
        this.vp = p12;
        return;
    }

    public static com.yunke.home.databinding.FragmentAiAgentsBinding bind(android.view.View p15)
    {
        int v0_0 = com.yunke.home.R$id.cl_enterprise;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cl_my;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.cl_my_title;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.cl_table;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.iv_choose_enterprise;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.iv_choose_my_title;
                            android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.iv_create;
                                android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.title_bar;
                                    com.hjq.bar.TitleBar v11_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tv_enterprise;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.home.R$id.tv_my_title;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                            if (v13_1 != null) {
                                                v0_0 = com.yunke.home.R$id.vp;
                                                androidx.viewpager2.widget.ViewPager2 v14_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                                if (v14_1 != null) {
                                                    return new com.yunke.home.databinding.FragmentAiAgentsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentAiAgentsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentAiAgentsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentAiAgentsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentAiAgentsBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_ai_agents, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentAiAgentsBinding.bind(v2_1);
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
