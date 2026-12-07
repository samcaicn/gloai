package com.yunke.home.databinding;
public final class FragmentLiveTaskBaseBinding implements androidx.viewbinding.ViewBinding {
    public final net.lucode.hackware.magicindicator.MagicIndicator magicIndicator;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final androidx.viewpager2.widget.ViewPager2 vp;

    private FragmentLiveTaskBaseBinding(androidx.constraintlayout.widget.ConstraintLayout p1, net.lucode.hackware.magicindicator.MagicIndicator p2, com.hjq.bar.TitleBar p3, androidx.viewpager2.widget.ViewPager2 p4)
    {
        this.rootView = p1;
        this.magicIndicator = p2;
        this.titleBar = p3;
        this.vp = p4;
        return;
    }

    public static com.yunke.home.databinding.FragmentLiveTaskBaseBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.FragmentLiveTaskBaseBinding v0_0 = com.yunke.home.R$id.magic_indicator;
        String v1_2 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.title_bar;
            com.hjq.bar.TitleBar v2_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.vp;
                androidx.viewpager2.widget.ViewPager2 v3_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.FragmentLiveTaskBaseBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentLiveTaskBaseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentLiveTaskBaseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentLiveTaskBaseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentLiveTaskBaseBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_live_task_base, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentLiveTaskBaseBinding.bind(v2_1);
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
