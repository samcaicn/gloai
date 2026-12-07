package com.yunke.home.databinding;
public final class FragmentChooseVoiceBankBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivAddGroupArrow;
    public final net.lucode.hackware.magicindicator.MagicIndicator magicIndicator;
    public final androidx.constraintlayout.widget.ConstraintLayout root;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAddGroupTips;
    public final androidx.viewpager2.widget.ViewPager2 vp;

    private FragmentChooseVoiceBankBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatImageView p2, net.lucode.hackware.magicindicator.MagicIndicator p3, androidx.constraintlayout.widget.ConstraintLayout p4, com.hjq.bar.TitleBar p5, android.widget.TextView p6, androidx.viewpager2.widget.ViewPager2 p7)
    {
        this.rootView = p1;
        this.ivAddGroupArrow = p2;
        this.magicIndicator = p3;
        this.root = p4;
        this.titleBar = p5;
        this.tvAddGroupTips = p6;
        this.vp = p7;
        return;
    }

    public static com.yunke.home.databinding.FragmentChooseVoiceBankBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.ivAddGroupArrow;
        androidx.appcompat.widget.AppCompatImageView v4_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.magic_indicator;
            net.lucode.hackware.magicindicator.MagicIndicator v5_0 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.title_bar;
                com.hjq.bar.TitleBar v7_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v7_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvAddGroupTips;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v8_1 != null) {
                        v0_0 = com.yunke.home.R$id.vp;
                        androidx.viewpager2.widget.ViewPager2 v9_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v9_1 != null) {
                            return new com.yunke.home.databinding.FragmentChooseVoiceBankBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p10), v7_1, v8_1, v9_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentChooseVoiceBankBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentChooseVoiceBankBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentChooseVoiceBankBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentChooseVoiceBankBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_choose_voice_bank, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentChooseVoiceBankBinding.bind(v2_1);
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
