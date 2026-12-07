package com.yunke.home.databinding;
public final class ActivityMainBinding implements androidx.viewbinding.ViewBinding {
    public final com.google.android.material.bottomnavigation.BottomNavigationView navView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.viewpager2.widget.ViewPager2 viewPager;

    private ActivityMainBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.google.android.material.bottomnavigation.BottomNavigationView p2, androidx.viewpager2.widget.ViewPager2 p3)
    {
        this.rootView = p1;
        this.navView = p2;
        this.viewPager = p3;
        return;
    }

    public static com.yunke.home.databinding.ActivityMainBinding bind(android.view.View p3)
    {
        com.yunke.home.databinding.ActivityMainBinding v0_0 = com.yunke.home.R$id.nav_view;
        String v1_2 = ((com.google.android.material.bottomnavigation.BottomNavigationView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.view_pager;
            androidx.viewpager2.widget.ViewPager2 v2_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.home.databinding.ActivityMainBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ActivityMainBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivityMainBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivityMainBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivityMainBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_main, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivityMainBinding.bind(v2_1);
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
