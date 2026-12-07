package com.yunke.aioutbound.databinding;
public final class FragmentModelBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibSetting;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.aioutbound.databinding.LayoutSipBridgeStatusBinding sipBridgePanel;
    public final com.google.android.material.tabs.TabLayout tabLayout;
    public final android.widget.TextView tvBridgeToggle;
    public final android.widget.TextView tvRemark;
    public final androidx.viewpager2.widget.ViewPager2 viewPager2;

    private FragmentModelBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, com.yunke.aioutbound.databinding.LayoutSipBridgeStatusBinding p3, com.google.android.material.tabs.TabLayout p4, android.widget.TextView p5, android.widget.TextView p6, androidx.viewpager2.widget.ViewPager2 p7)
    {
        this.rootView = p1;
        this.ibSetting = p2;
        this.sipBridgePanel = p3;
        this.tabLayout = p4;
        this.tvBridgeToggle = p5;
        this.tvRemark = p6;
        this.viewPager2 = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.FragmentModelBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.ibSetting;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.sipBridgePanel;
            android.view.View v1_5 = ww4.a(v0_0, p10);
            if (v1_5 != null) {
                com.yunke.aioutbound.databinding.LayoutSipBridgeStatusBinding v5 = com.yunke.aioutbound.databinding.LayoutSipBridgeStatusBinding.bind(v1_5);
                v0_0 = jo3.tabLayout;
                com.google.android.material.tabs.TabLayout v6_1 = ((com.google.android.material.tabs.TabLayout) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.tvBridgeToggle;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvRemark;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.viewPager2;
                            androidx.viewpager2.widget.ViewPager2 v9_1 = ((androidx.viewpager2.widget.ViewPager2) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.FragmentModelBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.FragmentModelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.FragmentModelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.FragmentModelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.FragmentModelBinding v2_1 = p2.inflate(ap3.fragment_model, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.FragmentModelBinding.bind(v2_1);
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
