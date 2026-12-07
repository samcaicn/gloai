package com.yunke.aioutbound.databinding;
public final class ActivityClueFollowBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibFilter;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.LinearLayout tabBar;
    public final androidx.viewpager2.widget.ViewPager2 viewPager2;

    private ActivityClueFollowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.LinearLayout p3, androidx.viewpager2.widget.ViewPager2 p4)
    {
        this.rootView = p1;
        this.ibFilter = p2;
        this.tabBar = p3;
        this.viewPager2 = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityClueFollowBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.ActivityClueFollowBinding v0_0 = jo3.ibFilter;
        android.widget.ImageButton v1_1 = ((android.widget.ImageButton) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.tabBar;
            android.widget.LinearLayout v2_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.viewPager2;
                androidx.viewpager2.widget.ViewPager2 v3_1 = ((androidx.viewpager2.widget.ViewPager2) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.ActivityClueFollowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityClueFollowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityClueFollowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityClueFollowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityClueFollowBinding v2_1 = p2.inflate(ap3.activity_clue_follow, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityClueFollowBinding.bind(v2_1);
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
