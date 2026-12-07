package com.yunke.helper.ui.databinding;
public final class ActivityTokerHistoryBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivBack;
    public final net.lucode.hackware.magicindicator.MagicIndicator magicIndicator;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final androidx.viewpager2.widget.ViewPager2 vp;

    private ActivityTokerHistoryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, net.lucode.hackware.magicindicator.MagicIndicator p3, com.hjq.bar.TitleBar p4, androidx.viewpager2.widget.ViewPager2 p5)
    {
        this.rootView = p1;
        this.ivBack = p2;
        this.magicIndicator = p3;
        this.titleBar = p4;
        this.vp = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityTokerHistoryBinding bind(android.view.View p8)
    {
        int v0_0 = 2131363454;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363454));
        if (v4_1 != null) {
            v0_0 = 2131364063;
            net.lucode.hackware.magicindicator.MagicIndicator v5_0 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364063));
            if (v5_0 != null) {
                v0_0 = 2131364887;
                com.hjq.bar.TitleBar v6_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364887));
                if (v6_1 != null) {
                    v0_0 = 2131366362;
                    androidx.viewpager2.widget.ViewPager2 v7_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366362));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ActivityTokerHistoryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityTokerHistoryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityTokerHistoryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityTokerHistoryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityTokerHistoryBinding v2_1 = p2.inflate(2131558688, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityTokerHistoryBinding.bind(v2_1);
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
