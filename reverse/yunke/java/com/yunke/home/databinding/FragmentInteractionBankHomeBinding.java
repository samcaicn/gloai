package com.yunke.home.databinding;
public final class FragmentInteractionBankHomeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clHeader;
    public final androidx.appcompat.widget.AppCompatImageView ivBack;
    public final androidx.appcompat.widget.AppCompatImageView ivManageGroup;
    public final net.lucode.hackware.magicindicator.MagicIndicator magicIndicator;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvManageGroup;
    public final androidx.viewpager2.widget.ViewPager2 vp;

    private FragmentInteractionBankHomeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.appcompat.widget.AppCompatImageView p3, androidx.appcompat.widget.AppCompatImageView p4, net.lucode.hackware.magicindicator.MagicIndicator p5, android.widget.TextView p6, androidx.viewpager2.widget.ViewPager2 p7)
    {
        this.rootView = p1;
        this.clHeader = p2;
        this.ivBack = p3;
        this.ivManageGroup = p4;
        this.magicIndicator = p5;
        this.tvManageGroup = p6;
        this.vp = p7;
        return;
    }

    public static com.yunke.home.databinding.FragmentInteractionBankHomeBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.clHeader;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivBack;
            androidx.appcompat.widget.AppCompatImageView v5_0 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.ivManageGroup;
                androidx.appcompat.widget.AppCompatImageView v6_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.magicIndicator;
                    net.lucode.hackware.magicindicator.MagicIndicator v7_1 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvManageGroup;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.vp;
                            androidx.viewpager2.widget.ViewPager2 v9_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.home.databinding.FragmentInteractionBankHomeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentInteractionBankHomeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentInteractionBankHomeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentInteractionBankHomeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentInteractionBankHomeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_interaction_bank_home, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentInteractionBankHomeBinding.bind(v2_1);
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
