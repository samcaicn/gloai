package com.yunke.home.databinding;
public final class FragmentChooseMediaTabBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clChooseAll;
    public final android.widget.CheckBox image;
    public final androidx.appcompat.widget.AppCompatImageView ivAddGroupArrow;
    public final com.yunke.home.databinding.LayoutTabEmptyBinding layoutTabEmpty;
    public final net.lucode.hackware.magicindicator.MagicIndicator magicIndicator;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAddGroupTips;
    public final android.widget.TextView tvAll;
    public final android.widget.TextView tvBottomMsg;
    public final android.widget.ImageView tvConfirm;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvTitle;
    public final androidx.viewpager2.widget.ViewPager2 vp;

    private FragmentChooseMediaTabBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.CheckBox p4, androidx.appcompat.widget.AppCompatImageView p5, com.yunke.home.databinding.LayoutTabEmptyBinding p6, net.lucode.hackware.magicindicator.MagicIndicator p7, com.hjq.bar.TitleBar p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.ImageView p12, android.widget.TextView p13, android.widget.TextView p14, androidx.viewpager2.widget.ViewPager2 p15)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.clChooseAll = p3;
        this.image = p4;
        this.ivAddGroupArrow = p5;
        this.layoutTabEmpty = p6;
        this.magicIndicator = p7;
        this.titleBar = p8;
        this.tvAddGroupTips = p9;
        this.tvAll = p10;
        this.tvBottomMsg = p11;
        this.tvConfirm = p12;
        this.tvCount = p13;
        this.tvTitle = p14;
        this.vp = p15;
        return;
    }

    public static com.yunke.home.databinding.FragmentChooseMediaTabBinding bind(android.view.View p19)
    {
        int v1_0 = com.yunke.home.R$id.cl_bottom;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cl_choose_all;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.image;
                android.widget.CheckBox v7_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.ivAddGroupArrow;
                    androidx.appcompat.widget.AppCompatImageView v8_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.layout_tab_empty;
                        android.view.View v2_2 = androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0);
                        if (v2_2 != null) {
                            com.yunke.home.databinding.LayoutTabEmptyBinding v9 = com.yunke.home.databinding.LayoutTabEmptyBinding.bind(v2_2);
                            v1_0 = com.yunke.home.R$id.magic_indicator;
                            net.lucode.hackware.magicindicator.MagicIndicator v10_1 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.title_bar;
                                com.hjq.bar.TitleBar v11_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.tvAddGroupTips;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tv_all;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tv_bottom_msg;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tv_confirm;
                                                android.widget.ImageView v15_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvCount;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvTitle;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.vp;
                                                            androidx.viewpager2.widget.ViewPager2 v18_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                            if (v18_1 != null) {
                                                                return new com.yunke.home.databinding.FragmentChooseMediaTabBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, v9, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentChooseMediaTabBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentChooseMediaTabBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentChooseMediaTabBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentChooseMediaTabBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_choose_media_tab, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentChooseMediaTabBinding.bind(v2_1);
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
