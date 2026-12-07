package com.yunke.home.databinding;
public final class FragmentInteractionTypeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final net.lucode.hackware.magicindicator.MagicIndicator magicIndicator;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAdd;
    public final androidx.viewpager2.widget.ViewPager2 vp;

    private FragmentInteractionTypeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, net.lucode.hackware.magicindicator.MagicIndicator p3, android.widget.TextView p4, androidx.viewpager2.widget.ViewPager2 p5)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.magicIndicator = p3;
        this.tvAdd = p4;
        this.vp = p5;
        return;
    }

    public static com.yunke.home.databinding.FragmentInteractionTypeBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.home.R$id.cl_bottom;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.magic_indicator;
            net.lucode.hackware.magicindicator.MagicIndicator v5_0 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tv_add;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.vp;
                    androidx.viewpager2.widget.ViewPager2 v7_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.home.databinding.FragmentInteractionTypeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentInteractionTypeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentInteractionTypeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentInteractionTypeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentInteractionTypeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_interaction_type, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentInteractionTypeBinding.bind(v2_1);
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
