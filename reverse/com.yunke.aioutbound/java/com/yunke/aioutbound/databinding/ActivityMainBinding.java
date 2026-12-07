package com.yunke.aioutbound.databinding;
public final class ActivityMainBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.aioutbound.view.main.CustomTabBar customTabBar;
    public final android.widget.ImageView ivAiCenter;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView takeoverBanner;
    public final androidx.viewpager2.widget.ViewPager2 viewPager2;

    private ActivityMainBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.aioutbound.view.main.CustomTabBar p2, android.widget.ImageView p3, android.widget.TextView p4, androidx.viewpager2.widget.ViewPager2 p5)
    {
        this.rootView = p1;
        this.customTabBar = p2;
        this.ivAiCenter = p3;
        this.takeoverBanner = p4;
        this.viewPager2 = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityMainBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.customTabBar;
        com.yunke.aioutbound.view.main.CustomTabBar v4_1 = ((com.yunke.aioutbound.view.main.CustomTabBar) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.iv_ai_center;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.takeoverBanner;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.viewPager2;
                    androidx.viewpager2.widget.ViewPager2 v7_1 = ((androidx.viewpager2.widget.ViewPager2) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ActivityMainBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityMainBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityMainBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityMainBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityMainBinding v2_1 = p2.inflate(ap3.activity_main, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityMainBinding.bind(v2_1);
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
