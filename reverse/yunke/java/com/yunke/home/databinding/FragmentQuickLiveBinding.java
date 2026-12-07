package com.yunke.home.databinding;
public final class FragmentQuickLiveBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageButton btnBack;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.google.android.material.tabs.TabLayout tabLiveType;
    public final androidx.viewpager2.widget.ViewPager2 vp;

    private FragmentQuickLiveBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatImageButton p2, com.google.android.material.tabs.TabLayout p3, androidx.viewpager2.widget.ViewPager2 p4)
    {
        this.rootView = p1;
        this.btnBack = p2;
        this.tabLiveType = p3;
        this.vp = p4;
        return;
    }

    public static com.yunke.home.databinding.FragmentQuickLiveBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.FragmentQuickLiveBinding v0_0 = com.yunke.home.R$id.btnBack;
        String v1_2 = ((androidx.appcompat.widget.AppCompatImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tabLiveType;
            com.google.android.material.tabs.TabLayout v2_1 = ((com.google.android.material.tabs.TabLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.vp;
                androidx.viewpager2.widget.ViewPager2 v3_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.FragmentQuickLiveBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentQuickLiveBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentQuickLiveBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentQuickLiveBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentQuickLiveBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_quick_live, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentQuickLiveBinding.bind(v2_1);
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
