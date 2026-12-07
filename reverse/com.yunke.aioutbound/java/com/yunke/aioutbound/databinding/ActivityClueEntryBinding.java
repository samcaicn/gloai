package com.yunke.aioutbound.databinding;
public final class ActivityClueEntryBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView imgBack;
    public final android.widget.ImageView imgClueTab;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.viewpager2.widget.ViewPager2 viewPager2;

    private ActivityClueEntryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, androidx.viewpager2.widget.ViewPager2 p4)
    {
        this.rootView = p1;
        this.imgBack = p2;
        this.imgClueTab = p3;
        this.viewPager2 = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityClueEntryBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.ActivityClueEntryBinding v0_0 = jo3.img_back;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.img_clue_tab;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.viewPager2;
                androidx.viewpager2.widget.ViewPager2 v3_1 = ((androidx.viewpager2.widget.ViewPager2) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.ActivityClueEntryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityClueEntryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityClueEntryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityClueEntryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityClueEntryBinding v2_1 = p2.inflate(ap3.activity_clue_entry, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityClueEntryBinding.bind(v2_1);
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
