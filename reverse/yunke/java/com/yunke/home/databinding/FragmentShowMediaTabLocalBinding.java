package com.yunke.home.databinding;
public final class FragmentShowMediaTabLocalBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivAddGroupArrow;
    public final com.yunke.home.databinding.LayoutTabEmptyLocalBinding layoutTabEmpty;
    public final net.lucode.hackware.magicindicator.MagicIndicator magicIndicator;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAddGroupTips;
    public final androidx.viewpager2.widget.ViewPager2 vp;

    private FragmentShowMediaTabLocalBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatImageView p2, com.yunke.home.databinding.LayoutTabEmptyLocalBinding p3, net.lucode.hackware.magicindicator.MagicIndicator p4, android.widget.TextView p5, androidx.viewpager2.widget.ViewPager2 p6)
    {
        this.rootView = p1;
        this.ivAddGroupArrow = p2;
        this.layoutTabEmpty = p3;
        this.magicIndicator = p4;
        this.tvAddGroupTips = p5;
        this.vp = p6;
        return;
    }

    public static com.yunke.home.databinding.FragmentShowMediaTabLocalBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.home.R$id.ivAddGroupArrow;
        androidx.appcompat.widget.AppCompatImageView v4_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.layout_tab_empty;
            android.view.View v1_5 = androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0);
            if (v1_5 != null) {
                com.yunke.home.databinding.LayoutTabEmptyLocalBinding v5 = com.yunke.home.databinding.LayoutTabEmptyLocalBinding.bind(v1_5);
                v0_0 = com.yunke.home.R$id.magic_indicator;
                net.lucode.hackware.magicindicator.MagicIndicator v6_1 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvAddGroupTips;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.vp;
                        androidx.viewpager2.widget.ViewPager2 v8_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v8_1 != null) {
                            return new com.yunke.home.databinding.FragmentShowMediaTabLocalBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentShowMediaTabLocalBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentShowMediaTabLocalBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentShowMediaTabLocalBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentShowMediaTabLocalBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_show_media_tab_local, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentShowMediaTabLocalBinding.bind(v2_1);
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
